// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ArgocdApplicationDetail;
import cloud.hyperfluid.models.ArgocdApplicationListResponse;
import cloud.hyperfluid.models.ArgocdLiveDiffResponse;
import cloud.hyperfluid.models.ArgocdPauseRequest;
import cloud.hyperfluid.models.ArgocdRefreshRequest;
import cloud.hyperfluid.models.ArgocdResumeRequest;
import cloud.hyperfluid.models.ArgocdSyncRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code argo_cd.applications} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ArgoCdApplicationsAsync {
    private final ArgoCdApplications sync;
    private final WithRawResponse withRawResponse;

    private final ArgoCdApplicationsRevisionsAsync revisions;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ArgoCdApplicationsAsync(ArgoCdApplications sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.revisions = new ArgoCdApplicationsRevisionsAsync(sync.revisions());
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
     * The {@code revisions} operations.
     *
     * @return the operations
     */
    public ArgoCdApplicationsRevisionsAsync revisions() {
        return revisions;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdApplicationListResponse> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdApplicationListResponse> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdApplicationDetail> retrieve(
            final UUID organizationId, final UUID harborId, final String app) {
        return retrieve(organizationId, harborId, app, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdApplicationDetail> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, app, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID harborId, final String app) {
        return delete(
                organizationId,
                harborId,
                app,
                ArgoCdApplicationsDeleteOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgoCdApplicationsDeleteOptions options) {
        return delete(organizationId, harborId, app, options, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final RequestOptions requestOptions) {
        return delete(
                organizationId,
                harborId,
                app,
                ArgoCdApplicationsDeleteOptions.none(),
                requestOptions);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgoCdApplicationsDeleteOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, harborId, app, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/diff}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdLiveDiffResponse> retrieveDiff(
            final UUID organizationId, final UUID harborId, final String app) {
        return retrieveDiff(organizationId, harborId, app, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/diff}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdLiveDiffResponse> retrieveDiff(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDiff(organizationId, harborId, app, requestOptions).sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/pause}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param argocdPauseRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdApplicationDetail> pause(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgocdPauseRequest argocdPauseRequest) {
        return pause(organizationId, harborId, app, argocdPauseRequest, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/pause}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param argocdPauseRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdApplicationDetail> pause(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgocdPauseRequest argocdPauseRequest,
            final RequestOptions requestOptions) {
        return sync.exchangePause(organizationId, harborId, app, argocdPauseRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/refresh}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param argocdRefreshRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> refresh(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgocdRefreshRequest argocdRefreshRequest) {
        return refresh(organizationId, harborId, app, argocdRefreshRequest, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/refresh}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param argocdRefreshRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> refresh(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgocdRefreshRequest argocdRefreshRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeRefresh(
                        organizationId, harborId, app, argocdRefreshRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/resume}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param argocdResumeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdApplicationDetail> resume(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgocdResumeRequest argocdResumeRequest) {
        return resume(organizationId, harborId, app, argocdResumeRequest, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/resume}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param argocdResumeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdApplicationDetail> resume(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgocdResumeRequest argocdResumeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeResume(
                        organizationId, harborId, app, argocdResumeRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/sync}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param argocdSyncRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdApplicationDetail> sync(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgocdSyncRequest argocdSyncRequest) {
        return sync(organizationId, harborId, app, argocdSyncRequest, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/sync}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param argocdSyncRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdApplicationDetail> sync(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgocdSyncRequest argocdSyncRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeSync(organizationId, harborId, app, argocdSyncRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code revisions} operations.
         *
         * @return the operations
         */
        public ArgoCdApplicationsRevisionsAsync.WithRawResponse revisions() {
            return ArgoCdApplicationsAsync.this.revisions.withRawResponse();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdApplicationListResponse>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdApplicationListResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdApplicationDetail>> retrieve(
                final UUID organizationId, final UUID harborId, final String app) {
            return retrieve(organizationId, harborId, app, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdApplicationDetail>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, app, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID harborId, final String app) {
            return delete(
                    organizationId,
                    harborId,
                    app,
                    ArgoCdApplicationsDeleteOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final ArgoCdApplicationsDeleteOptions options) {
            return delete(organizationId, harborId, app, options, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final RequestOptions requestOptions) {
            return delete(
                    organizationId,
                    harborId,
                    app,
                    ArgoCdApplicationsDeleteOptions.none(),
                    requestOptions);
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final ArgoCdApplicationsDeleteOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, harborId, app, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/diff}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdLiveDiffResponse>> retrieveDiff(
                final UUID organizationId, final UUID harborId, final String app) {
            return retrieveDiff(organizationId, harborId, app, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/diff}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdLiveDiffResponse>> retrieveDiff(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDiff(organizationId, harborId, app, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/pause}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @param argocdPauseRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdApplicationDetail>> pause(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final ArgocdPauseRequest argocdPauseRequest) {
            return pause(organizationId, harborId, app, argocdPauseRequest, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/pause}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @param argocdPauseRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdApplicationDetail>> pause(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final ArgocdPauseRequest argocdPauseRequest,
                final RequestOptions requestOptions) {
            return sync.exchangePause(
                            organizationId, harborId, app, argocdPauseRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/refresh}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @param argocdRefreshRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> refresh(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final ArgocdRefreshRequest argocdRefreshRequest) {
            return refresh(
                    organizationId, harborId, app, argocdRefreshRequest, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/refresh}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @param argocdRefreshRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> refresh(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final ArgocdRefreshRequest argocdRefreshRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeRefresh(
                            organizationId, harborId, app, argocdRefreshRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/resume}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @param argocdResumeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdApplicationDetail>> resume(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final ArgocdResumeRequest argocdResumeRequest) {
            return resume(
                    organizationId, harborId, app, argocdResumeRequest, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/resume}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @param argocdResumeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdApplicationDetail>> resume(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final ArgocdResumeRequest argocdResumeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeResume(
                            organizationId, harborId, app, argocdResumeRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/sync}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @param argocdSyncRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdApplicationDetail>> sync(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final ArgocdSyncRequest argocdSyncRequest) {
            return sync(organizationId, harborId, app, argocdSyncRequest, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/sync}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @param argocdSyncRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdApplicationDetail>> sync(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final ArgocdSyncRequest argocdSyncRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeSync(
                            organizationId, harborId, app, argocdSyncRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
