// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AiAgentChannelsResponse;
import cloud.hyperfluid.models.AiAgentDiscordChannelConfig;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code ai_agents.channels} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AiAgentsChannelsAsync {
    private final AiAgentsChannels sync;
    private final WithRawResponse withRawResponse;

    private final AiAgentsChannelsMatrixAsync matrix;

    private final AiAgentsChannelsSlackAsync slack;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AiAgentsChannelsAsync(AiAgentsChannels sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.matrix = new AiAgentsChannelsMatrixAsync(sync.matrix());

        this.slack = new AiAgentsChannelsSlackAsync(sync.slack());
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
     * The {@code matrix} operations.
     *
     * @return the operations
     */
    public AiAgentsChannelsMatrixAsync matrix() {
        return matrix;
    }

    /**
     * The {@code slack} operations.
     *
     * @return the operations
     */
    public AiAgentsChannelsSlackAsync slack() {
        return slack;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/channels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentChannelsResponse> list(
            final UUID organizationId, final UUID id) {
        return list(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/channels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentChannelsResponse> list(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, id, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param aiAgentDiscordChannelConfig the request body
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentChannelsResponse> updateDiscord(
            final UUID organizationId,
            final UUID id,
            final AiAgentDiscordChannelConfig aiAgentDiscordChannelConfig) {
        return updateDiscord(
                organizationId, id, aiAgentDiscordChannelConfig, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param aiAgentDiscordChannelConfig the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentChannelsResponse> updateDiscord(
            final UUID organizationId,
            final UUID id,
            final AiAgentDiscordChannelConfig aiAgentDiscordChannelConfig,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateDiscord(
                        organizationId, id, aiAgentDiscordChannelConfig, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentChannelsResponse> deleteDiscord(
            final UUID organizationId, final UUID id) {
        return deleteDiscord(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentChannelsResponse> deleteDiscord(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeDeleteDiscord(organizationId, id, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code matrix} operations.
         *
         * @return the operations
         */
        public AiAgentsChannelsMatrixAsync.WithRawResponse matrix() {
            return AiAgentsChannelsAsync.this.matrix.withRawResponse();
        }

        /**
         * The {@code slack} operations.
         *
         * @return the operations
         */
        public AiAgentsChannelsSlackAsync.WithRawResponse slack() {
            return AiAgentsChannelsAsync.this.slack.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/channels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentChannelsResponse>> list(
                final UUID organizationId, final UUID id) {
            return list(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/channels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentChannelsResponse>> list(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, id, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param aiAgentDiscordChannelConfig the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentChannelsResponse>> updateDiscord(
                final UUID organizationId,
                final UUID id,
                final AiAgentDiscordChannelConfig aiAgentDiscordChannelConfig) {
            return updateDiscord(
                    organizationId, id, aiAgentDiscordChannelConfig, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param aiAgentDiscordChannelConfig the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentChannelsResponse>> updateDiscord(
                final UUID organizationId,
                final UUID id,
                final AiAgentDiscordChannelConfig aiAgentDiscordChannelConfig,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateDiscord(
                            organizationId, id, aiAgentDiscordChannelConfig, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentChannelsResponse>> deleteDiscord(
                final UUID organizationId, final UUID id) {
            return deleteDiscord(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentChannelsResponse>> deleteDiscord(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeDeleteDiscord(organizationId, id, requestOptions).sendRawAsync();
        }
    }
}
