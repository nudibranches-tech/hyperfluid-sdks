// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.HarborStorageBindingView;
import cloud.hyperfluid.models.OrgStorageView;
import cloud.hyperfluid.models.PatchHarborStorageBindingRequest;
import cloud.hyperfluid.models.PatchOrgStorageRequest;
import cloud.hyperfluid.models.StorageZoneView;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code org_storage} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class OrgStorage {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public OrgStorage(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/storage}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public OrgStorageView retrieveOrganizationStorage(final UUID organizationId) {
        return retrieveOrganizationStorage(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrgStorageView retrieveOrganizationStorage(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationStorage(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrgStorageView> exchangeRetrieveOrganizationStorage(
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
                        .addPathSegments("storage")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(OrgStorageView.class);
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/storage}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param patchOrgStorageRequest the request body
     * @return the response body
     */
    public OrgStorageView updateOrganizationStorage(
            final UUID organizationId, final PatchOrgStorageRequest patchOrgStorageRequest) {
        return updateOrganizationStorage(
                organizationId, patchOrgStorageRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/storage}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param patchOrgStorageRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrgStorageView updateOrganizationStorage(
            final UUID organizationId,
            final PatchOrgStorageRequest patchOrgStorageRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateOrganizationStorage(
                        organizationId, patchOrgStorageRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<OrgStorageView> exchangeUpdateOrganizationStorage(
            final UUID organizationId,
            final PatchOrgStorageRequest patchOrgStorageRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(patchOrgStorageRequest, "body");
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
                        .addPathSegments("storage")
                        .build();
        return client.call("PATCH", url)
                .json(patchOrgStorageRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(OrgStorageView.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage/harbors}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<HarborStorageBindingView> listOrganizationStorageHarbors(
            final UUID organizationId) {
        return listOrganizationStorageHarbors(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage/harbors}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<HarborStorageBindingView> listOrganizationStorageHarbors(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationStorageHarbors(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<HarborStorageBindingView>>
            exchangeListOrganizationStorageHarbors(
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
                        .addPathSegments("storage/harbors")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<HarborStorageBindingView>>() {});
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborSlug the {@code harbor_slug} path parameter
     * @param patchHarborStorageBindingRequest the request body
     * @return the response body
     */
    public HarborStorageBindingView updateOrganizationStorageHarbor(
            final UUID organizationId,
            final String harborSlug,
            final PatchHarborStorageBindingRequest patchHarborStorageBindingRequest) {
        return updateOrganizationStorageHarbor(
                organizationId,
                harborSlug,
                patchHarborStorageBindingRequest,
                RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborSlug the {@code harbor_slug} path parameter
     * @param patchHarborStorageBindingRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public HarborStorageBindingView updateOrganizationStorageHarbor(
            final UUID organizationId,
            final String harborSlug,
            final PatchHarborStorageBindingRequest patchHarborStorageBindingRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateOrganizationStorageHarbor(
                        organizationId,
                        harborSlug,
                        patchHarborStorageBindingRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<HarborStorageBindingView> exchangeUpdateOrganizationStorageHarbor(
            final UUID organizationId,
            final String harborSlug,
            final PatchHarborStorageBindingRequest patchHarborStorageBindingRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborSlug, "harbor_slug");
        Objects.requireNonNull(patchHarborStorageBindingRequest, "body");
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
                        .build();
        return client.call("PATCH", url)
                .json(patchHarborStorageBindingRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(HarborStorageBindingView.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage/zones}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<StorageZoneView> listOrganizationStorageZones(final UUID organizationId) {
        return listOrganizationStorageZones(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage/zones}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<StorageZoneView> listOrganizationStorageZones(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationStorageZones(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<StorageZoneView>> exchangeListOrganizationStorageZones(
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
                        .addPathSegments("storage/zones")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<StorageZoneView>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/storage/zones/{zone_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param zoneId the {@code zone_id} path parameter
     * @return the response body
     */
    public OrgStorageView enableZone(final UUID organizationId, final String zoneId) {
        return enableZone(organizationId, zoneId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/storage/zones/{zone_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param zoneId the {@code zone_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrgStorageView enableZone(
            final UUID organizationId, final String zoneId, final RequestOptions requestOptions) {
        return exchangeEnableZone(organizationId, zoneId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrgStorageView> exchangeEnableZone(
            final UUID organizationId, final String zoneId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("storage/zones")
                        .addPathSegment(Utils.pathSegment("zone_id", zoneId))
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(OrgStorageView.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OrgStorageView> retrieveOrganizationStorage(final UUID organizationId) {
            return retrieveOrganizationStorage(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrgStorageView> retrieveOrganizationStorage(
                final UUID organizationId, final RequestOptions requestOptions) {
            return OrgStorage.this
                    .exchangeRetrieveOrganizationStorage(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/storage}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param patchOrgStorageRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<OrgStorageView> updateOrganizationStorage(
                final UUID organizationId, final PatchOrgStorageRequest patchOrgStorageRequest) {
            return updateOrganizationStorage(
                    organizationId, patchOrgStorageRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/storage}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param patchOrgStorageRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrgStorageView> updateOrganizationStorage(
                final UUID organizationId,
                final PatchOrgStorageRequest patchOrgStorageRequest,
                final RequestOptions requestOptions) {
            return OrgStorage.this
                    .exchangeUpdateOrganizationStorage(
                            organizationId, patchOrgStorageRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage/harbors}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<HarborStorageBindingView>> listOrganizationStorageHarbors(
                final UUID organizationId) {
            return listOrganizationStorageHarbors(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage/harbors}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<HarborStorageBindingView>> listOrganizationStorageHarbors(
                final UUID organizationId, final RequestOptions requestOptions) {
            return OrgStorage.this
                    .exchangeListOrganizationStorageHarbors(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborSlug the {@code harbor_slug} path parameter
         * @param patchHarborStorageBindingRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<HarborStorageBindingView> updateOrganizationStorageHarbor(
                final UUID organizationId,
                final String harborSlug,
                final PatchHarborStorageBindingRequest patchHarborStorageBindingRequest) {
            return updateOrganizationStorageHarbor(
                    organizationId,
                    harborSlug,
                    patchHarborStorageBindingRequest,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborSlug the {@code harbor_slug} path parameter
         * @param patchHarborStorageBindingRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<HarborStorageBindingView> updateOrganizationStorageHarbor(
                final UUID organizationId,
                final String harborSlug,
                final PatchHarborStorageBindingRequest patchHarborStorageBindingRequest,
                final RequestOptions requestOptions) {
            return OrgStorage.this
                    .exchangeUpdateOrganizationStorageHarbor(
                            organizationId,
                            harborSlug,
                            patchHarborStorageBindingRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage/zones}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<StorageZoneView>> listOrganizationStorageZones(
                final UUID organizationId) {
            return listOrganizationStorageZones(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage/zones}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<StorageZoneView>> listOrganizationStorageZones(
                final UUID organizationId, final RequestOptions requestOptions) {
            return OrgStorage.this
                    .exchangeListOrganizationStorageZones(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/storage/zones/{zone_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param zoneId the {@code zone_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OrgStorageView> enableZone(
                final UUID organizationId, final String zoneId) {
            return enableZone(organizationId, zoneId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/storage/zones/{zone_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param zoneId the {@code zone_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrgStorageView> enableZone(
                final UUID organizationId,
                final String zoneId,
                final RequestOptions requestOptions) {
            return OrgStorage.this
                    .exchangeEnableZone(organizationId, zoneId, requestOptions)
                    .sendRaw();
        }
    }
}
