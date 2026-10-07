// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.SharedModelResponse;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code shared_models} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SharedModelsAsync {
    private final SharedModels sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SharedModelsAsync(SharedModels sync) {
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
     * {@code GET /api/v1/shared-models}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<List<SharedModelResponse>> list() {
        return list(RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/shared-models}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<SharedModelResponse>> list(final RequestOptions requestOptions) {
        return sync.exchangeList(requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/shared-models/{name}}.
     *
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<SharedModelResponse> retrieve(final String name) {
        return retrieve(name, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/shared-models/{name}}.
     *
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SharedModelResponse> retrieve(
            final String name, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(name, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/shared-models}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SharedModelResponse>>> list() {
            return list(RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/shared-models}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SharedModelResponse>>> list(
                final RequestOptions requestOptions) {
            return sync.exchangeList(requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/shared-models/{name}}.
         *
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SharedModelResponse>> retrieve(final String name) {
            return retrieve(name, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/shared-models/{name}}.
         *
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SharedModelResponse>> retrieve(
                final String name, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(name, requestOptions).sendRawAsync();
        }
    }
}
