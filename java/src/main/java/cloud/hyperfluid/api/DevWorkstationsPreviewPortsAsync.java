// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.PreviewPortsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_preview_ports} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsPreviewPortsAsync {
    private final DevWorkstationsPreviewPorts sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsPreviewPortsAsync(DevWorkstationsPreviewPorts sync) {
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
     * {@code GET /api/dev/workstations/{id}/ports}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PreviewPortsResponse> listDevWorkstationPorts(final UUID id) {
        return listDevWorkstationPorts(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/ports}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PreviewPortsResponse> listDevWorkstationPorts(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstationPorts(id, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/ports}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PreviewPortsResponse>> listDevWorkstationPorts(
                final UUID id) {
            return listDevWorkstationPorts(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/ports}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PreviewPortsResponse>> listDevWorkstationPorts(
                final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstationPorts(id, requestOptions).sendRawAsync();
        }
    }
}
