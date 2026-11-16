// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AiAgentWidgetConfig;
import cloud.hyperfluid.models.AiAgentWidgetResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code ai_agents.widget} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class AiAgentsWidget {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AiAgentsWidget(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/widget}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public AiAgentWidgetResponse retrieve(final UUID organizationId, final UUID id) {
        return retrieve(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/widget}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AiAgentWidgetResponse retrieve(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AiAgentWidgetResponse> exchangeRetrieve(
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
                        .addPathSegments("widget")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(AiAgentWidgetResponse.class);
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/widget}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param aiAgentWidgetConfig the request body
     * @return the response body
     */
    public AiAgentWidgetResponse enable(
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
     * @return the response body
     */
    public AiAgentWidgetResponse enable(
            final UUID organizationId,
            final UUID id,
            final AiAgentWidgetConfig aiAgentWidgetConfig,
            final RequestOptions requestOptions) {
        return exchangeEnable(organizationId, id, aiAgentWidgetConfig, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AiAgentWidgetResponse> exchangeEnable(
            final UUID organizationId,
            final UUID id,
            final AiAgentWidgetConfig aiAgentWidgetConfig,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(aiAgentWidgetConfig, "body");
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
                        .addPathSegments("widget")
                        .build();
        return client.call("PUT", url)
                .json(aiAgentWidgetConfig)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "503")
                .options(requestOptions)
                .returning(AiAgentWidgetResponse.class);
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/ai-agents/{id}/widget}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param aiAgentWidgetConfig the request body
     * @return the response body
     */
    public AiAgentWidgetResponse update(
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
     * @return the response body
     */
    public AiAgentWidgetResponse update(
            final UUID organizationId,
            final UUID id,
            final AiAgentWidgetConfig aiAgentWidgetConfig,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, id, aiAgentWidgetConfig, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AiAgentWidgetResponse> exchangeUpdate(
            final UUID organizationId,
            final UUID id,
            final AiAgentWidgetConfig aiAgentWidgetConfig,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(aiAgentWidgetConfig, "body");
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
                        .addPathSegments("widget")
                        .build();
        return client.call("PATCH", url)
                .json(aiAgentWidgetConfig)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "503")
                .options(requestOptions)
                .returning(AiAgentWidgetResponse.class);
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/disable}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public AiAgentWidgetResponse disable(final UUID organizationId, final UUID id) {
        return disable(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/disable}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AiAgentWidgetResponse disable(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return exchangeDisable(organizationId, id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AiAgentWidgetResponse> exchangeDisable(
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
                        .addPathSegments("widget/disable")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(AiAgentWidgetResponse.class);
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/rotate}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public AiAgentWidgetResponse rotate(final UUID organizationId, final UUID id) {
        return rotate(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/rotate}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AiAgentWidgetResponse rotate(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return exchangeRotate(organizationId, id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AiAgentWidgetResponse> exchangeRotate(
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
                        .addPathSegments("widget/rotate")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(AiAgentWidgetResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/widget}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentWidgetResponse> retrieve(
                final UUID organizationId, final UUID id) {
            return retrieve(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/widget}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentWidgetResponse> retrieve(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return AiAgentsWidget.this
                    .exchangeRetrieve(organizationId, id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/widget}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param aiAgentWidgetConfig the request body
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentWidgetResponse> enable(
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
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentWidgetResponse> enable(
                final UUID organizationId,
                final UUID id,
                final AiAgentWidgetConfig aiAgentWidgetConfig,
                final RequestOptions requestOptions) {
            return AiAgentsWidget.this
                    .exchangeEnable(organizationId, id, aiAgentWidgetConfig, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/ai-agents/{id}/widget}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param aiAgentWidgetConfig the request body
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentWidgetResponse> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentWidgetResponse> update(
                final UUID organizationId,
                final UUID id,
                final AiAgentWidgetConfig aiAgentWidgetConfig,
                final RequestOptions requestOptions) {
            return AiAgentsWidget.this
                    .exchangeUpdate(organizationId, id, aiAgentWidgetConfig, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/disable}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentWidgetResponse> disable(
                final UUID organizationId, final UUID id) {
            return disable(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/disable}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentWidgetResponse> disable(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return AiAgentsWidget.this
                    .exchangeDisable(organizationId, id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/rotate}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentWidgetResponse> rotate(final UUID organizationId, final UUID id) {
            return rotate(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/rotate}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentWidgetResponse> rotate(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return AiAgentsWidget.this.exchangeRotate(organizationId, id, requestOptions).sendRaw();
        }
    }
}
