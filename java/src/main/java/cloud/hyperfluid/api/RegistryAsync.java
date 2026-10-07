// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.RegistryTokenResponse;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code registry} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RegistryAsync {
    private final Registry sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RegistryAsync(Registry sync) {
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
     * {@code GET /registry/token}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<RegistryTokenResponse> retrieveToken() {
        return retrieveToken(RegistryRetrieveTokenOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /registry/token}.
     *
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<RegistryTokenResponse> retrieveToken(
            final RegistryRetrieveTokenOptions options) {
        return retrieveToken(options, RequestOptions.none());
    }

    /**
     * {@code GET /registry/token}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RegistryTokenResponse> retrieveToken(
            final RequestOptions requestOptions) {
        return retrieveToken(RegistryRetrieveTokenOptions.none(), requestOptions);
    }

    /**
     * {@code GET /registry/token}.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RegistryTokenResponse> retrieveToken(
            final RegistryRetrieveTokenOptions options, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveToken(options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /registry/token}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryTokenResponse>> retrieveToken() {
            return retrieveToken(RegistryRetrieveTokenOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /registry/token}.
         *
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryTokenResponse>> retrieveToken(
                final RegistryRetrieveTokenOptions options) {
            return retrieveToken(options, RequestOptions.none());
        }

        /**
         * {@code GET /registry/token}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryTokenResponse>> retrieveToken(
                final RequestOptions requestOptions) {
            return retrieveToken(RegistryRetrieveTokenOptions.none(), requestOptions);
        }

        /**
         * {@code GET /registry/token}.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryTokenResponse>> retrieveToken(
                final RegistryRetrieveTokenOptions options, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveToken(options, requestOptions).sendRawAsync();
        }
    }
}
