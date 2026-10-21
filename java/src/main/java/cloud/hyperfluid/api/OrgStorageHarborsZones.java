// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.HarborStorageBindingView;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code org_storage.harbors.zones} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class OrgStorageHarborsZones {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public OrgStorageHarborsZones(HyperfluidHttpClient client) {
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
     * {@code POST
     * /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborSlug the {@code harbor_slug} path parameter
     * @param zoneId the {@code zone_id} path parameter
     * @return the response body
     */
    public HarborStorageBindingView enableStorage(
            final UUID organizationId, final String harborSlug, final String zoneId) {
        return enableStorage(organizationId, harborSlug, zoneId, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborSlug the {@code harbor_slug} path parameter
     * @param zoneId the {@code zone_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public HarborStorageBindingView enableStorage(
            final UUID organizationId,
            final String harborSlug,
            final String zoneId,
            final RequestOptions requestOptions) {
        return exchangeEnableStorage(organizationId, harborSlug, zoneId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<HarborStorageBindingView> exchangeEnableStorage(
            final UUID organizationId,
            final String harborSlug,
            final String zoneId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborSlug, "harbor_slug");
        Objects.requireNonNull(zoneId, "zone_id");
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
                        .addPathSegments("storage/harbors")
                        .addPathSegment(Utils.pathSegment("harbor_slug", harborSlug))
                        .addPathSegments("zones")
                        .addPathSegment(Utils.pathSegment("zone_id", zoneId))
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "503")
                .options(requestOptions)
                .returning(HarborStorageBindingView.class);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborSlug the {@code harbor_slug} path parameter
     * @param zoneId the {@code zone_id} path parameter
     */
    public void disableStorage(
            final UUID organizationId, final String harborSlug, final String zoneId) {
        disableStorage(organizationId, harborSlug, zoneId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborSlug the {@code harbor_slug} path parameter
     * @param zoneId the {@code zone_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void disableStorage(
            final UUID organizationId,
            final String harborSlug,
            final String zoneId,
            final RequestOptions requestOptions) {
        exchangeDisableStorage(organizationId, harborSlug, zoneId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDisableStorage(
            final UUID organizationId,
            final String harborSlug,
            final String zoneId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborSlug, "harbor_slug");
        Objects.requireNonNull(zoneId, "zone_id");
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
                        .addPathSegments("storage/harbors")
                        .addPathSegment(Utils.pathSegment("harbor_slug", harborSlug))
                        .addPathSegments("zones")
                        .addPathSegment(Utils.pathSegment("zone_id", zoneId))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborSlug the {@code harbor_slug} path parameter
         * @param zoneId the {@code zone_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<HarborStorageBindingView> enableStorage(
                final UUID organizationId, final String harborSlug, final String zoneId) {
            return enableStorage(organizationId, harborSlug, zoneId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborSlug the {@code harbor_slug} path parameter
         * @param zoneId the {@code zone_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<HarborStorageBindingView> enableStorage(
                final UUID organizationId,
                final String harborSlug,
                final String zoneId,
                final RequestOptions requestOptions) {
            return OrgStorageHarborsZones.this
                    .exchangeEnableStorage(organizationId, harborSlug, zoneId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborSlug the {@code harbor_slug} path parameter
         * @param zoneId the {@code zone_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> disableStorage(
                final UUID organizationId, final String harborSlug, final String zoneId) {
            return disableStorage(organizationId, harborSlug, zoneId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborSlug the {@code harbor_slug} path parameter
         * @param zoneId the {@code zone_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> disableStorage(
                final UUID organizationId,
                final String harborSlug,
                final String zoneId,
                final RequestOptions requestOptions) {
            return OrgStorageHarborsZones.this
                    .exchangeDisableStorage(organizationId, harborSlug, zoneId, requestOptions)
                    .sendRaw();
        }
    }
}
