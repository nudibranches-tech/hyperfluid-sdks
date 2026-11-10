// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CveEnforcement;
import cloud.hyperfluid.models.OrgCvePolicyView;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code workload_security.cve_policies} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class WorkloadSecurityCvePolicies {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final WorkloadSecurityCvePoliciesRules rules;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public WorkloadSecurityCvePolicies(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.rules = new WorkloadSecurityCvePoliciesRules(client);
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
    public WorkloadSecurityCvePoliciesRules rules() {
        return rules;
    }

    /**
     * The CVE policy rules that apply to the organization: the platform's (read-only) and its own.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public OrgCvePolicyView retrieve(final UUID organizationId) {
        return retrieve(organizationId, RequestOptions.none());
    }

    /**
     * The CVE policy rules that apply to the organization: the platform's (read-only) and its own.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrgCvePolicyView retrieve(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrgCvePolicyView> exchangeRetrieve(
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
                        .addPathSegments("workload-security/cve-policies")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(OrgCvePolicyView.class);
    }

    /**
     * The organization's CVE policy violations and what was done about them.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<CveEnforcement> listEnforcements(final UUID organizationId) {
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
     * @return the response body
     */
    public List<CveEnforcement> listEnforcements(
            final UUID organizationId,
            final WorkloadSecurityCvePoliciesListEnforcementsOptions options) {
        return listEnforcements(organizationId, options, RequestOptions.none());
    }

    /**
     * The organization's CVE policy violations and what was done about them.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<CveEnforcement> listEnforcements(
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
     * @return the response body
     */
    public List<CveEnforcement> listEnforcements(
            final UUID organizationId,
            final WorkloadSecurityCvePoliciesListEnforcementsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListEnforcements(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<CveEnforcement>> exchangeListEnforcements(
            final UUID organizationId,
            final WorkloadSecurityCvePoliciesListEnforcementsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("workload-security/cve-policies/enforcements");
        Boolean value1 = options.includeReleased().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("include_released", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<CveEnforcement>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code rules} operations.
         *
         * @return the operations
         */
        public WorkloadSecurityCvePoliciesRules.WithRawResponse rules() {
            return WorkloadSecurityCvePolicies.this.rules.withRawResponse();
        }

        /**
         * The CVE policy rules that apply to the organization: the platform's (read-only) and its
         * own.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OrgCvePolicyView> retrieve(final UUID organizationId) {
            return retrieve(organizationId, RequestOptions.none());
        }

        /**
         * The CVE policy rules that apply to the organization: the platform's (read-only) and its
         * own.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrgCvePolicyView> retrieve(
                final UUID organizationId, final RequestOptions requestOptions) {
            return WorkloadSecurityCvePolicies.this
                    .exchangeRetrieve(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * The organization's CVE policy violations and what was done about them.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<CveEnforcement>> listEnforcements(final UUID organizationId) {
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
         * @return the status, headers and body
         */
        public ApiResponse<List<CveEnforcement>> listEnforcements(
                final UUID organizationId,
                final WorkloadSecurityCvePoliciesListEnforcementsOptions options) {
            return listEnforcements(organizationId, options, RequestOptions.none());
        }

        /**
         * The organization's CVE policy violations and what was done about them.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<CveEnforcement>> listEnforcements(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<CveEnforcement>> listEnforcements(
                final UUID organizationId,
                final WorkloadSecurityCvePoliciesListEnforcementsOptions options,
                final RequestOptions requestOptions) {
            return WorkloadSecurityCvePolicies.this
                    .exchangeListEnforcements(organizationId, options, requestOptions)
                    .sendRaw();
        }
    }
}
