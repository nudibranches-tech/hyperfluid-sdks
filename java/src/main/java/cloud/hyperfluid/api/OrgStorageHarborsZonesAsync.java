// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.HarborStorageBindingView;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code org_storage.harbors.zones} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class OrgStorageHarborsZonesAsync {
    private final OrgStorageHarborsZones sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public OrgStorageHarborsZonesAsync(OrgStorageHarborsZones sync) {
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
     * {@code POST
     * /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborSlug the {@code harbor_slug} path parameter
     * @param zoneId the {@code zone_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<HarborStorageBindingView> enableStorage(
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
     * @return the response body, once received
     */
    public CompletableFuture<HarborStorageBindingView> enableStorage(
            final UUID organizationId,
            final String harborSlug,
            final String zoneId,
            final RequestOptions requestOptions) {
        return sync.exchangeEnableStorage(organizationId, harborSlug, zoneId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborSlug the {@code harbor_slug} path parameter
     * @param zoneId the {@code zone_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> disableStorage(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> disableStorage(
            final UUID organizationId,
            final String harborSlug,
            final String zoneId,
            final RequestOptions requestOptions) {
        return sync.exchangeDisableStorage(organizationId, harborSlug, zoneId, requestOptions)
                .sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HarborStorageBindingView>> enableStorage(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HarborStorageBindingView>> enableStorage(
                final UUID organizationId,
                final String harborSlug,
                final String zoneId,
                final RequestOptions requestOptions) {
            return sync.exchangeEnableStorage(organizationId, harborSlug, zoneId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborSlug the {@code harbor_slug} path parameter
         * @param zoneId the {@code zone_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> disableStorage(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> disableStorage(
                final UUID organizationId,
                final String harborSlug,
                final String zoneId,
                final RequestOptions requestOptions) {
            return sync.exchangeDisableStorage(organizationId, harborSlug, zoneId, requestOptions)
                    .sendRawAsync();
        }
    }
}
