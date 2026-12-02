// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ArgocdApplicationDetail;
import cloud.hyperfluid.models.ArgocdChangeRevisionRequest;
import cloud.hyperfluid.models.ArgocdRevisionOptionsResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code argo_cd.applications.revisions} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class ArgoCdApplicationsRevisions {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ArgoCdApplicationsRevisions(HyperfluidHttpClient client) {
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
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revision}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @param argocdChangeRevisionRequest the request body
     * @return the response body
     */
    public ArgocdApplicationDetail update(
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
     * @return the response body
     */
    public ArgocdApplicationDetail update(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgocdChangeRevisionRequest argocdChangeRevisionRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(
                        organizationId, harborId, app, argocdChangeRevisionRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ArgocdApplicationDetail> exchangeUpdate(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final ArgocdChangeRevisionRequest argocdChangeRevisionRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(app, "app");
        Objects.requireNonNull(argocdChangeRevisionRequest, "body");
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
                        .addPathSegments("revision")
                        .build();
        return client.call("PUT", url)
                .json(argocdChangeRevisionRequest)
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
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revisions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param app the {@code app} path parameter
     * @return the response body
     */
    public ArgocdRevisionOptionsResponse list(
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
     * @return the response body
     */
    public ArgocdRevisionOptionsResponse list(
            final UUID organizationId,
            final UUID harborId,
            final String app,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, app, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ArgocdRevisionOptionsResponse> exchangeList(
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
                        .addPathSegments("revisions")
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
                .returning(ArgocdRevisionOptionsResponse.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdApplicationDetail> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdApplicationDetail> update(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final ArgocdChangeRevisionRequest argocdChangeRevisionRequest,
                final RequestOptions requestOptions) {
            return ArgoCdApplicationsRevisions.this
                    .exchangeUpdate(
                            organizationId,
                            harborId,
                            app,
                            argocdChangeRevisionRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revisions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param app the {@code app} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdRevisionOptionsResponse> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdRevisionOptionsResponse> list(
                final UUID organizationId,
                final UUID harborId,
                final String app,
                final RequestOptions requestOptions) {
            return ArgoCdApplicationsRevisions.this
                    .exchangeList(organizationId, harborId, app, requestOptions)
                    .sendRaw();
        }
    }
}
