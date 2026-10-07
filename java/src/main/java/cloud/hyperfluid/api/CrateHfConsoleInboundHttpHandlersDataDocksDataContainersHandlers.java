// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.DataContainerOverview;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers}
 * operations, blocking. {@link #withRawResponse()} has the same methods returning the status and
 * headers along with the body.
 */
public final class CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers(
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
     * {@code GET /api/v1/data-docks/{data_dock_id}/data-containers}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body
     */
    public List<DataContainerOverview> listDataDockDataContainers(final UUID dataDockId) {
        return listDataDockDataContainers(
                dataDockId,
                CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions
                        .none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-docks/{data_dock_id}/data-containers}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<DataContainerOverview> listDataDockDataContainers(
            final UUID dataDockId,
            final
            CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions
                    options) {
        return listDataDockDataContainers(dataDockId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-docks/{data_dock_id}/data-containers}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<DataContainerOverview> listDataDockDataContainers(
            final UUID dataDockId, final RequestOptions requestOptions) {
        return listDataDockDataContainers(
                dataDockId,
                CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions
                        .none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/data-docks/{data_dock_id}/data-containers}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<DataContainerOverview> listDataDockDataContainers(
            final UUID dataDockId,
            final
            CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions
                    options,
            final RequestOptions requestOptions) {
        return exchangeListDataDockDataContainers(dataDockId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<DataContainerOverview>> exchangeListDataDockDataContainers(
            final UUID dataDockId,
            final
            CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions
                    options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(dataDockId, "data_dock_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_dock_id",
                                        Utils.encodePathParam(
                                                "data_dock_id", dataDockId, "simple", false)))
                        .addPathSegments("data-containers");
        String value1 = options.name().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("name", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<DataContainerOverview>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/data-containers}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<DataContainerOverview>> listDataDockDataContainers(
                final UUID dataDockId) {
            return listDataDockDataContainers(
                    dataDockId,
                    CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions
                            .none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/data-containers}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<DataContainerOverview>> listDataDockDataContainers(
                final UUID dataDockId,
                final
                CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions
                        options) {
            return listDataDockDataContainers(dataDockId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/data-containers}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<DataContainerOverview>> listDataDockDataContainers(
                final UUID dataDockId, final RequestOptions requestOptions) {
            return listDataDockDataContainers(
                    dataDockId,
                    CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions
                            .none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/data-containers}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<DataContainerOverview>> listDataDockDataContainers(
                final UUID dataDockId,
                final
                CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions
                        options,
                final RequestOptions requestOptions) {
            return CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers.this
                    .exchangeListDataDockDataContainers(dataDockId, options, requestOptions)
                    .sendRaw();
        }
    }
}
