// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.GetConsoleConfigResponse;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code console_config} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ConsoleConfigAsync {
    private final ConsoleConfig sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ConsoleConfigAsync(ConsoleConfig sync) {
        this.sync = sync;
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
     * @return the response body, once received
     */
    public CompletableFuture<GetConsoleConfigResponse> retrieveConfig() {
        return retrieveConfig(RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/config}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<GetConsoleConfigResponse> retrieveConfig(
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveConfig(requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/config}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GetConsoleConfigResponse>> retrieveConfig() {
            return retrieveConfig(RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/config}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GetConsoleConfigResponse>> retrieveConfig(
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveConfig(requestOptions).sendRawAsync();
        }
    }
}
