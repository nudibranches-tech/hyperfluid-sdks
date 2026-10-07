// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ListQuotaProfilesResponse;
import cloud.hyperfluid.models.OrganizationQuotaResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code quotas} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Quotas {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Quotas(HyperfluidHttpClient client) {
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
     * Get quota overview for an organization (profile + current usage).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public OrganizationQuotaResponse list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * Get quota overview for an organization (profile + current usage).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrganizationQuotaResponse list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrganizationQuotaResponse> exchangeList(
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
                        .addPathSegments("quotas")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(OrganizationQuotaResponse.class);
    }

    /**
     * List all available quota profiles (plans).
     *
     * @return the response body
     */
    public ListQuotaProfilesResponse listQuotaProfiles() {
        return listQuotaProfiles(RequestOptions.none());
    }

    /**
     * List all available quota profiles (plans).
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ListQuotaProfilesResponse listQuotaProfiles(final RequestOptions requestOptions) {
        return exchangeListQuotaProfiles(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ListQuotaProfilesResponse> exchangeListQuotaProfiles(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/quota-profiles").build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(ListQuotaProfilesResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get quota overview for an organization (profile + current usage).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OrganizationQuotaResponse> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * Get quota overview for an organization (profile + current usage).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrganizationQuotaResponse> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return Quotas.this.exchangeList(organizationId, requestOptions).sendRaw();
        }

        /**
         * List all available quota profiles (plans).
         *
         * @return the status, headers and body
         */
        public ApiResponse<ListQuotaProfilesResponse> listQuotaProfiles() {
            return listQuotaProfiles(RequestOptions.none());
        }

        /**
         * List all available quota profiles (plans).
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ListQuotaProfilesResponse> listQuotaProfiles(
                final RequestOptions requestOptions) {
            return Quotas.this.exchangeListQuotaProfiles(requestOptions).sendRaw();
        }
    }
}
