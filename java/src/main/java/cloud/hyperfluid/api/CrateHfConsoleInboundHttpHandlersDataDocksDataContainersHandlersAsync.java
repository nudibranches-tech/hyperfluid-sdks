// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DataContainerOverview;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers}
 * operations, without blocking: each method returns a {@link CompletableFuture}. Obtained from
 * {@code client.async()}.
 */
public final class CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersAsync {
    private final CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersAsync(
            CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers sync) {
        this.sync = sync;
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
     * @return the response body, once received
     */
    public CompletableFuture<List<DataContainerOverview>> listDataDockDataContainers(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<DataContainerOverview>> listDataDockDataContainers(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<DataContainerOverview>> listDataDockDataContainers(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<DataContainerOverview>> listDataDockDataContainers(
            final UUID dataDockId,
            final
            CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions
                    options,
            final RequestOptions requestOptions) {
        return sync.exchangeListDataDockDataContainers(dataDockId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/data-containers}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DataContainerOverview>>>
                listDataDockDataContainers(final UUID dataDockId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DataContainerOverview>>>
                listDataDockDataContainers(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DataContainerOverview>>>
                listDataDockDataContainers(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DataContainerOverview>>>
                listDataDockDataContainers(
                        final UUID dataDockId,
                        final
                        CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions
                                options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListDataDockDataContainers(dataDockId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
