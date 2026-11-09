// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CveRule;
import cloud.hyperfluid.models.CveRuleInput;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code workload_security.cve_policies.rules} operations, without blocking: each method
 * returns a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class WorkloadSecurityCvePoliciesRulesAsync {
    private final WorkloadSecurityCvePoliciesRules sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public WorkloadSecurityCvePoliciesRulesAsync(WorkloadSecurityCvePoliciesRules sync) {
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
     * Add an organization rule. It applies on top of the platform's: an organization can tighten
     * its posture, never loosen it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cveRuleInput the request body
     * @return the response body, once received
     */
    public CompletableFuture<CveRule> create(
            final UUID organizationId, final CveRuleInput cveRuleInput) {
        return create(organizationId, cveRuleInput, RequestOptions.none());
    }

    /**
     * Add an organization rule. It applies on top of the platform's: an organization can tighten
     * its posture, never loosen it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cveRuleInput the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CveRule> create(
            final UUID organizationId,
            final CveRuleInput cveRuleInput,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, cveRuleInput, requestOptions).sendAsync();
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @param cveRuleInput the request body
     * @return the response body, once received
     */
    public CompletableFuture<CveRule> update(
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
     * @return the response body, once received
     */
    public CompletableFuture<CveRule> update(
            final UUID organizationId,
            final UUID ruleId,
            final CveRuleInput cveRuleInput,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(organizationId, ruleId, cveRuleInput, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID organizationId, final UUID ruleId) {
        return delete(organizationId, ruleId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID ruleId, final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, ruleId, requestOptions).sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CveRule>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CveRule>> create(
                final UUID organizationId,
                final CveRuleInput cveRuleInput,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(organizationId, cveRuleInput, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @param cveRuleInput the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CveRule>> update(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CveRule>> update(
                final UUID organizationId,
                final UUID ruleId,
                final CveRuleInput cveRuleInput,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(organizationId, ruleId, cveRuleInput, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID ruleId) {
            return delete(organizationId, ruleId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID ruleId, final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, ruleId, requestOptions).sendRawAsync();
        }
    }
}
