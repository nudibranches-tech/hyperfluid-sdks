// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateMedallionSchemaRequest;
import cloud.hyperfluid.models.IcebergSchemaMetadata;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code iceberg_create_schema} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class IcebergCreateSchema {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public IcebergCreateSchema(HyperfluidHttpClient client) {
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
     * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/schemas}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param createMedallionSchemaRequest the request body
     * @return the response body
     */
    public IcebergSchemaMetadata createDataContainerIcebergSchema(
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
     * @return the response body
     */
    public IcebergSchemaMetadata createDataContainerIcebergSchema(
            final UUID dataContainerId,
            final CreateMedallionSchemaRequest createMedallionSchemaRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateDataContainerIcebergSchema(
                        dataContainerId, createMedallionSchemaRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<IcebergSchemaMetadata> exchangeCreateDataContainerIcebergSchema(
            final UUID dataContainerId,
            final CreateMedallionSchemaRequest createMedallionSchemaRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        Objects.requireNonNull(createMedallionSchemaRequest, "body");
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
                        .build();
        return client.call("POST", url)
                .json(createMedallionSchemaRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(IcebergSchemaMetadata.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/schemas}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param createMedallionSchemaRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<IcebergSchemaMetadata> createDataContainerIcebergSchema(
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
         * @return the status, headers and body
         */
        public ApiResponse<IcebergSchemaMetadata> createDataContainerIcebergSchema(
                final UUID dataContainerId,
                final CreateMedallionSchemaRequest createMedallionSchemaRequest,
                final RequestOptions requestOptions) {
            return IcebergCreateSchema.this
                    .exchangeCreateDataContainerIcebergSchema(
                            dataContainerId, createMedallionSchemaRequest, requestOptions)
                    .sendRaw();
        }
    }
}
