# QuickPerf with Spring Boot 4 and Java 25

This example uses Java 25, Spring Boot 4.2.0, JUnit 6, and an embedded H2 database. Add one QuickPerf test dependency in Maven.

```xml
<dependency>
    <groupId>org.quickperf</groupId>
    <artifactId>quick-perf-springboot4-sql-starter</artifactId>
    <version>1.1.1-SNAPSHOT</version>
    <scope>test</scope>
</dependency>
```

Spring Boot discovers the starter's SQL auto-configuration. In [`QueryCountTest`](src/test/java/example/quickperf/QueryCountTest.java), `@QuickPerfTest` registers the JUnit 6 extension, and `@ExpectSelect(1)` asserts that the test executes exactly one SELECT.

## Run the example

The starter is a preview from [QuickPerf PR #311](https://github.com/quick-perf/quickperf/pull/311). Install it from the pinned commit into your local Maven repository first. You need Git, Maven, and JDKs 17 and 25. JDK 17 builds QuickPerf's older modules. The example builds and runs on JDK 25.

From this repository's root, set `JAVA17_HOME` and `JAVA25_HOME` to your JDK installation directories, then run these commands.

```sh
quickperf_source="$(mktemp -d)"
git clone --no-checkout https://github.com/hamzabelmellouki-ship-it/quickperf.git "$quickperf_source"
git -C "$quickperf_source" checkout --detach 1137a391e9cda58d8238e51f8ba999a56860e9d5

(cd "$quickperf_source/.mvn" && JAVA_HOME="$JAVA17_HOME" mvn -U dependency:resolve)
(cd "$quickperf_source" && JAVA_HOME="$JAVA17_HOME" mvn --global-settings .mvn/settings.xml \
    -pl spring/spring-boot-4-sql-starter -am -DskipTests install)

JAVA_HOME="$JAVA25_HOME" mvn test
```

The test passes with `@ExpectSelect(1)`. Change it to `@ExpectSelect(2)` and rerun the test to see QuickPerf report the actual count of one.
