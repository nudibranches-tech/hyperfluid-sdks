// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AiAgentChannelsResponse;
import cloud.hyperfluid.models.AiAgentDiscordChannelConfig;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code ai_agents.channels} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class AiAgentsChannels {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final AiAgentsChannelsMatrix matrix;

    private final AiAgentsChannelsSlack slack;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AiAgentsChannels(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.matrix = new AiAgentsChannelsMatrix(client);

        this.slack = new AiAgentsChannelsSlack(client);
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
    public AiAgentsChannelsMatrix matrix() {
        return matrix;
    }

    /**
     * The {@code slack} operations.
     *
     * @return the operations
     */
    public AiAgentsChannelsSlack slack() {
        return slack;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/channels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public AiAgentChannelsResponse list(final UUID organizationId, final UUID id) {
        return list(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/channels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AiAgentChannelsResponse list(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return exchangeList(organizationId, id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AiAgentChannelsResponse> exchangeList(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ai-agents")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("channels")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(AiAgentChannelsResponse.class);
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param aiAgentDiscordChannelConfig the request body
     * @return the response body
     */
    public AiAgentChannelsResponse updateDiscord(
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
     * @return the response body
     */
    public AiAgentChannelsResponse updateDiscord(
            final UUID organizationId,
            final UUID id,
            final AiAgentDiscordChannelConfig aiAgentDiscordChannelConfig,
            final RequestOptions requestOptions) {
        return exchangeUpdateDiscord(
                        organizationId, id, aiAgentDiscordChannelConfig, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AiAgentChannelsResponse> exchangeUpdateDiscord(
            final UUID organizationId,
            final UUID id,
            final AiAgentDiscordChannelConfig aiAgentDiscordChannelConfig,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(aiAgentDiscordChannelConfig, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ai-agents")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("channels/discord")
                        .build();
        return client.call("PUT", url)
                .json(aiAgentDiscordChannelConfig)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(AiAgentChannelsResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public AiAgentChannelsResponse deleteDiscord(final UUID organizationId, final UUID id) {
        return deleteDiscord(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AiAgentChannelsResponse deleteDiscord(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return exchangeDeleteDiscord(organizationId, id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AiAgentChannelsResponse> exchangeDeleteDiscord(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ai-agents")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("channels/discord")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(AiAgentChannelsResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code matrix} operations.
         *
         * @return the operations
         */
        public AiAgentsChannelsMatrix.WithRawResponse matrix() {
            return AiAgentsChannels.this.matrix.withRawResponse();
        }

        /**
         * The {@code slack} operations.
         *
         * @return the operations
         */
        public AiAgentsChannelsSlack.WithRawResponse slack() {
            return AiAgentsChannels.this.slack.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/channels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentChannelsResponse> list(final UUID organizationId, final UUID id) {
            return list(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/channels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentChannelsResponse> list(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return AiAgentsChannels.this.exchangeList(organizationId, id, requestOptions).sendRaw();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param aiAgentDiscordChannelConfig the request body
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentChannelsResponse> updateDiscord(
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
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentChannelsResponse> updateDiscord(
                final UUID organizationId,
                final UUID id,
                final AiAgentDiscordChannelConfig aiAgentDiscordChannelConfig,
                final RequestOptions requestOptions) {
            return AiAgentsChannels.this
                    .exchangeUpdateDiscord(
                            organizationId, id, aiAgentDiscordChannelConfig, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentChannelsResponse> deleteDiscord(
                final UUID organizationId, final UUID id) {
            return deleteDiscord(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentChannelsResponse> deleteDiscord(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return AiAgentsChannels.this
                    .exchangeDeleteDiscord(organizationId, id, requestOptions)
                    .sendRaw();
        }
    }
}
