/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.email;

import com.anahata.util.sysparam.OutgoingEmailConfig;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.lang3.StringUtils;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class OutgoingEmailServiceTest {
    
    private static final Pattern IMAGE_SRC_PATTERN = Pattern.compile("<IMG\\s.*SRC=\".+\\.....?\"",
            Pattern.CASE_INSENSITIVE);
    
    public OutgoingEmailServiceTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of sendEmail method, of class OutgoingEmailService.
     */
    @Test
    public void testImageReplacingRegExp() throws Exception {
        
        String body = "<!DOCTYPE HTML PUBLIC \"-//W3C//DTD HTML 4.0 Transitional//EN\">\n" +
"<HTML>\n" +
"<HEAD>\n" +
"	<META HTTP-EQUIV=\"CONTENT-TYPE\" CONTENT=\"text/html; charset=utf-8\">\n" +
"	<TITLE></TITLE>\n" +
"	<META NAME=\"GENERATOR\" CONTENT=\"LibreOffice 4.0.2.2 (Linux)\">\n" +
"	<META NAME=\"AUTHOR\" CONTENT=\"pablo \">\n" +
"	<META NAME=\"CREATED\" CONTENT=\"20130411;20350500\">\n" +
"	<META NAME=\"CHANGED\" CONTENT=\"20130415;23055600\">\n" +
"	<STYLE TYPE=\"text/css\">\n" +
"\n" +
"	</STYLE>\n" +
"</HEAD>\n" +
"<BODY LANG=\"en-AU\" DIR=\"LTR\">\n" +
"<DIV TYPE=HEADER>\n" +
"	<TABLE WIDTH=642 CELLPADDING=7 CELLSPACING=0>\n" +
"		<COL WIDTH=121>\n" +
"		<COL WIDTH=113>\n" +
"		<COL WIDTH=113>\n" +
"		<COL WIDTH=113>\n" +
"		<COL WIDTH=113>\n" +
"		<TR VALIGN=TOP>\n" +
"			<TD WIDTH=121 STYLE=\"border: none; padding: 0cm\">\n" +
"				<P ALIGN=CENTER STYLE=\"margin-bottom: 0cm\"><IMG SRC=\"dm_1022365211879916969conv__1c29bd76.png\" NAME=\"graphics1\" WIDTH=110 HEIGHT=35 BORDER=0><SPAN ID=\"Frame1\" DIR=\"LTR\" STYLE=\"position: absolute; top: 13.63cm; left: 9.39cm; width: 0.19cm; height: 0.16cm; border: 1px solid #000000; padding: 0cm; background: #ffffff\">\n" +
"					<P CLASS=\"frame-contents\"><IMG SRC=\"dm_1022365211879916969conv__m177ee264.gif\" NAME=\"1\" ALIGN=BOTTOM WIDTH=7 HEIGHT=6></P>\n" +
"				</SPAN>\n" +
"				</P>\n" +
"				<P ALIGN=CENTER STYLE=\"margin-bottom: 0cm\"><FONT FACE=\"Calibri, serif\"><FONT SIZE=1 STYLE=\"font-size: 6pt\">A.B.N.\n" +
"				14 009 203 847</FONT></FONT></P>\n" +
"				<P ALIGN=CENTER STYLE=\"margin-right: 0.16cm; margin-bottom: 0cm; font-variant: small-caps; font-weight: normal\">\n" +
"				<FONT FACE=\"Calibri, serif\"><FONT SIZE=1>Celebrating 25 Years</FONT></FONT></P>\n" +
"				<P ALIGN=CENTER STYLE=\"font-variant: small-caps; font-weight: normal\">\n" +
"				<FONT FACE=\"Calibri, serif\"><FONT SIZE=1>1986 – 2011</FONT></FONT></P>\n" +
"			</TD>\n" +
"			<TD WIDTH=113 STYLE=\"border: none; padding: 0cm\">\n" +
"				<P ALIGN=CENTER STYLE=\"margin-bottom: 0cm; font-variant: small-caps\">\n" +
"				<FONT FACE=\"Calibri, serif\"><FONT SIZE=1 STYLE=\"font-size: 8pt\"><B>CTS\n" +
"				Head Office</B></FONT></FONT></P>\n" +
"				<P ALIGN=CENTER STYLE=\"margin-bottom: 0cm; font-variant: small-caps; font-weight: normal\">\n" +
"				<FONT FACE=\"Calibri, serif\"><FONT SIZE=1>PO Box  2453, Malaga<BR>\n" +
"				WA 6944</FONT></FONT></P>\n" +
"				<P ALIGN=CENTER STYLE=\"margin-bottom: 0cm; font-variant: small-caps; font-weight: normal\">\n" +
"				<FONT FACE=\"Calibri, serif\"><FONT SIZE=1 STYLE=\"font-size: 6pt\">Tel\n" +
"				 +61 (0)8 9209 4200</FONT></FONT></P>\n" +
"				<P ALIGN=CENTER STYLE=\"font-variant: small-caps; font-weight: normal\">\n" +
"				<FONT FACE=\"Calibri, serif\"><FONT SIZE=1 STYLE=\"font-size: 6pt\">Fax\n" +
"				+61 (0)8 9209 4299</FONT></FONT></P>\n" +
"			</TD>\n" +
"			<TD WIDTH=113 STYLE=\"border: none; padding: 0cm\">\n" +
"				<P ALIGN=CENTER STYLE=\"margin-bottom: 0cm; font-variant: small-caps\">\n" +
"				<FONT FACE=\"Calibri, serif\"><FONT SIZE=1 STYLE=\"font-size: 8pt\">CTS\n" +
"				QLD Office</FONT></FONT></P>\n" +
"				<P ALIGN=CENTER STYLE=\"margin-bottom: 0cm; font-variant: small-caps\">\n" +
"				<FONT FACE=\"Calibri, serif\"><FONT SIZE=1>PO Box  19, Spring hill<BR>\n" +
"				QLD 4004</FONT></FONT></P>\n" +
"				<P ALIGN=CENTER STYLE=\"margin-bottom: 0cm; font-variant: small-caps\">\n" +
"				<FONT FACE=\"Calibri, serif\"><FONT SIZE=1 STYLE=\"font-size: 6pt\">Tel\n" +
"				 +61 (0)7 3832 0888</FONT></FONT></P>\n" +
"				<P ALIGN=CENTER STYLE=\"font-variant: small-caps\"><FONT FACE=\"Calibri, serif\"><FONT SIZE=1 STYLE=\"font-size: 6pt\">Fax\n" +
"				+61 (0)7 3832 0555</FONT></FONT></P>\n" +
"			</TD>\n" +
"			<TD WIDTH=113 STYLE=\"border: none; padding: 0cm\">\n" +
"				<P ALIGN=CENTER STYLE=\"margin-bottom: 0cm; font-variant: small-caps\">\n" +
"				<FONT FACE=\"Calibri, serif\"><FONT SIZE=1 STYLE=\"font-size: 8pt\">CTS\n" +
"				NSW Office</FONT></FONT></P>\n" +
"				<P ALIGN=CENTER STYLE=\"margin-bottom: 0cm; font-variant: small-caps\">\n" +
"				<FONT FACE=\"Calibri, serif\"><FONT SIZE=1>PO Box  3101, Asquith\n" +
"				NSW 2077</FONT></FONT></P>\n" +
"				<P ALIGN=CENTER STYLE=\"margin-bottom: 0cm; font-variant: small-caps\">\n" +
"				<FONT FACE=\"Calibri, serif\"><FONT SIZE=1 STYLE=\"font-size: 6pt\">Tel\n" +
"				 +61 (0)2 9476 1159</FONT></FONT></P>\n" +
"				<P ALIGN=CENTER STYLE=\"font-variant: small-caps\"><FONT FACE=\"Calibri, serif\"><FONT SIZE=1 STYLE=\"font-size: 6pt\">Fax\n" +
"				+61 (0)2 9476 1156</FONT></FONT></P>\n" +
"			</TD>\n" +
"			<TD WIDTH=113 STYLE=\"border: none; padding: 0cm\">\n" +
"				<P ALIGN=CENTER STYLE=\"margin-bottom: 0cm; font-weight: normal\"><FONT COLOR=\"#943634\"><IMG SRC=\"dm_1022365211879916969conv__m1d73d9d9.jpg\" NAME=\"graphics3\" ALIGN=BOTTOM WIDTH=69 HEIGHT=40 BORDER=0></FONT></P>\n" +
"				<P ALIGN=CENTER STYLE=\"font-weight: normal\"><FONT COLOR=\"#000080\"><FONT FACE=\"Calibri, serif\"><FONT SIZE=1>HBC\n" +
"				radiomatic partner Australia and New Zealand</FONT></FONT></FONT></P>\n" +
"			</TD>\n" +
"		</TR>\n" +
"		<TR VALIGN=TOP>\n" +
"			<TD WIDTH=121 STYLE=\"border: none; padding: 0cm\">\n" +
"				<P ALIGN=CENTER><BR>\n" +
"				</P>\n" +
"			</TD>\n" +
"			<TD COLSPAN=3 WIDTH=366 STYLE=\"border: none; padding: 0cm\">\n" +
"				<P ALIGN=CENTER STYLE=\"margin-bottom: 0cm\"><A HREF=\"http://www.ctscts.com.au/\">www.ctscts.com.au</A></P>\n" +
"				<P ALIGN=CENTER><BR>\n" +
"				</P>\n" +
"			</TD>\n" +
"			<TD WIDTH=113 STYLE=\"border: none; padding: 0cm\">\n" +
"				<P ALIGN=CENTER STYLE=\"font-weight: normal\"><BR>\n" +
"				</P>\n" +
"			</TD>\n" +
"		</TR>\n" +
"	</TABLE>\n" +
"	<P ALIGN=LEFT STYLE=\"margin-top: 0.04cm; margin-bottom: 0.5cm; font-variant: small-caps\">\n" +
"	<BR>\n" +
"	</P>\n" +
"</DIV>\n" +
"<P STYLE=\"margin-bottom: 0cm\"><BR>\n" +
"</P>\n" +
"<P STYLE=\"margin-bottom: 0cm\">Hi Mark,</P>\n" +
"<P STYLE=\"margin-bottom: 0cm\">Here are your login details for\n" +
"JobTracking:</P>\n" +
"<UL>\n" +
"	<LI><P STYLE=\"margin-bottom: 0cm\">user name:  msteedman</P>\n" +
"	<LI><P STYLE=\"margin-bottom: 0cm\">password: 36c127</P>\n" +
"</UL>\n" +
"<P STYLE=\"margin-bottom: 0cm\">You will be required to change your\n" +
"password the next time you log in.</P>\n" +
"<P STYLE=\"margin-bottom: 0cm\"><BR>\n" +
"</P>\n" +
"<P STYLE=\"margin-bottom: 0cm\">Regards,</P>\n" +
"<P STYLE=\"margin-bottom: 0cm\"><BR>\n" +
"</P>\n" +
"<P STYLE=\"margin-bottom: 0cm\"><FONT FACE=\"Arial, sans-serif\"><FONT SIZE=2>CTS\n" +
"– Crane Technical Services Pty Ltd</FONT></FONT></P>\n" +
"<P STYLE=\"margin-bottom: 0cm\"><A NAME=\"__DdeLink__1507_723331536\"></A>\n" +
"<BR>\n" +
"</P>\n" +
"<P STYLE=\"margin-bottom: 0cm\"><BR>\n" +
"</P>\n" +
"<P STYLE=\"margin-bottom: 0cm\"><A HREF=\"http://www.ctscts.com.au/\"><FONT FACE=\"Arial, sans-serif\"><FONT SIZE=2>www.ctscts.com.au</FONT></FONT></A></P>\n" +
"<P STYLE=\"margin-bottom: 0cm\"><BR>\n" +
"</P>\n" +
"<TABLE WIDTH=642 CELLPADDING=2 CELLSPACING=0>\n" +
"	<COL WIDTH=76>\n" +
"	<COL WIDTH=76>\n" +
"	<COL WIDTH=76>\n" +
"	<COL WIDTH=76>\n" +
"	<COL WIDTH=76>\n" +
"	<COL WIDTH=76>\n" +
"	<COL WIDTH=76>\n" +
"	<COL WIDTH=76>\n" +
"	<TR VALIGN=TOP>\n" +
"		<TD WIDTH=76 STYLE=\"border-top: 1px solid #000000; border-bottom: 1px solid #000000; border-left: none; border-right: none; padding: 0.05cm 0cm\">\n" +
"			<P ALIGN=RIGHT><IMG SRC=\"dm_1022365211879916969conv__m1d73d9d9.jpg\" NAME=\"graphics4\" ALIGN=LEFT WIDTH=69 HEIGHT=40 BORDER=0><BR>\n" +
"			</P>\n" +
"		</TD>\n" +
"		<TD WIDTH=76 STYLE=\"border-top: 1px solid #000000; border-bottom: 1px solid #000000; border-left: none; border-right: none; padding: 0.05cm 0cm\">\n" +
"			<P ALIGN=CENTER STYLE=\"margin-top: 0.04cm; font-weight: normal\"><FONT FACE=\"Arial, serif\"><FONT SIZE=1 STYLE=\"font-size: 6pt\">Industrial\n" +
"			Radio Control Systems</FONT></FONT></P>\n" +
"		</TD>\n" +
"		<TD WIDTH=76 STYLE=\"border-top: 1px solid #000000; border-bottom: 1px solid #000000; border-left: none; border-right: none; padding: 0.05cm 0cm\">\n" +
"			<P><IMG SRC=\"dm_1022365211879916969conv__m52f56674.png\" NAME=\"graphics5\" ALIGN=LEFT WIDTH=76 HEIGHT=26 BORDER=0><BR>\n" +
"			</P>\n" +
"		</TD>\n" +
"		<TD WIDTH=76 STYLE=\"border-top: 1px solid #000000; border-bottom: 1px solid #000000; border-left: none; border-right: none; padding: 0.05cm 0cm\">\n" +
"			<P ALIGN=CENTER STYLE=\"margin-top: 0.04cm; margin-bottom: 0cm; font-weight: normal\">\n" +
"			<FONT FACE=\"Arial, serif\"><FONT SIZE=1 STYLE=\"font-size: 6pt\">Magnetic\n" +
"			Handling</FONT></FONT></P>\n" +
"			<P ALIGN=CENTER STYLE=\"margin-top: 0.04cm; font-weight: normal\"><FONT FACE=\"Arial, serif\"><FONT SIZE=1 STYLE=\"font-size: 6pt\">Systems</FONT></FONT></P>\n" +
"		</TD>\n" +
"		<TD WIDTH=76 STYLE=\"border-top: 1px solid #000000; border-bottom: 1px solid #000000; border-left: none; border-right: none; padding: 0.05cm 0cm\">\n" +
"			<P ALIGN=RIGHT><IMG SRC=\"dm_1022365211879916969conv__m3cb3185c.png\" NAME=\"graphics6\" ALIGN=LEFT WIDTH=76 HEIGHT=30 BORDER=0><BR>\n" +
"			</P>\n" +
"		</TD>\n" +
"		<TD WIDTH=76 STYLE=\"border-top: 1px solid #000000; border-bottom: 1px solid #000000; border-left: none; border-right: none; padding: 0.05cm 0cm\">\n" +
"			<P ALIGN=CENTER STYLE=\"margin-top: 0.04cm; margin-bottom: 0cm; font-weight: normal\">\n" +
"			<FONT FACE=\"Arial, serif\"><FONT SIZE=1 STYLE=\"font-size: 6pt\">Collision\n" +
"			Avoidance &amp;</FONT></FONT></P>\n" +
"			<P ALIGN=CENTER STYLE=\"margin-top: 0.04cm; font-weight: normal\"><FONT FACE=\"Arial, serif\"><FONT SIZE=1 STYLE=\"font-size: 6pt\">Positioning\n" +
"			Systems</FONT></FONT></P>\n" +
"		</TD>\n" +
"		<TD WIDTH=76 STYLE=\"border-top: 1px solid #000000; border-bottom: 1px solid #000000; border-left: none; border-right: none; padding: 0.05cm 0cm\">\n" +
"			<P ALIGN=RIGHT><IMG SRC=\"dm_1022365211879916969conv__6849dddb.png\" NAME=\"Picture 1\" ALIGN=BOTTOM WIDTH=72 HEIGHT=30 BORDER=0></P>\n" +
"		</TD>\n" +
"		<TD WIDTH=76 STYLE=\"border-top: 1px solid #000000; border-bottom: 1px solid #000000; border-left: none; border-right: none; padding: 0.05cm 0cm\">\n" +
"			<P ALIGN=CENTER STYLE=\"margin-top: 0.04cm; font-weight: normal\"><FONT FACE=\"Arial, serif\"><FONT SIZE=1 STYLE=\"font-size: 6pt\">Collision\n" +
"			Avoidance, Positioning Systems<BR>Volumetric Scanning</FONT></FONT></P>\n" +
"		</TD>\n" +
"	</TR>\n" +
"	<TR VALIGN=TOP>\n" +
"		<TD WIDTH=76 STYLE=\"border: none; padding: 0cm\">\n" +
"			<P ALIGN=RIGHT><BR>\n" +
"			</P>\n" +
"		</TD>\n" +
"		<TD WIDTH=76 STYLE=\"border: none; padding: 0cm\">\n" +
"			<P ALIGN=CENTER STYLE=\"margin-top: 0.04cm; font-weight: normal\"><BR>\n" +
"			</P>\n" +
"		</TD>\n" +
"		<TD COLSPAN=6 WIDTH=478 STYLE=\"border: none; padding: 0cm\">\n" +
"			<P ALIGN=RIGHT STYLE=\"margin-bottom: 0cm\"><FONT COLOR=\"#b3b3b3\"><FONT FACE=\"Arial, sans-serif\"><FONT SIZE=2 STYLE=\"font-size: 9pt\">Job\n" +
"			Tracking</FONT></FONT></FONT><FONT COLOR=\"#b3b3b3\"><FONT FACE=\"Arial, sans-serif\"><FONT SIZE=2 STYLE=\"font-size: 9pt\">v1.0-Beta\n" +
"			bLOCAL 15/04/13 11:04:00 PM</FONT></FONT></FONT></P>\n" +
"			<P ALIGN=RIGHT STYLE=\"margin-bottom: 0cm\"><FONT COLOR=\"#b3b3b3\"><FONT FACE=\"Arial, sans-serif\"><FONT SIZE=1 STYLE=\"font-size: 8pt\">Software\n" +
"			</FONT></FONT></FONT><FONT COLOR=\"#b3b3b3\"><FONT FACE=\"Arial, sans-serif\"><FONT SIZE=1 STYLE=\"font-size: 8pt\">Developed\n" +
"			</FONT></FONT></FONT><FONT COLOR=\"#b3b3b3\"><FONT FACE=\"Arial, sans-serif\"><FONT SIZE=1 STYLE=\"font-size: 8pt\">By</FONT></FONT></FONT></P>\n" +
"			<P ALIGN=RIGHT STYLE=\"margin-top: 0.04cm; font-weight: normal\"><FONT COLOR=\"#b3b3b3\">\n" +
"			</FONT><FONT COLOR=\"#b3b3b3\">\n" +
"			<A HREF=\"http://anahata-it.com.au/\"><IMG SRC=\"dm_1022365211879916969conv__5455e01d.png\" NAME=\"HTTP://ANAHATA-IT.COM.AU/\" ALIGN=MIDDLE WIDTH=76 HEIGHT=18 BORDER=0></A></FONT></P>\n" +
"		</TD>\n" +
"	</TR>\n" +
"</TABLE>\n" +
"<P STYLE=\"margin-bottom: 0cm\"><A NAME=\"__DdeLink__23_544552981\"></A><A NAME=\"__DdeLink__57_1103304513\"></A><A NAME=\"__DdeLink__64_1103304513\"></A>\n" +
"<BR>\n" +
"</P>\n" +
"<P ALIGN=RIGHT STYLE=\"margin-bottom: 0cm\"><BR>\n" +
"</P>\n" +
"<P ALIGN=RIGHT STYLE=\"margin-bottom: 0cm\"><BR>\n" +
"</P>\n" +
"<P STYLE=\"margin-bottom: 0cm\"><BR>\n" +
"</P>\n" +
"<P STYLE=\"margin-bottom: 0cm\"><BR>\n" +
"</P>\n" +
"<P STYLE=\"margin-bottom: 0cm\"><BR>\n" +
"</P>\n" +
"<P STYLE=\"margin-bottom: 0cm\"><BR>\n" +
"</P>\n" +
"</BODY>\n" +
"</HTML>";
//        System.out.println(body);
//        Matcher m = IMAGE_SRC_PATTERN.matcher(body);
//        while (m.find()) {
//            int start = m.start();
//            int end = m.end();
//            System.out.println("start=" + start);
//            System.out.println("end=" + end);
//            String substring = body.substring(start, end);
//            int fileNameStart = StringUtils.indexOfIgnoreCase(substring, "SRC=\"") + 5;
//            int fileNameEnd = StringUtils.indexOfIgnoreCase(substring, "\"", fileNameStart);
//            String fileName = substring.substring(fileNameStart, fileNameEnd);
//            //File image = new File(imageDir, fileName);
//            System.out.println(fileName);
//            //String cid = email.embed(image);
//            String replaced = substring.substring(0, fileNameStart) + "cid:123" +  "\"";
//            body = body.replace(substring, replaced);
//        }
    
    }
}