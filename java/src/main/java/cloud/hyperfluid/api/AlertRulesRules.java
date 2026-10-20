// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AlertRuleBody;
import cloud.hyperfluid.models.AlertRuleDto;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code alert_rules.rules} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class AlertRulesRules {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AlertRulesRules(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/alerting/rules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<AlertRuleDto> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/rules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AlertRuleDto> list(final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<AlertRuleDto>> exchangeList(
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
    public AlertRuleDto create(final UUID organizationId, final AlertRuleBody alertRuleBody) {
        return create(organizationId, alertRuleBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/rules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param alertRuleBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AlertRuleDto create(
            final UUID organizationId,
            final AlertRuleBody alertRuleBody,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, alertRuleBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AlertRuleDto> exchangeCreate(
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
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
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
    public AlertRuleDto update(
            final UUID organizationId, final UUID ruleId, final AlertRuleBody alertRuleBody) {
        return update(organizationId, ruleId, alertRuleBody, RequestOptions.none());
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
    public AlertRuleDto update(
            final UUID organizationId,
            final UUID ruleId,
            final AlertRuleBody alertRuleBody,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, ruleId, alertRuleBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AlertRuleDto> exchangeUpdate(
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
    public void delete(final UUID organizationId, final UUID ruleId) {
        delete(organizationId, ruleId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId, final UUID ruleId, final RequestOptions requestOptions) {
        exchangeDelete(organizationId, ruleId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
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
         * {@code GET /api/v1/organizations/{organization_id}/alerting/rules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<AlertRuleDto>> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/rules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AlertRuleDto>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return AlertRulesRules.this.exchangeList(organizationId, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/rules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param alertRuleBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<AlertRuleDto> create(
                final UUID organizationId, final AlertRuleBody alertRuleBody) {
            return create(organizationId, alertRuleBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/rules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param alertRuleBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AlertRuleDto> create(
                final UUID organizationId,
                final AlertRuleBody alertRuleBody,
                final RequestOptions requestOptions) {
            return AlertRulesRules.this
                    .exchangeCreate(organizationId, alertRuleBody, requestOptions)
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
        public ApiResponse<AlertRuleDto> update(
                final UUID organizationId, final UUID ruleId, final AlertRuleBody alertRuleBody) {
            return update(organizationId, ruleId, alertRuleBody, RequestOptions.none());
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
        public ApiResponse<AlertRuleDto> update(
                final UUID organizationId,
                final UUID ruleId,
                final AlertRuleBody alertRuleBody,
                final RequestOptions requestOptions) {
            return AlertRulesRules.this
                    .exchangeUpdate(organizationId, ruleId, alertRuleBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID organizationId, final UUID ruleId) {
            return delete(organizationId, ruleId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId, final UUID ruleId, final RequestOptions requestOptions) {
            return AlertRulesRules.this
                    .exchangeDelete(organizationId, ruleId, requestOptions)
                    .sendRaw();
        }
    }
}
