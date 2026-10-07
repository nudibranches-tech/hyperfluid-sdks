// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code faker_delete_schema} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class FakerDeleteSchema {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public FakerDeleteSchema(HyperfluidHttpClient client) {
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
     * {@code DELETE /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaId the {@code schema_id} path parameter
     */
    public void deleteDataContainerFakerSchema(final UUID dataContainerId, final UUID schemaId) {
        deleteDataContainerFakerSchema(dataContainerId, schemaId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaId the {@code schema_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteDataContainerFakerSchema(
            final UUID dataContainerId, final UUID schemaId, final RequestOptions requestOptions) {
        exchangeDeleteDataContainerFakerSchema(dataContainerId, schemaId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteDataContainerFakerSchema(
            final UUID dataContainerId, final UUID schemaId, final RequestOptions requestOptions) {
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
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code DELETE /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaId the {@code schema_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDataContainerFakerSchema(
                final UUID dataContainerId, final UUID schemaId) {
            return deleteDataContainerFakerSchema(dataContainerId, schemaId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaId the {@code schema_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDataContainerFakerSchema(
                final UUID dataContainerId,
                final UUID schemaId,
                final RequestOptions requestOptions) {
            return FakerDeleteSchema.this
                    .exchangeDeleteDataContainerFakerSchema(
                            dataContainerId, schemaId, requestOptions)
                    .sendRaw();
        }
    }
}
