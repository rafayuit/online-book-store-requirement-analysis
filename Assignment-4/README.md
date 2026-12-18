# Assignment 4 – API Testing (Postman + JMeter)

**Name:** Abdul Rafay  
**Student ID:** 23sp-098-cs  
**API under test:** [JSONPlaceholder](https://jsonplaceholder.typicode.com/) – `posts` resource  
**Test date:** 17-Dec-2026

Functional API tests are in a Postman collection. A basic load test is in an Apache JMeter test plan.

## Folder contents

| What | File |
|---|---|
| Postman collection (JSON, v2.1) | [Postman/JSONPlaceholder_API_Tests.postman_collection.json](Postman/JSONPlaceholder_API_Tests.postman_collection.json) |
| Postman environment | [Postman/JSONPlaceholder.postman_environment.json](Postman/JSONPlaceholder.postman_environment.json) |
| Postman run report (HTML) | [Postman-Results/Newman_Report.html](Postman-Results/Newman_Report.html) |
| Postman run console output | [Postman-Results/Newman_CLI_Output.txt](Postman-Results/Newman_CLI_Output.txt) |
| Postman run results (JUnit XML) | [Postman-Results/Newman_JUnit_Results.xml](Postman-Results/Newman_JUnit_Results.xml) |
| JMeter test plan | [JMeter/JSONPlaceholder_Load_Test.jmx](JMeter/JSONPlaceholder_Load_Test.jmx) |
| JMeter raw results (open in View Results Tree / Summary Report) | [JMeter-Results/results.jtl](JMeter-Results/results.jtl) |
| JMeter Summary Report (CSV / HTML) | [JMeter-Results/Summary_Report.csv](JMeter-Results/Summary_Report.csv), [JMeter-Results/Summary_Report.html](JMeter-Results/Summary_Report.html) |
| JMeter HTML dashboard | [JMeter-Results/HTML-Dashboard/index.html](JMeter-Results/HTML-Dashboard/index.html) |
| JMeter console output | [JMeter-Results/JMeter_Console_Output.txt](JMeter-Results/JMeter_Console_Output.txt) |
| Screenshots | [Screenshots/](Screenshots/) |
| Course certificate: Introduction to API Testing with Postman | [Certificate/Postman_API_Testing_Certificate_Abdul_Rafay.png](Certificate/Postman_API_Testing_Certificate_Abdul_Rafay.png) |
| Course certificate: API Testing and Basic Overview of JMeter | [Certificate/JMeter_API_Testing_Certificate_Abdul_Rafay.png](Certificate/JMeter_API_Testing_Certificate_Abdul_Rafay.png) |

HTML reports open in a browser after you download or clone the repo. GitHub shows them as source code only.

## Certificates

10Pearls University courses completed on 18 December 2026:

- **Introduction to API Testing with Postman** (Certificate No. MI60433-9FYMNECB)
- **API Testing and Basic Overview of JMeter** (Certificate No. NU63584-YZASOHBX)

![Introduction to API Testing with Postman certificate](Certificate/Postman_API_Testing_Certificate_Abdul_Rafay.png)

![API Testing and Basic Overview of JMeter certificate](Certificate/JMeter_API_Testing_Certificate_Abdul_Rafay.png)

## Part 1 – Postman functional tests

### Collection structure

| Folder | Request | Method and URL | Expected status |
|---|---|---|---|
| 01 - GET Requests | GET All Posts | `GET {{baseUrl}}/posts` | 200 |
| | GET Single Post (id 1) | `GET {{baseUrl}}/posts/1` | 200 |
| | GET Posts by userId (query parameter) | `GET {{baseUrl}}/posts?userId=1` | 200 |
| | GET Non-existent Post (id 9999) – negative | `GET {{baseUrl}}/posts/9999` | 404 |
| 02 - POST Requests | POST Create New Post | `POST {{baseUrl}}/posts` | 201 |
| 03 - PUT Requests | PUT Update Post (id 1) | `PUT {{baseUrl}}/posts/1` | 200 |
| 04 - DELETE Requests | DELETE Post (id 1) | `DELETE {{baseUrl}}/posts/1` | 200 |

### Automated validations (Tests tab)

Every request checks:

- **Status code**, e.g. `pm.response.to.have.status(200)`
- **Response time** below `maxResponseTime` (2000 ms, set in the environment)
- **Content-Type** header is `application/json`

The requests also check, where it applies:

- **Response structure:** a JSON schema check (`pm.response.to.have.jsonSchema`) that `id`, `title`, `body` and `userId` exist and have the right types.
- **Field values:**
  - `/posts` returns 100 posts with unique ids 1–100 and userId between 1 and 10.
  - `/posts/1` has `id` 1, `userId` 1 and the exact expected `title`.
  - POST returns `id` 101 and echoes the title and body that were sent.
  - PUT returns the updated title and body.
  - DELETE returns `{}`.
  - The missing post returns 404 with `{}`.

Note: JSONPlaceholder is a fake API. POST, PUT and DELETE return realistic responses but do not really change the data.

### Environment variables

| Variable | Value |
|---|---|
| `baseUrl` | `https://jsonplaceholder.typicode.com` |
| `postId` | `1` |
| `maxResponseTime` | `2000` |
| `newTitle`, `newBody` | Data for the POST request |
| `updatedTitle`, `updatedBody` | Data for the PUT request |

### How to run in Postman

1. Open Postman and click **Import**. Choose both files from the `Postman/` folder.
2. At the top right, select the environment **JSONPlaceholder - Test**.
3. Right-click the collection **JSONPlaceholder API Tests - Assignment 4** and choose **Run collection**, then click **Run**.
4. Check the results in the runner. You can also open one request and look at the **Test Results** tab.

### How to run from the command line (Newman)

```bash
npm install -g newman newman-reporter-htmlextra
newman run Postman/JSONPlaceholder_API_Tests.postman_collection.json \
  -e Postman/JSONPlaceholder.postman_environment.json \
  -r cli,htmlextra --reporter-htmlextra-export Postman-Results/Newman_Report.html
```

### Result

| Requests | Assertions | Failed | Average response time |
|---|---|---|---|
| 7 | 39 | 0 | 379 ms (min 33 ms, max 722 ms) |

![Newman report](Screenshots/Newman_Report.png)

## Part 2 – JMeter load test

### Test plan

- **Test Plan:** JSONPlaceholder Load Test. Variables `HOST`, `THREADS`, `RAMPUP` and `LOOPS` can be changed from the command line.
- **HTTP Request Defaults:** `https://jsonplaceholder.typicode.com`
- **HTTP Header Manager:** `Accept: application/json`
- **Thread Group:** 10 threads (users), 5 seconds ramp-up, loop count 5
  - **HTTP Request sampler "GET All Posts":** `GET /posts`. Assertions: status 200 and response time below 2000 ms.
  - **HTTP Request sampler "GET Single Post (id 1)":** `GET /posts/1`. Assertions: status 200, body contains `"id": 1,` and response time below 2000 ms.
- **Listeners:** View Results Tree and Summary Report

Total requests: 10 users × 5 loops × 2 samplers = **100**.

### How to run

You need Java 8 or newer and [Apache JMeter](https://jmeter.apache.org/download_jmeter.cgi). This run used JMeter 5.6.3 with Java 21.

**GUI mode** (to see View Results Tree and Summary Report):

1. Run `bin/jmeter.bat` on Windows or `bin/jmeter` on macOS/Linux.
2. Choose **File → Open** and open `JMeter/JSONPlaceholder_Load_Test.jmx`.
3. Click the green **Start** button. Then open **View Results Tree** and **Summary Report** in the tree on the left.
4. To see the saved run instead, open a listener, click **Browse…** next to "Filename" and select `JMeter-Results/results.jtl`.

**Non-GUI mode** (recommended for load tests; creates the HTML dashboard):

```bash
jmeter -n -t JMeter/JSONPlaceholder_Load_Test.jmx -l JMeter-Results/results.jtl -e -o JMeter-Results/HTML-Dashboard
```

To change the load, add properties, for example `-Jthreads=20 -Jrampup=10 -Jloops=10`. The results folder must be empty or not exist before the run.

### Results (Summary Report)

| Label | # Samples | Average (ms) | Min (ms) | Max (ms) | Std. Dev. | Error % | Throughput (/sec) | Received KB/sec |
|---|---|---|---|---|---|---|---|---|
| GET All Posts | 50 | 59 | 27 | 681 | 96.28 | 0.00% | 10.58 | 293.97 |
| GET Single Post (id 1) | 50 | 32 | 25 | 177 | 21.15 | 0.00% | 12.27 | 14.82 |
| **TOTAL** | **100** | **45** | **25** | **681** | **71.07** | **0.00%** | **21.02** | **304.87** |

Percentiles from the HTML dashboard (total): median 29 ms, 90th percentile 77.9 ms, 95th percentile 97.2 ms, 99th percentile 676.8 ms. APDEX is 0.995.

![JMeter Summary Report](Screenshots/JMeter_Summary_Report.png)

![JMeter HTML dashboard](Screenshots/JMeter_HTML_Dashboard.png)

### Analysis

- **Response time:** the average is 45 ms and the median is 29 ms. Only 4 of 100 requests took longer than 100 ms. The slowest (681 ms) was the very first request, and 605 ms of that was spent opening the HTTPS connection. The others stayed low. `GET /posts` (about 28 KB) averaged 59 ms, nearly twice `GET /posts/1` (about 1.2 KB, 32 ms), because the response is much larger.
- **Throughput:** 21 requests per second overall, about 10.6/s for `/posts` and 12.3/s for `/posts/1`. Network throughput was about 305 KB/s received. With this small load, throughput is limited by how fast the users are started (ramp-up), not by the server.
- **Error rate:** 0%. All 100 requests returned HTTP 200 and passed every assertion (status code, body content and the 2000 ms response-time limit).
- **Concurrency note:** each user finishes its 5 loops in well under a second. So with a 5-second ramp-up, at most 3 users were active at the same time. For a real concurrency test, use a shorter ramp-up or more loops, e.g. `-Jrampup=1 -Jloops=50`.
- **Conclusion:** the JSONPlaceholder `posts` API handles this basic load (10 users × 5 loops) easily: response times are low and stable, there are no errors, and throughput is about 21 requests per second.
