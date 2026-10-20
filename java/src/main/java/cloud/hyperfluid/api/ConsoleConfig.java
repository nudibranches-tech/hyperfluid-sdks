// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.models.GetConsoleConfigResponse;

import okhttp3.HttpUrl;

import java.util.List;

/**
 * The {@code console_config} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class ConsoleConfig {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ConsoleConfig(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();
    }

    /**
     * The same operations, returning the status and headers along with the body.
     *
     * @return the operations
     */
    public WithRawResponse withRawResponse() {
        return withRawResponse;
    }

    /**
     * {@code GET /api/v1/config}.
     *
     * @return the response body
     */
    public GetConsoleConfigResponse retrieveConfig() {
        return retrieveConfig(RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/config}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public GetConsoleConfigResponse retrieveConfig(final RequestOptions requestOptions) {
        return exchangeRetrieveConfig(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<GetConsoleConfigResponse> exchangeRetrieveConfig(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/config").build();
        return client.withSecurity(List.of())
                .call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(GetConsoleConfigResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/config}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<GetConsoleConfigResponse> retrieveConfig() {
            return retrieveConfig(RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/config}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<GetConsoleConfigResponse> retrieveConfig(
                final RequestOptions requestOptions) {
            return ConsoleConfig.this.exchangeRetrieveConfig(requestOptions).sendRaw();
        }
    }
}
