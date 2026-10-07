// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code faker_delete_schema} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class FakerDeleteSchemaAsync {
    private final FakerDeleteSchema sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public FakerDeleteSchemaAsync(FakerDeleteSchema sync) {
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
     * {@code DELETE /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaId the {@code schema_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDataContainerFakerSchema(
            final UUID dataContainerId, final UUID schemaId) {
        return deleteDataContainerFakerSchema(dataContainerId, schemaId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaId the {@code schema_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDataContainerFakerSchema(
            final UUID dataContainerId, final UUID schemaId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteDataContainerFakerSchema(
                        dataContainerId, schemaId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code DELETE /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaId the {@code schema_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDataContainerFakerSchema(
                final UUID dataContainerId, final UUID schemaId) {
            return deleteDataContainerFakerSchema(dataContainerId, schemaId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaId the {@code schema_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDataContainerFakerSchema(
                final UUID dataContainerId,
                final UUID schemaId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteDataContainerFakerSchema(
                            dataContainerId, schemaId, requestOptions)
                    .sendRawAsync();
        }
    }
}
