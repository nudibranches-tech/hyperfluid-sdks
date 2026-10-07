// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.FakerTableOverview;
import cloud.hyperfluid.models.UpdateFakerTableRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code faker_update_table} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class FakerUpdateTableAsync {
    private final FakerUpdateTable sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public FakerUpdateTableAsync(FakerUpdateTable sync) {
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
     * {@code PUT /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param tableId the {@code table_id} path parameter
     * @param updateFakerTableRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<FakerTableOverview> updateDataContainerFakerTable(
            final UUID dataContainerId,
            final UUID tableId,
            final UpdateFakerTableRequest updateFakerTableRequest) {
        return updateDataContainerFakerTable(
                dataContainerId, tableId, updateFakerTableRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param tableId the {@code table_id} path parameter
     * @param updateFakerTableRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<FakerTableOverview> updateDataContainerFakerTable(
            final UUID dataContainerId,
            final UUID tableId,
            final UpdateFakerTableRequest updateFakerTableRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateDataContainerFakerTable(
                        dataContainerId, tableId, updateFakerTableRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code PUT /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param tableId the {@code table_id} path parameter
         * @param updateFakerTableRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FakerTableOverview>> updateDataContainerFakerTable(
                final UUID dataContainerId,
                final UUID tableId,
                final UpdateFakerTableRequest updateFakerTableRequest) {
            return updateDataContainerFakerTable(
                    dataContainerId, tableId, updateFakerTableRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param tableId the {@code table_id} path parameter
         * @param updateFakerTableRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FakerTableOverview>> updateDataContainerFakerTable(
                final UUID dataContainerId,
                final UUID tableId,
                final UpdateFakerTableRequest updateFakerTableRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateDataContainerFakerTable(
                            dataContainerId, tableId, updateFakerTableRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
