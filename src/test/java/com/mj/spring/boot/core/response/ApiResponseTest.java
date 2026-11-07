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
class ApiResponseTest {

    // sResponse is equivalent to serializedResponse
    // eResponse is equivalent to expectedResponse

    @Autowired
    private JsonMapper jsonMapper;

    @Test
    void createsSuccessfulResponseWithData() {
        var response = new ApiResponse<>("value");
        var sResponse = jsonMapper.writeValueAsString(response);
        var eResponse = "{\"success\":true,\"data\":\"value\"}";

        assertThat(sResponse).isEqualTo(eResponse);
    }

    @Test
    void createsSuccessfulResponseWithMetadata() {
        var metadata = new ApiMetadata(new Pagination(0, 20, 42, 3));
        var response = new ApiResponse<>("value", metadata);
        var sResponse = jsonMapper.writeValueAsString(response);

        var eResponse = "{\"success\":true,\"data\":\"value\",\"meta\":%s}";
        var ePagination = "{\"pagination\":{\"page\":0,\"page_size\":20,\"total_items\":42,\"total_pages\":3}}";

        assertThat(sResponse).isEqualTo(eResponse.formatted(ePagination));
    }

    @Test
    void createsFailureResponseWithError() {
        var error = new ApiError(HttpStatus.BAD_REQUEST, List.of("invalid"));
        var response = new ApiResponse<>(error);
        var sResponse = jsonMapper.writeValueAsString(response);

        var eResponse = "{\"success\":false,\"error\":%s}";
        var eError = "{\"code\":400,\"status\":\"Bad Request\",\"reasons\":[\"invalid\"]}";

        assertThat(sResponse).isEqualTo(eResponse.formatted(eError));
    }

    @Test
    void exposesCanonicalConstructor() {
        var metadata = new ApiMetadata(new Pagination(1, 10, 15, 2));
        var error = new ApiError(500, "Internal Server Error", List.of("boom"));
        var response = new ApiResponse<>(false, null, error, metadata);
        var sResponse = jsonMapper.writeValueAsString(response);

        var eResponse = "{\"success\":false,\"error\":%s,\"meta\":%s}";
        var eError = "{\"code\":500,\"status\":\"Internal Server Error\",\"reasons\":[\"boom\"]}";
        var eMetadata = "{\"pagination\":{\"page\":1,\"page_size\":10,\"total_items\":15,\"total_pages\":2}}";

        assertThat(sResponse).isEqualTo(eResponse.formatted(eError, eMetadata));
    }

    @SpringBootConfiguration
    static class TestApplication {}
}
