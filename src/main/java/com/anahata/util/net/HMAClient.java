package com.anahata.util.net;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Slf4j
public class HMAClient {

    @Getter
    @Setter
    private String realPublicIp;
    
    @Getter
    @Setter
    private String executable;

    public HMAClient(String executable, String realPublicIp) {
        this.realPublicIp = realPublicIp;
    }
    
    public HMAClient(String executable) {
        this(executable, InetUtils.getExternalIpAddress());
    }
    
    /**
     * Invoke an SO command to renove the ip
     *
     * @param externalCommand Command of SO to renove ip
     * @return the new ip address
     * @throws IOException
     */
    public String changeIp(String externalCommand) throws Exception {
        try {

            String oldPublicIp = InetUtils.getExternalIpAddress();

            Process p = Runtime.getRuntime().exec(
                    externalCommand);
            p.waitFor();
            
            String line;
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(p.getInputStream())
            )) {
                line = reader.readLine();
                while (line != null) {
                    log.debug("External process: {}", line);
                    line = reader.readLine();
                }
            }
            
            try (BufferedReader errorReader = new BufferedReader(
                    new InputStreamReader(p.getErrorStream())
            )) {
                String errorLine = errorReader.readLine();
                while (line != null) {
                    log.error("HMA process error: {}", errorLine);
                    errorLine = errorReader.readLine();
                }
            }
            
            boolean changed = false;
            String newPublicIp = null;
            while (true) {
                newPublicIp = InetUtils.getExternalIpAddress();
                if (!newPublicIp.equals(oldPublicIp)) {
                    changed = true;
                    log.debug("External ip change detected {}", oldPublicIp, newPublicIp);
                }
                
                if (changed && newPublicIp.equals(oldPublicIp)) {
                    log.debug("External ip changed but got the same ip again, changing again");
                    newPublicIp = changeIp(externalCommand);
                }
                
                if (changed && !newPublicIp.equals(realPublicIp)) {
                    break;
                }
                log.debug("Waiting for new IP address");
                Thread.sleep(1000);
            }
            
            log.debug("Previous ip: {}, new ip {} ", oldPublicIp, newPublicIp);
            return newPublicIp;
        } catch (InterruptedException ex) {
            log.error("Exception running HMA", ex);
            throw ex;
        }
        
    }
}
