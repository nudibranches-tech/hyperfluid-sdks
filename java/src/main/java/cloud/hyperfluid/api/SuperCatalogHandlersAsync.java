// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateDataDockCatalogRequest;
import cloud.hyperfluid.models.CreateDataDockCatalogResponse;
import cloud.hyperfluid.models.DataDockCatalogInfo;
import cloud.hyperfluid.models.PatchDataDockCatalogRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code super_catalog_handlers} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SuperCatalogHandlersAsync {
    private final SuperCatalogHandlers sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SuperCatalogHandlersAsync(SuperCatalogHandlers sync) {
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
     * {@code GET /api/v1/data-docks/{data_dock_id}/catalogs}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<DataDockCatalogInfo>> listDataDockCatalogs(
            final UUID dataDockId) {
        return listDataDockCatalogs(dataDockId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-docks/{data_dock_id}/catalogs}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<DataDockCatalogInfo>> listDataDockCatalogs(
            final UUID dataDockId, final RequestOptions requestOptions) {
        return sync.exchangeListDataDockCatalogs(dataDockId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/catalogs}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param createDataDockCatalogRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<CreateDataDockCatalogResponse> createDataDockCatalog(
            final UUID dataDockId,
            final CreateDataDockCatalogRequest createDataDockCatalogRequest) {
        return createDataDockCatalog(
                dataDockId, createDataDockCatalogRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/catalogs}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param createDataDockCatalogRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreateDataDockCatalogResponse> createDataDockCatalog(
            final UUID dataDockId,
            final CreateDataDockCatalogRequest createDataDockCatalogRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateDataDockCatalog(
                        dataDockId, createDataDockCatalogRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param catalogName the {@code catalog_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDataDockCatalog(
            final UUID dataDockId, final String catalogName) {
        return deleteDataDockCatalog(dataDockId, catalogName, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param catalogName the {@code catalog_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDataDockCatalog(
            final UUID dataDockId, final String catalogName, final RequestOptions requestOptions) {
        return sync.exchangeDeleteDataDockCatalog(dataDockId, catalogName, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PATCH /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param catalogName the {@code catalog_name} path parameter
     * @param patchDataDockCatalogRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<DataDockCatalogInfo> updateDataDockCatalog(
            final UUID dataDockId,
            final String catalogName,
            final PatchDataDockCatalogRequest patchDataDockCatalogRequest) {
        return updateDataDockCatalog(
                dataDockId, catalogName, patchDataDockCatalogRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param catalogName the {@code catalog_name} path parameter
     * @param patchDataDockCatalogRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DataDockCatalogInfo> updateDataDockCatalog(
            final UUID dataDockId,
            final String catalogName,
            final PatchDataDockCatalogRequest patchDataDockCatalogRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateDataDockCatalog(
                        dataDockId, catalogName, patchDataDockCatalogRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/catalogs}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DataDockCatalogInfo>>> listDataDockCatalogs(
                final UUID dataDockId) {
            return listDataDockCatalogs(dataDockId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/catalogs}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DataDockCatalogInfo>>> listDataDockCatalogs(
                final UUID dataDockId, final RequestOptions requestOptions) {
            return sync.exchangeListDataDockCatalogs(dataDockId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/catalogs}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param createDataDockCatalogRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreateDataDockCatalogResponse>> createDataDockCatalog(
                final UUID dataDockId,
                final CreateDataDockCatalogRequest createDataDockCatalogRequest) {
            return createDataDockCatalog(
                    dataDockId, createDataDockCatalogRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/catalogs}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param createDataDockCatalogRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreateDataDockCatalogResponse>> createDataDockCatalog(
                final UUID dataDockId,
                final CreateDataDockCatalogRequest createDataDockCatalogRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateDataDockCatalog(
                            dataDockId, createDataDockCatalogRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param catalogName the {@code catalog_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDataDockCatalog(
                final UUID dataDockId, final String catalogName) {
            return deleteDataDockCatalog(dataDockId, catalogName, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param catalogName the {@code catalog_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDataDockCatalog(
                final UUID dataDockId,
                final String catalogName,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteDataDockCatalog(dataDockId, catalogName, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param catalogName the {@code catalog_name} path parameter
         * @param patchDataDockCatalogRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DataDockCatalogInfo>> updateDataDockCatalog(
                final UUID dataDockId,
                final String catalogName,
                final PatchDataDockCatalogRequest patchDataDockCatalogRequest) {
            return updateDataDockCatalog(
                    dataDockId, catalogName, patchDataDockCatalogRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param catalogName the {@code catalog_name} path parameter
         * @param patchDataDockCatalogRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DataDockCatalogInfo>> updateDataDockCatalog(
                final UUID dataDockId,
                final String catalogName,
                final PatchDataDockCatalogRequest patchDataDockCatalogRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateDataDockCatalog(
                            dataDockId, catalogName, patchDataDockCatalogRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
