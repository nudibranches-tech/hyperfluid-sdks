// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.IcebergSchemaMetadata;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code iceberg_get_schemas} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class IcebergGetSchemas {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public IcebergGetSchemas(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/data-containers/iceberg/{data_container_id}/schemas}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body
     */
    public List<IcebergSchemaMetadata> listDataContainerIcebergSchemas(final UUID dataContainerId) {
        return listDataContainerIcebergSchemas(dataContainerId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-containers/iceberg/{data_container_id}/schemas}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<IcebergSchemaMetadata> listDataContainerIcebergSchemas(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return exchangeListDataContainerIcebergSchemas(dataContainerId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<IcebergSchemaMetadata>>
            exchangeListDataContainerIcebergSchemas(
                    final UUID dataContainerId, final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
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
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<IcebergSchemaMetadata>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/data-containers/iceberg/{data_container_id}/schemas}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<IcebergSchemaMetadata>> listDataContainerIcebergSchemas(
                final UUID dataContainerId) {
            return listDataContainerIcebergSchemas(dataContainerId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-containers/iceberg/{data_container_id}/schemas}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<IcebergSchemaMetadata>> listDataContainerIcebergSchemas(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return IcebergGetSchemas.this
                    .exchangeListDataContainerIcebergSchemas(dataContainerId, requestOptions)
                    .sendRaw();
        }
    }
}
