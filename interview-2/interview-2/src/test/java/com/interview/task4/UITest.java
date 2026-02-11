package com.interview.task4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.*;


@SuppressWarnings("JavadocLinkAsPlainText")
public class UITest extends BaseUITest {


    /**
     * Navigate to the 'https://www.material-react-table.com/docs/examples/infinite-scrolling' web page.
     * Parse the displayed table (200 rows) to a list of maps (each row is a separate map).
     * <br/>
     * 'driver' variable is available in the test
     */
    @Test
    public void test() {
        final String url = "https://www.material-react-table.com/docs/examples/infinite-scrolling";
        List<Map<String, String>> parsedRows = new ArrayList<>();

        // TODO
        // TODO
        // TODO
        Actions actions = new Actions(this.driver, Duration.ofSeconds(5));
        WebDriverWait wait = new WebDriverWait(this.driver, Duration.ofSeconds(5));

        this.driver.get(url);

        // wait for the table to be present
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".MuiTable-stickyHeader")));

        // parse headers
        List<String> headers = new ArrayList<>();
        List<WebElement> tableHeaders = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("th div.Mui-TableHeadCell-Content-Wrapper")));
        for (WebElement el : tableHeaders) {
            headers.add(el.getText());
        }
        // parse rows
        int allRowsCount = Integer.parseInt(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                                By.xpath("//p[contains(@class, 'MuiTypography-root') and contains(text(), 'Fetched')]")
                        )
                ).getText().strip().split("\\s+")[3]
        );

        int maxParsedIndex = -1;
        do {
            List<WebElement> visibleRows = this.driver.findElements(By.cssSelector(".MuiTable-stickyHeader tbody tr"));
            for (WebElement row: visibleRows) {
                int dataIndex = Integer.parseInt(row.getAttribute("data-index"));
                if (dataIndex <= maxParsedIndex) continue;

                // parse columns
                List<WebElement> cols = row.findElements(By.tagName("td"));

                Map<String, String> rowData = new HashMap<>();
                for (int i = 0; i < cols.size(); i++) {
                    rowData.put(headers.get(i), cols.get(i).getAttribute("innerText").strip());
                }
                parsedRows.add(rowData);
                maxParsedIndex = dataIndex;
            }

            // move to the last element
            actions.moveToElement(
                    this.driver.findElement(By.cssSelector(String.format(".MuiTable-stickyHeader tbody tr[data-index=\"%d\"]", maxParsedIndex)))
            ).build().perform();
        } while (parsedRows.size() != allRowsCount);

        // TODO
        // TODO
        // TODO

        for (Map<String, String> row : parsedRows) {
            System.out.println(row);
        }
    }


}
