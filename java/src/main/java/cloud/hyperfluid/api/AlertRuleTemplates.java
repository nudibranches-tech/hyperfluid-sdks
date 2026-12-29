// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AlertRuleDto;
import cloud.hyperfluid.models.AlertRuleTemplatesResponse;
import cloud.hyperfluid.models.InstantiateAlertRuleTemplateBody;
import cloud.hyperfluid.models.ResourceKind;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code alert_rule_templates} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class AlertRuleTemplates {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AlertRuleTemplates(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/alert-rule-templates}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public AlertRuleTemplatesResponse list(final UUID organizationId) {
        return list(organizationId, AlertRuleTemplatesListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alert-rule-templates}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public AlertRuleTemplatesResponse list(
            final UUID organizationId, final AlertRuleTemplatesListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alert-rule-templates}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AlertRuleTemplatesResponse list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, AlertRuleTemplatesListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alert-rule-templates}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AlertRuleTemplatesResponse list(
            final UUID organizationId,
            final AlertRuleTemplatesListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AlertRuleTemplatesResponse> exchangeList(
            final UUID organizationId,
            final AlertRuleTemplatesListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("alert-rule-templates");
        ResourceKind value1 = options.resourceKind().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("resource_kind", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(AlertRuleTemplatesResponse.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/alert-rule-templates/{template_id}/instantiate}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param templateId the {@code template_id} path parameter
     * @param instantiateAlertRuleTemplateBody the request body
     * @return the response body
     */
    public AlertRuleDto instantiate(
            final UUID organizationId,
            final String templateId,
            final InstantiateAlertRuleTemplateBody instantiateAlertRuleTemplateBody) {
        return instantiate(
                organizationId,
                templateId,
                instantiateAlertRuleTemplateBody,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/alert-rule-templates/{template_id}/instantiate}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param templateId the {@code template_id} path parameter
     * @param instantiateAlertRuleTemplateBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AlertRuleDto instantiate(
            final UUID organizationId,
            final String templateId,
            final InstantiateAlertRuleTemplateBody instantiateAlertRuleTemplateBody,
            final RequestOptions requestOptions) {
        return exchangeInstantiate(
                        organizationId,
                        templateId,
                        instantiateAlertRuleTemplateBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AlertRuleDto> exchangeInstantiate(
            final UUID organizationId,
            final String templateId,
            final InstantiateAlertRuleTemplateBody instantiateAlertRuleTemplateBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(templateId, "template_id");
        Objects.requireNonNull(instantiateAlertRuleTemplateBody, "body");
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
                        .addPathSegments("alert-rule-templates")
                        .addPathSegment(Utils.pathSegment("template_id", templateId))
                        .addPathSegments("instantiate")
                        .build();
        return client.call("POST", url)
                .json(instantiateAlertRuleTemplateBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(AlertRuleDto.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alert-rule-templates}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AlertRuleTemplatesResponse> list(final UUID organizationId) {
            return list(
                    organizationId, AlertRuleTemplatesListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alert-rule-templates}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<AlertRuleTemplatesResponse> list(
                final UUID organizationId, final AlertRuleTemplatesListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alert-rule-templates}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AlertRuleTemplatesResponse> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, AlertRuleTemplatesListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alert-rule-templates}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AlertRuleTemplatesResponse> list(
                final UUID organizationId,
                final AlertRuleTemplatesListOptions options,
                final RequestOptions requestOptions) {
            return AlertRuleTemplates.this
                    .exchangeList(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/alert-rule-templates/{template_id}/instantiate}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param templateId the {@code template_id} path parameter
         * @param instantiateAlertRuleTemplateBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<AlertRuleDto> instantiate(
                final UUID organizationId,
                final String templateId,
                final InstantiateAlertRuleTemplateBody instantiateAlertRuleTemplateBody) {
            return instantiate(
                    organizationId,
                    templateId,
                    instantiateAlertRuleTemplateBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/alert-rule-templates/{template_id}/instantiate}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param templateId the {@code template_id} path parameter
         * @param instantiateAlertRuleTemplateBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AlertRuleDto> instantiate(
                final UUID organizationId,
                final String templateId,
                final InstantiateAlertRuleTemplateBody instantiateAlertRuleTemplateBody,
                final RequestOptions requestOptions) {
            return AlertRuleTemplates.this
                    .exchangeInstantiate(
                            organizationId,
                            templateId,
                            instantiateAlertRuleTemplateBody,
                            requestOptions)
                    .sendRaw();
        }
    }
}
