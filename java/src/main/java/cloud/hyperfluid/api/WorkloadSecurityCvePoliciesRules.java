// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CveRule;
import cloud.hyperfluid.models.CveRuleInput;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code workload_security.cve_policies.rules} operations, blocking. {@link #withRawResponse()}
 * has the same methods returning the status and headers along with the body.
 */
public final class WorkloadSecurityCvePoliciesRules {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public WorkloadSecurityCvePoliciesRules(HyperfluidHttpClient client) {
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
     * Add an organization rule. It applies on top of the platform's: an organization can tighten
     * its posture, never loosen it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cveRuleInput the request body
     * @return the response body
     */
    public CveRule create(final UUID organizationId, final CveRuleInput cveRuleInput) {
        return create(organizationId, cveRuleInput, RequestOptions.none());
    }

    /**
     * Add an organization rule. It applies on top of the platform's: an organization can tighten
     * its posture, never loosen it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cveRuleInput the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CveRule create(
            final UUID organizationId,
            final CveRuleInput cveRuleInput,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, cveRuleInput, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CveRule> exchangeCreate(
            final UUID organizationId,
            final CveRuleInput cveRuleInput,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(cveRuleInput, "body");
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
                        .addPathSegments("workload-security/cve-policies/rules")
                        .build();
        return client.call("POST", url)
                .json(cveRuleInput)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "500")
                .options(requestOptions)
                .returning(CveRule.class);
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @param cveRuleInput the request body
     * @return the response body
     */
    public CveRule update(
            final UUID organizationId, final UUID ruleId, final CveRuleInput cveRuleInput) {
        return update(organizationId, ruleId, cveRuleInput, RequestOptions.none());
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @param cveRuleInput the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CveRule update(
            final UUID organizationId,
            final UUID ruleId,
            final CveRuleInput cveRuleInput,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, ruleId, cveRuleInput, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CveRule> exchangeUpdate(
            final UUID organizationId,
            final UUID ruleId,
            final CveRuleInput cveRuleInput,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(ruleId, "rule_id");
        Objects.requireNonNull(cveRuleInput, "body");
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
                        .addPathSegments("workload-security/cve-policies/rules")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "rule_id",
                                        Utils.encodePathParam("rule_id", ruleId, "simple", false)))
                        .build();
        return client.call("PUT", url)
                .json(cveRuleInput)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(CveRule.class);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     */
    public void delete(final UUID organizationId, final UUID ruleId) {
        delete(organizationId, ruleId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}}.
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
                        .addPathSegments("workload-security/cve-policies/rules")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "rule_id",
                                        Utils.encodePathParam("rule_id", ruleId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Add an organization rule. It applies on top of the platform's: an organization can
         * tighten its posture, never loosen it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cveRuleInput the request body
         * @return the status, headers and body
         */
        public ApiResponse<CveRule> create(
                final UUID organizationId, final CveRuleInput cveRuleInput) {
            return create(organizationId, cveRuleInput, RequestOptions.none());
        }

        /**
         * Add an organization rule. It applies on top of the platform's: an organization can
         * tighten its posture, never loosen it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cveRuleInput the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CveRule> create(
                final UUID organizationId,
                final CveRuleInput cveRuleInput,
                final RequestOptions requestOptions) {
            return WorkloadSecurityCvePoliciesRules.this
                    .exchangeCreate(organizationId, cveRuleInput, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @param cveRuleInput the request body
         * @return the status, headers and body
         */
        public ApiResponse<CveRule> update(
                final UUID organizationId, final UUID ruleId, final CveRuleInput cveRuleInput) {
            return update(organizationId, ruleId, cveRuleInput, RequestOptions.none());
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @param cveRuleInput the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CveRule> update(
                final UUID organizationId,
                final UUID ruleId,
                final CveRuleInput cveRuleInput,
                final RequestOptions requestOptions) {
            return WorkloadSecurityCvePoliciesRules.this
                    .exchangeUpdate(organizationId, ruleId, cveRuleInput, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID organizationId, final UUID ruleId) {
            return delete(organizationId, ruleId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId, final UUID ruleId, final RequestOptions requestOptions) {
            return WorkloadSecurityCvePoliciesRules.this
                    .exchangeDelete(organizationId, ruleId, requestOptions)
                    .sendRaw();
        }
    }
}
