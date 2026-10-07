// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateMedallionSchemaRequest;
import cloud.hyperfluid.models.IcebergSchemaMetadata;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code iceberg_create_schema} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class IcebergCreateSchemaAsync {
    private final IcebergCreateSchema sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public IcebergCreateSchemaAsync(IcebergCreateSchema sync) {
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
     * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/schemas}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param createMedallionSchemaRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<IcebergSchemaMetadata> createDataContainerIcebergSchema(
            final UUID dataContainerId,
            final CreateMedallionSchemaRequest createMedallionSchemaRequest) {
        return createDataContainerIcebergSchema(
                dataContainerId, createMedallionSchemaRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/schemas}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param createMedallionSchemaRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IcebergSchemaMetadata> createDataContainerIcebergSchema(
            final UUID dataContainerId,
            final CreateMedallionSchemaRequest createMedallionSchemaRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateDataContainerIcebergSchema(
                        dataContainerId, createMedallionSchemaRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/schemas}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param createMedallionSchemaRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergSchemaMetadata>>
                createDataContainerIcebergSchema(
                        final UUID dataContainerId,
                        final CreateMedallionSchemaRequest createMedallionSchemaRequest) {
            return createDataContainerIcebergSchema(
                    dataContainerId, createMedallionSchemaRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/schemas}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param createMedallionSchemaRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergSchemaMetadata>>
                createDataContainerIcebergSchema(
                        final UUID dataContainerId,
                        final CreateMedallionSchemaRequest createMedallionSchemaRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeCreateDataContainerIcebergSchema(
                            dataContainerId, createMedallionSchemaRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
