// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AiAgentChannelsResponse;
import cloud.hyperfluid.models.AiAgentMatrixChannelConfig;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code ai_agents.channels.matrix} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class AiAgentsChannelsMatrix {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AiAgentsChannelsMatrix(HyperfluidHttpClient client) {
        this.client = client;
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
     * {@code PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param aiAgentMatrixChannelConfig the request body
     * @return the response body
     */
    public AiAgentChannelsResponse update(
            final UUID organizationId,
            final UUID id,
            final AiAgentMatrixChannelConfig aiAgentMatrixChannelConfig) {
        return update(organizationId, id, aiAgentMatrixChannelConfig, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param aiAgentMatrixChannelConfig the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AiAgentChannelsResponse update(
            final UUID organizationId,
            final UUID id,
            final AiAgentMatrixChannelConfig aiAgentMatrixChannelConfig,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, id, aiAgentMatrixChannelConfig, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AiAgentChannelsResponse> exchangeUpdate(
            final UUID organizationId,
            final UUID id,
            final AiAgentMatrixChannelConfig aiAgentMatrixChannelConfig,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(aiAgentMatrixChannelConfig, "body");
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
                        .addPathSegments("channels/matrix")
                        .build();
        return client.call("PUT", url)
                .json(aiAgentMatrixChannelConfig)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(AiAgentChannelsResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public AiAgentChannelsResponse delete(final UUID organizationId, final UUID id) {
        return delete(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AiAgentChannelsResponse delete(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return exchangeDelete(organizationId, id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AiAgentChannelsResponse> exchangeDelete(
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
                        .addPathSegments("channels/matrix")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(AiAgentChannelsResponse.class);
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix/relogin}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public AiAgentChannelsResponse relogin(final UUID organizationId, final UUID id) {
        return relogin(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix/relogin}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AiAgentChannelsResponse relogin(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return exchangeRelogin(organizationId, id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AiAgentChannelsResponse> exchangeRelogin(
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
                        .addPathSegments("channels/matrix/relogin")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(AiAgentChannelsResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param aiAgentMatrixChannelConfig the request body
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentChannelsResponse> update(
                final UUID organizationId,
                final UUID id,
                final AiAgentMatrixChannelConfig aiAgentMatrixChannelConfig) {
            return update(organizationId, id, aiAgentMatrixChannelConfig, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param aiAgentMatrixChannelConfig the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentChannelsResponse> update(
                final UUID organizationId,
                final UUID id,
                final AiAgentMatrixChannelConfig aiAgentMatrixChannelConfig,
                final RequestOptions requestOptions) {
            return AiAgentsChannelsMatrix.this
                    .exchangeUpdate(organizationId, id, aiAgentMatrixChannelConfig, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentChannelsResponse> delete(
                final UUID organizationId, final UUID id) {
            return delete(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentChannelsResponse> delete(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return AiAgentsChannelsMatrix.this
                    .exchangeDelete(organizationId, id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix/relogin}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentChannelsResponse> relogin(
                final UUID organizationId, final UUID id) {
            return relogin(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix/relogin}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentChannelsResponse> relogin(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return AiAgentsChannelsMatrix.this
                    .exchangeRelogin(organizationId, id, requestOptions)
                    .sendRaw();
        }
    }
}
