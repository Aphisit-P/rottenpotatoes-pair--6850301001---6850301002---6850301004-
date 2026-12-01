package th.ac.cdti.rottenpotatoes.acceptance;

import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/** Runs all acceptance features in the classpath resources folder. */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features/movie_filter.feature")
@SelectClasspathResource("features/movie_sort.feature")
public class RunCucumberTest {
}
