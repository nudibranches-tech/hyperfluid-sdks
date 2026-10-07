// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DeletePreviewResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code faker_delete_table_preview} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class FakerDeleteTablePreviewAsync {
    private final FakerDeleteTablePreview sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public FakerDeleteTablePreviewAsync(FakerDeleteTablePreview sync) {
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
     * /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}/delete-preview}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param tableId the {@code table_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<DeletePreviewResponse> deletePreviewDataContainerFakerTable(
            final UUID dataContainerId, final UUID tableId) {
        return deletePreviewDataContainerFakerTable(
                dataContainerId, tableId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}/delete-preview}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param tableId the {@code table_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DeletePreviewResponse> deletePreviewDataContainerFakerTable(
            final UUID dataContainerId, final UUID tableId, final RequestOptions requestOptions) {
        return sync.exchangeDeletePreviewDataContainerFakerTable(
                        dataContainerId, tableId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}/delete-preview}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param tableId the {@code table_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DeletePreviewResponse>>
                deletePreviewDataContainerFakerTable(
                        final UUID dataContainerId, final UUID tableId) {
            return deletePreviewDataContainerFakerTable(
                    dataContainerId, tableId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}/delete-preview}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param tableId the {@code table_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DeletePreviewResponse>>
                deletePreviewDataContainerFakerTable(
                        final UUID dataContainerId,
                        final UUID tableId,
                        final RequestOptions requestOptions) {
            return sync.exchangeDeletePreviewDataContainerFakerTable(
                            dataContainerId, tableId, requestOptions)
                    .sendRawAsync();
        }
    }
}
