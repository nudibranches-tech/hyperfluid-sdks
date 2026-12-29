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
     * List the environment's Forgejo runners.
     *
     * <p>The runners of other environments are not listed.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<ForgejoRunnerResponse> list(final UUID organizationId, final UUID harborId) {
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
     * Create a runner for the environment's forge. 409 if a runner with that name already exists.
     *
     * <p>The forge coordinates are resolved automatically from <code>harbor_id</code> — the caller
     * never supplies <code>forge_namespace</code> or <code>forge_container_app</code> directly.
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
     * Create a runner for the environment's forge. 409 if a runner with that name already exists.
     *
     * <p>The forge coordinates are resolved automatically from <code>harbor_id</code> — the caller
     * never supplies <code>forge_namespace</code> or <code>forge_container_app</code> directly.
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
     * Get a Forgejo runner by name.
     *
     * <p>Useful for polling status while the platform provisions the runner.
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
     * Get a Forgejo runner by name.
     *
     * <p>Useful for polling status while the platform provisions the runner.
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
     * Delete a Forgejo runner by name.
     *
     * <p>Idempotent: returns 204 even when the runner does not exist.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     */
    public void delete(final UUID organizationId, final UUID harborId, final String name) {
        delete(organizationId, harborId, name, RequestOptions.none());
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
         * List the environment's Forgejo runners.
         *
         * <p>The runners of other environments are not listed.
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
         * List the environment's Forgejo runners.
         *
         * <p>The runners of other environments are not listed.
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
         * Get a Forgejo runner by name.
         *
         * <p>Useful for polling status while the platform provisions the runner.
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
         * Get a Forgejo runner by name.
         *
         * <p>Useful for polling status while the platform provisions the runner.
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
         * Delete a Forgejo runner by name.
         *
         * <p>Idempotent: returns 204 even when the runner does not exist.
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
         * Delete a Forgejo runner by name.
         *
         * <p>Idempotent: returns 204 even when the runner does not exist.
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
