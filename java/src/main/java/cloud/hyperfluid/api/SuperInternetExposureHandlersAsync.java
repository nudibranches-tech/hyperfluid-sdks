// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DataDockInternetExposureResponse;
import cloud.hyperfluid.models.UpdateDataDockInternetExposureRequestBody;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code super_internet_exposure_handlers} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SuperInternetExposureHandlersAsync {
    private final SuperInternetExposureHandlers sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SuperInternetExposureHandlersAsync(SuperInternetExposureHandlers sync) {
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
     * {@code GET /api/v1/data-docks/{data_dock_id}/internet-exposure}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<DataDockInternetExposureResponse> retrieveDataDockInternetExposure(
            final UUID dataDockId) {
        return retrieveDataDockInternetExposure(dataDockId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-docks/{data_dock_id}/internet-exposure}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DataDockInternetExposureResponse> retrieveDataDockInternetExposure(
            final UUID dataDockId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDataDockInternetExposure(dataDockId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT /api/v1/data-docks/{data_dock_id}/internet-exposure}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param updateDataDockInternetExposureRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateDataDockInternetExposure(
            final UUID dataDockId,
            final UpdateDataDockInternetExposureRequestBody
                    updateDataDockInternetExposureRequestBody) {
        return updateDataDockInternetExposure(
                dataDockId, updateDataDockInternetExposureRequestBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/data-docks/{data_dock_id}/internet-exposure}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param updateDataDockInternetExposureRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateDataDockInternetExposure(
            final UUID dataDockId,
            final UpdateDataDockInternetExposureRequestBody
                    updateDataDockInternetExposureRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateDataDockInternetExposure(
                        dataDockId, updateDataDockInternetExposureRequestBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/internet-exposure}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DataDockInternetExposureResponse>>
                retrieveDataDockInternetExposure(final UUID dataDockId) {
            return retrieveDataDockInternetExposure(dataDockId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/internet-exposure}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DataDockInternetExposureResponse>>
                retrieveDataDockInternetExposure(
                        final UUID dataDockId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDataDockInternetExposure(dataDockId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/data-docks/{data_dock_id}/internet-exposure}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param updateDataDockInternetExposureRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateDataDockInternetExposure(
                final UUID dataDockId,
                final UpdateDataDockInternetExposureRequestBody
                        updateDataDockInternetExposureRequestBody) {
            return updateDataDockInternetExposure(
                    dataDockId, updateDataDockInternetExposureRequestBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/data-docks/{data_dock_id}/internet-exposure}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param updateDataDockInternetExposureRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateDataDockInternetExposure(
                final UUID dataDockId,
                final UpdateDataDockInternetExposureRequestBody
                        updateDataDockInternetExposureRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateDataDockInternetExposure(
                            dataDockId, updateDataDockInternetExposureRequestBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
