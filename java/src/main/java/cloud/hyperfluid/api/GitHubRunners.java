// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateGithubConnectionRequest;
import cloud.hyperfluid.models.CreateGithubRunnerRequest;
import cloud.hyperfluid.models.GithubConnectionResponse;
import cloud.hyperfluid.models.GithubConnectionTarget;
import cloud.hyperfluid.models.GithubRunnerResponse;
import cloud.hyperfluid.models.UpdateGithubConnectionRequest;
import cloud.hyperfluid.models.UpdateGithubRunnerRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code git_hub_runners} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class GitHubRunners {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public GitHubRunners(HyperfluidHttpClient client) {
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
     * List the org's <code>GithubConnection</code>s (metadata only, never credentials).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<GithubConnectionResponse> listOrganizationGithubConnections(
            final UUID organizationId) {
        return listOrganizationGithubConnections(organizationId, RequestOptions.none());
    }

    /**
     * List the org's <code>GithubConnection</code>s (metadata only, never credentials).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<GithubConnectionResponse> listOrganizationGithubConnections(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationGithubConnections(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<GithubConnectionResponse>>
            exchangeListOrganizationGithubConnections(
                    final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("github-connections")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<GithubConnectionResponse>>() {});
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
     * @return the response body
     */
    public GithubConnectionResponse createOrganizationGithubConnection(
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
     * @return the response body
     */
    public GithubConnectionResponse createOrganizationGithubConnection(
            final UUID organizationId,
            final CreateGithubConnectionRequest createGithubConnectionRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateOrganizationGithubConnection(
                        organizationId, createGithubConnectionRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<GithubConnectionResponse>
            exchangeCreateOrganizationGithubConnection(
                    final UUID organizationId,
                    final CreateGithubConnectionRequest createGithubConnectionRequest,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createGithubConnectionRequest, "body");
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
                        .addPathSegments("github-connections")
                        .build();
        return client.call("POST", url)
                .json(createGithubConnectionRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "409",
                        "500",
                        "502")
                .options(requestOptions)
                .returning(GithubConnectionResponse.class);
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
     * @return the response body
     */
    public GithubConnectionResponse updateOrganizationGithubConnection(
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
     * @return the response body
     */
    public GithubConnectionResponse updateOrganizationGithubConnection(
            final UUID organizationId,
            final String name,
            final UpdateGithubConnectionRequest updateGithubConnectionRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateOrganizationGithubConnection(
                        organizationId, name, updateGithubConnectionRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<GithubConnectionResponse>
            exchangeUpdateOrganizationGithubConnection(
                    final UUID organizationId,
                    final String name,
                    final UpdateGithubConnectionRequest updateGithubConnectionRequest,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(updateGithubConnectionRequest, "body");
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
                        .addPathSegments("github-connections")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("PUT", url)
                .json(updateGithubConnectionRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500",
                        "502")
                .options(requestOptions)
                .returning(GithubConnectionResponse.class);
    }

    /**
     * Delete a <code>GithubConnection</code> by name.
     *
     * <p>Answers 409 while a pool still references the connection: delete its pools first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     */
    public void deleteOrganizationGithubConnection(final UUID organizationId, final String name) {
        deleteOrganizationGithubConnection(organizationId, name, RequestOptions.none());
    }

    /**
     * Delete a <code>GithubConnection</code> by name.
     *
     * <p>Answers 409 while a pool still references the connection: delete its pools first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationGithubConnection(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        exchangeDeleteOrganizationGithubConnection(organizationId, name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationGithubConnection(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("github-connections")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * List every org/user a stored connection can register a runner pool on.
     *
     * <p>Each target carries the organization login (the value <code>scope</code> needs) and, for a
     * GitHub App, the installation id.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body
     */
    public List<GithubConnectionTarget> listOrganizationGithubConnectionTargets(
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
     * @return the response body
     */
    public List<GithubConnectionTarget> listOrganizationGithubConnectionTargets(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return exchangeListOrganizationGithubConnectionTargets(organizationId, name, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<GithubConnectionTarget>>
            exchangeListOrganizationGithubConnectionTargets(
                    final UUID organizationId,
                    final String name,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("github-connections")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .addPathSegments("targets")
                        .build();
        return client.call("GET", url)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "500",
                        "502")
                .options(requestOptions)
                .returning(new TypeReference<List<GithubConnectionTarget>>() {});
    }

    /**
     * List the environment's GitHub runner pools.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<GithubRunnerResponse> list(final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * List the environment's GitHub runner pools.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<GithubRunnerResponse> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<GithubRunnerResponse>> exchangeList(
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
                        .addPathSegments("github-runners")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<GithubRunnerResponse>>() {});
    }

    /**
     * Create a GitHub runner pool in the environment. 409 if a pool with that name already exists.
     *
     * <p>The GitHub connection it names must exist.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createGithubRunnerRequest the request body
     * @return the response body
     */
    public GithubRunnerResponse create(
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
     * @return the response body
     */
    public GithubRunnerResponse create(
            final UUID organizationId,
            final UUID harborId,
            final CreateGithubRunnerRequest createGithubRunnerRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, harborId, createGithubRunnerRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<GithubRunnerResponse> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final CreateGithubRunnerRequest createGithubRunnerRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createGithubRunnerRequest, "body");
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
                        .addPathSegments("github-runners")
                        .build();
        return client.call("POST", url)
                .json(createGithubRunnerRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(GithubRunnerResponse.class);
    }

    /**
     * Get a GitHub runner pool and its status by name.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body
     */
    public GithubRunnerResponse retrieve(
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
     * @return the response body
     */
    public GithubRunnerResponse retrieve(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<GithubRunnerResponse> exchangeRetrieve(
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
                        .addPathSegments("github-runners")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(GithubRunnerResponse.class);
    }

    /**
     * Delete a GitHub runner pool by name.
     *
     * <p>Idempotent: 204 even when already absent.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     */
    public void delete(final UUID organizationId, final UUID harborId, final String name) {
        delete(organizationId, harborId, name, RequestOptions.none());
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
                        .addPathSegments("github-runners")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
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
     * @return the response body
     */
    public GithubRunnerResponse update(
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
     * @return the response body
     */
    public GithubRunnerResponse update(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final UpdateGithubRunnerRequest updateGithubRunnerRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(
                        organizationId, harborId, name, updateGithubRunnerRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<GithubRunnerResponse> exchangeUpdate(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final UpdateGithubRunnerRequest updateGithubRunnerRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(updateGithubRunnerRequest, "body");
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
                        .addPathSegments("github-runners")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("PATCH", url)
                .json(updateGithubRunnerRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(GithubRunnerResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List the org's <code>GithubConnection</code>s (metadata only, never credentials).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<GithubConnectionResponse>> listOrganizationGithubConnections(
                final UUID organizationId) {
            return listOrganizationGithubConnections(organizationId, RequestOptions.none());
        }

        /**
         * List the org's <code>GithubConnection</code>s (metadata only, never credentials).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<GithubConnectionResponse>> listOrganizationGithubConnections(
                final UUID organizationId, final RequestOptions requestOptions) {
            return GitHubRunners.this
                    .exchangeListOrganizationGithubConnections(organizationId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<GithubConnectionResponse> createOrganizationGithubConnection(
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
         * @return the status, headers and body
         */
        public ApiResponse<GithubConnectionResponse> createOrganizationGithubConnection(
                final UUID organizationId,
                final CreateGithubConnectionRequest createGithubConnectionRequest,
                final RequestOptions requestOptions) {
            return GitHubRunners.this
                    .exchangeCreateOrganizationGithubConnection(
                            organizationId, createGithubConnectionRequest, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<GithubConnectionResponse> updateOrganizationGithubConnection(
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
         * @return the status, headers and body
         */
        public ApiResponse<GithubConnectionResponse> updateOrganizationGithubConnection(
                final UUID organizationId,
                final String name,
                final UpdateGithubConnectionRequest updateGithubConnectionRequest,
                final RequestOptions requestOptions) {
            return GitHubRunners.this
                    .exchangeUpdateOrganizationGithubConnection(
                            organizationId, name, updateGithubConnectionRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Delete a <code>GithubConnection</code> by name.
         *
         * <p>Answers 409 while a pool still references the connection: delete its pools first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationGithubConnection(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationGithubConnection(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return GitHubRunners.this
                    .exchangeDeleteOrganizationGithubConnection(
                            organizationId, name, requestOptions)
                    .sendRaw();
        }

        /**
         * List every org/user a stored connection can register a runner pool on.
         *
         * <p>Each target carries the organization login (the value <code>scope</code> needs) and,
         * for a GitHub App, the installation id.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<GithubConnectionTarget>> listOrganizationGithubConnectionTargets(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<GithubConnectionTarget>> listOrganizationGithubConnectionTargets(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return GitHubRunners.this
                    .exchangeListOrganizationGithubConnectionTargets(
                            organizationId, name, requestOptions)
                    .sendRaw();
        }

        /**
         * List the environment's GitHub runner pools.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<GithubRunnerResponse>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * List the environment's GitHub runner pools.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<GithubRunnerResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return GitHubRunners.this
                    .exchangeList(organizationId, harborId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<GithubRunnerResponse> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<GithubRunnerResponse> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateGithubRunnerRequest createGithubRunnerRequest,
                final RequestOptions requestOptions) {
            return GitHubRunners.this
                    .exchangeCreate(
                            organizationId, harborId, createGithubRunnerRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a GitHub runner pool and its status by name.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<GithubRunnerResponse> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<GithubRunnerResponse> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return GitHubRunners.this
                    .exchangeRetrieve(organizationId, harborId, name, requestOptions)
                    .sendRaw();
        }

        /**
         * Delete a GitHub runner pool by name.
         *
         * <p>Idempotent: 204 even when already absent.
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
         * Delete a GitHub runner pool by name.
         *
         * <p>Idempotent: 204 even when already absent.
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
            return GitHubRunners.this
                    .exchangeDelete(organizationId, harborId, name, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<GithubRunnerResponse> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<GithubRunnerResponse> update(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final UpdateGithubRunnerRequest updateGithubRunnerRequest,
                final RequestOptions requestOptions) {
            return GitHubRunners.this
                    .exchangeUpdate(
                            organizationId,
                            harborId,
                            name,
                            updateGithubRunnerRequest,
                            requestOptions)
                    .sendRaw();
        }
    }
}
