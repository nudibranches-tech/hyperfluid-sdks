// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.UnifiedCatalogResponse;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code unified_catalog} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class UnifiedCatalogAsync {
    private final UnifiedCatalog sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public UnifiedCatalogAsync(UnifiedCatalog sync) {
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
     * Get unified catalog of all tables from Trino DataDocks
     *
     * @return the response body, once received
     */
    public CompletableFuture<UnifiedCatalogResponse> retrieve() {
        return retrieve(UnifiedCatalogRetrieveOptions.none(), RequestOptions.none());
    }

    /**
     * Get unified catalog of all tables from Trino DataDocks
     *
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<UnifiedCatalogResponse> retrieve(
            final UnifiedCatalogRetrieveOptions options) {
        return retrieve(options, RequestOptions.none());
    }

    /**
     * Get unified catalog of all tables from Trino DataDocks
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UnifiedCatalogResponse> retrieve(final RequestOptions requestOptions) {
        return retrieve(UnifiedCatalogRetrieveOptions.none(), requestOptions);
    }

    /**
     * Get unified catalog of all tables from Trino DataDocks
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UnifiedCatalogResponse> retrieve(
            final UnifiedCatalogRetrieveOptions options, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get unified catalog of all tables from Trino DataDocks
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UnifiedCatalogResponse>> retrieve() {
            return retrieve(UnifiedCatalogRetrieveOptions.none(), RequestOptions.none());
        }

        /**
         * Get unified catalog of all tables from Trino DataDocks
         *
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UnifiedCatalogResponse>> retrieve(
                final UnifiedCatalogRetrieveOptions options) {
            return retrieve(options, RequestOptions.none());
        }

        /**
         * Get unified catalog of all tables from Trino DataDocks
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UnifiedCatalogResponse>> retrieve(
                final RequestOptions requestOptions) {
            return retrieve(UnifiedCatalogRetrieveOptions.none(), requestOptions);
        }

        /**
         * Get unified catalog of all tables from Trino DataDocks
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UnifiedCatalogResponse>> retrieve(
                final UnifiedCatalogRetrieveOptions options, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(options, requestOptions).sendRawAsync();
        }
    }
}
