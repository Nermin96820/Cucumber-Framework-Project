package Runners;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        //path of the feature directory
        features = "src/test/resources/features/",
        //path of the steps package, name must be same
        glue = "Steps",

        dryRun = false,
        tags = "@smoke or @error or @test",

        plugin = {"pretty","html:target/cucumber.html","json:target/cucumber.json",
                "rerun:target/failed.txt"}
)

public class TestRunner {

}
