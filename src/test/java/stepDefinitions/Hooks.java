package stepDefinitions;

import baseclass.LibraryClass;
import pages.FlipkartFilters;
import pages.FlipkartResultPage;
import pages.FlipkartSearchPage;
import pages.AddToCartPage;
import utilities.ResuabilityClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends LibraryClass {
	public static FlipkartSearchPage search;
    public static FlipkartFilters filter;
    public static FlipkartResultPage result;
    public static AddToCartPage addcart;
    public static ResuabilityClass re;
	@Before
	public void setUp() {
		loadConfig();
	    initializeBrowser();
	    openApplication();
	    re = new ResuabilityClass(driver);
        search = new FlipkartSearchPage(driver);
        result = new FlipkartResultPage(driver);
        filter = new FlipkartFilters(driver);
        addcart = new AddToCartPage(driver);
	}

	@After
	public void tearDown() {
	    closeBrowser();
	}

	

}