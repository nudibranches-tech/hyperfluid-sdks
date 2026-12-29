// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.OrgSecurityPoliciesResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code security_policies} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class SecurityPolicies {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final SecurityPoliciesInferenceRules inferenceRules;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SecurityPolicies(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.inferenceRules = new SecurityPoliciesInferenceRules(client);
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
    public SecurityPoliciesInferenceRules inferenceRules() {
        return inferenceRules;
    }

    /**
     * Effective security policies for the organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public OrgSecurityPoliciesResponse list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * Effective security policies for the organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrgSecurityPoliciesResponse list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrgSecurityPoliciesResponse> exchangeList(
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
                        .addPathSegments("security-policies")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(OrgSecurityPoliciesResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code inference_rules} operations.
         *
         * @return the operations
         */
        public SecurityPoliciesInferenceRules.WithRawResponse inferenceRules() {
            return SecurityPolicies.this.inferenceRules.withRawResponse();
        }

        /**
         * Effective security policies for the organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OrgSecurityPoliciesResponse> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * Effective security policies for the organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrgSecurityPoliciesResponse> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return SecurityPolicies.this.exchangeList(organizationId, requestOptions).sendRaw();
        }
    }
}
