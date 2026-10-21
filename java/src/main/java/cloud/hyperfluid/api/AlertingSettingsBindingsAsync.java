// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.SetBindingsBody;
import cloud.hyperfluid.models.SignalBindingsDto;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code alerting_settings.bindings} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AlertingSettingsBindingsAsync {
    private final AlertingSettingsBindings sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AlertingSettingsBindingsAsync(AlertingSettingsBindings sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/alerting/bindings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<SignalBindingsDto>> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/bindings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<SignalBindingsDto>> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/bindings/{signal}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param signal the {@code signal} path parameter
     * @param setBindingsBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> update(
            final UUID organizationId, final String signal, final SetBindingsBody setBindingsBody) {
        return update(organizationId, signal, setBindingsBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/bindings/{signal}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param signal the {@code signal} path parameter
     * @param setBindingsBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> update(
            final UUID organizationId,
            final String signal,
            final SetBindingsBody setBindingsBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(organizationId, signal, setBindingsBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/bindings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SignalBindingsDto>>> list(
                final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/bindings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SignalBindingsDto>>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/alerting/bindings/{signal}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param signal the {@code signal} path parameter
         * @param setBindingsBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> update(
                final UUID organizationId,
                final String signal,
                final SetBindingsBody setBindingsBody) {
            return update(organizationId, signal, setBindingsBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/alerting/bindings/{signal}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param signal the {@code signal} path parameter
         * @param setBindingsBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> update(
                final UUID organizationId,
                final String signal,
                final SetBindingsBody setBindingsBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(organizationId, signal, setBindingsBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
