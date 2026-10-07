// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.HarborStorageBindingView;
import cloud.hyperfluid.models.OrgStorageView;
import cloud.hyperfluid.models.PatchHarborStorageBindingRequest;
import cloud.hyperfluid.models.PatchOrgStorageRequest;
import cloud.hyperfluid.models.StorageZoneView;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code org_storage} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class OrgStorageAsync {
    private final OrgStorage sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public OrgStorageAsync(OrgStorage sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/storage}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<OrgStorageView> retrieveOrganizationStorage(
            final UUID organizationId) {
        return retrieveOrganizationStorage(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrgStorageView> retrieveOrganizationStorage(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationStorage(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/storage}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param patchOrgStorageRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<OrgStorageView> updateOrganizationStorage(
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
     * @return the response body, once received
     */
    public CompletableFuture<OrgStorageView> updateOrganizationStorage(
            final UUID organizationId,
            final PatchOrgStorageRequest patchOrgStorageRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationStorage(
                        organizationId, patchOrgStorageRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage/harbors}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<HarborStorageBindingView>> listOrganizationStorageHarbors(
            final UUID organizationId) {
        return listOrganizationStorageHarbors(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage/harbors}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<HarborStorageBindingView>> listOrganizationStorageHarbors(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationStorageHarbors(organizationId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborSlug the {@code harbor_slug} path parameter
     * @param patchHarborStorageBindingRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<HarborStorageBindingView> updateOrganizationStorageHarbor(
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
     * @return the response body, once received
     */
    public CompletableFuture<HarborStorageBindingView> updateOrganizationStorageHarbor(
            final UUID organizationId,
            final String harborSlug,
            final PatchHarborStorageBindingRequest patchHarborStorageBindingRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationStorageHarbor(
                        organizationId,
                        harborSlug,
                        patchHarborStorageBindingRequest,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage/zones}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<StorageZoneView>> listOrganizationStorageZones(
            final UUID organizationId) {
        return listOrganizationStorageZones(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage/zones}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<StorageZoneView>> listOrganizationStorageZones(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationStorageZones(organizationId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/storage/zones/{zone_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param zoneId the {@code zone_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<OrgStorageView> enableZone(
            final UUID organizationId, final String zoneId) {
        return enableZone(organizationId, zoneId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/storage/zones/{zone_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param zoneId the {@code zone_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrgStorageView> enableZone(
            final UUID organizationId, final String zoneId, final RequestOptions requestOptions) {
        return sync.exchangeEnableZone(organizationId, zoneId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgStorageView>> retrieveOrganizationStorage(
                final UUID organizationId) {
            return retrieveOrganizationStorage(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgStorageView>> retrieveOrganizationStorage(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationStorage(organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/storage}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param patchOrgStorageRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgStorageView>> updateOrganizationStorage(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgStorageView>> updateOrganizationStorage(
                final UUID organizationId,
                final PatchOrgStorageRequest patchOrgStorageRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationStorage(
                            organizationId, patchOrgStorageRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage/harbors}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<HarborStorageBindingView>>>
                listOrganizationStorageHarbors(final UUID organizationId) {
            return listOrganizationStorageHarbors(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage/harbors}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<HarborStorageBindingView>>>
                listOrganizationStorageHarbors(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationStorageHarbors(organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborSlug the {@code harbor_slug} path parameter
         * @param patchHarborStorageBindingRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HarborStorageBindingView>>
                updateOrganizationStorageHarbor(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HarborStorageBindingView>>
                updateOrganizationStorageHarbor(
                        final UUID organizationId,
                        final String harborSlug,
                        final PatchHarborStorageBindingRequest patchHarborStorageBindingRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationStorageHarbor(
                            organizationId,
                            harborSlug,
                            patchHarborStorageBindingRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage/zones}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<StorageZoneView>>> listOrganizationStorageZones(
                final UUID organizationId) {
            return listOrganizationStorageZones(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage/zones}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<StorageZoneView>>> listOrganizationStorageZones(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationStorageZones(organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/storage/zones/{zone_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param zoneId the {@code zone_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgStorageView>> enableZone(
                final UUID organizationId, final String zoneId) {
            return enableZone(organizationId, zoneId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/storage/zones/{zone_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param zoneId the {@code zone_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgStorageView>> enableZone(
                final UUID organizationId,
                final String zoneId,
                final RequestOptions requestOptions) {
            return sync.exchangeEnableZone(organizationId, zoneId, requestOptions).sendRawAsync();
        }
    }
}
