// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CloneIcebergTableRequestBody;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table}
 * operations, blocking. {@link #withRawResponse()} has the same methods returning the status and
 * headers along with the body.
 */
public final class CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable(
            HyperfluidHttpClient client) {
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
     * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/tables/clone}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param cloneIcebergTableRequestBody the request body
     */
    public void tablesCloneDataContainerIceberg(
            final UUID dataContainerId,
            final CloneIcebergTableRequestBody cloneIcebergTableRequestBody) {
        tablesCloneDataContainerIceberg(
                dataContainerId, cloneIcebergTableRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/tables/clone}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param cloneIcebergTableRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void tablesCloneDataContainerIceberg(
            final UUID dataContainerId,
            final CloneIcebergTableRequestBody cloneIcebergTableRequestBody,
            final RequestOptions requestOptions) {
        exchangeTablesCloneDataContainerIceberg(
                        dataContainerId, cloneIcebergTableRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeTablesCloneDataContainerIceberg(
            final UUID dataContainerId,
            final CloneIcebergTableRequestBody cloneIcebergTableRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        Objects.requireNonNull(cloneIcebergTableRequestBody, "body");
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
                        .addPathSegments("tables/clone")
                        .build();
        return client.call("POST", url)
                .json(cloneIcebergTableRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/tables/clone}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param cloneIcebergTableRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> tablesCloneDataContainerIceberg(
                final UUID dataContainerId,
                final CloneIcebergTableRequestBody cloneIcebergTableRequestBody) {
            return tablesCloneDataContainerIceberg(
                    dataContainerId, cloneIcebergTableRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-containers/iceberg/{data_container_id}/tables/clone}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param cloneIcebergTableRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> tablesCloneDataContainerIceberg(
                final UUID dataContainerId,
                final CloneIcebergTableRequestBody cloneIcebergTableRequestBody,
                final RequestOptions requestOptions) {
            return CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable.this
                    .exchangeTablesCloneDataContainerIceberg(
                            dataContainerId, cloneIcebergTableRequestBody, requestOptions)
                    .sendRaw();
        }
    }
}
