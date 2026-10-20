// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.SetThresholdsBody;
import cloud.hyperfluid.models.SignalThresholdsDto;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code alerting_settings.thresholds} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AlertingSettingsThresholdsAsync {
    private final AlertingSettingsThresholds sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AlertingSettingsThresholdsAsync(AlertingSettingsThresholds sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/alerting/thresholds}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<SignalThresholdsDto>> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/thresholds}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<SignalThresholdsDto>> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param signal the {@code signal} path parameter
     * @param setThresholdsBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<SignalThresholdsDto> update(
            final UUID organizationId,
            final String signal,
            final SetThresholdsBody setThresholdsBody) {
        return update(organizationId, signal, setThresholdsBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param signal the {@code signal} path parameter
     * @param setThresholdsBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SignalThresholdsDto> update(
            final UUID organizationId,
            final String signal,
            final SetThresholdsBody setThresholdsBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(organizationId, signal, setThresholdsBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param signal the {@code signal} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<SignalThresholdsDto> delete(
            final UUID organizationId, final String signal) {
        return delete(organizationId, signal, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param signal the {@code signal} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SignalThresholdsDto> delete(
            final UUID organizationId, final String signal, final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, signal, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/thresholds}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SignalThresholdsDto>>> list(
                final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/thresholds}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SignalThresholdsDto>>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param signal the {@code signal} path parameter
         * @param setThresholdsBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SignalThresholdsDto>> update(
                final UUID organizationId,
                final String signal,
                final SetThresholdsBody setThresholdsBody) {
            return update(organizationId, signal, setThresholdsBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param signal the {@code signal} path parameter
         * @param setThresholdsBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SignalThresholdsDto>> update(
                final UUID organizationId,
                final String signal,
                final SetThresholdsBody setThresholdsBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(organizationId, signal, setThresholdsBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param signal the {@code signal} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SignalThresholdsDto>> delete(
                final UUID organizationId, final String signal) {
            return delete(organizationId, signal, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param signal the {@code signal} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SignalThresholdsDto>> delete(
                final UUID organizationId,
                final String signal,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, signal, requestOptions).sendRawAsync();
        }
    }
}
