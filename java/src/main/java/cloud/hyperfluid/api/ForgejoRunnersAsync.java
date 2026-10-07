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
     * List all <code>ForgejoRunner</code> CRs for the harbor.
     *
     * <p>Filters by the <code>hyperfluid.nudibranches.tech/harbor-id</code> label set on creation,
     * so runners from other harbors sharing the same org namespace are excluded.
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
     * List all <code>ForgejoRunner</code> CRs for the harbor.
     *
     * <p>Filters by the <code>hyperfluid.nudibranches.tech/harbor-id</code> label set on creation,
     * so runners from other harbors sharing the same org namespace are excluded.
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
     * Create a <code>ForgejoRunner</code> CR for the harbor's forge.
     *
     * <p>The forge coordinates are resolved automatically from <code>harbor_id</code> — the caller
     * never supplies <code>forge_namespace</code> or <code>forge_container_app</code> directly.
     * Returns 201 on success; 409 if a runner with that name already exists in the forge namespace.
     *
     * <p>## CI registry wiring (best-effort, console-internal)
     *
     * <p>After the CR is created the console automatically: 1. Creates (or rotates) a harbor-scoped
     * service account with the <code>editor</code> role so CI jobs can pull, push, and delete
     * images within the harbor's registry projects. 2. Sets three org-level Forgejo Actions secrets
     * (<code>REGISTRY_HOST</code>, <code>REGISTRY_USERNAME</code>, <code>REGISTRY_PASSWORD</code>)
     * so workflow steps can <code>docker login</code> without any manual configuration.
     *
     * <p>The registry host (<code>&lt;org&gt;.rg.&lt;base-domain&gt;</code>) is injected into
     * <code>spec.extra_egress_fqdns</code> so the operator's <code>CiliumNetworkPolicy</code>
     * allows outbound HTTPS to the registry from inside the Kata microVM.
     *
     * <p>On clusters with a private platform CA (mkcert / corporate PKI) the operator additionally
     * mounts the CA cert into the <code>dind</code> sidecar at <code>
     * /etc/docker/certs.d/&lt;registry_host&gt;/ca.crt</code>; this is driven by <code>
     * spec.registry_host</code> (set here) and the operator's <code>platform_ca_cert_b64</code>.
     *
     * <p>**Provisioning failures do not roll back the CR.** The runner itself is functional
     * regardless. If provisioning fails it is logged as a warning; deleting and re-creating the
     * runner retries it (idempotent via Vault). The best-effort choice matches the operator's own
     * pattern of decoupling CR creation from reconciliation: the CR is the authority, wiring is
     * async.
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
     * Create a <code>ForgejoRunner</code> CR for the harbor's forge.
     *
     * <p>The forge coordinates are resolved automatically from <code>harbor_id</code> — the caller
     * never supplies <code>forge_namespace</code> or <code>forge_container_app</code> directly.
     * Returns 201 on success; 409 if a runner with that name already exists in the forge namespace.
     *
     * <p>## CI registry wiring (best-effort, console-internal)
     *
     * <p>After the CR is created the console automatically: 1. Creates (or rotates) a harbor-scoped
     * service account with the <code>editor</code> role so CI jobs can pull, push, and delete
     * images within the harbor's registry projects. 2. Sets three org-level Forgejo Actions secrets
     * (<code>REGISTRY_HOST</code>, <code>REGISTRY_USERNAME</code>, <code>REGISTRY_PASSWORD</code>)
     * so workflow steps can <code>docker login</code> without any manual configuration.
     *
     * <p>The registry host (<code>&lt;org&gt;.rg.&lt;base-domain&gt;</code>) is injected into
     * <code>spec.extra_egress_fqdns</code> so the operator's <code>CiliumNetworkPolicy</code>
     * allows outbound HTTPS to the registry from inside the Kata microVM.
     *
     * <p>On clusters with a private platform CA (mkcert / corporate PKI) the operator additionally
     * mounts the CA cert into the <code>dind</code> sidecar at <code>
     * /etc/docker/certs.d/&lt;registry_host&gt;/ca.crt</code>; this is driven by <code>
     * spec.registry_host</code> (set here) and the operator's <code>platform_ca_cert_b64</code>.
     *
     * <p>**Provisioning failures do not roll back the CR.** The runner itself is functional
     * regardless. If provisioning fails it is logged as a warning; deleting and re-creating the
     * runner retries it (idempotent via Vault). The best-effort choice matches the operator's own
     * pattern of decoupling CR creation from reconciliation: the CR is the authority, wiring is
     * async.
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
     * Get a single <code>ForgejoRunner</code> CR by name.
     *
     * <p>Useful for polling status while the operator provisions the runner.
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
     * Get a single <code>ForgejoRunner</code> CR by name.
     *
     * <p>Useful for polling status while the operator provisions the runner.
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
     * Delete a <code>ForgejoRunner</code> CR by name.
     *
     * <p>Idempotent: returns 204 even when the CR does not exist (already deleted or never
     * created). The operator's finalizer will clean up the Pod and <code>CiliumNetworkPolicy</code>
     * before the CR is fully removed.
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
     * Delete a <code>ForgejoRunner</code> CR by name.
     *
     * <p>Idempotent: returns 204 even when the CR does not exist (already deleted or never
     * created). The operator's finalizer will clean up the Pod and <code>CiliumNetworkPolicy</code>
     * before the CR is fully removed.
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
     * Partially update a <code>ForgejoRunner</code> CR.
     *
     * <p>Only the fields present in the body are written. Sizing and label changes roll the runner
     * Deployment; egress changes re-render the network policy in place. The platform registry host
     * stays in <code>extra_egress_fqdns</code> whatever the caller sends, and every attached
     * allow-list must exist in this harbor.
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
     * Partially update a <code>ForgejoRunner</code> CR.
     *
     * <p>Only the fields present in the body are written. Sizing and label changes roll the runner
     * Deployment; egress changes re-render the network policy in place. The platform registry host
     * stays in <code>extra_egress_fqdns</code> whatever the caller sends, and every attached
     * allow-list must exist in this harbor.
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
         * List all <code>ForgejoRunner</code> CRs for the harbor.
         *
         * <p>Filters by the <code>hyperfluid.nudibranches.tech/harbor-id</code> label set on
         * creation, so runners from other harbors sharing the same org namespace are excluded.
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
         * List all <code>ForgejoRunner</code> CRs for the harbor.
         *
         * <p>Filters by the <code>hyperfluid.nudibranches.tech/harbor-id</code> label set on
         * creation, so runners from other harbors sharing the same org namespace are excluded.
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
         * Create a <code>ForgejoRunner</code> CR for the harbor's forge.
         *
         * <p>The forge coordinates are resolved automatically from <code>harbor_id</code> — the
         * caller never supplies <code>forge_namespace</code> or <code>forge_container_app</code>
         * directly. Returns 201 on success; 409 if a runner with that name already exists in the
         * forge namespace.
         *
         * <p>## CI registry wiring (best-effort, console-internal)
         *
         * <p>After the CR is created the console automatically: 1. Creates (or rotates) a
         * harbor-scoped service account with the <code>editor</code> role so CI jobs can pull,
         * push, and delete images within the harbor's registry projects. 2. Sets three org-level
         * Forgejo Actions secrets (<code>REGISTRY_HOST</code>, <code>REGISTRY_USERNAME</code>,
         * <code>REGISTRY_PASSWORD</code>) so workflow steps can <code>docker login</code> without
         * any manual configuration.
         *
         * <p>The registry host (<code>&lt;org&gt;.rg.&lt;base-domain&gt;</code>) is injected into
         * <code>spec.extra_egress_fqdns</code> so the operator's <code>CiliumNetworkPolicy</code>
         * allows outbound HTTPS to the registry from inside the Kata microVM.
         *
         * <p>On clusters with a private platform CA (mkcert / corporate PKI) the operator
         * additionally mounts the CA cert into the <code>dind</code> sidecar at <code>
         * /etc/docker/certs.d/&lt;registry_host&gt;/ca.crt</code>; this is driven by <code>
         * spec.registry_host</code> (set here) and the operator's <code>platform_ca_cert_b64</code>
         * .
         *
         * <p>**Provisioning failures do not roll back the CR.** The runner itself is functional
         * regardless. If provisioning fails it is logged as a warning; deleting and re-creating the
         * runner retries it (idempotent via Vault). The best-effort choice matches the operator's
         * own pattern of decoupling CR creation from reconciliation: the CR is the authority,
         * wiring is async.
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
         * Create a <code>ForgejoRunner</code> CR for the harbor's forge.
         *
         * <p>The forge coordinates are resolved automatically from <code>harbor_id</code> — the
         * caller never supplies <code>forge_namespace</code> or <code>forge_container_app</code>
         * directly. Returns 201 on success; 409 if a runner with that name already exists in the
         * forge namespace.
         *
         * <p>## CI registry wiring (best-effort, console-internal)
         *
         * <p>After the CR is created the console automatically: 1. Creates (or rotates) a
         * harbor-scoped service account with the <code>editor</code> role so CI jobs can pull,
         * push, and delete images within the harbor's registry projects. 2. Sets three org-level
         * Forgejo Actions secrets (<code>REGISTRY_HOST</code>, <code>REGISTRY_USERNAME</code>,
         * <code>REGISTRY_PASSWORD</code>) so workflow steps can <code>docker login</code> without
         * any manual configuration.
         *
         * <p>The registry host (<code>&lt;org&gt;.rg.&lt;base-domain&gt;</code>) is injected into
         * <code>spec.extra_egress_fqdns</code> so the operator's <code>CiliumNetworkPolicy</code>
         * allows outbound HTTPS to the registry from inside the Kata microVM.
         *
         * <p>On clusters with a private platform CA (mkcert / corporate PKI) the operator
         * additionally mounts the CA cert into the <code>dind</code> sidecar at <code>
         * /etc/docker/certs.d/&lt;registry_host&gt;/ca.crt</code>; this is driven by <code>
         * spec.registry_host</code> (set here) and the operator's <code>platform_ca_cert_b64</code>
         * .
         *
         * <p>**Provisioning failures do not roll back the CR.** The runner itself is functional
         * regardless. If provisioning fails it is logged as a warning; deleting and re-creating the
         * runner retries it (idempotent via Vault). The best-effort choice matches the operator's
         * own pattern of decoupling CR creation from reconciliation: the CR is the authority,
         * wiring is async.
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
         * Get a single <code>ForgejoRunner</code> CR by name.
         *
         * <p>Useful for polling status while the operator provisions the runner.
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
         * Get a single <code>ForgejoRunner</code> CR by name.
         *
         * <p>Useful for polling status while the operator provisions the runner.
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
         * Delete a <code>ForgejoRunner</code> CR by name.
         *
         * <p>Idempotent: returns 204 even when the CR does not exist (already deleted or never
         * created). The operator's finalizer will clean up the Pod and <code>CiliumNetworkPolicy
         * </code> before the CR is fully removed.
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
         * Delete a <code>ForgejoRunner</code> CR by name.
         *
         * <p>Idempotent: returns 204 even when the CR does not exist (already deleted or never
         * created). The operator's finalizer will clean up the Pod and <code>CiliumNetworkPolicy
         * </code> before the CR is fully removed.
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
         * Partially update a <code>ForgejoRunner</code> CR.
         *
         * <p>Only the fields present in the body are written. Sizing and label changes roll the
         * runner Deployment; egress changes re-render the network policy in place. The platform
         * registry host stays in <code>extra_egress_fqdns</code> whatever the caller sends, and
         * every attached allow-list must exist in this harbor.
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
         * Partially update a <code>ForgejoRunner</code> CR.
         *
         * <p>Only the fields present in the body are written. Sizing and label changes roll the
         * runner Deployment; egress changes re-render the network policy in place. The platform
         * registry host stays in <code>extra_egress_fqdns</code> whatever the caller sends, and
         * every attached allow-list must exist in this harbor.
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
