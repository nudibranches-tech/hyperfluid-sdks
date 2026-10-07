// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DevWorkstationEgressFlowsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_egress_flows} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsEgressFlowsAsync {
    private final DevWorkstationsEgressFlows sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsEgressFlowsAsync(DevWorkstationsEgressFlows sync) {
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
     * {@code GET /api/dev/workstations/{id}/egress/flows}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationEgressFlowsResponse> listDevWorkstationEgressFlows(
            final UUID id) {
        return listDevWorkstationEgressFlows(
                id,
                DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/egress/flows}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationEgressFlowsResponse> listDevWorkstationEgressFlows(
            final UUID id,
            final DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions options) {
        return listDevWorkstationEgressFlows(id, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/egress/flows}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationEgressFlowsResponse> listDevWorkstationEgressFlows(
            final UUID id, final RequestOptions requestOptions) {
        return listDevWorkstationEgressFlows(
                id,
                DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/egress/flows}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationEgressFlowsResponse> listDevWorkstationEgressFlows(
            final UUID id,
            final DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstationEgressFlows(id, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/egress/flows}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationEgressFlowsResponse>>
                listDevWorkstationEgressFlows(final UUID id) {
            return listDevWorkstationEgressFlows(
                    id,
                    DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/egress/flows}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationEgressFlowsResponse>>
                listDevWorkstationEgressFlows(
                        final UUID id,
                        final DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions
                                options) {
            return listDevWorkstationEgressFlows(id, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/egress/flows}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationEgressFlowsResponse>>
                listDevWorkstationEgressFlows(final UUID id, final RequestOptions requestOptions) {
            return listDevWorkstationEgressFlows(
                    id,
                    DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/dev/workstations/{id}/egress/flows}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationEgressFlowsResponse>>
                listDevWorkstationEgressFlows(
                        final UUID id,
                        final DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions
                                options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstationEgressFlows(id, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
