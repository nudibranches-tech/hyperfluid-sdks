// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateIcebergTableMetadataRequest;
import cloud.hyperfluid.models.IcebergTableMetadata;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code iceberg_create_table} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class IcebergCreateTableAsync {
    private final IcebergCreateTable sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public IcebergCreateTableAsync(IcebergCreateTable sync) {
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
     * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/tables}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param createIcebergTableMetadataRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<IcebergTableMetadata> createDataContainerIcebergTable(
            final UUID dataContainerId,
            final CreateIcebergTableMetadataRequest createIcebergTableMetadataRequest) {
        return createDataContainerIcebergTable(
                dataContainerId, createIcebergTableMetadataRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/tables}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param createIcebergTableMetadataRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IcebergTableMetadata> createDataContainerIcebergTable(
            final UUID dataContainerId,
            final CreateIcebergTableMetadataRequest createIcebergTableMetadataRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateDataContainerIcebergTable(
                        dataContainerId, createIcebergTableMetadataRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/tables}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param createIcebergTableMetadataRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergTableMetadata>> createDataContainerIcebergTable(
                final UUID dataContainerId,
                final CreateIcebergTableMetadataRequest createIcebergTableMetadataRequest) {
            return createDataContainerIcebergTable(
                    dataContainerId, createIcebergTableMetadataRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/tables}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param createIcebergTableMetadataRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergTableMetadata>> createDataContainerIcebergTable(
                final UUID dataContainerId,
                final CreateIcebergTableMetadataRequest createIcebergTableMetadataRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateDataContainerIcebergTable(
                            dataContainerId, createIcebergTableMetadataRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
