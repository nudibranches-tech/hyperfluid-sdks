// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.OrgFeaturesResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code organization_features} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class OrganizationFeatures {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public OrganizationFeatures(HyperfluidHttpClient client) {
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
     * Effective feature flags for the organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public OrgFeaturesResponse listOrgFeatures(final UUID organizationId) {
        return listOrgFeatures(organizationId, RequestOptions.none());
    }

    /**
     * Effective feature flags for the organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrgFeaturesResponse listOrgFeatures(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrgFeatures(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrgFeaturesResponse> exchangeListOrgFeatures(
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
                        .addPathSegments("features")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(OrgFeaturesResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Effective feature flags for the organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OrgFeaturesResponse> listOrgFeatures(final UUID organizationId) {
            return listOrgFeatures(organizationId, RequestOptions.none());
        }

        /**
         * Effective feature flags for the organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrgFeaturesResponse> listOrgFeatures(
                final UUID organizationId, final RequestOptions requestOptions) {
            return OrganizationFeatures.this
                    .exchangeListOrgFeatures(organizationId, requestOptions)
                    .sendRaw();
        }
    }
}
