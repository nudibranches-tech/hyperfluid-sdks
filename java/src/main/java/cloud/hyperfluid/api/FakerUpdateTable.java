// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.FakerTableOverview;
import cloud.hyperfluid.models.UpdateFakerTableRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code faker_update_table} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class FakerUpdateTable {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public FakerUpdateTable(HyperfluidHttpClient client) {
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
     * {@code PUT /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param tableId the {@code table_id} path parameter
     * @param updateFakerTableRequest the request body
     * @return the response body
     */
    public FakerTableOverview updateDataContainerFakerTable(
            final UUID dataContainerId,
            final UUID tableId,
            final UpdateFakerTableRequest updateFakerTableRequest) {
        return updateDataContainerFakerTable(
                dataContainerId, tableId, updateFakerTableRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param tableId the {@code table_id} path parameter
     * @param updateFakerTableRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FakerTableOverview updateDataContainerFakerTable(
            final UUID dataContainerId,
            final UUID tableId,
            final UpdateFakerTableRequest updateFakerTableRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateDataContainerFakerTable(
                        dataContainerId, tableId, updateFakerTableRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<FakerTableOverview> exchangeUpdateDataContainerFakerTable(
            final UUID dataContainerId,
            final UUID tableId,
            final UpdateFakerTableRequest updateFakerTableRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        Objects.requireNonNull(tableId, "table_id");
        Objects.requireNonNull(updateFakerTableRequest, "body");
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
                        .build();
        return client.call("PUT", url)
                .json(updateFakerTableRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(FakerTableOverview.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code PUT /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param tableId the {@code table_id} path parameter
         * @param updateFakerTableRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<FakerTableOverview> updateDataContainerFakerTable(
                final UUID dataContainerId,
                final UUID tableId,
                final UpdateFakerTableRequest updateFakerTableRequest) {
            return updateDataContainerFakerTable(
                    dataContainerId, tableId, updateFakerTableRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param tableId the {@code table_id} path parameter
         * @param updateFakerTableRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FakerTableOverview> updateDataContainerFakerTable(
                final UUID dataContainerId,
                final UUID tableId,
                final UpdateFakerTableRequest updateFakerTableRequest,
                final RequestOptions requestOptions) {
            return FakerUpdateTable.this
                    .exchangeUpdateDataContainerFakerTable(
                            dataContainerId, tableId, updateFakerTableRequest, requestOptions)
                    .sendRaw();
        }
    }
}
