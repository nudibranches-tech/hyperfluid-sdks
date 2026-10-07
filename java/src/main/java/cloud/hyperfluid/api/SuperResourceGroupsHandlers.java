// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.DataDockResourceGroupsResponse;
import cloud.hyperfluid.models.UpdateDataDockResourceGroupsRequestBody;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code super_resource_groups_handlers} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class SuperResourceGroupsHandlers {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SuperResourceGroupsHandlers(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/data-docks/{data_dock_id}/resource-groups}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body
     */
    public DataDockResourceGroupsResponse listDataDockResourceGroups(final UUID dataDockId) {
        return listDataDockResourceGroups(dataDockId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-docks/{data_dock_id}/resource-groups}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DataDockResourceGroupsResponse listDataDockResourceGroups(
            final UUID dataDockId, final RequestOptions requestOptions) {
        return exchangeListDataDockResourceGroups(dataDockId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DataDockResourceGroupsResponse>
            exchangeListDataDockResourceGroups(
                    final UUID dataDockId, final RequestOptions requestOptions) {
        Objects.requireNonNull(dataDockId, "data_dock_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_dock_id",
                                        Utils.encodePathParam(
                                                "data_dock_id", dataDockId, "simple", false)))
                        .addPathSegments("resource-groups")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(DataDockResourceGroupsResponse.class);
    }

    /**
     * {@code PUT /api/v1/data-docks/{data_dock_id}/resource-groups}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param updateDataDockResourceGroupsRequestBody the request body
     */
    public void updateDataDockResourceGroups(
            final UUID dataDockId,
            final UpdateDataDockResourceGroupsRequestBody updateDataDockResourceGroupsRequestBody) {
        updateDataDockResourceGroups(
                dataDockId, updateDataDockResourceGroupsRequestBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/data-docks/{data_dock_id}/resource-groups}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param updateDataDockResourceGroupsRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateDataDockResourceGroups(
            final UUID dataDockId,
            final UpdateDataDockResourceGroupsRequestBody updateDataDockResourceGroupsRequestBody,
            final RequestOptions requestOptions) {
        exchangeUpdateDataDockResourceGroups(
                        dataDockId, updateDataDockResourceGroupsRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateDataDockResourceGroups(
            final UUID dataDockId,
            final UpdateDataDockResourceGroupsRequestBody updateDataDockResourceGroupsRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(dataDockId, "data_dock_id");
        Objects.requireNonNull(updateDataDockResourceGroupsRequestBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_dock_id",
                                        Utils.encodePathParam(
                                                "data_dock_id", dataDockId, "simple", false)))
                        .addPathSegments("resource-groups")
                        .build();
        return client.call("PUT", url)
                .json(updateDataDockResourceGroupsRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/resource-groups}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<DataDockResourceGroupsResponse> listDataDockResourceGroups(
                final UUID dataDockId) {
            return listDataDockResourceGroups(dataDockId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/resource-groups}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DataDockResourceGroupsResponse> listDataDockResourceGroups(
                final UUID dataDockId, final RequestOptions requestOptions) {
            return SuperResourceGroupsHandlers.this
                    .exchangeListDataDockResourceGroups(dataDockId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/v1/data-docks/{data_dock_id}/resource-groups}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param updateDataDockResourceGroupsRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateDataDockResourceGroups(
                final UUID dataDockId,
                final UpdateDataDockResourceGroupsRequestBody
                        updateDataDockResourceGroupsRequestBody) {
            return updateDataDockResourceGroups(
                    dataDockId, updateDataDockResourceGroupsRequestBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/data-docks/{data_dock_id}/resource-groups}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param updateDataDockResourceGroupsRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateDataDockResourceGroups(
                final UUID dataDockId,
                final UpdateDataDockResourceGroupsRequestBody
                        updateDataDockResourceGroupsRequestBody,
                final RequestOptions requestOptions) {
            return SuperResourceGroupsHandlers.this
                    .exchangeUpdateDataDockResourceGroups(
                            dataDockId, updateDataDockResourceGroupsRequestBody, requestOptions)
                    .sendRaw();
        }
    }
}
