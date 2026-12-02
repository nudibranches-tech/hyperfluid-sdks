// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.HelmConversionPullRequestsRequest;
import cloud.hyperfluid.models.HelmConversionRepositoryResponse;
import cloud.hyperfluid.models.RegisterHelmConversionRepositoryRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code helm_conversion.repositories} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class HelmConversionRepositoriesAsync {
    private final HelmConversionRepositories sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public HelmConversionRepositoriesAsync(HelmConversionRepositories sync) {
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
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<HelmConversionRepositoryResponse>> list(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<HelmConversionRepositoryResponse>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param registerHelmConversionRepositoryRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<HelmConversionRepositoryResponse> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<HelmConversionRepositoryResponse> create(
            final UUID organizationId,
            final UUID harborId,
            final RegisterHelmConversionRepositoryRequest registerHelmConversionRepositoryRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId,
                        harborId,
                        registerHelmConversionRepositoryRequest,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}}.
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
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}}.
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
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}/pull-requests}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param repositoryId the {@code repository_id} path parameter
     * @param helmConversionPullRequestsRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<HelmConversionRepositoryResponse> updatePullRequests(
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
     * @return the response body, once received
     */
    public CompletableFuture<HelmConversionRepositoryResponse> updatePullRequests(
            final UUID organizationId,
            final UUID harborId,
            final UUID repositoryId,
            final HelmConversionPullRequestsRequest helmConversionPullRequestsRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdatePullRequests(
                        organizationId,
                        harborId,
                        repositoryId,
                        helmConversionPullRequestsRequest,
                        requestOptions)
                .sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<HelmConversionRepositoryResponse>>> list(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<HelmConversionRepositoryResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param registerHelmConversionRepositoryRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HelmConversionRepositoryResponse>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HelmConversionRepositoryResponse>> create(
                final UUID organizationId,
                final UUID harborId,
                final RegisterHelmConversionRepositoryRequest
                        registerHelmConversionRepositoryRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId,
                            harborId,
                            registerHelmConversionRepositoryRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}}.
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
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}}.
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
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}/pull-requests}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param repositoryId the {@code repository_id} path parameter
         * @param helmConversionPullRequestsRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HelmConversionRepositoryResponse>> updatePullRequests(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HelmConversionRepositoryResponse>> updatePullRequests(
                final UUID organizationId,
                final UUID harborId,
                final UUID repositoryId,
                final HelmConversionPullRequestsRequest helmConversionPullRequestsRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdatePullRequests(
                            organizationId,
                            harborId,
                            repositoryId,
                            helmConversionPullRequestsRequest,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
