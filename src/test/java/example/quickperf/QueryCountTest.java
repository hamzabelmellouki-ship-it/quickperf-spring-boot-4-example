package example.quickperf;

import org.junit.jupiter.api.Test;
import org.quickperf.junit6.QuickPerfTest;
import org.quickperf.sql.annotation.ExpectSelect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.JdbcTest;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@QuickPerfTest
@JdbcTest
class QueryCountTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    @ExpectSelect(1)
    void uppercases_a_name_with_one_select() {
        String result = jdbcTemplate.queryForObject("SELECT UPPER(?)", String.class, "QuickPerf");

        assertEquals("QUICKPERF", result);
    }
}
