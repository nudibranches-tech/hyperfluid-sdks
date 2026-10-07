// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DeletePreviewResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code faker_delete_schema_preview} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class FakerDeleteSchemaPreviewAsync {
    private final FakerDeleteSchemaPreview sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public FakerDeleteSchemaPreviewAsync(FakerDeleteSchemaPreview sync) {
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
     * {@code GET
     * /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/delete-preview}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaId the {@code schema_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<DeletePreviewResponse> deletePreviewDataContainerFakerSchema(
            final UUID dataContainerId, final UUID schemaId) {
        return deletePreviewDataContainerFakerSchema(
                dataContainerId, schemaId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/delete-preview}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaId the {@code schema_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DeletePreviewResponse> deletePreviewDataContainerFakerSchema(
            final UUID dataContainerId, final UUID schemaId, final RequestOptions requestOptions) {
        return sync.exchangeDeletePreviewDataContainerFakerSchema(
                        dataContainerId, schemaId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/delete-preview}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaId the {@code schema_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DeletePreviewResponse>>
                deletePreviewDataContainerFakerSchema(
                        final UUID dataContainerId, final UUID schemaId) {
            return deletePreviewDataContainerFakerSchema(
                    dataContainerId, schemaId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/delete-preview}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaId the {@code schema_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DeletePreviewResponse>>
                deletePreviewDataContainerFakerSchema(
                        final UUID dataContainerId,
                        final UUID schemaId,
                        final RequestOptions requestOptions) {
            return sync.exchangeDeletePreviewDataContainerFakerSchema(
                            dataContainerId, schemaId, requestOptions)
                    .sendRawAsync();
        }
    }
}
