// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ArgocdApplicationDetail;
import cloud.hyperfluid.models.ArgocdChangeRevisionRequest;
import cloud.hyperfluid.models.ArgocdRevisionOptionsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code argo_cd.applications.revisions} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ArgoCdApplicationsRevisionsAsync {
    private final ArgoCdApplicationsRevisions sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ArgoCdApplicationsRevisionsAsync(ArgoCdApplicationsRevisions sync) {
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
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revision}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param argocdChangeRevisionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdApplicationDetail> update(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgocdChangeRevisionRequest argocdChangeRevisionRequest) {
        return update(
                organizationId, harborId, app, argocdChangeRevisionRequest, RequestOptions.none());
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revision}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param argocdChangeRevisionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdApplicationDetail> update(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgocdChangeRevisionRequest argocdChangeRevisionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, harborId, app, argocdChangeRevisionRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revisions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdRevisionOptionsResponse> list(
            final UUID organizationId, final UUID harborId, final String app) {
        return list(organizationId, harborId, app, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revisions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdRevisionOptionsResponse> list(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, app, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revision}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @param argocdChangeRevisionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdApplicationDetail>> update(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final ArgocdChangeRevisionRequest argocdChangeRevisionRequest) {
            return update(
                    organizationId,
                    harborId,
                    app,
                    argocdChangeRevisionRequest,
                    RequestOptions.none());
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revision}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @param argocdChangeRevisionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdApplicationDetail>> update(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final ArgocdChangeRevisionRequest argocdChangeRevisionRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId,
                            harborId,
                            app,
                            argocdChangeRevisionRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revisions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdRevisionOptionsResponse>> list(
                final UUID organizationId, final UUID harborId, final String app) {
            return list(organizationId, harborId, app, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revisions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdRevisionOptionsResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, app, requestOptions).sendRawAsync();
        }
    }
}
