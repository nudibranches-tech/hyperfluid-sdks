// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateIcebergTableMetadataRequest;
import cloud.hyperfluid.models.IcebergTableMetadata;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code iceberg_create_table} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class IcebergCreateTable {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public IcebergCreateTable(HyperfluidHttpClient client) {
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
     * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/tables}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param createIcebergTableMetadataRequest the request body
     * @return the response body
     */
    public IcebergTableMetadata createDataContainerIcebergTable(
            final UUID dataContainerId,
            final CreateIcebergTableMetadataRequest createIcebergTableMetadataRequest) {
        return createDataContainerIcebergTable(
                dataContainerId, createIcebergTableMetadataRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/tables}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param createIcebergTableMetadataRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IcebergTableMetadata createDataContainerIcebergTable(
            final UUID dataContainerId,
            final CreateIcebergTableMetadataRequest createIcebergTableMetadataRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateDataContainerIcebergTable(
                        dataContainerId, createIcebergTableMetadataRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<IcebergTableMetadata> exchangeCreateDataContainerIcebergTable(
            final UUID dataContainerId,
            final CreateIcebergTableMetadataRequest createIcebergTableMetadataRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        Objects.requireNonNull(createIcebergTableMetadataRequest, "body");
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
                        .addPathSegments("tables")
                        .build();
        return client.call("POST", url)
                .json(createIcebergTableMetadataRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409", "500")
                .options(requestOptions)
                .returning(IcebergTableMetadata.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/tables}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param createIcebergTableMetadataRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<IcebergTableMetadata> createDataContainerIcebergTable(
                final UUID dataContainerId,
                final CreateIcebergTableMetadataRequest createIcebergTableMetadataRequest) {
            return createDataContainerIcebergTable(
                    dataContainerId, createIcebergTableMetadataRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/tables}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param createIcebergTableMetadataRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IcebergTableMetadata> createDataContainerIcebergTable(
                final UUID dataContainerId,
                final CreateIcebergTableMetadataRequest createIcebergTableMetadataRequest,
                final RequestOptions requestOptions) {
            return IcebergCreateTable.this
                    .exchangeCreateDataContainerIcebergTable(
                            dataContainerId, createIcebergTableMetadataRequest, requestOptions)
                    .sendRaw();
        }
    }
}
