// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AlertRuleDto;
import cloud.hyperfluid.models.AlertRuleTemplatesResponse;
import cloud.hyperfluid.models.InstantiateAlertRuleTemplateBody;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code alert_rule_templates} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AlertRuleTemplatesAsync {
    private final AlertRuleTemplates sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AlertRuleTemplatesAsync(AlertRuleTemplates sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/alert-rule-templates}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AlertRuleTemplatesResponse> list(final UUID organizationId) {
        return list(organizationId, AlertRuleTemplatesListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alert-rule-templates}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<AlertRuleTemplatesResponse> list(
            final UUID organizationId, final AlertRuleTemplatesListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alert-rule-templates}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AlertRuleTemplatesResponse> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, AlertRuleTemplatesListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alert-rule-templates}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AlertRuleTemplatesResponse> list(
            final UUID organizationId,
            final AlertRuleTemplatesListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/alert-rule-templates/{template_id}/instantiate}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param templateId the {@code template_id} path parameter
     * @param instantiateAlertRuleTemplateBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<AlertRuleDto> instantiate(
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
     * @return the response body, once received
     */
    public CompletableFuture<AlertRuleDto> instantiate(
            final UUID organizationId,
            final String templateId,
            final InstantiateAlertRuleTemplateBody instantiateAlertRuleTemplateBody,
            final RequestOptions requestOptions) {
        return sync.exchangeInstantiate(
                        organizationId,
                        templateId,
                        instantiateAlertRuleTemplateBody,
                        requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alert-rule-templates}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AlertRuleTemplatesResponse>> list(
                final UUID organizationId) {
            return list(
                    organizationId, AlertRuleTemplatesListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alert-rule-templates}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AlertRuleTemplatesResponse>> list(
                final UUID organizationId, final AlertRuleTemplatesListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alert-rule-templates}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AlertRuleTemplatesResponse>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, AlertRuleTemplatesListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alert-rule-templates}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AlertRuleTemplatesResponse>> list(
                final UUID organizationId,
                final AlertRuleTemplatesListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, options, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/alert-rule-templates/{template_id}/instantiate}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param templateId the {@code template_id} path parameter
         * @param instantiateAlertRuleTemplateBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AlertRuleDto>> instantiate(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AlertRuleDto>> instantiate(
                final UUID organizationId,
                final String templateId,
                final InstantiateAlertRuleTemplateBody instantiateAlertRuleTemplateBody,
                final RequestOptions requestOptions) {
            return sync.exchangeInstantiate(
                            organizationId,
                            templateId,
                            instantiateAlertRuleTemplateBody,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
