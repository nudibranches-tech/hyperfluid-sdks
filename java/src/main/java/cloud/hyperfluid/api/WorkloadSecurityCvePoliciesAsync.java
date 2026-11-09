// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CveEnforcement;
import cloud.hyperfluid.models.OrgCvePolicyView;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code workload_security.cve_policies} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class WorkloadSecurityCvePoliciesAsync {
    private final WorkloadSecurityCvePolicies sync;
    private final WithRawResponse withRawResponse;

    private final WorkloadSecurityCvePoliciesRulesAsync rules;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public WorkloadSecurityCvePoliciesAsync(WorkloadSecurityCvePolicies sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.rules = new WorkloadSecurityCvePoliciesRulesAsync(sync.rules());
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
     * The {@code rules} operations.
     *
     * @return the operations
     */
    public WorkloadSecurityCvePoliciesRulesAsync rules() {
        return rules;
    }

    /**
     * The CVE policy rules that apply to the organization: the platform's (read-only) and its own.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<OrgCvePolicyView> retrieve(final UUID organizationId) {
        return retrieve(organizationId, RequestOptions.none());
    }

    /**
     * The CVE policy rules that apply to the organization: the platform's (read-only) and its own.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrgCvePolicyView> retrieve(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, requestOptions).sendAsync();
    }

    /**
     * The organization's CVE policy violations and what was done about them.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<CveEnforcement>> listEnforcements(final UUID organizationId) {
        return listEnforcements(
                organizationId,
                WorkloadSecurityCvePoliciesListEnforcementsOptions.none(),
                RequestOptions.none());
    }

    /**
     * The organization's CVE policy violations and what was done about them.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<CveEnforcement>> listEnforcements(
            final UUID organizationId,
            final WorkloadSecurityCvePoliciesListEnforcementsOptions options) {
        return listEnforcements(organizationId, options, RequestOptions.none());
    }

    /**
     * The organization's CVE policy violations and what was done about them.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<CveEnforcement>> listEnforcements(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listEnforcements(
                organizationId,
                WorkloadSecurityCvePoliciesListEnforcementsOptions.none(),
                requestOptions);
    }

    /**
     * The organization's CVE policy violations and what was done about them.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<CveEnforcement>> listEnforcements(
            final UUID organizationId,
            final WorkloadSecurityCvePoliciesListEnforcementsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListEnforcements(organizationId, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code rules} operations.
         *
         * @return the operations
         */
        public WorkloadSecurityCvePoliciesRulesAsync.WithRawResponse rules() {
            return WorkloadSecurityCvePoliciesAsync.this.rules.withRawResponse();
        }

        /**
         * The CVE policy rules that apply to the organization: the platform's (read-only) and its
         * own.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgCvePolicyView>> retrieve(
                final UUID organizationId) {
            return retrieve(organizationId, RequestOptions.none());
        }

        /**
         * The CVE policy rules that apply to the organization: the platform's (read-only) and its
         * own.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgCvePolicyView>> retrieve(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * The organization's CVE policy violations and what was done about them.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CveEnforcement>>> listEnforcements(
                final UUID organizationId) {
            return listEnforcements(
                    organizationId,
                    WorkloadSecurityCvePoliciesListEnforcementsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The organization's CVE policy violations and what was done about them.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CveEnforcement>>> listEnforcements(
                final UUID organizationId,
                final WorkloadSecurityCvePoliciesListEnforcementsOptions options) {
            return listEnforcements(organizationId, options, RequestOptions.none());
        }

        /**
         * The organization's CVE policy violations and what was done about them.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CveEnforcement>>> listEnforcements(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listEnforcements(
                    organizationId,
                    WorkloadSecurityCvePoliciesListEnforcementsOptions.none(),
                    requestOptions);
        }

        /**
         * The organization's CVE policy violations and what was done about them.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CveEnforcement>>> listEnforcements(
                final UUID organizationId,
                final WorkloadSecurityCvePoliciesListEnforcementsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListEnforcements(organizationId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
