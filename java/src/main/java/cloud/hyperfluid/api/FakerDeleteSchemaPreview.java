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
 * The {@code faker_delete_schema_preview} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class FakerDeleteSchemaPreview {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public FakerDeleteSchemaPreview(HyperfluidHttpClient client) {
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
     * /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/delete-preview}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaId the {@code schema_id} path parameter
     * @return the response body
     */
    public DeletePreviewResponse deletePreviewDataContainerFakerSchema(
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
     * @return the response body
     */
    public DeletePreviewResponse deletePreviewDataContainerFakerSchema(
            final UUID dataContainerId, final UUID schemaId, final RequestOptions requestOptions) {
        return exchangeDeletePreviewDataContainerFakerSchema(
                        dataContainerId, schemaId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<DeletePreviewResponse>
            exchangeDeletePreviewDataContainerFakerSchema(
                    final UUID dataContainerId,
                    final UUID schemaId,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        Objects.requireNonNull(schemaId, "schema_id");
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
                        .addPathSegments("schemas")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "schema_id",
                                        Utils.encodePathParam(
                                                "schema_id", schemaId, "simple", false)))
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
         * /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/delete-preview}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaId the {@code schema_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<DeletePreviewResponse> deletePreviewDataContainerFakerSchema(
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
         * @return the status, headers and body
         */
        public ApiResponse<DeletePreviewResponse> deletePreviewDataContainerFakerSchema(
                final UUID dataContainerId,
                final UUID schemaId,
                final RequestOptions requestOptions) {
            return FakerDeleteSchemaPreview.this
                    .exchangeDeletePreviewDataContainerFakerSchema(
                            dataContainerId, schemaId, requestOptions)
                    .sendRaw();
        }
    }
}
