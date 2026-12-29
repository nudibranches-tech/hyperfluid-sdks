// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.InferenceRulesView;
import cloud.hyperfluid.models.SetInferenceRulesBody;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code security_policies.inference_rules} operations, blocking. {@link #withRawResponse()}
 * has the same methods returning the status and headers along with the body.
 */
public final class SecurityPoliciesInferenceRules {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SecurityPoliciesInferenceRules(HyperfluidHttpClient client) {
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
     * The organization's inference routing rules: the value in force of each, where it comes from,
     * whether the organization may set it, and the platform vocabulary a certification comes from.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public InferenceRulesView retrieve(final UUID organizationId) {
        return retrieve(organizationId, RequestOptions.none());
    }

    /**
     * The organization's inference routing rules: the value in force of each, where it comes from,
     * whether the organization may set it, and the platform vocabulary a certification comes from.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public InferenceRulesView retrieve(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<InferenceRulesView> exchangeRetrieve(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("security-policies/inference-rules")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(InferenceRulesView.class);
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
     * @return the response body
     */
    public InferenceRulesView update(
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
     * @return the response body
     */
    public InferenceRulesView update(
            final UUID organizationId,
            final SetInferenceRulesBody setInferenceRulesBody,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, setInferenceRulesBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<InferenceRulesView> exchangeUpdate(
            final UUID organizationId,
            final SetInferenceRulesBody setInferenceRulesBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(setInferenceRulesBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("security-policies/inference-rules")
                        .build();
        return client.call("PUT", url)
                .json(setInferenceRulesBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409", "503")
                .options(requestOptions)
                .returning(InferenceRulesView.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<InferenceRulesView> retrieve(final UUID organizationId) {
            return retrieve(organizationId, RequestOptions.none());
        }

        /**
         * The organization's inference routing rules: the value in force of each, where it comes
         * from, whether the organization may set it, and the platform vocabulary a certification
         * comes from.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<InferenceRulesView> retrieve(
                final UUID organizationId, final RequestOptions requestOptions) {
            return SecurityPoliciesInferenceRules.this
                    .exchangeRetrieve(organizationId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<InferenceRulesView> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<InferenceRulesView> update(
                final UUID organizationId,
                final SetInferenceRulesBody setInferenceRulesBody,
                final RequestOptions requestOptions) {
            return SecurityPoliciesInferenceRules.this
                    .exchangeUpdate(organizationId, setInferenceRulesBody, requestOptions)
                    .sendRaw();
        }
    }
}
