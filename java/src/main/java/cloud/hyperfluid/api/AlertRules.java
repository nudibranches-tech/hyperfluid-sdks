// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AlertRuleBody;
import cloud.hyperfluid.models.AlertRuleDto;
import cloud.hyperfluid.models.AlertablePanelDto;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code alert_rules} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class AlertRules {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AlertRules(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/alerting/alertable-panels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<AlertablePanelDto> listOrganizationAlertingAlertablePanels(
            final UUID organizationId) {
        return listOrganizationAlertingAlertablePanels(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/alertable-panels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AlertablePanelDto> listOrganizationAlertingAlertablePanels(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationAlertingAlertablePanels(organizationId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<AlertablePanelDto>>
            exchangeListOrganizationAlertingAlertablePanels(
                    final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("alerting/alertable-panels")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<AlertablePanelDto>>() {});
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/rules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<AlertRuleDto> listOrganizationAlertingRules(final UUID organizationId) {
        return listOrganizationAlertingRules(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/rules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AlertRuleDto> listOrganizationAlertingRules(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationAlertingRules(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<AlertRuleDto>> exchangeListOrganizationAlertingRules(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("alerting/rules")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<AlertRuleDto>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/rules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param alertRuleBody the request body
     * @return the response body
     */
    public AlertRuleDto createOrganizationAlertingRule(
            final UUID organizationId, final AlertRuleBody alertRuleBody) {
        return createOrganizationAlertingRule(organizationId, alertRuleBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/rules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param alertRuleBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AlertRuleDto createOrganizationAlertingRule(
            final UUID organizationId,
            final AlertRuleBody alertRuleBody,
            final RequestOptions requestOptions) {
        return exchangeCreateOrganizationAlertingRule(organizationId, alertRuleBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AlertRuleDto> exchangeCreateOrganizationAlertingRule(
            final UUID organizationId,
            final AlertRuleBody alertRuleBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(alertRuleBody, "body");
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
                        .addPathSegments("alerting/rules")
                        .build();
        return client.call("POST", url)
                .json(alertRuleBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409")
                .options(requestOptions)
                .returning(AlertRuleDto.class);
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @param alertRuleBody the request body
     * @return the response body
     */
    public AlertRuleDto updateOrganizationAlertingRule(
            final UUID organizationId, final UUID ruleId, final AlertRuleBody alertRuleBody) {
        return updateOrganizationAlertingRule(
                organizationId, ruleId, alertRuleBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @param alertRuleBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AlertRuleDto updateOrganizationAlertingRule(
            final UUID organizationId,
            final UUID ruleId,
            final AlertRuleBody alertRuleBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateOrganizationAlertingRule(
                        organizationId, ruleId, alertRuleBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AlertRuleDto> exchangeUpdateOrganizationAlertingRule(
            final UUID organizationId,
            final UUID ruleId,
            final AlertRuleBody alertRuleBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(ruleId, "rule_id");
        Objects.requireNonNull(alertRuleBody, "body");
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
                        .addPathSegments("alerting/rules")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "rule_id",
                                        Utils.encodePathParam("rule_id", ruleId, "simple", false)))
                        .build();
        return client.call("PUT", url)
                .json(alertRuleBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(AlertRuleDto.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     */
    public void deleteOrganizationAlertingRule(final UUID organizationId, final UUID ruleId) {
        deleteOrganizationAlertingRule(organizationId, ruleId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationAlertingRule(
            final UUID organizationId, final UUID ruleId, final RequestOptions requestOptions) {
        exchangeDeleteOrganizationAlertingRule(organizationId, ruleId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationAlertingRule(
            final UUID organizationId, final UUID ruleId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(ruleId, "rule_id");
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
                        .addPathSegments("alerting/rules")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "rule_id",
                                        Utils.encodePathParam("rule_id", ruleId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/alertable-panels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<AlertablePanelDto>> listOrganizationAlertingAlertablePanels(
                final UUID organizationId) {
            return listOrganizationAlertingAlertablePanels(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/alertable-panels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AlertablePanelDto>> listOrganizationAlertingAlertablePanels(
                final UUID organizationId, final RequestOptions requestOptions) {
            return AlertRules.this
                    .exchangeListOrganizationAlertingAlertablePanels(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/rules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<AlertRuleDto>> listOrganizationAlertingRules(
                final UUID organizationId) {
            return listOrganizationAlertingRules(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/rules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AlertRuleDto>> listOrganizationAlertingRules(
                final UUID organizationId, final RequestOptions requestOptions) {
            return AlertRules.this
                    .exchangeListOrganizationAlertingRules(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/rules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param alertRuleBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<AlertRuleDto> createOrganizationAlertingRule(
                final UUID organizationId, final AlertRuleBody alertRuleBody) {
            return createOrganizationAlertingRule(
                    organizationId, alertRuleBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/rules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param alertRuleBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AlertRuleDto> createOrganizationAlertingRule(
                final UUID organizationId,
                final AlertRuleBody alertRuleBody,
                final RequestOptions requestOptions) {
            return AlertRules.this
                    .exchangeCreateOrganizationAlertingRule(
                            organizationId, alertRuleBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @param alertRuleBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<AlertRuleDto> updateOrganizationAlertingRule(
                final UUID organizationId, final UUID ruleId, final AlertRuleBody alertRuleBody) {
            return updateOrganizationAlertingRule(
                    organizationId, ruleId, alertRuleBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @param alertRuleBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AlertRuleDto> updateOrganizationAlertingRule(
                final UUID organizationId,
                final UUID ruleId,
                final AlertRuleBody alertRuleBody,
                final RequestOptions requestOptions) {
            return AlertRules.this
                    .exchangeUpdateOrganizationAlertingRule(
                            organizationId, ruleId, alertRuleBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationAlertingRule(
                final UUID organizationId, final UUID ruleId) {
            return deleteOrganizationAlertingRule(organizationId, ruleId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationAlertingRule(
                final UUID organizationId, final UUID ruleId, final RequestOptions requestOptions) {
            return AlertRules.this
                    .exchangeDeleteOrganizationAlertingRule(organizationId, ruleId, requestOptions)
                    .sendRaw();
        }
    }
}
