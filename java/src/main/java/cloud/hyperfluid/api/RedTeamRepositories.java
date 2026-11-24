// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.RedTeamRepositoryResponse;
import cloud.hyperfluid.models.RedTeamRepositoryTrendResponse;
import cloud.hyperfluid.models.RegisterRedTeamRepositoryRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code red_team.repositories} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class RedTeamRepositories {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public RedTeamRepositories(HyperfluidHttpClient client) {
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
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<RedTeamRepositoryResponse> list(final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<RedTeamRepositoryResponse> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<RedTeamRepositoryResponse>> exchangeList(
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
                        .addPathSegments("red-team/repositories")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<RedTeamRepositoryResponse>>() {});
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param registerRedTeamRepositoryRequest the request body
     * @return the response body
     */
    public RedTeamRepositoryResponse create(
            final UUID organizationId,
            final UUID harborId,
            final RegisterRedTeamRepositoryRequest registerRedTeamRepositoryRequest) {
        return create(
                organizationId, harborId, registerRedTeamRepositoryRequest, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param registerRedTeamRepositoryRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RedTeamRepositoryResponse create(
            final UUID organizationId,
            final UUID harborId,
            final RegisterRedTeamRepositoryRequest registerRedTeamRepositoryRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(
                        organizationId, harborId, registerRedTeamRepositoryRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<RedTeamRepositoryResponse> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final RegisterRedTeamRepositoryRequest registerRedTeamRepositoryRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(registerRedTeamRepositoryRequest, "body");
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
                        .addPathSegments("red-team/repositories")
                        .build();
        return client.call("POST", url)
                .json(registerRedTeamRepositoryRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409")
                .options(requestOptions)
                .returning(RedTeamRepositoryResponse.class);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}}.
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
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}}.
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
                        .addPathSegments("red-team/repositories")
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
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}/trend}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param repositoryId the {@code repository_id} path parameter
     * @return the response body
     */
    public RedTeamRepositoryTrendResponse retrieveTrend(
            final UUID organizationId, final UUID harborId, final UUID repositoryId) {
        return retrieveTrend(
                organizationId,
                harborId,
                repositoryId,
                RedTeamRepositoriesRetrieveTrendOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}/trend}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param repositoryId the {@code repository_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public RedTeamRepositoryTrendResponse retrieveTrend(
            final UUID organizationId,
            final UUID harborId,
            final UUID repositoryId,
            final RedTeamRepositoriesRetrieveTrendOptions options) {
        return retrieveTrend(
                organizationId, harborId, repositoryId, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}/trend}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param repositoryId the {@code repository_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RedTeamRepositoryTrendResponse retrieveTrend(
            final UUID organizationId,
            final UUID harborId,
            final UUID repositoryId,
            final RequestOptions requestOptions) {
        return retrieveTrend(
                organizationId,
                harborId,
                repositoryId,
                RedTeamRepositoriesRetrieveTrendOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}/trend}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param repositoryId the {@code repository_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RedTeamRepositoryTrendResponse retrieveTrend(
            final UUID organizationId,
            final UUID harborId,
            final UUID repositoryId,
            final RedTeamRepositoriesRetrieveTrendOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveTrend(
                        organizationId, harborId, repositoryId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<RedTeamRepositoryTrendResponse> exchangeRetrieveTrend(
            final UUID organizationId,
            final UUID harborId,
            final UUID repositoryId,
            final RedTeamRepositoriesRetrieveTrendOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(repositoryId, "repository_id");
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
                        .addPathSegments("red-team/repositories")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "repository_id",
                                        Utils.encodePathParam(
                                                "repository_id", repositoryId, "simple", false)))
                        .addPathSegments("trend");
        Integer value1 = options.limit().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(RedTeamRepositoryTrendResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<RedTeamRepositoryResponse>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<RedTeamRepositoryResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return RedTeamRepositories.this
                    .exchangeList(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param registerRedTeamRepositoryRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamRepositoryResponse> create(
                final UUID organizationId,
                final UUID harborId,
                final RegisterRedTeamRepositoryRequest registerRedTeamRepositoryRequest) {
            return create(
                    organizationId,
                    harborId,
                    registerRedTeamRepositoryRequest,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param registerRedTeamRepositoryRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamRepositoryResponse> create(
                final UUID organizationId,
                final UUID harborId,
                final RegisterRedTeamRepositoryRequest registerRedTeamRepositoryRequest,
                final RequestOptions requestOptions) {
            return RedTeamRepositories.this
                    .exchangeCreate(
                            organizationId,
                            harborId,
                            registerRedTeamRepositoryRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}}.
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
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}}.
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
            return RedTeamRepositories.this
                    .exchangeDelete(organizationId, harborId, repositoryId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}/trend}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param repositoryId the {@code repository_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamRepositoryTrendResponse> retrieveTrend(
                final UUID organizationId, final UUID harborId, final UUID repositoryId) {
            return retrieveTrend(
                    organizationId,
                    harborId,
                    repositoryId,
                    RedTeamRepositoriesRetrieveTrendOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}/trend}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param repositoryId the {@code repository_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamRepositoryTrendResponse> retrieveTrend(
                final UUID organizationId,
                final UUID harborId,
                final UUID repositoryId,
                final RedTeamRepositoriesRetrieveTrendOptions options) {
            return retrieveTrend(
                    organizationId, harborId, repositoryId, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}/trend}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param repositoryId the {@code repository_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamRepositoryTrendResponse> retrieveTrend(
                final UUID organizationId,
                final UUID harborId,
                final UUID repositoryId,
                final RequestOptions requestOptions) {
            return retrieveTrend(
                    organizationId,
                    harborId,
                    repositoryId,
                    RedTeamRepositoriesRetrieveTrendOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}/trend}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param repositoryId the {@code repository_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamRepositoryTrendResponse> retrieveTrend(
                final UUID organizationId,
                final UUID harborId,
                final UUID repositoryId,
                final RedTeamRepositoriesRetrieveTrendOptions options,
                final RequestOptions requestOptions) {
            return RedTeamRepositories.this
                    .exchangeRetrieveTrend(
                            organizationId, harborId, repositoryId, options, requestOptions)
                    .sendRaw();
        }
    }
}
