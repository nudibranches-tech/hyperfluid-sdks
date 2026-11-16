// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AiAgentChannelLimitsDto;
import cloud.hyperfluid.models.AiAgentChannelsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code ai_agents.channel_limits} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AiAgentsChannelLimitsAsync {
    private final AiAgentsChannelLimits sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AiAgentsChannelLimitsAsync(AiAgentsChannelLimits sync) {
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
     * {@code PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param aiAgentChannelLimitsDto the request body
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentChannelsResponse> update(
            final UUID organizationId,
            final UUID id,
            final AiAgentChannelLimitsDto aiAgentChannelLimitsDto) {
        return update(organizationId, id, aiAgentChannelLimitsDto, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param aiAgentChannelLimitsDto the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentChannelsResponse> update(
            final UUID organizationId,
            final UUID id,
            final AiAgentChannelLimitsDto aiAgentChannelLimitsDto,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(organizationId, id, aiAgentChannelLimitsDto, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentChannelsResponse> delete(
            final UUID organizationId, final UUID id) {
        return delete(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentChannelsResponse> delete(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, id, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param aiAgentChannelLimitsDto the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentChannelsResponse>> update(
                final UUID organizationId,
                final UUID id,
                final AiAgentChannelLimitsDto aiAgentChannelLimitsDto) {
            return update(organizationId, id, aiAgentChannelLimitsDto, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param aiAgentChannelLimitsDto the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentChannelsResponse>> update(
                final UUID organizationId,
                final UUID id,
                final AiAgentChannelLimitsDto aiAgentChannelLimitsDto,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(organizationId, id, aiAgentChannelLimitsDto, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentChannelsResponse>> delete(
                final UUID organizationId, final UUID id) {
            return delete(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentChannelsResponse>> delete(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, id, requestOptions).sendRawAsync();
        }
    }
}
