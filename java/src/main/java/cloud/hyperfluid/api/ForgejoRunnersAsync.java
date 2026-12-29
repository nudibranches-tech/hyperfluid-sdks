// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateForgejoRunnerRequest;
import cloud.hyperfluid.models.ForgejoRunnerResponse;
import cloud.hyperfluid.models.UpdateForgejoRunnerRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code forgejo_runners} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ForgejoRunnersAsync {
    private final ForgejoRunners sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ForgejoRunnersAsync(ForgejoRunners sync) {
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
     * List the environment's Forgejo runners.
     *
     * <p>The runners of other environments are not listed.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ForgejoRunnerResponse>> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * List the environment's Forgejo runners.
     *
     * <p>The runners of other environments are not listed.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ForgejoRunnerResponse>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * Create a runner for the environment's forge. 409 if a runner with that name already exists.
     *
     * <p>The forge coordinates are resolved automatically from <code>harbor_id</code> — the caller
     * never supplies <code>forge_namespace</code> or <code>forge_container_app</code> directly.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createForgejoRunnerRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ForgejoRunnerResponse> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateForgejoRunnerRequest createForgejoRunnerRequest) {
        return create(organizationId, harborId, createForgejoRunnerRequest, RequestOptions.none());
    }

    /**
     * Create a runner for the environment's forge. 409 if a runner with that name already exists.
     *
     * <p>The forge coordinates are resolved automatically from <code>harbor_id</code> — the caller
     * never supplies <code>forge_namespace</code> or <code>forge_container_app</code> directly.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createForgejoRunnerRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ForgejoRunnerResponse> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateForgejoRunnerRequest createForgejoRunnerRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, harborId, createForgejoRunnerRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Get a Forgejo runner by name.
     *
     * <p>Useful for polling status while the platform provisions the runner.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ForgejoRunnerResponse> retrieve(
            final UUID organizationId, final UUID harborId, final String name) {
        return retrieve(organizationId, harborId, name, RequestOptions.none());
    }

    /**
     * Get a Forgejo runner by name.
     *
     * <p>Useful for polling status while the platform provisions the runner.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ForgejoRunnerResponse> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, name, requestOptions).sendAsync();
    }

    /**
     * Delete a Forgejo runner by name.
     *
     * <p>Idempotent: returns 204 even when the runner does not exist.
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
     * Delete a Forgejo runner by name.
     *
     * <p>Idempotent: returns 204 even when the runner does not exist.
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
     * Partially update a Forgejo runner.
     *
     * <p>Only the fields present in the body are written. A sizing or label change restarts the
     * runner; an egress change applies in place. Every newly attached egress list must exist in
     * this environment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param updateForgejoRunnerRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ForgejoRunnerResponse> update(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final UpdateForgejoRunnerRequest updateForgejoRunnerRequest) {
        return update(
                organizationId, harborId, name, updateForgejoRunnerRequest, RequestOptions.none());
    }

    /**
     * Partially update a Forgejo runner.
     *
     * <p>Only the fields present in the body are written. A sizing or label change restarts the
     * runner; an egress change applies in place. Every newly attached egress list must exist in
     * this environment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param updateForgejoRunnerRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ForgejoRunnerResponse> update(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final UpdateForgejoRunnerRequest updateForgejoRunnerRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, harborId, name, updateForgejoRunnerRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List the environment's Forgejo runners.
         *
         * <p>The runners of other environments are not listed.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ForgejoRunnerResponse>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * List the environment's Forgejo runners.
         *
         * <p>The runners of other environments are not listed.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ForgejoRunnerResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * Create a runner for the environment's forge. 409 if a runner with that name already
         * exists.
         *
         * <p>The forge coordinates are resolved automatically from <code>harbor_id</code> — the
         * caller never supplies <code>forge_namespace</code> or <code>forge_container_app</code>
         * directly.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createForgejoRunnerRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ForgejoRunnerResponse>> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateForgejoRunnerRequest createForgejoRunnerRequest) {
            return create(
                    organizationId, harborId, createForgejoRunnerRequest, RequestOptions.none());
        }

        /**
         * Create a runner for the environment's forge. 409 if a runner with that name already
         * exists.
         *
         * <p>The forge coordinates are resolved automatically from <code>harbor_id</code> — the
         * caller never supplies <code>forge_namespace</code> or <code>forge_container_app</code>
         * directly.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createForgejoRunnerRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ForgejoRunnerResponse>> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateForgejoRunnerRequest createForgejoRunnerRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, harborId, createForgejoRunnerRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get a Forgejo runner by name.
         *
         * <p>Useful for polling status while the platform provisions the runner.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ForgejoRunnerResponse>> retrieve(
                final UUID organizationId, final UUID harborId, final String name) {
            return retrieve(organizationId, harborId, name, RequestOptions.none());
        }

        /**
         * Get a Forgejo runner by name.
         *
         * <p>Useful for polling status while the platform provisions the runner.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ForgejoRunnerResponse>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, name, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Delete a Forgejo runner by name.
         *
         * <p>Idempotent: returns 204 even when the runner does not exist.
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
         * Delete a Forgejo runner by name.
         *
         * <p>Idempotent: returns 204 even when the runner does not exist.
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
         * Partially update a Forgejo runner.
         *
         * <p>Only the fields present in the body are written. A sizing or label change restarts the
         * runner; an egress change applies in place. Every newly attached egress list must exist in
         * this environment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param updateForgejoRunnerRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ForgejoRunnerResponse>> update(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final UpdateForgejoRunnerRequest updateForgejoRunnerRequest) {
            return update(
                    organizationId,
                    harborId,
                    name,
                    updateForgejoRunnerRequest,
                    RequestOptions.none());
        }

        /**
         * Partially update a Forgejo runner.
         *
         * <p>Only the fields present in the body are written. A sizing or label change restarts the
         * runner; an egress change applies in place. Every newly attached egress list must exist in
         * this environment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param updateForgejoRunnerRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ForgejoRunnerResponse>> update(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final UpdateForgejoRunnerRequest updateForgejoRunnerRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId,
                            harborId,
                            name,
                            updateForgejoRunnerRequest,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
