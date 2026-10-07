// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DataDockResourceGroupsResponse;
import cloud.hyperfluid.models.UpdateDataDockResourceGroupsRequestBody;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code super_resource_groups_handlers} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SuperResourceGroupsHandlersAsync {
    private final SuperResourceGroupsHandlers sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SuperResourceGroupsHandlersAsync(SuperResourceGroupsHandlers sync) {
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
     * {@code GET /api/v1/data-docks/{data_dock_id}/resource-groups}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<DataDockResourceGroupsResponse> listDataDockResourceGroups(
            final UUID dataDockId) {
        return listDataDockResourceGroups(dataDockId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-docks/{data_dock_id}/resource-groups}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DataDockResourceGroupsResponse> listDataDockResourceGroups(
            final UUID dataDockId, final RequestOptions requestOptions) {
        return sync.exchangeListDataDockResourceGroups(dataDockId, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/data-docks/{data_dock_id}/resource-groups}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param updateDataDockResourceGroupsRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateDataDockResourceGroups(
            final UUID dataDockId,
            final UpdateDataDockResourceGroupsRequestBody updateDataDockResourceGroupsRequestBody) {
        return updateDataDockResourceGroups(
                dataDockId, updateDataDockResourceGroupsRequestBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/data-docks/{data_dock_id}/resource-groups}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param updateDataDockResourceGroupsRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateDataDockResourceGroups(
            final UUID dataDockId,
            final UpdateDataDockResourceGroupsRequestBody updateDataDockResourceGroupsRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateDataDockResourceGroups(
                        dataDockId, updateDataDockResourceGroupsRequestBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/resource-groups}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DataDockResourceGroupsResponse>>
                listDataDockResourceGroups(final UUID dataDockId) {
            return listDataDockResourceGroups(dataDockId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/resource-groups}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DataDockResourceGroupsResponse>>
                listDataDockResourceGroups(
                        final UUID dataDockId, final RequestOptions requestOptions) {
            return sync.exchangeListDataDockResourceGroups(dataDockId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/data-docks/{data_dock_id}/resource-groups}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param updateDataDockResourceGroupsRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateDataDockResourceGroups(
                final UUID dataDockId,
                final UpdateDataDockResourceGroupsRequestBody
                        updateDataDockResourceGroupsRequestBody) {
            return updateDataDockResourceGroups(
                    dataDockId, updateDataDockResourceGroupsRequestBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/data-docks/{data_dock_id}/resource-groups}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param updateDataDockResourceGroupsRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateDataDockResourceGroups(
                final UUID dataDockId,
                final UpdateDataDockResourceGroupsRequestBody
                        updateDataDockResourceGroupsRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateDataDockResourceGroups(
                            dataDockId, updateDataDockResourceGroupsRequestBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
