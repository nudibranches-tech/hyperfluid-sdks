// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.RedTeamRepositoryResponse;
import cloud.hyperfluid.models.RedTeamRepositoryTrendResponse;
import cloud.hyperfluid.models.RegisterRedTeamRepositoryRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code red_team.repositories} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RedTeamRepositoriesAsync {
    private final RedTeamRepositories sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RedTeamRepositoriesAsync(RedTeamRepositories sync) {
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
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<RedTeamRepositoryResponse>> list(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<RedTeamRepositoryResponse>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param registerRedTeamRepositoryRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamRepositoryResponse> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamRepositoryResponse> create(
            final UUID organizationId,
            final UUID harborId,
            final RegisterRedTeamRepositoryRequest registerRedTeamRepositoryRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, harborId, registerRedTeamRepositoryRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param repositoryId the {@code repository_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final UUID repositoryId,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, harborId, repositoryId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}/trend}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param repositoryId the {@code repository_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamRepositoryTrendResponse> retrieveTrend(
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
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamRepositoryTrendResponse> retrieveTrend(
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
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamRepositoryTrendResponse> retrieveTrend(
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
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamRepositoryTrendResponse> retrieveTrend(
            final UUID organizationId,
            final UUID harborId,
            final UUID repositoryId,
            final RedTeamRepositoriesRetrieveTrendOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveTrend(
                        organizationId, harborId, repositoryId, options, requestOptions)
                .sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RedTeamRepositoryResponse>>> list(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RedTeamRepositoryResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param registerRedTeamRepositoryRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamRepositoryResponse>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamRepositoryResponse>> create(
                final UUID organizationId,
                final UUID harborId,
                final RegisterRedTeamRepositoryRequest registerRedTeamRepositoryRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId,
                            harborId,
                            registerRedTeamRepositoryRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param repositoryId the {@code repository_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final UUID repositoryId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, harborId, repositoryId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}/trend}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param repositoryId the {@code repository_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamRepositoryTrendResponse>> retrieveTrend(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamRepositoryTrendResponse>> retrieveTrend(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamRepositoryTrendResponse>> retrieveTrend(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamRepositoryTrendResponse>> retrieveTrend(
                final UUID organizationId,
                final UUID harborId,
                final UUID repositoryId,
                final RedTeamRepositoriesRetrieveTrendOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveTrend(
                            organizationId, harborId, repositoryId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
