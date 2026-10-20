// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.TrinoMetadata;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code data_docks.catalog} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DataDocksCatalogAsync {
    private final DataDocksCatalog sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DataDocksCatalogAsync(DataDocksCatalog sync) {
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
     * The part of the stored catalog the caller may see on the dock.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<TrinoMetadata> retrieve(final UUID dataDockId) {
        return retrieve(dataDockId, RequestOptions.none());
    }

    /**
     * The part of the stored catalog the caller may see on the dock.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<TrinoMetadata> retrieve(
            final UUID dataDockId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(dataDockId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/catalog/refresh}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> refresh(final UUID dataDockId) {
        return refresh(dataDockId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/catalog/refresh}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> refresh(
            final UUID dataDockId, final RequestOptions requestOptions) {
        return sync.exchangeRefresh(dataDockId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The part of the stored catalog the caller may see on the dock.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TrinoMetadata>> retrieve(final UUID dataDockId) {
            return retrieve(dataDockId, RequestOptions.none());
        }

        /**
         * The part of the stored catalog the caller may see on the dock.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TrinoMetadata>> retrieve(
                final UUID dataDockId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(dataDockId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/catalog/refresh}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> refresh(final UUID dataDockId) {
            return refresh(dataDockId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/catalog/refresh}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> refresh(
                final UUID dataDockId, final RequestOptions requestOptions) {
            return sync.exchangeRefresh(dataDockId, requestOptions).sendRawAsync();
        }
    }
}
