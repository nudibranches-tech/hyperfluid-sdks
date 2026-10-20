// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.DataDockSecuritySettingsResponse;
import cloud.hyperfluid.models.OrgSecuritySettingsResponse;
import cloud.hyperfluid.models.UpdateDataDockSecuritySettingsBody;
import cloud.hyperfluid.models.UpdateOrgSecuritySettingsBody;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code security.settings} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class SecuritySettings {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SecuritySettings(HyperfluidHttpClient client) {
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
     * Get datadock security settings.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body
     */
    public DataDockSecuritySettingsResponse getDataDockSecuritySettingsHandler(
            final UUID dataDockId) {
        return getDataDockSecuritySettingsHandler(dataDockId, RequestOptions.none());
    }

    /**
     * Get datadock security settings.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DataDockSecuritySettingsResponse getDataDockSecuritySettingsHandler(
            final UUID dataDockId, final RequestOptions requestOptions) {
        return exchangeGetDataDockSecuritySettingsHandler(dataDockId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DataDockSecuritySettingsResponse>
            exchangeGetDataDockSecuritySettingsHandler(
                    final UUID dataDockId, final RequestOptions requestOptions) {
        Objects.requireNonNull(dataDockId, "data_dock_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_dock_id",
                                        Utils.encodePathParam(
                                                "data_dock_id", dataDockId, "simple", false)))
                        .addPathSegments("security/settings")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(DataDockSecuritySettingsResponse.class);
    }

    /**
     * Update datadock security settings.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param updateDataDockSecuritySettingsBody the request body
     * @return the response body
     */
    public DataDockSecuritySettingsResponse updateDataDockSecuritySettingsHandler(
            final UUID dataDockId,
            final UpdateDataDockSecuritySettingsBody updateDataDockSecuritySettingsBody) {
        return updateDataDockSecuritySettingsHandler(
                dataDockId, updateDataDockSecuritySettingsBody, RequestOptions.none());
    }

    /**
     * Update datadock security settings.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param updateDataDockSecuritySettingsBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DataDockSecuritySettingsResponse updateDataDockSecuritySettingsHandler(
            final UUID dataDockId,
            final UpdateDataDockSecuritySettingsBody updateDataDockSecuritySettingsBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateDataDockSecuritySettingsHandler(
                        dataDockId, updateDataDockSecuritySettingsBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<DataDockSecuritySettingsResponse>
            exchangeUpdateDataDockSecuritySettingsHandler(
                    final UUID dataDockId,
                    final UpdateDataDockSecuritySettingsBody updateDataDockSecuritySettingsBody,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(dataDockId, "data_dock_id");
        Objects.requireNonNull(updateDataDockSecuritySettingsBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_dock_id",
                                        Utils.encodePathParam(
                                                "data_dock_id", dataDockId, "simple", false)))
                        .addPathSegments("security/settings")
                        .build();
        return client.call("PUT", url)
                .json(updateDataDockSecuritySettingsBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(DataDockSecuritySettingsResponse.class);
    }

    /**
     * Get organization security settings.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public OrgSecuritySettingsResponse getOrgSecuritySettingsHandler(final UUID organizationId) {
        return getOrgSecuritySettingsHandler(organizationId, RequestOptions.none());
    }

    /**
     * Get organization security settings.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrgSecuritySettingsResponse getOrgSecuritySettingsHandler(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeGetOrgSecuritySettingsHandler(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrgSecuritySettingsResponse>
            exchangeGetOrgSecuritySettingsHandler(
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
                        .addPathSegments("security/settings")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(OrgSecuritySettingsResponse.class);
    }

    /**
     * Update organization security settings.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param updateOrgSecuritySettingsBody the request body
     * @return the response body
     */
    public OrgSecuritySettingsResponse updateOrgSecuritySettingsHandler(
            final UUID organizationId,
            final UpdateOrgSecuritySettingsBody updateOrgSecuritySettingsBody) {
        return updateOrgSecuritySettingsHandler(
                organizationId, updateOrgSecuritySettingsBody, RequestOptions.none());
    }

    /**
     * Update organization security settings.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param updateOrgSecuritySettingsBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrgSecuritySettingsResponse updateOrgSecuritySettingsHandler(
            final UUID organizationId,
            final UpdateOrgSecuritySettingsBody updateOrgSecuritySettingsBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateOrgSecuritySettingsHandler(
                        organizationId, updateOrgSecuritySettingsBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<OrgSecuritySettingsResponse>
            exchangeUpdateOrgSecuritySettingsHandler(
                    final UUID organizationId,
                    final UpdateOrgSecuritySettingsBody updateOrgSecuritySettingsBody,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(updateOrgSecuritySettingsBody, "body");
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
                        .addPathSegments("security/settings")
                        .build();
        return client.call("PUT", url)
                .json(updateOrgSecuritySettingsBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(OrgSecuritySettingsResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get datadock security settings.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<DataDockSecuritySettingsResponse> getDataDockSecuritySettingsHandler(
                final UUID dataDockId) {
            return getDataDockSecuritySettingsHandler(dataDockId, RequestOptions.none());
        }

        /**
         * Get datadock security settings.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DataDockSecuritySettingsResponse> getDataDockSecuritySettingsHandler(
                final UUID dataDockId, final RequestOptions requestOptions) {
            return SecuritySettings.this
                    .exchangeGetDataDockSecuritySettingsHandler(dataDockId, requestOptions)
                    .sendRaw();
        }

        /**
         * Update datadock security settings.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param updateDataDockSecuritySettingsBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<DataDockSecuritySettingsResponse> updateDataDockSecuritySettingsHandler(
                final UUID dataDockId,
                final UpdateDataDockSecuritySettingsBody updateDataDockSecuritySettingsBody) {
            return updateDataDockSecuritySettingsHandler(
                    dataDockId, updateDataDockSecuritySettingsBody, RequestOptions.none());
        }

        /**
         * Update datadock security settings.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param updateDataDockSecuritySettingsBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DataDockSecuritySettingsResponse> updateDataDockSecuritySettingsHandler(
                final UUID dataDockId,
                final UpdateDataDockSecuritySettingsBody updateDataDockSecuritySettingsBody,
                final RequestOptions requestOptions) {
            return SecuritySettings.this
                    .exchangeUpdateDataDockSecuritySettingsHandler(
                            dataDockId, updateDataDockSecuritySettingsBody, requestOptions)
                    .sendRaw();
        }

        /**
         * Get organization security settings.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OrgSecuritySettingsResponse> getOrgSecuritySettingsHandler(
                final UUID organizationId) {
            return getOrgSecuritySettingsHandler(organizationId, RequestOptions.none());
        }

        /**
         * Get organization security settings.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrgSecuritySettingsResponse> getOrgSecuritySettingsHandler(
                final UUID organizationId, final RequestOptions requestOptions) {
            return SecuritySettings.this
                    .exchangeGetOrgSecuritySettingsHandler(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * Update organization security settings.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param updateOrgSecuritySettingsBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<OrgSecuritySettingsResponse> updateOrgSecuritySettingsHandler(
                final UUID organizationId,
                final UpdateOrgSecuritySettingsBody updateOrgSecuritySettingsBody) {
            return updateOrgSecuritySettingsHandler(
                    organizationId, updateOrgSecuritySettingsBody, RequestOptions.none());
        }

        /**
         * Update organization security settings.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param updateOrgSecuritySettingsBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrgSecuritySettingsResponse> updateOrgSecuritySettingsHandler(
                final UUID organizationId,
                final UpdateOrgSecuritySettingsBody updateOrgSecuritySettingsBody,
                final RequestOptions requestOptions) {
            return SecuritySettings.this
                    .exchangeUpdateOrgSecuritySettingsHandler(
                            organizationId, updateOrgSecuritySettingsBody, requestOptions)
                    .sendRaw();
        }
    }
}
