// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DataDockSearchRequest;
import cloud.hyperfluid.models.DataDockSearchResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code super_search_handlers} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SuperSearchHandlersAsync {
    private final SuperSearchHandlers sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SuperSearchHandlersAsync(SuperSearchHandlers sync) {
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
     * {@code POST /api/v1/data-docks/{data_dock_id}/search}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param dataDockSearchRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<DataDockSearchResponse> searchDataDock(
            final UUID dataDockId, final DataDockSearchRequest dataDockSearchRequest) {
        return searchDataDock(dataDockId, dataDockSearchRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/search}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param dataDockSearchRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DataDockSearchResponse> searchDataDock(
            final UUID dataDockId,
            final DataDockSearchRequest dataDockSearchRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeSearchDataDock(dataDockId, dataDockSearchRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/search}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param dataDockSearchRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DataDockSearchResponse>> searchDataDock(
                final UUID dataDockId, final DataDockSearchRequest dataDockSearchRequest) {
            return searchDataDock(dataDockId, dataDockSearchRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/search}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param dataDockSearchRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DataDockSearchResponse>> searchDataDock(
                final UUID dataDockId,
                final DataDockSearchRequest dataDockSearchRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeSearchDataDock(dataDockId, dataDockSearchRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
