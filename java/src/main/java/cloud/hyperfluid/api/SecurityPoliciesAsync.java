// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.OrgSecurityPoliciesResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code security_policies} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SecurityPoliciesAsync {
    private final SecurityPolicies sync;
    private final WithRawResponse withRawResponse;

    private final SecurityPoliciesInferenceRulesAsync inferenceRules;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SecurityPoliciesAsync(SecurityPolicies sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.inferenceRules = new SecurityPoliciesInferenceRulesAsync(sync.inferenceRules());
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
     * The {@code inference_rules} operations.
     *
     * @return the operations
     */
    public SecurityPoliciesInferenceRulesAsync inferenceRules() {
        return inferenceRules;
    }

    /**
     * Effective security policies for the organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<OrgSecurityPoliciesResponse> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * Effective security policies for the organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrgSecurityPoliciesResponse> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code inference_rules} operations.
         *
         * @return the operations
         */
        public SecurityPoliciesInferenceRulesAsync.WithRawResponse inferenceRules() {
            return SecurityPoliciesAsync.this.inferenceRules.withRawResponse();
        }

        /**
         * Effective security policies for the organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgSecurityPoliciesResponse>> list(
                final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * Effective security policies for the organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgSecurityPoliciesResponse>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }
    }
}
