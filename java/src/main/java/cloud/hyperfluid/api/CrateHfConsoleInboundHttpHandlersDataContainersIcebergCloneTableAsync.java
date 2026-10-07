// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CloneIcebergTableRequestBody;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table}
 * operations, without blocking: each method returns a {@link CompletableFuture}. Obtained from
 * {@code client.async()}.
 */
public final class CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableAsync {
    private final CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableAsync(
            CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable sync) {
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
     * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/tables/clone}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param cloneIcebergTableRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> tablesCloneDataContainerIceberg(
            final UUID dataContainerId,
            final CloneIcebergTableRequestBody cloneIcebergTableRequestBody) {
        return tablesCloneDataContainerIceberg(
                dataContainerId, cloneIcebergTableRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/tables/clone}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param cloneIcebergTableRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> tablesCloneDataContainerIceberg(
            final UUID dataContainerId,
            final CloneIcebergTableRequestBody cloneIcebergTableRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeTablesCloneDataContainerIceberg(
                        dataContainerId, cloneIcebergTableRequestBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/tables/clone}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param cloneIcebergTableRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> tablesCloneDataContainerIceberg(
                final UUID dataContainerId,
                final CloneIcebergTableRequestBody cloneIcebergTableRequestBody) {
            return tablesCloneDataContainerIceberg(
                    dataContainerId, cloneIcebergTableRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/tables/clone}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param cloneIcebergTableRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> tablesCloneDataContainerIceberg(
                final UUID dataContainerId,
                final CloneIcebergTableRequestBody cloneIcebergTableRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeTablesCloneDataContainerIceberg(
                            dataContainerId, cloneIcebergTableRequestBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
