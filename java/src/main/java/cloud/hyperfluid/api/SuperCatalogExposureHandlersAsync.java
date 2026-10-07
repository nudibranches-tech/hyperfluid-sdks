// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CatalogExposureResponse;
import cloud.hyperfluid.models.UpdateCatalogExposureRequestBody;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code super_catalog_exposure_handlers} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SuperCatalogExposureHandlersAsync {
    private final SuperCatalogExposureHandlers sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SuperCatalogExposureHandlersAsync(SuperCatalogExposureHandlers sync) {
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
     * {@code GET /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param catalogName the {@code catalog_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CatalogExposureResponse> retrieveDataDockCatalogExposure(
            final UUID dataDockId, final String catalogName) {
        return retrieveDataDockCatalogExposure(dataDockId, catalogName, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param catalogName the {@code catalog_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CatalogExposureResponse> retrieveDataDockCatalogExposure(
            final UUID dataDockId, final String catalogName, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDataDockCatalogExposure(dataDockId, catalogName, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param catalogName the {@code catalog_name} path parameter
     * @param updateCatalogExposureRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateDataDockCatalogExposure(
            final UUID dataDockId,
            final String catalogName,
            final UpdateCatalogExposureRequestBody updateCatalogExposureRequestBody) {
        return updateDataDockCatalogExposure(
                dataDockId, catalogName, updateCatalogExposureRequestBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param catalogName the {@code catalog_name} path parameter
     * @param updateCatalogExposureRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateDataDockCatalogExposure(
            final UUID dataDockId,
            final String catalogName,
            final UpdateCatalogExposureRequestBody updateCatalogExposureRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateDataDockCatalogExposure(
                        dataDockId, catalogName, updateCatalogExposureRequestBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param catalogName the {@code catalog_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CatalogExposureResponse>>
                retrieveDataDockCatalogExposure(final UUID dataDockId, final String catalogName) {
            return retrieveDataDockCatalogExposure(dataDockId, catalogName, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param catalogName the {@code catalog_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CatalogExposureResponse>>
                retrieveDataDockCatalogExposure(
                        final UUID dataDockId,
                        final String catalogName,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDataDockCatalogExposure(
                            dataDockId, catalogName, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param catalogName the {@code catalog_name} path parameter
         * @param updateCatalogExposureRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateDataDockCatalogExposure(
                final UUID dataDockId,
                final String catalogName,
                final UpdateCatalogExposureRequestBody updateCatalogExposureRequestBody) {
            return updateDataDockCatalogExposure(
                    dataDockId,
                    catalogName,
                    updateCatalogExposureRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param catalogName the {@code catalog_name} path parameter
         * @param updateCatalogExposureRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateDataDockCatalogExposure(
                final UUID dataDockId,
                final String catalogName,
                final UpdateCatalogExposureRequestBody updateCatalogExposureRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateDataDockCatalogExposure(
                            dataDockId,
                            catalogName,
                            updateCatalogExposureRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
