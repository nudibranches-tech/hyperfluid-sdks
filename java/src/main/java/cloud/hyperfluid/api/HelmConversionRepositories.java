// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.HelmConversionPullRequestsRequest;
import cloud.hyperfluid.models.HelmConversionRepositoryResponse;
import cloud.hyperfluid.models.RegisterHelmConversionRepositoryRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code helm_conversion.repositories} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class HelmConversionRepositories {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public HelmConversionRepositories(HyperfluidHttpClient client) {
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
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<HelmConversionRepositoryResponse> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<HelmConversionRepositoryResponse> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<HelmConversionRepositoryResponse>> exchangeList(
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
                        .addPathSegments("helm-conversion/repositories")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<HelmConversionRepositoryResponse>>() {});
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param registerHelmConversionRepositoryRequest the request body
     * @return the response body
     */
    public HelmConversionRepositoryResponse create(
            final UUID organizationId,
            final UUID harborId,
            final RegisterHelmConversionRepositoryRequest registerHelmConversionRepositoryRequest) {
        return create(
                organizationId,
                harborId,
                registerHelmConversionRepositoryRequest,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param registerHelmConversionRepositoryRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public HelmConversionRepositoryResponse create(
            final UUID organizationId,
            final UUID harborId,
            final RegisterHelmConversionRepositoryRequest registerHelmConversionRepositoryRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(
                        organizationId,
                        harborId,
                        registerHelmConversionRepositoryRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<HelmConversionRepositoryResponse> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final RegisterHelmConversionRepositoryRequest registerHelmConversionRepositoryRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(registerHelmConversionRepositoryRequest, "body");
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
                        .addPathSegments("helm-conversion/repositories")
                        .build();
        return client.call("POST", url)
                .json(registerHelmConversionRepositoryRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409")
                .options(requestOptions)
                .returning(HelmConversionRepositoryResponse.class);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param repositoryId the {@code repository_id} path parameter
     */
    public void delete(final UUID organizationId, final UUID harborId, final UUID repositoryId) {
        delete(organizationId, harborId, repositoryId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param repositoryId the {@code repository_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final UUID repositoryId,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, harborId, repositoryId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID harborId,
            final UUID repositoryId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(repositoryId, "repository_id");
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
                        .addPathSegments("helm-conversion/repositories")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "repository_id",
                                        Utils.encodePathParam(
                                                "repository_id", repositoryId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}/pull-requests}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param repositoryId the {@code repository_id} path parameter
     * @param helmConversionPullRequestsRequest the request body
     * @return the response body
     */
    public HelmConversionRepositoryResponse updatePullRequests(
            final UUID organizationId,
            final UUID harborId,
            final UUID repositoryId,
            final HelmConversionPullRequestsRequest helmConversionPullRequestsRequest) {
        return updatePullRequests(
                organizationId,
                harborId,
                repositoryId,
                helmConversionPullRequestsRequest,
                RequestOptions.none());
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}/pull-requests}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param repositoryId the {@code repository_id} path parameter
     * @param helmConversionPullRequestsRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public HelmConversionRepositoryResponse updatePullRequests(
            final UUID organizationId,
            final UUID harborId,
            final UUID repositoryId,
            final HelmConversionPullRequestsRequest helmConversionPullRequestsRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdatePullRequests(
                        organizationId,
                        harborId,
                        repositoryId,
                        helmConversionPullRequestsRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<HelmConversionRepositoryResponse> exchangeUpdatePullRequests(
            final UUID organizationId,
            final UUID harborId,
            final UUID repositoryId,
            final HelmConversionPullRequestsRequest helmConversionPullRequestsRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(repositoryId, "repository_id");
        Objects.requireNonNull(helmConversionPullRequestsRequest, "body");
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
                        .addPathSegments("helm-conversion/repositories")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "repository_id",
                                        Utils.encodePathParam(
                                                "repository_id", repositoryId, "simple", false)))
                        .addPathSegments("pull-requests")
                        .build();
        return client.call("PUT", url)
                .json(helmConversionPullRequestsRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(HelmConversionRepositoryResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<HelmConversionRepositoryResponse>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<HelmConversionRepositoryResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return HelmConversionRepositories.this
                    .exchangeList(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param registerHelmConversionRepositoryRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<HelmConversionRepositoryResponse> create(
                final UUID organizationId,
                final UUID harborId,
                final RegisterHelmConversionRepositoryRequest
                        registerHelmConversionRepositoryRequest) {
            return create(
                    organizationId,
                    harborId,
                    registerHelmConversionRepositoryRequest,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param registerHelmConversionRepositoryRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<HelmConversionRepositoryResponse> create(
                final UUID organizationId,
                final UUID harborId,
                final RegisterHelmConversionRepositoryRequest
                        registerHelmConversionRepositoryRequest,
                final RequestOptions requestOptions) {
            return HelmConversionRepositories.this
                    .exchangeCreate(
                            organizationId,
                            harborId,
                            registerHelmConversionRepositoryRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param repositoryId the {@code repository_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId, final UUID harborId, final UUID repositoryId) {
            return delete(organizationId, harborId, repositoryId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param repositoryId the {@code repository_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final UUID repositoryId,
                final RequestOptions requestOptions) {
            return HelmConversionRepositories.this
                    .exchangeDelete(organizationId, harborId, repositoryId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}/pull-requests}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param repositoryId the {@code repository_id} path parameter
         * @param helmConversionPullRequestsRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<HelmConversionRepositoryResponse> updatePullRequests(
                final UUID organizationId,
                final UUID harborId,
                final UUID repositoryId,
                final HelmConversionPullRequestsRequest helmConversionPullRequestsRequest) {
            return updatePullRequests(
                    organizationId,
                    harborId,
                    repositoryId,
                    helmConversionPullRequestsRequest,
                    RequestOptions.none());
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}/pull-requests}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param repositoryId the {@code repository_id} path parameter
         * @param helmConversionPullRequestsRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<HelmConversionRepositoryResponse> updatePullRequests(
                final UUID organizationId,
                final UUID harborId,
                final UUID repositoryId,
                final HelmConversionPullRequestsRequest helmConversionPullRequestsRequest,
                final RequestOptions requestOptions) {
            return HelmConversionRepositories.this
                    .exchangeUpdatePullRequests(
                            organizationId,
                            harborId,
                            repositoryId,
                            helmConversionPullRequestsRequest,
                            requestOptions)
                    .sendRaw();
        }
    }
}
