// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateForgejoRunnerRequest;
import cloud.hyperfluid.models.ForgejoRunnerResponse;
import cloud.hyperfluid.models.UpdateForgejoRunnerRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code forgejo_runners} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class ForgejoRunners {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ForgejoRunners(HyperfluidHttpClient client) {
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
     * List all <code>ForgejoRunner</code> CRs for the harbor.
     *
     * <p>Filters by the <code>hyperfluid.nudibranches.tech/harbor-id</code> label set on creation,
     * so runners from other harbors sharing the same org namespace are excluded.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<ForgejoRunnerResponse> list(final UUID organizationId, final UUID harborId) {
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
     * @return the response body
     */
    public List<ForgejoRunnerResponse> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ForgejoRunnerResponse>> exchangeList(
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
                        .addPathSegments("forgejo-runners")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<ForgejoRunnerResponse>>() {});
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
     * @return the response body
     */
    public ForgejoRunnerResponse create(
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
     * @return the response body
     */
    public ForgejoRunnerResponse create(
            final UUID organizationId,
            final UUID harborId,
            final CreateForgejoRunnerRequest createForgejoRunnerRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, harborId, createForgejoRunnerRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ForgejoRunnerResponse> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final CreateForgejoRunnerRequest createForgejoRunnerRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createForgejoRunnerRequest, "body");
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
                        .addPathSegments("forgejo-runners")
                        .build();
        return client.call("POST", url)
                .json(createForgejoRunnerRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(ForgejoRunnerResponse.class);
    }

    /**
     * Get a single <code>ForgejoRunner</code> CR by name.
     *
     * <p>Useful for polling status while the operator provisions the runner.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body
     */
    public ForgejoRunnerResponse retrieve(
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
     * @return the response body
     */
    public ForgejoRunnerResponse retrieve(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ForgejoRunnerResponse> exchangeRetrieve(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(name, "name");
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
                        .addPathSegments("forgejo-runners")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ForgejoRunnerResponse.class);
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
     */
    public void delete(final UUID organizationId, final UUID harborId, final String name) {
        delete(organizationId, harborId, name, RequestOptions.none());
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
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, harborId, name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(name, "name");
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
                        .addPathSegments("forgejo-runners")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returningNothing();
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
     * @return the response body
     */
    public ForgejoRunnerResponse update(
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
     * @return the response body
     */
    public ForgejoRunnerResponse update(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final UpdateForgejoRunnerRequest updateForgejoRunnerRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(
                        organizationId, harborId, name, updateForgejoRunnerRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ForgejoRunnerResponse> exchangeUpdate(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final UpdateForgejoRunnerRequest updateForgejoRunnerRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(updateForgejoRunnerRequest, "body");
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
                        .addPathSegments("forgejo-runners")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("PATCH", url)
                .json(updateForgejoRunnerRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(ForgejoRunnerResponse.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<List<ForgejoRunnerResponse>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<ForgejoRunnerResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return ForgejoRunners.this
                    .exchangeList(organizationId, harborId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ForgejoRunnerResponse> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<ForgejoRunnerResponse> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateForgejoRunnerRequest createForgejoRunnerRequest,
                final RequestOptions requestOptions) {
            return ForgejoRunners.this
                    .exchangeCreate(
                            organizationId, harborId, createForgejoRunnerRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a single <code>ForgejoRunner</code> CR by name.
         *
         * <p>Useful for polling status while the operator provisions the runner.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ForgejoRunnerResponse> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<ForgejoRunnerResponse> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return ForgejoRunners.this
                    .exchangeRetrieve(organizationId, harborId, name, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return ForgejoRunners.this
                    .exchangeDelete(organizationId, harborId, name, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ForgejoRunnerResponse> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<ForgejoRunnerResponse> update(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final UpdateForgejoRunnerRequest updateForgejoRunnerRequest,
                final RequestOptions requestOptions) {
            return ForgejoRunners.this
                    .exchangeUpdate(
                            organizationId,
                            harborId,
                            name,
                            updateForgejoRunnerRequest,
                            requestOptions)
                    .sendRaw();
        }
    }
}
