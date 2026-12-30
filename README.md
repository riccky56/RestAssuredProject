# REST Assured API Testing

Java API testing examples using REST Assured and TestNG against [JSONPlaceholder](https://jsonplaceholder.typicode.com). The examples demonstrate request construction, response inspection, JSON assertions, and HTTP read/write operations. Eclipse displays this project as **RestAssured**.

## Technology stack

| Component | Configured version |
| --- | --- |
| Java | 17 |
| REST Assured | 5.5.0 |
| JSON Schema Validator | 5.5.0 |
| TestNG | 7.10.2 |
| Jackson Databind | 2.17.2 |
| Maven Surefire | 3.2.5 |

JUnit Jupiter 5.7.1 is also declared, although the implemented API tests use TestNG annotations. JSON schema validation is available as a dependency; the current examples primarily use response-body assertions.

## Test coverage

| Class | Examples |
| --- | --- |
| `NewAPITesting.FirstGetTest` | GET a post, check status and ID, inspect headers/body/timing |
| `NewAPITesting.SecondGETAPITests` | Nested fields, lists, query expressions, content type, response time |
| `PostAPITest.WriteOperationsTest` | POST using text, a map, or a file; PUT, PATCH, DELETE |
| `PostAPITest.putAPITest` | Empty placeholder; no implemented tests |

The tests use `/posts`, `/posts/1`, `/users`, and `/users/1`. JSONPlaceholder simulates write operations; successful POST, PUT, PATCH, or DELETE responses do not mean data is persistently changed on the service.

## Project structure

```text
src/test/java/NewAPITesting/   GET and response assertion examples
src/test/java/PostAPITest/     Write-operation examples
src/test/resources/newPost.json
                              Sample POST request body
testng.xml                    Suite definition (currently stale)
pom.xml                       Dependencies and Maven configuration
```

## Setup

1. Install JDK 17 or newer and Maven; set `JAVA_HOME` to the JDK.
2. Ensure access to Maven repositories and `https://jsonplaceholder.typicode.com`.
3. In Eclipse, select **File > Import > Maven > Existing Maven Projects** and import this directory.
4. Use **Maven > Update Project** and install the TestNG Eclipse integration if necessary.

From the project root:

```powershell
java -version
mvn -version
mvn test-compile
```

Compilation does not send API requests. No browser or Selenium driver is required.

## Running tests

For the current checkout, use **Run As > TestNG Test** on `FirstGetTest`, `SecondGETAPITests`, or `WriteOperationsTest`. Use the project root as the working directory so the file-based POST can load `src/test/resources/newPost.json`.

### Maven suite limitations

Surefire is configured to use `testng.xml`, but that file references `NewAPITesting.GetAPITest`, which does not exist in the current source tree. Update the suite to the implemented classes before attempting full-suite execution.

The JUnit Jupiter engine is also on the test classpath. Surefire may select JUnit Platform rather than TestNG, so explicitly configure the intended TestNG provider before relying on Maven execution. After correcting both the suite and provider configuration, the standard command is:

```powershell
mvn clean test
```

Always check the executed test count; a build that runs zero tests is not validation of these examples.

## Reports and troubleshooting

- Eclipse TestNG output normally appears in `test-output/`.
- Maven test output appears in `target/surefire-reports/` when tests execute.
- Request/response inspection examples also print to the console.
- Response-time assertions depend on your network and the public API's availability.
- The tests expect specific demo records; service changes can invalidate assertions.
- If a payload file is not found, check the working directory rather than introducing a machine-specific absolute path.

Use authorized demo APIs and disposable test data. Do not add real tokens or credentials to source files, payloads, or reports. Existing generated results are historical, not evidence of a current successful run.