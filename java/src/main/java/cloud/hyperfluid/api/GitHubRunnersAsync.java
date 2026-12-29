// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateGithubConnectionRequest;
import cloud.hyperfluid.models.CreateGithubRunnerRequest;
import cloud.hyperfluid.models.GithubConnectionResponse;
import cloud.hyperfluid.models.GithubConnectionTarget;
import cloud.hyperfluid.models.GithubRunnerResponse;
import cloud.hyperfluid.models.UpdateGithubConnectionRequest;
import cloud.hyperfluid.models.UpdateGithubRunnerRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code git_hub_runners} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class GitHubRunnersAsync {
    private final GitHubRunners sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public GitHubRunnersAsync(GitHubRunners sync) {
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
     * List the org's <code>GithubConnection</code>s (metadata only, never credentials).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<GithubConnectionResponse>> listOrganizationGithubConnections(
            final UUID organizationId) {
        return listOrganizationGithubConnections(organizationId, RequestOptions.none());
    }

    /**
     * List the org's <code>GithubConnection</code>s (metadata only, never credentials).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<GithubConnectionResponse>> listOrganizationGithubConnections(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationGithubConnections(organizationId, requestOptions)
                .sendAsync();
    }

    /**
     * Create a <code>GithubConnection</code>: an org-scoped user-secret holding the GitHub
     * credential (PAT or App key). Write-only — no read endpoint ever returns it.
     *
     * <p>The credential is checked against GitHub before it is stored. When GitHub refuses it, the
     * 400 carries GitHub's own message ("Bad credentials", "Integration not found", …).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createGithubConnectionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<GithubConnectionResponse> createOrganizationGithubConnection(
            final UUID organizationId,
            final CreateGithubConnectionRequest createGithubConnectionRequest) {
        return createOrganizationGithubConnection(
                organizationId, createGithubConnectionRequest, RequestOptions.none());
    }

    /**
     * Create a <code>GithubConnection</code>: an org-scoped user-secret holding the GitHub
     * credential (PAT or App key). Write-only — no read endpoint ever returns it.
     *
     * <p>The credential is checked against GitHub before it is stored. When GitHub refuses it, the
     * 400 carries GitHub's own message ("Bad credentials", "Integration not found", …).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createGithubConnectionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<GithubConnectionResponse> createOrganizationGithubConnection(
            final UUID organizationId,
            final CreateGithubConnectionRequest createGithubConnectionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateOrganizationGithubConnection(
                        organizationId, createGithubConnectionRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Update a <code>GithubConnection</code> in place: rotate the stored credential, and optionally
     * move the connection to a different GitHub host.
     *
     * <p>The credential is always required, because the stored one is never returned. It is checked
     * against GitHub before anything is overwritten, so a refused credential changes nothing.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param updateGithubConnectionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<GithubConnectionResponse> updateOrganizationGithubConnection(
            final UUID organizationId,
            final String name,
            final UpdateGithubConnectionRequest updateGithubConnectionRequest) {
        return updateOrganizationGithubConnection(
                organizationId, name, updateGithubConnectionRequest, RequestOptions.none());
    }

    /**
     * Update a <code>GithubConnection</code> in place: rotate the stored credential, and optionally
     * move the connection to a different GitHub host.
     *
     * <p>The credential is always required, because the stored one is never returned. It is checked
     * against GitHub before anything is overwritten, so a refused credential changes nothing.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param updateGithubConnectionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<GithubConnectionResponse> updateOrganizationGithubConnection(
            final UUID organizationId,
            final String name,
            final UpdateGithubConnectionRequest updateGithubConnectionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationGithubConnection(
                        organizationId, name, updateGithubConnectionRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Delete a <code>GithubConnection</code> by name.
     *
     * <p>Answers 409 while a pool still references the connection: delete its pools first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationGithubConnection(
            final UUID organizationId, final String name) {
        return deleteOrganizationGithubConnection(organizationId, name, RequestOptions.none());
    }

    /**
     * Delete a <code>GithubConnection</code> by name.
     *
     * <p>Answers 409 while a pool still references the connection: delete its pools first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationGithubConnection(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationGithubConnection(organizationId, name, requestOptions)
                .sendAsync();
    }

    /**
     * List every org/user a stored connection can register a runner pool on.
     *
     * <p>Each target carries the organization login (the value <code>scope</code> needs) and, for a
     * GitHub App, the installation id.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<GithubConnectionTarget>> listOrganizationGithubConnectionTargets(
            final UUID organizationId, final String name) {
        return listOrganizationGithubConnectionTargets(organizationId, name, RequestOptions.none());
    }

    /**
     * List every org/user a stored connection can register a runner pool on.
     *
     * <p>Each target carries the organization login (the value <code>scope</code> needs) and, for a
     * GitHub App, the installation id.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<GithubConnectionTarget>> listOrganizationGithubConnectionTargets(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationGithubConnectionTargets(
                        organizationId, name, requestOptions)
                .sendAsync();
    }

    /**
     * List the environment's GitHub runner pools.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<GithubRunnerResponse>> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * List the environment's GitHub runner pools.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<GithubRunnerResponse>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * Create a GitHub runner pool in the environment. 409 if a pool with that name already exists.
     *
     * <p>The GitHub connection it names must exist.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createGithubRunnerRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<GithubRunnerResponse> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateGithubRunnerRequest createGithubRunnerRequest) {
        return create(organizationId, harborId, createGithubRunnerRequest, RequestOptions.none());
    }

    /**
     * Create a GitHub runner pool in the environment. 409 if a pool with that name already exists.
     *
     * <p>The GitHub connection it names must exist.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createGithubRunnerRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<GithubRunnerResponse> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateGithubRunnerRequest createGithubRunnerRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, harborId, createGithubRunnerRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Get a GitHub runner pool and its status by name.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<GithubRunnerResponse> retrieve(
            final UUID organizationId, final UUID harborId, final String name) {
        return retrieve(organizationId, harborId, name, RequestOptions.none());
    }

    /**
     * Get a GitHub runner pool and its status by name.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<GithubRunnerResponse> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, name, requestOptions).sendAsync();
    }

    /**
     * Delete a GitHub runner pool by name.
     *
     * <p>Idempotent: 204 even when already absent.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID harborId, final String name) {
        return delete(organizationId, harborId, name, RequestOptions.none());
    }

    /**
     * Delete a GitHub runner pool by name.
     *
     * <p>Idempotent: 204 even when already absent.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, harborId, name, requestOptions).sendAsync();
    }

    /**
     * Edit a <code>GithubRunner</code> pool in place.
     *
     * <p>The pool stays registered with GitHub: its <code>runs-on:</code> target and its running
     * jobs are kept.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param updateGithubRunnerRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<GithubRunnerResponse> update(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final UpdateGithubRunnerRequest updateGithubRunnerRequest) {
        return update(
                organizationId, harborId, name, updateGithubRunnerRequest, RequestOptions.none());
    }

    /**
     * Edit a <code>GithubRunner</code> pool in place.
     *
     * <p>The pool stays registered with GitHub: its <code>runs-on:</code> target and its running
     * jobs are kept.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param updateGithubRunnerRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<GithubRunnerResponse> update(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final UpdateGithubRunnerRequest updateGithubRunnerRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, harborId, name, updateGithubRunnerRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List the org's <code>GithubConnection</code>s (metadata only, never credentials).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<GithubConnectionResponse>>>
                listOrganizationGithubConnections(final UUID organizationId) {
            return listOrganizationGithubConnections(organizationId, RequestOptions.none());
        }

        /**
         * List the org's <code>GithubConnection</code>s (metadata only, never credentials).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<GithubConnectionResponse>>>
                listOrganizationGithubConnections(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationGithubConnections(organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Create a <code>GithubConnection</code>: an org-scoped user-secret holding the GitHub
         * credential (PAT or App key). Write-only — no read endpoint ever returns it.
         *
         * <p>The credential is checked against GitHub before it is stored. When GitHub refuses it,
         * the 400 carries GitHub's own message ("Bad credentials", "Integration not found", …).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createGithubConnectionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GithubConnectionResponse>>
                createOrganizationGithubConnection(
                        final UUID organizationId,
                        final CreateGithubConnectionRequest createGithubConnectionRequest) {
            return createOrganizationGithubConnection(
                    organizationId, createGithubConnectionRequest, RequestOptions.none());
        }

        /**
         * Create a <code>GithubConnection</code>: an org-scoped user-secret holding the GitHub
         * credential (PAT or App key). Write-only — no read endpoint ever returns it.
         *
         * <p>The credential is checked against GitHub before it is stored. When GitHub refuses it,
         * the 400 carries GitHub's own message ("Bad credentials", "Integration not found", …).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createGithubConnectionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GithubConnectionResponse>>
                createOrganizationGithubConnection(
                        final UUID organizationId,
                        final CreateGithubConnectionRequest createGithubConnectionRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeCreateOrganizationGithubConnection(
                            organizationId, createGithubConnectionRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Update a <code>GithubConnection</code> in place: rotate the stored credential, and
         * optionally move the connection to a different GitHub host.
         *
         * <p>The credential is always required, because the stored one is never returned. It is
         * checked against GitHub before anything is overwritten, so a refused credential changes
         * nothing.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param updateGithubConnectionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GithubConnectionResponse>>
                updateOrganizationGithubConnection(
                        final UUID organizationId,
                        final String name,
                        final UpdateGithubConnectionRequest updateGithubConnectionRequest) {
            return updateOrganizationGithubConnection(
                    organizationId, name, updateGithubConnectionRequest, RequestOptions.none());
        }

        /**
         * Update a <code>GithubConnection</code> in place: rotate the stored credential, and
         * optionally move the connection to a different GitHub host.
         *
         * <p>The credential is always required, because the stored one is never returned. It is
         * checked against GitHub before anything is overwritten, so a refused credential changes
         * nothing.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param updateGithubConnectionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GithubConnectionResponse>>
                updateOrganizationGithubConnection(
                        final UUID organizationId,
                        final String name,
                        final UpdateGithubConnectionRequest updateGithubConnectionRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationGithubConnection(
                            organizationId, name, updateGithubConnectionRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Delete a <code>GithubConnection</code> by name.
         *
         * <p>Answers 409 while a pool still references the connection: delete its pools first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationGithubConnection(
                final UUID organizationId, final String name) {
            return deleteOrganizationGithubConnection(organizationId, name, RequestOptions.none());
        }

        /**
         * Delete a <code>GithubConnection</code> by name.
         *
         * <p>Answers 409 while a pool still references the connection: delete its pools first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationGithubConnection(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationGithubConnection(
                            organizationId, name, requestOptions)
                    .sendRawAsync();
        }

        /**
         * List every org/user a stored connection can register a runner pool on.
         *
         * <p>Each target carries the organization login (the value <code>scope</code> needs) and,
         * for a GitHub App, the installation id.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<GithubConnectionTarget>>>
                listOrganizationGithubConnectionTargets(
                        final UUID organizationId, final String name) {
            return listOrganizationGithubConnectionTargets(
                    organizationId, name, RequestOptions.none());
        }

        /**
         * List every org/user a stored connection can register a runner pool on.
         *
         * <p>Each target carries the organization login (the value <code>scope</code> needs) and,
         * for a GitHub App, the installation id.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<GithubConnectionTarget>>>
                listOrganizationGithubConnectionTargets(
                        final UUID organizationId,
                        final String name,
                        final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationGithubConnectionTargets(
                            organizationId, name, requestOptions)
                    .sendRawAsync();
        }

        /**
         * List the environment's GitHub runner pools.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<GithubRunnerResponse>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * List the environment's GitHub runner pools.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<GithubRunnerResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * Create a GitHub runner pool in the environment. 409 if a pool with that name already
         * exists.
         *
         * <p>The GitHub connection it names must exist.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createGithubRunnerRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GithubRunnerResponse>> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateGithubRunnerRequest createGithubRunnerRequest) {
            return create(
                    organizationId, harborId, createGithubRunnerRequest, RequestOptions.none());
        }

        /**
         * Create a GitHub runner pool in the environment. 409 if a pool with that name already
         * exists.
         *
         * <p>The GitHub connection it names must exist.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createGithubRunnerRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GithubRunnerResponse>> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateGithubRunnerRequest createGithubRunnerRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, harborId, createGithubRunnerRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get a GitHub runner pool and its status by name.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GithubRunnerResponse>> retrieve(
                final UUID organizationId, final UUID harborId, final String name) {
            return retrieve(organizationId, harborId, name, RequestOptions.none());
        }

        /**
         * Get a GitHub runner pool and its status by name.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GithubRunnerResponse>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, name, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Delete a GitHub runner pool by name.
         *
         * <p>Idempotent: 204 even when already absent.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID harborId, final String name) {
            return delete(organizationId, harborId, name, RequestOptions.none());
        }

        /**
         * Delete a GitHub runner pool by name.
         *
         * <p>Idempotent: 204 even when already absent.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, harborId, name, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Edit a <code>GithubRunner</code> pool in place.
         *
         * <p>The pool stays registered with GitHub: its <code>runs-on:</code> target and its
         * running jobs are kept.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param updateGithubRunnerRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GithubRunnerResponse>> update(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final UpdateGithubRunnerRequest updateGithubRunnerRequest) {
            return update(
                    organizationId,
                    harborId,
                    name,
                    updateGithubRunnerRequest,
                    RequestOptions.none());
        }

        /**
         * Edit a <code>GithubRunner</code> pool in place.
         *
         * <p>The pool stays registered with GitHub: its <code>runs-on:</code> target and its
         * running jobs are kept.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param updateGithubRunnerRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GithubRunnerResponse>> update(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final UpdateGithubRunnerRequest updateGithubRunnerRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId,
                            harborId,
                            name,
                            updateGithubRunnerRequest,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
