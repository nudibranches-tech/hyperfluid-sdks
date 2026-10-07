// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateFakerSchemaRequest;
import cloud.hyperfluid.models.FakerSchemaOverview;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code faker_create_schema} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class FakerCreateSchemaAsync {
    private final FakerCreateSchema sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public FakerCreateSchemaAsync(FakerCreateSchema sync) {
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
     * {@code POST /api/v1/data-containers/faker/{data_container_id}/schemas}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param createFakerSchemaRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<FakerSchemaOverview> createDataContainerFakerSchema(
            final UUID dataContainerId, final CreateFakerSchemaRequest createFakerSchemaRequest) {
        return createDataContainerFakerSchema(
                dataContainerId, createFakerSchemaRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-containers/faker/{data_container_id}/schemas}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param createFakerSchemaRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<FakerSchemaOverview> createDataContainerFakerSchema(
            final UUID dataContainerId,
            final CreateFakerSchemaRequest createFakerSchemaRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateDataContainerFakerSchema(
                        dataContainerId, createFakerSchemaRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/data-containers/faker/{data_container_id}/schemas}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param createFakerSchemaRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FakerSchemaOverview>> createDataContainerFakerSchema(
                final UUID dataContainerId,
                final CreateFakerSchemaRequest createFakerSchemaRequest) {
            return createDataContainerFakerSchema(
                    dataContainerId, createFakerSchemaRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-containers/faker/{data_container_id}/schemas}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param createFakerSchemaRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FakerSchemaOverview>> createDataContainerFakerSchema(
                final UUID dataContainerId,
                final CreateFakerSchemaRequest createFakerSchemaRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateDataContainerFakerSchema(
                            dataContainerId, createFakerSchemaRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
