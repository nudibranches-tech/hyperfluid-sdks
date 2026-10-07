// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.GetFakerSchemaResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code faker_get_schemas} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class FakerGetSchemasAsync {
    private final FakerGetSchemas sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public FakerGetSchemasAsync(FakerGetSchemas sync) {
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
     * {@code GET /api/v1/data-containers/faker/{data_container_id}/schemas}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<GetFakerSchemaResponse> listDataContainerFakerSchemas(
            final UUID dataContainerId) {
        return listDataContainerFakerSchemas(dataContainerId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-containers/faker/{data_container_id}/schemas}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<GetFakerSchemaResponse> listDataContainerFakerSchemas(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return sync.exchangeListDataContainerFakerSchemas(dataContainerId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/data-containers/faker/{data_container_id}/schemas}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GetFakerSchemaResponse>> listDataContainerFakerSchemas(
                final UUID dataContainerId) {
            return listDataContainerFakerSchemas(dataContainerId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-containers/faker/{data_container_id}/schemas}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GetFakerSchemaResponse>> listDataContainerFakerSchemas(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return sync.exchangeListDataContainerFakerSchemas(dataContainerId, requestOptions)
                    .sendRawAsync();
        }
    }
}
