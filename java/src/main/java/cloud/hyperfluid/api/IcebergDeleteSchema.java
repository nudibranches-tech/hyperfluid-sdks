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
 * The {@code iceberg_delete_schema} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class IcebergDeleteSchema {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public IcebergDeleteSchema(HyperfluidHttpClient client) {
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
     * {@code DELETE /api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaName the {@code schema_name} path parameter
     */
    public void deleteDataContainerIcebergSchema(
            final UUID dataContainerId, final String schemaName) {
        deleteDataContainerIcebergSchema(dataContainerId, schemaName, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaName the {@code schema_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteDataContainerIcebergSchema(
            final UUID dataContainerId,
            final String schemaName,
            final RequestOptions requestOptions) {
        exchangeDeleteDataContainerIcebergSchema(dataContainerId, schemaName, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteDataContainerIcebergSchema(
            final UUID dataContainerId,
            final String schemaName,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        Objects.requireNonNull(schemaName, "schema_name");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-containers/iceberg")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_container_id",
                                        Utils.encodePathParam(
                                                "data_container_id",
                                                dataContainerId,
                                                "simple",
                                                false)))
                        .addPathSegments("schemas")
                        .addPathSegment(Utils.pathSegment("schema_name", schemaName))
                        .build();
        return client.call("DELETE", url)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code DELETE /api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaName the {@code schema_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDataContainerIcebergSchema(
                final UUID dataContainerId, final String schemaName) {
            return deleteDataContainerIcebergSchema(
                    dataContainerId, schemaName, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaName the {@code schema_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDataContainerIcebergSchema(
                final UUID dataContainerId,
                final String schemaName,
                final RequestOptions requestOptions) {
            return IcebergDeleteSchema.this
                    .exchangeDeleteDataContainerIcebergSchema(
                            dataContainerId, schemaName, requestOptions)
                    .sendRaw();
        }
    }
}
