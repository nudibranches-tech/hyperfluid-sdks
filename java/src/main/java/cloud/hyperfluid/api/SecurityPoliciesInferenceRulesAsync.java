// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.InferenceRulesView;
import cloud.hyperfluid.models.SetInferenceRulesBody;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code security_policies.inference_rules} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SecurityPoliciesInferenceRulesAsync {
    private final SecurityPoliciesInferenceRules sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SecurityPoliciesInferenceRulesAsync(SecurityPoliciesInferenceRules sync) {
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
     * The organization's inference routing rules: the value in force of each, where it comes from,
     * whether the organization may set it, and the platform vocabulary a certification comes from.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<InferenceRulesView> retrieve(final UUID organizationId) {
        return retrieve(organizationId, RequestOptions.none());
    }

    /**
     * The organization's inference routing rules: the value in force of each, where it comes from,
     * whether the organization may set it, and the platform vocabulary a certification comes from.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<InferenceRulesView> retrieve(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, requestOptions).sendAsync();
    }

    /**
     * Set the organization's inference routing rules. Requires <code>
     * organization:set_inference_rules</code>.
     *
     * <p>Only the fields sent change; they are written in dependency order (overflow to the
     * federation before overflow to external providers), and each change is recorded in the
     * organization's audit log as <code>SecurityRuleChanged</code>. A value equal to the one in
     * force is not written. Federation must be enabled on the installation; external overflow turns
     * on only while federation overflow is on after the save; a certification comes from the
     * platform vocabulary, and the certifications the platform requires of every organization stay.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setInferenceRulesBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<InferenceRulesView> update(
            final UUID organizationId, final SetInferenceRulesBody setInferenceRulesBody) {
        return update(organizationId, setInferenceRulesBody, RequestOptions.none());
    }

    /**
     * Set the organization's inference routing rules. Requires <code>
     * organization:set_inference_rules</code>.
     *
     * <p>Only the fields sent change; they are written in dependency order (overflow to the
     * federation before overflow to external providers), and each change is recorded in the
     * organization's audit log as <code>SecurityRuleChanged</code>. A value equal to the one in
     * force is not written. Federation must be enabled on the installation; external overflow turns
     * on only while federation overflow is on after the save; a certification comes from the
     * platform vocabulary, and the certifications the platform requires of every organization stay.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setInferenceRulesBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<InferenceRulesView> update(
            final UUID organizationId,
            final SetInferenceRulesBody setInferenceRulesBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(organizationId, setInferenceRulesBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The organization's inference routing rules: the value in force of each, where it comes
         * from, whether the organization may set it, and the platform vocabulary a certification
         * comes from.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InferenceRulesView>> retrieve(
                final UUID organizationId) {
            return retrieve(organizationId, RequestOptions.none());
        }

        /**
         * The organization's inference routing rules: the value in force of each, where it comes
         * from, whether the organization may set it, and the platform vocabulary a certification
         * comes from.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InferenceRulesView>> retrieve(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * Set the organization's inference routing rules. Requires <code>
         * organization:set_inference_rules</code>.
         *
         * <p>Only the fields sent change; they are written in dependency order (overflow to the
         * federation before overflow to external providers), and each change is recorded in the
         * organization's audit log as <code>SecurityRuleChanged</code>. A value equal to the one in
         * force is not written. Federation must be enabled on the installation; external overflow
         * turns on only while federation overflow is on after the save; a certification comes from
         * the platform vocabulary, and the certifications the platform requires of every
         * organization stay.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setInferenceRulesBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InferenceRulesView>> update(
                final UUID organizationId, final SetInferenceRulesBody setInferenceRulesBody) {
            return update(organizationId, setInferenceRulesBody, RequestOptions.none());
        }

        /**
         * Set the organization's inference routing rules. Requires <code>
         * organization:set_inference_rules</code>.
         *
         * <p>Only the fields sent change; they are written in dependency order (overflow to the
         * federation before overflow to external providers), and each change is recorded in the
         * organization's audit log as <code>SecurityRuleChanged</code>. A value equal to the one in
         * force is not written. Federation must be enabled on the installation; external overflow
         * turns on only while federation overflow is on after the save; a certification comes from
         * the platform vocabulary, and the certifications the platform requires of every
         * organization stay.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setInferenceRulesBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InferenceRulesView>> update(
                final UUID organizationId,
                final SetInferenceRulesBody setInferenceRulesBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(organizationId, setInferenceRulesBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
