// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateRegistryProxyRequestBody;
import cloud.hyperfluid.models.PatchRegistryProxyRequestBody;
import cloud.hyperfluid.models.RegistryProxiesResponse;
import cloud.hyperfluid.models.RegistryProxyImagesResponse;
import cloud.hyperfluid.models.RegistryProxyResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code registry_views.proxies} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class RegistryViewsProxies {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public RegistryViewsProxies(HyperfluidHttpClient client) {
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
     * List the harbor's registry proxies with their state. Requires <code>registry:read</code> on
     * the harbor.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public RegistryProxiesResponse list(final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * List the harbor's registry proxies with their state. Requires <code>registry:read</code> on
     * the harbor.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RegistryProxiesResponse list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RegistryProxiesResponse> exchangeList(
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
                        .addPathSegments("registry/proxies")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(RegistryProxiesResponse.class);
    }

    /**
     * Declare a registry proxy. Requires <code>registry:manage</code> on the environment.
     *
     * <p>Returns as soon as the proxy is declared; it is set up in the background.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createRegistryProxyRequestBody the request body
     * @return the response body
     */
    public RegistryProxyResponse create(
            final UUID organizationId,
            final UUID harborId,
            final CreateRegistryProxyRequestBody createRegistryProxyRequestBody) {
        return create(
                organizationId, harborId, createRegistryProxyRequestBody, RequestOptions.none());
    }

    /**
     * Declare a registry proxy. Requires <code>registry:manage</code> on the environment.
     *
     * <p>Returns as soon as the proxy is declared; it is set up in the background.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createRegistryProxyRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RegistryProxyResponse create(
            final UUID organizationId,
            final UUID harborId,
            final CreateRegistryProxyRequestBody createRegistryProxyRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreate(
                        organizationId, harborId, createRegistryProxyRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<RegistryProxyResponse> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final CreateRegistryProxyRequestBody createRegistryProxyRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createRegistryProxyRequestBody, "body");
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
                        .addPathSegments("registry/proxies")
                        .build();
        return client.call("POST", url)
                .json(createRegistryProxyRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(RegistryProxyResponse.class);
    }

    /**
     * Remove a registry proxy. What it cached is no longer reachable; its traceability record stays
     * until the registry is deleted. Requires <code>registry:manage</code> on the environment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param upstream the {@code upstream} path parameter
     */
    public void delete(final UUID organizationId, final UUID harborId, final String upstream) {
        delete(organizationId, harborId, upstream, RequestOptions.none());
    }

    /**
     * Remove a registry proxy. What it cached is no longer reachable; its traceability record stays
     * until the registry is deleted. Requires <code>registry:manage</code> on the environment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param upstream the {@code upstream} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final String upstream,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, harborId, upstream, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID harborId,
            final String upstream,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(upstream, "upstream");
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
                        .addPathSegments("registry/proxies")
                        .addPathSegment(Utils.pathSegment("upstream", upstream))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Edit a registry proxy: replaces the egress lists attached to it. Requires the editor role.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param upstream the {@code upstream} path parameter
     * @param patchRegistryProxyRequestBody the request body
     * @return the response body
     */
    public RegistryProxyResponse update(
            final UUID organizationId,
            final UUID harborId,
            final String upstream,
            final PatchRegistryProxyRequestBody patchRegistryProxyRequestBody) {
        return update(
                organizationId,
                harborId,
                upstream,
                patchRegistryProxyRequestBody,
                RequestOptions.none());
    }

    /**
     * Edit a registry proxy: replaces the egress lists attached to it. Requires the editor role.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param upstream the {@code upstream} path parameter
     * @param patchRegistryProxyRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RegistryProxyResponse update(
            final UUID organizationId,
            final UUID harborId,
            final String upstream,
            final PatchRegistryProxyRequestBody patchRegistryProxyRequestBody,
            final RequestOptions requestOptions) {
        return exchangeUpdate(
                        organizationId,
                        harborId,
                        upstream,
                        patchRegistryProxyRequestBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<RegistryProxyResponse> exchangeUpdate(
            final UUID organizationId,
            final UUID harborId,
            final String upstream,
            final PatchRegistryProxyRequestBody patchRegistryProxyRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(upstream, "upstream");
        Objects.requireNonNull(patchRegistryProxyRequestBody, "body");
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
                        .addPathSegments("registry/proxies")
                        .addPathSegment(Utils.pathSegment("upstream", upstream))
                        .build();
        return client.call("PATCH", url)
                .json(patchRegistryProxyRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(RegistryProxyResponse.class);
    }

    /**
     * The images a proxy cached, most recently synced first, with their upstream reference, digest,
     * sync times and scan state. Requires <code>registry:read</code> on the harbor.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param upstream the {@code upstream} path parameter
     * @return the response body
     */
    public RegistryProxyImagesResponse listImages(
            final UUID organizationId, final UUID harborId, final String upstream) {
        return listImages(organizationId, harborId, upstream, RequestOptions.none());
    }

    /**
     * The images a proxy cached, most recently synced first, with their upstream reference, digest,
     * sync times and scan state. Requires <code>registry:read</code> on the harbor.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param upstream the {@code upstream} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RegistryProxyImagesResponse listImages(
            final UUID organizationId,
            final UUID harborId,
            final String upstream,
            final RequestOptions requestOptions) {
        return exchangeListImages(organizationId, harborId, upstream, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RegistryProxyImagesResponse> exchangeListImages(
            final UUID organizationId,
            final UUID harborId,
            final String upstream,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(upstream, "upstream");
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
                        .addPathSegments("registry/proxies")
                        .addPathSegment(Utils.pathSegment("upstream", upstream))
                        .addPathSegments("images")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(RegistryProxyImagesResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List the harbor's registry proxies with their state. Requires <code>registry:read</code>
         * on the harbor.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RegistryProxiesResponse> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * List the harbor's registry proxies with their state. Requires <code>registry:read</code>
         * on the harbor.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RegistryProxiesResponse> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return RegistryViewsProxies.this
                    .exchangeList(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * Declare a registry proxy. Requires <code>registry:manage</code> on the environment.
         *
         * <p>Returns as soon as the proxy is declared; it is set up in the background.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createRegistryProxyRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<RegistryProxyResponse> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateRegistryProxyRequestBody createRegistryProxyRequestBody) {
            return create(
                    organizationId,
                    harborId,
                    createRegistryProxyRequestBody,
                    RequestOptions.none());
        }

        /**
         * Declare a registry proxy. Requires <code>registry:manage</code> on the environment.
         *
         * <p>Returns as soon as the proxy is declared; it is set up in the background.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createRegistryProxyRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RegistryProxyResponse> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateRegistryProxyRequestBody createRegistryProxyRequestBody,
                final RequestOptions requestOptions) {
            return RegistryViewsProxies.this
                    .exchangeCreate(
                            organizationId,
                            harborId,
                            createRegistryProxyRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * Remove a registry proxy. What it cached is no longer reachable; its traceability record
         * stays until the registry is deleted. Requires <code>registry:manage</code> on the
         * environment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param upstream the {@code upstream} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId, final UUID harborId, final String upstream) {
            return delete(organizationId, harborId, upstream, RequestOptions.none());
        }

        /**
         * Remove a registry proxy. What it cached is no longer reachable; its traceability record
         * stays until the registry is deleted. Requires <code>registry:manage</code> on the
         * environment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param upstream the {@code upstream} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final String upstream,
                final RequestOptions requestOptions) {
            return RegistryViewsProxies.this
                    .exchangeDelete(organizationId, harborId, upstream, requestOptions)
                    .sendRaw();
        }

        /**
         * Edit a registry proxy: replaces the egress lists attached to it. Requires the editor
         * role.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param upstream the {@code upstream} path parameter
         * @param patchRegistryProxyRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<RegistryProxyResponse> update(
                final UUID organizationId,
                final UUID harborId,
                final String upstream,
                final PatchRegistryProxyRequestBody patchRegistryProxyRequestBody) {
            return update(
                    organizationId,
                    harborId,
                    upstream,
                    patchRegistryProxyRequestBody,
                    RequestOptions.none());
        }

        /**
         * Edit a registry proxy: replaces the egress lists attached to it. Requires the editor
         * role.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param upstream the {@code upstream} path parameter
         * @param patchRegistryProxyRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RegistryProxyResponse> update(
                final UUID organizationId,
                final UUID harborId,
                final String upstream,
                final PatchRegistryProxyRequestBody patchRegistryProxyRequestBody,
                final RequestOptions requestOptions) {
            return RegistryViewsProxies.this
                    .exchangeUpdate(
                            organizationId,
                            harborId,
                            upstream,
                            patchRegistryProxyRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * The images a proxy cached, most recently synced first, with their upstream reference,
         * digest, sync times and scan state. Requires <code>registry:read</code> on the harbor.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param upstream the {@code upstream} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RegistryProxyImagesResponse> listImages(
                final UUID organizationId, final UUID harborId, final String upstream) {
            return listImages(organizationId, harborId, upstream, RequestOptions.none());
        }

        /**
         * The images a proxy cached, most recently synced first, with their upstream reference,
         * digest, sync times and scan state. Requires <code>registry:read</code> on the harbor.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param upstream the {@code upstream} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RegistryProxyImagesResponse> listImages(
                final UUID organizationId,
                final UUID harborId,
                final String upstream,
                final RequestOptions requestOptions) {
            return RegistryViewsProxies.this
                    .exchangeListImages(organizationId, harborId, upstream, requestOptions)
                    .sendRaw();
        }
    }
}
