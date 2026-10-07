// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateDataDockRequestBody;
import cloud.hyperfluid.models.DataDockExternalResponseData;
import cloud.hyperfluid.models.TrinoMetadata;
import cloud.hyperfluid.models.UpdateDataDockRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code data_docks} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DataDocksAsync {
    private final DataDocks sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DataDocksAsync(DataDocks sync) {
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
     * {@code POST /api/v1/data-docks/crd}.
     *
     * @param createDataDockRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<DataDockExternalResponseData> createCrd(
            final CreateDataDockRequestBody createDataDockRequestBody) {
        return createCrd(createDataDockRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-docks/crd}.
     *
     * @param createDataDockRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DataDockExternalResponseData> createCrd(
            final CreateDataDockRequestBody createDataDockRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(createDataDockRequestBody, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/data-docks/{data_dock_id}}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param updateDataDockRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<DataDockExternalResponseData> update(
            final UUID dataDockId, final UpdateDataDockRequest updateDataDockRequest) {
        return update(dataDockId, updateDataDockRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/data-docks/{data_dock_id}}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param updateDataDockRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DataDockExternalResponseData> update(
            final UUID dataDockId,
            final UpdateDataDockRequest updateDataDockRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(dataDockId, updateDataDockRequest, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/data-docks/{data_dock_id}/catalog}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<TrinoMetadata> retrieveCatalog(final UUID dataDockId) {
        return retrieveCatalog(dataDockId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-docks/{data_dock_id}/catalog}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<TrinoMetadata> retrieveCatalog(
            final UUID dataDockId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveCatalog(dataDockId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/catalog/refresh}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> refreshCatalog(final UUID dataDockId) {
        return refreshCatalog(dataDockId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/catalog/refresh}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> refreshCatalog(
            final UUID dataDockId, final RequestOptions requestOptions) {
        return sync.exchangeRefreshCatalog(dataDockId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/data-docks/{data_dock_id}/crd}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(final UUID dataDockId) {
        return deleteCrd(dataDockId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/data-docks/{data_dock_id}/crd}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(
            final UUID dataDockId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteCrd(dataDockId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/sleep}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> sleep(final UUID dataDockId) {
        return sleep(dataDockId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/sleep}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> sleep(
            final UUID dataDockId, final RequestOptions requestOptions) {
        return sync.exchangeSleep(dataDockId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/wake-up}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> wakeUp(final UUID dataDockId) {
        return wakeUp(dataDockId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/wake-up}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> wakeUp(
            final UUID dataDockId, final RequestOptions requestOptions) {
        return sync.exchangeWakeUp(dataDockId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/data-docks/crd}.
         *
         * @param createDataDockRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DataDockExternalResponseData>> createCrd(
                final CreateDataDockRequestBody createDataDockRequestBody) {
            return createCrd(createDataDockRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-docks/crd}.
         *
         * @param createDataDockRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DataDockExternalResponseData>> createCrd(
                final CreateDataDockRequestBody createDataDockRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(createDataDockRequestBody, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/data-docks/{data_dock_id}}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param updateDataDockRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DataDockExternalResponseData>> update(
                final UUID dataDockId, final UpdateDataDockRequest updateDataDockRequest) {
            return update(dataDockId, updateDataDockRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/data-docks/{data_dock_id}}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param updateDataDockRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DataDockExternalResponseData>> update(
                final UUID dataDockId,
                final UpdateDataDockRequest updateDataDockRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(dataDockId, updateDataDockRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/catalog}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TrinoMetadata>> retrieveCatalog(
                final UUID dataDockId) {
            return retrieveCatalog(dataDockId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/catalog}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TrinoMetadata>> retrieveCatalog(
                final UUID dataDockId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveCatalog(dataDockId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/catalog/refresh}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> refreshCatalog(final UUID dataDockId) {
            return refreshCatalog(dataDockId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/catalog/refresh}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> refreshCatalog(
                final UUID dataDockId, final RequestOptions requestOptions) {
            return sync.exchangeRefreshCatalog(dataDockId, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/data-docks/{data_dock_id}/crd}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(final UUID dataDockId) {
            return deleteCrd(dataDockId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/data-docks/{data_dock_id}/crd}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID dataDockId, final RequestOptions requestOptions) {
            return sync.exchangeDeleteCrd(dataDockId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/sleep}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> sleep(final UUID dataDockId) {
            return sleep(dataDockId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/sleep}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> sleep(
                final UUID dataDockId, final RequestOptions requestOptions) {
            return sync.exchangeSleep(dataDockId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/wake-up}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> wakeUp(final UUID dataDockId) {
            return wakeUp(dataDockId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/wake-up}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> wakeUp(
                final UUID dataDockId, final RequestOptions requestOptions) {
            return sync.exchangeWakeUp(dataDockId, requestOptions).sendRawAsync();
        }
    }
}
