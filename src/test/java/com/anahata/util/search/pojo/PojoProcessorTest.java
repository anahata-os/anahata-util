/*
 *  Copyright © - 2013 Crane Technical Services Pty Ltd. All rights reserved.
 */
package com.anahata.util.search.pojo;

import com.anahata.util.search.FullTextCriteria;
import org.junit.*;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class PojoProcessorTest {
    public PojoProcessorTest() {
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

    private Company makeCompany() {

        Contact c1 = new Contact("contact", "one");
        Contact c2 = new Contact("contact", "two");

        Contact c3 = new Contact("contact", "three");
        Contact c4 = new Contact("contact", "four");

        Site s1 = new Site("site", "one");
        Site s2 = new Site("site", "two");

        s1.contacts.add(c1);
        s1.contacts.add(c2);

        s2.contacts.add(c3);
        s2.contacts.add(c4);

        Company c = new Company("company", "one");

        c.sites.add(s1);
        c.sites.add(s2);
        return c;
    }

    /**
     * Test of matches method, of class PojoSearch.
     */
    @Test
    public void testMatchAllTokensPass() {


        FullTextCriteria ftc = new FullTextCriteria("company two", true, true);

        Company c = makeCompany();

        PojoSearch pp = new PojoSearch(c, ftc);

        System.out.println();
        System.out.println("-----------------------");
        System.out.println(c);


        Assert.assertTrue(pp.matches());
        Assert.assertEquals(c.getSites().size(), 2);
        Assert.assertEquals(c.getSites().get(0).getAttribute2(), "two");
        Assert.assertEquals(c.getSites().get(0).getContacts().size(), 0);
        Assert.assertEquals(c.getSites().get(1).getContacts().size(), 1);
        Assert.assertEquals(c.getSites().get(1).getContacts().get(0).getAttribute2(), "two");



    }

    /**
     * Test of matches method, of class PojoSearch.
     */
    @Test
    public void testMatchAllTokensFail() {


        FullTextCriteria ftc = new FullTextCriteria("popo two", true, true);

        Company c = makeCompany();

        PojoSearch pp = new PojoSearch(c, ftc);

        System.out.println();
        System.out.println("-----------------------");
        System.out.println(c);

        Assert.assertFalse(pp.matches());



    }

    /**
     * Test of matches method, of class PojoSearch.
     */
    @Test
    public void testMatchAnyToken() {

        FullTextCriteria ftc = new FullTextCriteria("one two three four", false, true);

        Company c = makeCompany();

        PojoSearch pp = new PojoSearch(c, ftc);

        //TODO

    }
}
