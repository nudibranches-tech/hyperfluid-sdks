// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.OrgStorageView;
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

    private final OrgStorageHarborsAsync harbors;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public OrgStorageAsync(OrgStorage sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.harbors = new OrgStorageHarborsAsync(sync.harbors());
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
     * The {@code harbors} operations.
     *
     * @return the operations
     */
    public OrgStorageHarborsAsync harbors() {
        return harbors;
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

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code harbors} operations.
         *
         * @return the operations
         */
        public OrgStorageHarborsAsync.WithRawResponse harbors() {
            return OrgStorageAsync.this.harbors.withRawResponse();
        }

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
    }
}
