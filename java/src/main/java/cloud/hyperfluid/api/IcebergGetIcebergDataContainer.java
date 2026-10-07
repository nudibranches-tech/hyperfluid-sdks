// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.IcebergConnectorDataContainer;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code iceberg_get_iceberg_data_container} operations, blocking. {@link #withRawResponse()}
 * has the same methods returning the status and headers along with the body.
 */
public final class IcebergGetIcebergDataContainer {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public IcebergGetIcebergDataContainer(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/data-containers/iceberg/{data_container_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body
     */
    public IcebergConnectorDataContainer retrieveDataContainerIceberg(final UUID dataContainerId) {
        return retrieveDataContainerIceberg(dataContainerId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-containers/iceberg/{data_container_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IcebergConnectorDataContainer retrieveDataContainerIceberg(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return exchangeRetrieveDataContainerIceberg(dataContainerId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<IcebergConnectorDataContainer>
            exchangeRetrieveDataContainerIceberg(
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
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(IcebergConnectorDataContainer.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/data-containers/iceberg/{data_container_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<IcebergConnectorDataContainer> retrieveDataContainerIceberg(
                final UUID dataContainerId) {
            return retrieveDataContainerIceberg(dataContainerId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-containers/iceberg/{data_container_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IcebergConnectorDataContainer> retrieveDataContainerIceberg(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return IcebergGetIcebergDataContainer.this
                    .exchangeRetrieveDataContainerIceberg(dataContainerId, requestOptions)
                    .sendRaw();
        }
    }
}
