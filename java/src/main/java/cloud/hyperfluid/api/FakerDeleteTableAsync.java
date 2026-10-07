// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code faker_delete_table} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class FakerDeleteTableAsync {
    private final FakerDeleteTable sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public FakerDeleteTableAsync(FakerDeleteTable sync) {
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
     * {@code DELETE /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param tableId the {@code table_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDataContainerFakerTable(
            final UUID dataContainerId, final UUID tableId) {
        return deleteDataContainerFakerTable(dataContainerId, tableId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param tableId the {@code table_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDataContainerFakerTable(
            final UUID dataContainerId, final UUID tableId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteDataContainerFakerTable(dataContainerId, tableId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code DELETE /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param tableId the {@code table_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDataContainerFakerTable(
                final UUID dataContainerId, final UUID tableId) {
            return deleteDataContainerFakerTable(dataContainerId, tableId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param tableId the {@code table_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDataContainerFakerTable(
                final UUID dataContainerId,
                final UUID tableId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteDataContainerFakerTable(
                            dataContainerId, tableId, requestOptions)
                    .sendRawAsync();
        }
    }
}
