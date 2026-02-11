package com.interview.tests.selenium.frame;

import com.interview.tests.selenium.BaseUITest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;


@SuppressWarnings("JavadocLinkAsPlainText")
public class UITest extends BaseUITest {


    /**
     * Navigate to the 'https://the-internet.herokuapp.com/iframe' web page.
     * On the page you will see a text editor.
     * The text editor has pre-defined text, the first task is to take that text and compare it with the expected text.
     * The assert statement is already defined in the test.
     * <br/>
     * The second task is to take the page header text and also compare it with the expected text.
     * The assert statement is also defined in the test.
     * <br/>
     * 'driver' variable is available in the test
     */
    @Test
    public void test() {
        final String url = "https://the-internet.herokuapp.com/iframe";
        final String expectedEditorText = "Your content goes here.";
        final String expectedHeaderText = "An iFrame containing the TinyMCE WYSIWYG Editor";
        String actualEditorText = "";
        String actualHeaderText = "";


        // TODO
        // TODO
        // TODO


        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(actualEditorText, expectedEditorText, "Editor text is unexpected.");
        softAssert.assertEquals(actualHeaderText, expectedHeaderText, "Header text is unexpected.");
        softAssert.assertAll();
    }


}
