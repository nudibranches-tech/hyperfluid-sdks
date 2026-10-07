// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.DeletePreviewResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code faker_delete_table_preview} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class FakerDeleteTablePreview {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public FakerDeleteTablePreview(HyperfluidHttpClient client) {
        this.client = client;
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
     * @return the response body
     */
    public DeletePreviewResponse deletePreviewDataContainerFakerTable(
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
     * @return the response body
     */
    public DeletePreviewResponse deletePreviewDataContainerFakerTable(
            final UUID dataContainerId, final UUID tableId, final RequestOptions requestOptions) {
        return exchangeDeletePreviewDataContainerFakerTable(
                        dataContainerId, tableId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<DeletePreviewResponse>
            exchangeDeletePreviewDataContainerFakerTable(
                    final UUID dataContainerId,
                    final UUID tableId,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        Objects.requireNonNull(tableId, "table_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-containers/faker")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_container_id",
                                        Utils.encodePathParam(
                                                "data_container_id",
                                                dataContainerId,
                                                "simple",
                                                false)))
                        .addPathSegments("tables")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "table_id",
                                        Utils.encodePathParam(
                                                "table_id", tableId, "simple", false)))
                        .addPathSegments("delete-preview")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(DeletePreviewResponse.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<DeletePreviewResponse> deletePreviewDataContainerFakerTable(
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
         * @return the status, headers and body
         */
        public ApiResponse<DeletePreviewResponse> deletePreviewDataContainerFakerTable(
                final UUID dataContainerId,
                final UUID tableId,
                final RequestOptions requestOptions) {
            return FakerDeleteTablePreview.this
                    .exchangeDeletePreviewDataContainerFakerTable(
                            dataContainerId, tableId, requestOptions)
                    .sendRaw();
        }
    }
}
