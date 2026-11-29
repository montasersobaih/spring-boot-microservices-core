package com.mj.spring.boot.core.response;

import com.mj.spring.boot.core.autoconfigure.JacksonAutoConfiguration;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.ContextConfiguration;
import tools.jackson.databind.json.JsonMapper;

import static org.assertj.core.api.Assertions.assertThat;

@JsonTest
@ContextConfiguration(classes = ApiResponseTest.TestApplication.class)
@Import(JacksonAutoConfiguration.class)
class ResponseModelsTest {

    @Autowired
    private JsonMapper jsonMapper;

    @Test
    void buildsApiErrorFromHttpStatus() {
        var error = new ApiError(HttpStatus.NOT_FOUND, List.of("missing"));
        var serialized = jsonMapper.writeValueAsString(error);
        var expected = "{\"code\":404,\"status\":\"Not Found\",\"reasons\":[\"missing\"]}";

        assertThat(serialized).isEqualTo(expected);
    }

    @Test
    void buildsApiErrorFromRawValues() {
        var error = new ApiError(422, "Unprocessable Entity", List.of("one", "two"));
        var serialized = jsonMapper.writeValueAsString(error);
        var expected = "{\"code\":422,\"status\":\"Unprocessable Entity\",\"reasons\":[\"one\",\"two\"]}";

        assertThat(serialized).isEqualTo(expected);
    }

    @Test
    void buildsApiErrorWithExplicitStatusForHttpStatusCode() {
        var error = new ApiError(HttpStatus.BAD_REQUEST, "Client Error", List.of("invalid"));

        assertThat(error.code()).isEqualTo(400);
        assertThat(error.status()).isEqualTo("Client Error");
        assertThat(error.reasons()).containsExactly("invalid");
        assertThat(jsonMapper.writeValueAsString(error))
                .isEqualTo("{\"code\":400,\"status\":\"Client Error\",\"reasons\":[\"invalid\"]}");
    }

    @Test
    void exposesPaginationValues() {
        var pagination = new Pagination(2, 25, 120L, 5);
        var serialized = jsonMapper.writeValueAsString(pagination);
        var expected = "{\"page\":2,\"page_size\":25,\"total_items\":120,\"total_pages\":5}";

        assertThat(serialized).isEqualTo(expected);
    }

    @Test
    void exposesMetadataValues() {
        var pagination = new Pagination(0, 10, 1L, 1);
        var metadata = new ApiMetadata(pagination);
        var serialized = jsonMapper.writeValueAsString(metadata);
        var expected = "{\"pagination\":{\"page\":0,\"page_size\":10,\"total_items\":1,\"total_pages\":1}}";

        assertThat(serialized).isEqualTo(expected);
    }

    @SpringBootConfiguration
    static class TestApplication {}
}
