// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DevWorkstationAuditStatus;
import cloud.hyperfluid.models.DevWorkstationTranscriptEntry;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_audit} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsAuditAsync {
    private final DevWorkstationsAudit sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsAuditAsync(DevWorkstationsAudit sync) {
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
     * {@code GET /api/dev/workstations/{id}/audit}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationAuditStatus> retrieveDevWorkstationAudit(final UUID id) {
        return retrieveDevWorkstationAudit(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/audit}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationAuditStatus> retrieveDevWorkstationAudit(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDevWorkstationAudit(id, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/dev/workstations/{id}/audit/transcript}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<DevWorkstationTranscriptEntry>> listDevWorkstationAuditTranscript(
            final UUID id) {
        return listDevWorkstationAuditTranscript(
                id,
                DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/audit/transcript}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<DevWorkstationTranscriptEntry>> listDevWorkstationAuditTranscript(
            final UUID id,
            final DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions options) {
        return listDevWorkstationAuditTranscript(id, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/audit/transcript}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<DevWorkstationTranscriptEntry>> listDevWorkstationAuditTranscript(
            final UUID id, final RequestOptions requestOptions) {
        return listDevWorkstationAuditTranscript(
                id,
                DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/audit/transcript}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<DevWorkstationTranscriptEntry>> listDevWorkstationAuditTranscript(
            final UUID id,
            final DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstationAuditTranscript(id, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/audit}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationAuditStatus>>
                retrieveDevWorkstationAudit(final UUID id) {
            return retrieveDevWorkstationAudit(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/audit}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationAuditStatus>>
                retrieveDevWorkstationAudit(final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDevWorkstationAudit(id, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/audit/transcript}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DevWorkstationTranscriptEntry>>>
                listDevWorkstationAuditTranscript(final UUID id) {
            return listDevWorkstationAuditTranscript(
                    id,
                    DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/audit/transcript}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DevWorkstationTranscriptEntry>>>
                listDevWorkstationAuditTranscript(
                        final UUID id,
                        final DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions
                                options) {
            return listDevWorkstationAuditTranscript(id, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/audit/transcript}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DevWorkstationTranscriptEntry>>>
                listDevWorkstationAuditTranscript(
                        final UUID id, final RequestOptions requestOptions) {
            return listDevWorkstationAuditTranscript(
                    id,
                    DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/dev/workstations/{id}/audit/transcript}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DevWorkstationTranscriptEntry>>>
                listDevWorkstationAuditTranscript(
                        final UUID id,
                        final DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstationAuditTranscript(id, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
