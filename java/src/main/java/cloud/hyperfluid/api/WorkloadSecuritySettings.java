// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.OrgWorkloadScanSettingsResponse;
import cloud.hyperfluid.models.SetOrgSettingsBody;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code workload_security.settings} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class WorkloadSecuritySettings {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public WorkloadSecuritySettings(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/settings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public OrgWorkloadScanSettingsResponse list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/settings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrgWorkloadScanSettingsResponse list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrgWorkloadScanSettingsResponse> exchangeList(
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
                        .addPathSegments("workload-security/settings")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(OrgWorkloadScanSettingsResponse.class);
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/workload-security/settings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setOrgSettingsBody the request body
     * @return the response body
     */
    public OrgWorkloadScanSettingsResponse update(
            final UUID organizationId, final SetOrgSettingsBody setOrgSettingsBody) {
        return update(organizationId, setOrgSettingsBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/workload-security/settings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setOrgSettingsBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrgWorkloadScanSettingsResponse update(
            final UUID organizationId,
            final SetOrgSettingsBody setOrgSettingsBody,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, setOrgSettingsBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrgWorkloadScanSettingsResponse> exchangeUpdate(
            final UUID organizationId,
            final SetOrgSettingsBody setOrgSettingsBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(setOrgSettingsBody, "body");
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
                        .addPathSegments("workload-security/settings")
                        .build();
        return client.call("PUT", url)
                .json(setOrgSettingsBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "500")
                .options(requestOptions)
                .returning(OrgWorkloadScanSettingsResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/settings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OrgWorkloadScanSettingsResponse> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/settings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrgWorkloadScanSettingsResponse> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return WorkloadSecuritySettings.this
                    .exchangeList(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/workload-security/settings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setOrgSettingsBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<OrgWorkloadScanSettingsResponse> update(
                final UUID organizationId, final SetOrgSettingsBody setOrgSettingsBody) {
            return update(organizationId, setOrgSettingsBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/workload-security/settings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setOrgSettingsBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrgWorkloadScanSettingsResponse> update(
                final UUID organizationId,
                final SetOrgSettingsBody setOrgSettingsBody,
                final RequestOptions requestOptions) {
            return WorkloadSecuritySettings.this
                    .exchangeUpdate(organizationId, setOrgSettingsBody, requestOptions)
                    .sendRaw();
        }
    }
}
