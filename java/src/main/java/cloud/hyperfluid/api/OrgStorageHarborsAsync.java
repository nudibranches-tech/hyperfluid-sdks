// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.HarborStorageBindingView;
import cloud.hyperfluid.models.PatchHarborStorageBindingRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code org_storage.harbors} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class OrgStorageHarborsAsync {
    private final OrgStorageHarbors sync;
    private final WithRawResponse withRawResponse;

    private final OrgStorageHarborsZonesAsync zones;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public OrgStorageHarborsAsync(OrgStorageHarbors sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.zones = new OrgStorageHarborsZonesAsync(sync.zones());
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
     * The {@code zones} operations.
     *
     * @return the operations
     */
    public OrgStorageHarborsZonesAsync zones() {
        return zones;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage/harbors}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<HarborStorageBindingView>> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage/harbors}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<HarborStorageBindingView>> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborSlug the {@code harbor_slug} path parameter
     * @param patchHarborStorageBindingRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<HarborStorageBindingView> update(
            final UUID organizationId,
            final String harborSlug,
            final PatchHarborStorageBindingRequest patchHarborStorageBindingRequest) {
        return update(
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
    public CompletableFuture<HarborStorageBindingView> update(
            final UUID organizationId,
            final String harborSlug,
            final PatchHarborStorageBindingRequest patchHarborStorageBindingRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId,
                        harborSlug,
                        patchHarborStorageBindingRequest,
                        requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code zones} operations.
         *
         * @return the operations
         */
        public OrgStorageHarborsZonesAsync.WithRawResponse zones() {
            return OrgStorageHarborsAsync.this.zones.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage/harbors}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<HarborStorageBindingView>>> list(
                final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage/harbors}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<HarborStorageBindingView>>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborSlug the {@code harbor_slug} path parameter
         * @param patchHarborStorageBindingRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HarborStorageBindingView>> update(
                final UUID organizationId,
                final String harborSlug,
                final PatchHarborStorageBindingRequest patchHarborStorageBindingRequest) {
            return update(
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
        public CompletableFuture<ApiResponse<HarborStorageBindingView>> update(
                final UUID organizationId,
                final String harborSlug,
                final PatchHarborStorageBindingRequest patchHarborStorageBindingRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId,
                            harborSlug,
                            patchHarborStorageBindingRequest,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
