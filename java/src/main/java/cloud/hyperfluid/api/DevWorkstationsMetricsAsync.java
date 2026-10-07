// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DevWorkstationMetrics;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_metrics} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsMetricsAsync {
    private final DevWorkstationsMetrics sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsMetricsAsync(DevWorkstationsMetrics sync) {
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
     * {@code GET /api/dev/workstations/{id}/metrics}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationMetrics> listDevWorkstationMetrics(final UUID id) {
        return listDevWorkstationMetrics(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/metrics}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationMetrics> listDevWorkstationMetrics(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstationMetrics(id, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/metrics}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationMetrics>> listDevWorkstationMetrics(
                final UUID id) {
            return listDevWorkstationMetrics(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/metrics}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationMetrics>> listDevWorkstationMetrics(
                final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstationMetrics(id, requestOptions).sendRawAsync();
        }
    }
}
