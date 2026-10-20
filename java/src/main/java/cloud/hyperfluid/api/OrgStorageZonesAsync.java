// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.OrgStorageView;
import cloud.hyperfluid.models.StorageZoneView;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code org_storage.zones} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class OrgStorageZonesAsync {
    private final OrgStorageZones sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public OrgStorageZonesAsync(OrgStorageZones sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/storage/zones}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<StorageZoneView>> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage/zones}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<StorageZoneView>> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/storage/zones/{zone_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param zoneId the {@code zone_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<OrgStorageView> enable(
            final UUID organizationId, final String zoneId) {
        return enable(organizationId, zoneId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/storage/zones/{zone_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param zoneId the {@code zone_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrgStorageView> enable(
            final UUID organizationId, final String zoneId, final RequestOptions requestOptions) {
        return sync.exchangeEnable(organizationId, zoneId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage/zones}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<StorageZoneView>>> list(
                final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage/zones}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<StorageZoneView>>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/storage/zones/{zone_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param zoneId the {@code zone_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgStorageView>> enable(
                final UUID organizationId, final String zoneId) {
            return enable(organizationId, zoneId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/storage/zones/{zone_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param zoneId the {@code zone_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgStorageView>> enable(
                final UUID organizationId,
                final String zoneId,
                final RequestOptions requestOptions) {
            return sync.exchangeEnable(organizationId, zoneId, requestOptions).sendRawAsync();
        }
    }
}
