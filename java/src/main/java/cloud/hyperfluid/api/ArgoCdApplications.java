// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ArgocdApplicationDetail;
import cloud.hyperfluid.models.ArgocdApplicationListResponse;
import cloud.hyperfluid.models.ArgocdLiveDiffResponse;
import cloud.hyperfluid.models.ArgocdPauseRequest;
import cloud.hyperfluid.models.ArgocdRefreshRequest;
import cloud.hyperfluid.models.ArgocdResumeRequest;
import cloud.hyperfluid.models.ArgocdSyncRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code argo_cd.applications} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class ArgoCdApplications {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final ArgoCdApplicationsRevisions revisions;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ArgoCdApplications(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.revisions = new ArgoCdApplicationsRevisions(client);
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
    public ArgoCdApplicationsRevisions revisions() {
        return revisions;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public ArgocdApplicationListResponse list(final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ArgocdApplicationListResponse list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ArgocdApplicationListResponse> exchangeList(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("argocd/applications")
                        .build();
        return client.call("GET", url)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "429",
                        "502",
                        "503")
                .options(requestOptions)
                .returning(ArgocdApplicationListResponse.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @return the response body
     */
    public ArgocdApplicationDetail retrieve(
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
     * @return the response body
     */
    public ArgocdApplicationDetail retrieve(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, app, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ArgocdApplicationDetail> exchangeRetrieve(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(app, "app");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("argocd/applications")
                        .addPathSegment(Utils.pathSegment("app", app))
                        .build();
        return client.call("GET", url)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "429",
                        "502",
                        "503")
                .options(requestOptions)
                .returning(ArgocdApplicationDetail.class);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     */
    public void delete(final UUID organizationId, final UUID harborId, final String app) {
        delete(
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
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgoCdApplicationsDeleteOptions options) {
        delete(organizationId, harborId, app, options, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final RequestOptions requestOptions) {
        delete(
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
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgoCdApplicationsDeleteOptions options,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, harborId, app, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgoCdApplicationsDeleteOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(app, "app");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("argocd/applications")
                        .addPathSegment(Utils.pathSegment("app", app));
        Boolean value1 = options.cascade().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("cascade", Utils.serializeQueryParam(value1));
        }
        return client.call("DELETE", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "429",
                        "502",
                        "503")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/diff}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @return the response body
     */
    public ArgocdLiveDiffResponse retrieveDiff(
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
     * @return the response body
     */
    public ArgocdLiveDiffResponse retrieveDiff(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final RequestOptions requestOptions) {
        return exchangeRetrieveDiff(organizationId, harborId, app, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ArgocdLiveDiffResponse> exchangeRetrieveDiff(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(app, "app");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("argocd/applications")
                        .addPathSegment(Utils.pathSegment("app", app))
                        .addPathSegments("diff")
                        .build();
        return client.call("GET", url)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "429",
                        "502",
                        "503")
                .options(requestOptions)
                .returning(ArgocdLiveDiffResponse.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/pause}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param argocdPauseRequest the request body
     * @return the response body
     */
    public ArgocdApplicationDetail pause(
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
     * @return the response body
     */
    public ArgocdApplicationDetail pause(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgocdPauseRequest argocdPauseRequest,
            final RequestOptions requestOptions) {
        return exchangePause(organizationId, harborId, app, argocdPauseRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ArgocdApplicationDetail> exchangePause(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgocdPauseRequest argocdPauseRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(app, "app");
        Objects.requireNonNull(argocdPauseRequest, "body");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("argocd/applications")
                        .addPathSegment(Utils.pathSegment("app", app))
                        .addPathSegments("pause")
                        .build();
        return client.call("POST", url)
                .json(argocdPauseRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "429",
                        "502",
                        "503")
                .options(requestOptions)
                .returning(ArgocdApplicationDetail.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/refresh}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param argocdRefreshRequest the request body
     */
    public void refresh(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgocdRefreshRequest argocdRefreshRequest) {
        refresh(organizationId, harborId, app, argocdRefreshRequest, RequestOptions.none());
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
     */
    public void refresh(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgocdRefreshRequest argocdRefreshRequest,
            final RequestOptions requestOptions) {
        exchangeRefresh(organizationId, harborId, app, argocdRefreshRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeRefresh(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgocdRefreshRequest argocdRefreshRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(app, "app");
        Objects.requireNonNull(argocdRefreshRequest, "body");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("argocd/applications")
                        .addPathSegment(Utils.pathSegment("app", app))
                        .addPathSegments("refresh")
                        .build();
        return client.call("POST", url)
                .json(argocdRefreshRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "429",
                        "502",
                        "503")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/resume}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param argocdResumeRequest the request body
     * @return the response body
     */
    public ArgocdApplicationDetail resume(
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
     * @return the response body
     */
    public ArgocdApplicationDetail resume(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgocdResumeRequest argocdResumeRequest,
            final RequestOptions requestOptions) {
        return exchangeResume(organizationId, harborId, app, argocdResumeRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ArgocdApplicationDetail> exchangeResume(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgocdResumeRequest argocdResumeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(app, "app");
        Objects.requireNonNull(argocdResumeRequest, "body");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("argocd/applications")
                        .addPathSegment(Utils.pathSegment("app", app))
                        .addPathSegments("resume")
                        .build();
        return client.call("POST", url)
                .json(argocdResumeRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "429",
                        "502",
                        "503")
                .options(requestOptions)
                .returning(ArgocdApplicationDetail.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/sync}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param argocdSyncRequest the request body
     * @return the response body
     */
    public ArgocdApplicationDetail sync(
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
     * @return the response body
     */
    public ArgocdApplicationDetail sync(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgocdSyncRequest argocdSyncRequest,
            final RequestOptions requestOptions) {
        return exchangeSync(organizationId, harborId, app, argocdSyncRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ArgocdApplicationDetail> exchangeSync(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgocdSyncRequest argocdSyncRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(app, "app");
        Objects.requireNonNull(argocdSyncRequest, "body");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("argocd/applications")
                        .addPathSegment(Utils.pathSegment("app", app))
                        .addPathSegments("sync")
                        .build();
        return client.call("POST", url)
                .json(argocdSyncRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "429",
                        "502",
                        "503")
                .options(requestOptions)
                .returning(ArgocdApplicationDetail.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code revisions} operations.
         *
         * @return the operations
         */
        public ArgoCdApplicationsRevisions.WithRawResponse revisions() {
            return ArgoCdApplications.this.revisions.withRawResponse();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdApplicationListResponse> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdApplicationListResponse> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return ArgoCdApplications.this
                    .exchangeList(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdApplicationDetail> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdApplicationDetail> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final RequestOptions requestOptions) {
            return ArgoCdApplications.this
                    .exchangeRetrieve(organizationId, harborId, app, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final ArgoCdApplicationsDeleteOptions options,
                final RequestOptions requestOptions) {
            return ArgoCdApplications.this
                    .exchangeDelete(organizationId, harborId, app, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/diff}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdLiveDiffResponse> retrieveDiff(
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
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdLiveDiffResponse> retrieveDiff(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final RequestOptions requestOptions) {
            return ArgoCdApplications.this
                    .exchangeRetrieveDiff(organizationId, harborId, app, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/pause}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @param argocdPauseRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdApplicationDetail> pause(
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
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdApplicationDetail> pause(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final ArgocdPauseRequest argocdPauseRequest,
                final RequestOptions requestOptions) {
            return ArgoCdApplications.this
                    .exchangePause(
                            organizationId, harborId, app, argocdPauseRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/refresh}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @param argocdRefreshRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> refresh(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> refresh(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final ArgocdRefreshRequest argocdRefreshRequest,
                final RequestOptions requestOptions) {
            return ArgoCdApplications.this
                    .exchangeRefresh(
                            organizationId, harborId, app, argocdRefreshRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/resume}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @param argocdResumeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdApplicationDetail> resume(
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
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdApplicationDetail> resume(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final ArgocdResumeRequest argocdResumeRequest,
                final RequestOptions requestOptions) {
            return ArgoCdApplications.this
                    .exchangeResume(
                            organizationId, harborId, app, argocdResumeRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/sync}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @param argocdSyncRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdApplicationDetail> sync(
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
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdApplicationDetail> sync(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final ArgocdSyncRequest argocdSyncRequest,
                final RequestOptions requestOptions) {
            return ArgoCdApplications.this
                    .exchangeSync(organizationId, harborId, app, argocdSyncRequest, requestOptions)
                    .sendRaw();
        }
    }
}
