// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AiAgentWidgetConfig;
import cloud.hyperfluid.models.AiAgentWidgetResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code ai_agents.widget} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AiAgentsWidgetAsync {
    private final AiAgentsWidget sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AiAgentsWidgetAsync(AiAgentsWidget sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/widget}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentWidgetResponse> retrieve(
            final UUID organizationId, final UUID id) {
        return retrieve(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/widget}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentWidgetResponse> retrieve(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, id, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/widget}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param aiAgentWidgetConfig the request body
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentWidgetResponse> enable(
            final UUID organizationId,
            final UUID id,
            final AiAgentWidgetConfig aiAgentWidgetConfig) {
        return enable(organizationId, id, aiAgentWidgetConfig, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/widget}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param aiAgentWidgetConfig the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentWidgetResponse> enable(
            final UUID organizationId,
            final UUID id,
            final AiAgentWidgetConfig aiAgentWidgetConfig,
            final RequestOptions requestOptions) {
        return sync.exchangeEnable(organizationId, id, aiAgentWidgetConfig, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/ai-agents/{id}/widget}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param aiAgentWidgetConfig the request body
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentWidgetResponse> update(
            final UUID organizationId,
            final UUID id,
            final AiAgentWidgetConfig aiAgentWidgetConfig) {
        return update(organizationId, id, aiAgentWidgetConfig, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/ai-agents/{id}/widget}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param aiAgentWidgetConfig the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentWidgetResponse> update(
            final UUID organizationId,
            final UUID id,
            final AiAgentWidgetConfig aiAgentWidgetConfig,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(organizationId, id, aiAgentWidgetConfig, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/disable}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentWidgetResponse> disable(
            final UUID organizationId, final UUID id) {
        return disable(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/disable}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentWidgetResponse> disable(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeDisable(organizationId, id, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/rotate}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentWidgetResponse> rotate(
            final UUID organizationId, final UUID id) {
        return rotate(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/rotate}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentWidgetResponse> rotate(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeRotate(organizationId, id, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/widget}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentWidgetResponse>> retrieve(
                final UUID organizationId, final UUID id) {
            return retrieve(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/widget}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentWidgetResponse>> retrieve(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, id, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/widget}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param aiAgentWidgetConfig the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentWidgetResponse>> enable(
                final UUID organizationId,
                final UUID id,
                final AiAgentWidgetConfig aiAgentWidgetConfig) {
            return enable(organizationId, id, aiAgentWidgetConfig, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/widget}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param aiAgentWidgetConfig the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentWidgetResponse>> enable(
                final UUID organizationId,
                final UUID id,
                final AiAgentWidgetConfig aiAgentWidgetConfig,
                final RequestOptions requestOptions) {
            return sync.exchangeEnable(organizationId, id, aiAgentWidgetConfig, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/ai-agents/{id}/widget}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param aiAgentWidgetConfig the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentWidgetResponse>> update(
                final UUID organizationId,
                final UUID id,
                final AiAgentWidgetConfig aiAgentWidgetConfig) {
            return update(organizationId, id, aiAgentWidgetConfig, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/ai-agents/{id}/widget}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param aiAgentWidgetConfig the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentWidgetResponse>> update(
                final UUID organizationId,
                final UUID id,
                final AiAgentWidgetConfig aiAgentWidgetConfig,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(organizationId, id, aiAgentWidgetConfig, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/disable}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentWidgetResponse>> disable(
                final UUID organizationId, final UUID id) {
            return disable(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/disable}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentWidgetResponse>> disable(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeDisable(organizationId, id, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/rotate}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentWidgetResponse>> rotate(
                final UUID organizationId, final UUID id) {
            return rotate(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/rotate}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentWidgetResponse>> rotate(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeRotate(organizationId, id, requestOptions).sendRawAsync();
        }
    }
}
