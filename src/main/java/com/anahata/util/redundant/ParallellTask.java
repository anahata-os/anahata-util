/*
 *  Copyright © - 2014 Anahata Technologies.
 */
package com.anahata.util.redundant;

import com.anahata.util.progress.ProgressListener;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.Validate;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Getter
@Slf4j
public class ParallellTask<T> extends RedundantTask<T> {

    public ParallellTask(ExecutorService executorService) {
        super(executorService);
    }

    public ParallellTask(ExecutorService executorService, ProgressListener pl) {
        super(executorService, pl);
    }

    @Override
    public synchronized void execute() {
        for (final Callable<T> callable : getCallables()) {
            log.debug("submitting : {}", callable);
            submit(new CallableMonitor(callable));
        }
    }

    protected class CallableMonitor implements Runnable {

        private final Callable<T> callable;

        public CallableMonitor(Callable<T> callable) {
            this.callable = callable;
        }

        @Override
        public void run() {
            if (!isRunning()) {
                return;
            }
            log.debug("Wrapper.run, thread {} registered ", Thread.currentThread());
            try {
                T ret = callable.call();
                suceeded(ret);
            } catch (Throwable e) {
                registerError(e);
                //all right, so as many errors as attempts, task failed
                if (getErrors().size() == getCallables().size()) {
                    fail();
                }
            }
        }
    }

}
