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
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<GithubConnectionResponse>>() {});
    }

    /**
     * Create a <code>GithubConnection</code>: an org-scoped user-secret holding the GitHub
     * credential (PAT or App key). Write-only — no read endpoint ever returns it.
     *
     * <p>## The credential is proved against GitHub before it is stored A credential is only worth
     * storing if GitHub accepts it, and the cost of finding out later is high: an unusable
     * credential is accepted silently today, and the first symptom is a pool that never comes
     * online, with the real reason buried in an ARC listener log the user cannot see. So the
     * connection is used, once, before anything is written — and if GitHub refuses it, the 400
     * carries GitHub's own sentence ("Bad credentials", "Integration not found", …).
     *
     * <p>The same round trip is what makes <code>installation_id</code> optional for the App case:
     * <code>GET /app/installations</code> answers it. See [<code>resolve_app_installation</code>].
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
     * <p>## The credential is proved against GitHub before it is stored A credential is only worth
     * storing if GitHub accepts it, and the cost of finding out later is high: an unusable
     * credential is accepted silently today, and the first symptom is a pool that never comes
     * online, with the real reason buried in an ARC listener log the user cannot see. So the
     * connection is used, once, before anything is written — and if GitHub refuses it, the 400
     * carries GitHub's own sentence ("Bad credentials", "Integration not found", …).
     *
     * <p>The same round trip is what makes <code>installation_id</code> optional for the App case:
     * <code>GET /app/installations</code> answers it. See [<code>resolve_app_installation</code>].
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
                        "404",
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
     * <p>## Why the credential is always required The stored credential is write-only — no endpoint
     * hands one back — so there is nothing here to partially edit. Requiring it also means every
     * update re-proves a working credential against the *effective* host before anything is
     * overwritten, which is what makes the failure mode "GitHub refused this, nothing changed"
     * instead of "your pools stop renewing their registration token an hour from now".
     *
     * <p>The name is not editable: it is what every pool's <code>connection_secret_name</code>
     * resolves through, and renaming it would orphan them. Rename = create the new one, move the
     * pools, delete the old one.
     *
     * <p>## Propagation The operator re-projects each pool's <code>githubConfigSecret</code> from
     * this secret on every reconcile, so a rotation reaches running pools on their next tick (~2
     * minutes for a healthy pool) with no pool edit and no restart.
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
     * <p>## Why the credential is always required The stored credential is write-only — no endpoint
     * hands one back — so there is nothing here to partially edit. Requiring it also means every
     * update re-proves a working credential against the *effective* host before anything is
     * overwritten, which is what makes the failure mode "GitHub refused this, nothing changed"
     * instead of "your pools stop renewing their registration token an hour from now".
     *
     * <p>The name is not editable: it is what every pool's <code>connection_secret_name</code>
     * resolves through, and renaming it would orphan them. Rename = create the new one, move the
     * pools, delete the old one.
     *
     * <p>## Propagation The operator re-projects each pool's <code>githubConfigSecret</code> from
     * this secret on every reconcile, so a rotation reaches running pools on their next tick (~2
     * minutes for a healthy pool) with no pool edit and no restart.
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
     * <p>Refuses while any pool still references it (409): a pool whose connection disappeared
     * keeps its already-projected <code>githubConfigSecret</code> and then starts failing token
     * refreshes with no local signal — delete the pools first.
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
     * <p>Refuses while any pool still references it (409): a pool whose connection disappeared
     * keeps its already-projected <code>githubConfigSecret</code> and then starts failing token
     * refreshes with no local signal — delete the pools first.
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
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * List every org/user a stored connection can register a runner pool on.
     *
     * <p>This is what makes the pool-create form fill itself in: the response carries the
     * organization login (the value <code>scope</code> needs) and, for a GitHub App, the
     * installation id — the number users were previously copying out of the tail of a GitHub
     * settings URL.
     *
     * <p>For an App connection the result is filtered to the installation the connection is pinned
     * to. Offering the App's other installations would be offering pools that cannot work: ARC
     * authenticates with one installation id, and a pool registered on a different org than that
     * installation covers fails at listener startup. An empty result for an App connection
     * therefore means the installation was removed on GitHub's side — which is itself the signal
     * the user needs.
     *
     * <p>Requires <code>secret:read</code> on the backing secret in addition to <code>
     * forgejo_runner:read</code>: nothing is returned *from* the credential, but the credential is
     * used to act as the organization on GitHub, and an org that denies <code>secret:read</code> to
     * a role must not have that role drive it.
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
     * <p>This is what makes the pool-create form fill itself in: the response carries the
     * organization login (the value <code>scope</code> needs) and, for a GitHub App, the
     * installation id — the number users were previously copying out of the tail of a GitHub
     * settings URL.
     *
     * <p>For an App connection the result is filtered to the installation the connection is pinned
     * to. Offering the App's other installations would be offering pools that cannot work: ARC
     * authenticates with one installation id, and a pool registered on a different org than that
     * installation covers fails at listener startup. An empty result for an App connection
     * therefore means the installation was removed on GitHub's side — which is itself the signal
     * the user needs.
     *
     * <p>Requires <code>secret:read</code> on the backing secret in addition to <code>
     * forgejo_runner:read</code>: nothing is returned *from* the credential, but the credential is
     * used to act as the organization on GitHub, and an org that denies <code>secret:read</code> to
     * a role must not have that role drive it.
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
     * List all <code>GithubRunner</code> pool CRs for the harbor.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<GithubRunnerResponse> list(final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * List all <code>GithubRunner</code> pool CRs for the harbor.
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
     * Create a <code>GithubRunner</code> pool CR for this harbor.
     *
     * <p>Validates that the referenced <code>GithubConnection</code> exists before creating the CR
     * (fail fast in the UI rather than at reconcile time). Returns 201; 409 if a pool with that
     * name already exists.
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
     * Create a <code>GithubRunner</code> pool CR for this harbor.
     *
     * <p>Validates that the referenced <code>GithubConnection</code> exists before creating the CR
     * (fail fast in the UI rather than at reconcile time). Returns 201; 409 if a pool with that
     * name already exists.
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
     * Get a single <code>GithubRunner</code> pool CR by name (status polling).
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
     * Get a single <code>GithubRunner</code> pool CR by name (status polling).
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
     * Delete a <code>GithubRunner</code> pool CR by name.
     *
     * <p>Idempotent: 204 even when already absent. The operator's finalizer tears down the <code>
     * AutoscalingRunnerSet</code> (ARC deregisters the scale set from GitHub), the config secret,
     * and the network policy via ownerReference GC.
     *
     * <p>The 204 is held until the CR is observed gone (bounded — see [<code>DELETE_SETTLE_BUDGET
     * </code>]). <code>Api::delete</code> only *marks* a finalized object, so returning on its
     * acknowledgement made the client's post-delete refetch race the finalizer and re-render the
     * pool it had just deleted.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     */
    public void delete(final UUID organizationId, final UUID harborId, final String name) {
        delete(organizationId, harborId, name, RequestOptions.none());
    }

    /**
     * Delete a <code>GithubRunner</code> pool CR by name.
     *
     * <p>Idempotent: 204 even when already absent. The operator's finalizer tears down the <code>
     * AutoscalingRunnerSet</code> (ARC deregisters the scale set from GitHub), the config secret,
     * and the network policy via ownerReference GC.
     *
     * <p>The 204 is held until the CR is observed gone (bounded — see [<code>DELETE_SETTLE_BUDGET
     * </code>]). <code>Api::delete</code> only *marks* a finalized object, so returning on its
     * acknowledgement made the client's post-delete refetch race the finalizer and re-render the
     * pool it had just deleted.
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
     * <p>Exists because the alternative — delete and recreate — deregisters the scale set from
     * GitHub, which drops the <code>runs-on:</code> target and interrupts whatever was running.
     * Every field below can change without that happening.
     *
     * <p>## What the operator does with each field - **<code>min_runners</code> / <code>max_runners
     * </code>** — a live resize. ARC moves the target count on the existing <code>
     * AutoscalingRunnerSet</code>; no pod is recreated and no running job is touched. - **<code>
     * flavor</code> / <code>runner_image</code>** — a template change. The runner pod spec is
     * rewritten, so jobs already executing finish on the old template and the next ones start on
     * the new one. Nothing is killed mid-job. - **<code>runner_group</code>** — re-registers the
     * scale set into another GitHub runner group. Brief, and the scale-set name is unchanged, so
     * <code>runs-on:</code> keeps working. - **<code>runs_on</code>** — deregisters the scale set
     * and registers it again under a new name. The one edit here that workflows can see, and the
     * one with downtime: GitHub will not move a registration's runner label in place, so the <code>
     * AutoscalingRunnerSet</code> is deleted and re-applied (its Kubernetes name is unchanged, as
     * is every other object). ARC drains in-flight runners first, so no job is killed, but the pool
     * accepts nothing until the new registration is live, and a workflow still naming the old value
     * queues until it is updated. <code>""</code> hands the name back to the derived one. - **
     * <code>extra_egress_fqdns</code>** — the pool's network policy is re-rendered. It replaces the
     * previous list wholesale rather than merging into it. Entries are <code>host</code> (443/TCP)
     * or <code>host:port</code>. - **<code>egress_mode</code>** — the pool's network policy is
     * re-rendered, in place and without recreating a pod. Cilium applies the new policy to the live
     * endpoints, so a job already running keeps its established connections and only its *next*
     * connect is judged by the new posture. - **<code>connection</code>** — the pool's config
     * secret is re-projected from the new credential. This is the rotation path: swap in a fresh
     * App key or PAT without the scale set ever leaving GitHub. <code>scope</code> is deliberately
     * not editable; see [<code>UpdateGithubRunnerRequest</code>].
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
     * <p>Exists because the alternative — delete and recreate — deregisters the scale set from
     * GitHub, which drops the <code>runs-on:</code> target and interrupts whatever was running.
     * Every field below can change without that happening.
     *
     * <p>## What the operator does with each field - **<code>min_runners</code> / <code>max_runners
     * </code>** — a live resize. ARC moves the target count on the existing <code>
     * AutoscalingRunnerSet</code>; no pod is recreated and no running job is touched. - **<code>
     * flavor</code> / <code>runner_image</code>** — a template change. The runner pod spec is
     * rewritten, so jobs already executing finish on the old template and the next ones start on
     * the new one. Nothing is killed mid-job. - **<code>runner_group</code>** — re-registers the
     * scale set into another GitHub runner group. Brief, and the scale-set name is unchanged, so
     * <code>runs-on:</code> keeps working. - **<code>runs_on</code>** — deregisters the scale set
     * and registers it again under a new name. The one edit here that workflows can see, and the
     * one with downtime: GitHub will not move a registration's runner label in place, so the <code>
     * AutoscalingRunnerSet</code> is deleted and re-applied (its Kubernetes name is unchanged, as
     * is every other object). ARC drains in-flight runners first, so no job is killed, but the pool
     * accepts nothing until the new registration is live, and a workflow still naming the old value
     * queues until it is updated. <code>""</code> hands the name back to the derived one. - **
     * <code>extra_egress_fqdns</code>** — the pool's network policy is re-rendered. It replaces the
     * previous list wholesale rather than merging into it. Entries are <code>host</code> (443/TCP)
     * or <code>host:port</code>. - **<code>egress_mode</code>** — the pool's network policy is
     * re-rendered, in place and without recreating a pod. Cilium applies the new policy to the live
     * endpoints, so a job already running keeps its established connections and only its *next*
     * connect is judged by the new posture. - **<code>connection</code>** — the pool's config
     * secret is re-projected from the new credential. This is the rotation path: swap in a fresh
     * App key or PAT without the scale set ever leaving GitHub. <code>scope</code> is deliberately
     * not editable; see [<code>UpdateGithubRunnerRequest</code>].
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
         * <p>## The credential is proved against GitHub before it is stored A credential is only
         * worth storing if GitHub accepts it, and the cost of finding out later is high: an
         * unusable credential is accepted silently today, and the first symptom is a pool that
         * never comes online, with the real reason buried in an ARC listener log the user cannot
         * see. So the connection is used, once, before anything is written — and if GitHub refuses
         * it, the 400 carries GitHub's own sentence ("Bad credentials", "Integration not found",
         * …).
         *
         * <p>The same round trip is what makes <code>installation_id</code> optional for the App
         * case: <code>GET /app/installations</code> answers it. See [<code>resolve_app_installation
         * </code>].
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
         * <p>## The credential is proved against GitHub before it is stored A credential is only
         * worth storing if GitHub accepts it, and the cost of finding out later is high: an
         * unusable credential is accepted silently today, and the first symptom is a pool that
         * never comes online, with the real reason buried in an ARC listener log the user cannot
         * see. So the connection is used, once, before anything is written — and if GitHub refuses
         * it, the 400 carries GitHub's own sentence ("Bad credentials", "Integration not found",
         * …).
         *
         * <p>The same round trip is what makes <code>installation_id</code> optional for the App
         * case: <code>GET /app/installations</code> answers it. See [<code>resolve_app_installation
         * </code>].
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
         * <p>## Why the credential is always required The stored credential is write-only — no
         * endpoint hands one back — so there is nothing here to partially edit. Requiring it also
         * means every update re-proves a working credential against the *effective* host before
         * anything is overwritten, which is what makes the failure mode "GitHub refused this,
         * nothing changed" instead of "your pools stop renewing their registration token an hour
         * from now".
         *
         * <p>The name is not editable: it is what every pool's <code>connection_secret_name</code>
         * resolves through, and renaming it would orphan them. Rename = create the new one, move
         * the pools, delete the old one.
         *
         * <p>## Propagation The operator re-projects each pool's <code>githubConfigSecret</code>
         * from this secret on every reconcile, so a rotation reaches running pools on their next
         * tick (~2 minutes for a healthy pool) with no pool edit and no restart.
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
         * <p>## Why the credential is always required The stored credential is write-only — no
         * endpoint hands one back — so there is nothing here to partially edit. Requiring it also
         * means every update re-proves a working credential against the *effective* host before
         * anything is overwritten, which is what makes the failure mode "GitHub refused this,
         * nothing changed" instead of "your pools stop renewing their registration token an hour
         * from now".
         *
         * <p>The name is not editable: it is what every pool's <code>connection_secret_name</code>
         * resolves through, and renaming it would orphan them. Rename = create the new one, move
         * the pools, delete the old one.
         *
         * <p>## Propagation The operator re-projects each pool's <code>githubConfigSecret</code>
         * from this secret on every reconcile, so a rotation reaches running pools on their next
         * tick (~2 minutes for a healthy pool) with no pool edit and no restart.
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
         * <p>Refuses while any pool still references it (409): a pool whose connection disappeared
         * keeps its already-projected <code>githubConfigSecret</code> and then starts failing token
         * refreshes with no local signal — delete the pools first.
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
         * <p>Refuses while any pool still references it (409): a pool whose connection disappeared
         * keeps its already-projected <code>githubConfigSecret</code> and then starts failing token
         * refreshes with no local signal — delete the pools first.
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
         * <p>This is what makes the pool-create form fill itself in: the response carries the
         * organization login (the value <code>scope</code> needs) and, for a GitHub App, the
         * installation id — the number users were previously copying out of the tail of a GitHub
         * settings URL.
         *
         * <p>For an App connection the result is filtered to the installation the connection is
         * pinned to. Offering the App's other installations would be offering pools that cannot
         * work: ARC authenticates with one installation id, and a pool registered on a different
         * org than that installation covers fails at listener startup. An empty result for an App
         * connection therefore means the installation was removed on GitHub's side — which is
         * itself the signal the user needs.
         *
         * <p>Requires <code>secret:read</code> on the backing secret in addition to <code>
         * forgejo_runner:read</code>: nothing is returned *from* the credential, but the credential
         * is used to act as the organization on GitHub, and an org that denies <code>secret:read
         * </code> to a role must not have that role drive it.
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
         * <p>This is what makes the pool-create form fill itself in: the response carries the
         * organization login (the value <code>scope</code> needs) and, for a GitHub App, the
         * installation id — the number users were previously copying out of the tail of a GitHub
         * settings URL.
         *
         * <p>For an App connection the result is filtered to the installation the connection is
         * pinned to. Offering the App's other installations would be offering pools that cannot
         * work: ARC authenticates with one installation id, and a pool registered on a different
         * org than that installation covers fails at listener startup. An empty result for an App
         * connection therefore means the installation was removed on GitHub's side — which is
         * itself the signal the user needs.
         *
         * <p>Requires <code>secret:read</code> on the backing secret in addition to <code>
         * forgejo_runner:read</code>: nothing is returned *from* the credential, but the credential
         * is used to act as the organization on GitHub, and an org that denies <code>secret:read
         * </code> to a role must not have that role drive it.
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
         * List all <code>GithubRunner</code> pool CRs for the harbor.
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
         * List all <code>GithubRunner</code> pool CRs for the harbor.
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
         * Create a <code>GithubRunner</code> pool CR for this harbor.
         *
         * <p>Validates that the referenced <code>GithubConnection</code> exists before creating the
         * CR (fail fast in the UI rather than at reconcile time). Returns 201; 409 if a pool with
         * that name already exists.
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
         * Create a <code>GithubRunner</code> pool CR for this harbor.
         *
         * <p>Validates that the referenced <code>GithubConnection</code> exists before creating the
         * CR (fail fast in the UI rather than at reconcile time). Returns 201; 409 if a pool with
         * that name already exists.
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
         * Get a single <code>GithubRunner</code> pool CR by name (status polling).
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
         * Get a single <code>GithubRunner</code> pool CR by name (status polling).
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
         * Delete a <code>GithubRunner</code> pool CR by name.
         *
         * <p>Idempotent: 204 even when already absent. The operator's finalizer tears down the
         * <code>AutoscalingRunnerSet</code> (ARC deregisters the scale set from GitHub), the config
         * secret, and the network policy via ownerReference GC.
         *
         * <p>The 204 is held until the CR is observed gone (bounded — see [<code>
         * DELETE_SETTLE_BUDGET</code>]). <code>Api::delete</code> only *marks* a finalized object,
         * so returning on its acknowledgement made the client's post-delete refetch race the
         * finalizer and re-render the pool it had just deleted.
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
         * Delete a <code>GithubRunner</code> pool CR by name.
         *
         * <p>Idempotent: 204 even when already absent. The operator's finalizer tears down the
         * <code>AutoscalingRunnerSet</code> (ARC deregisters the scale set from GitHub), the config
         * secret, and the network policy via ownerReference GC.
         *
         * <p>The 204 is held until the CR is observed gone (bounded — see [<code>
         * DELETE_SETTLE_BUDGET</code>]). <code>Api::delete</code> only *marks* a finalized object,
         * so returning on its acknowledgement made the client's post-delete refetch race the
         * finalizer and re-render the pool it had just deleted.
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
         * <p>Exists because the alternative — delete and recreate — deregisters the scale set from
         * GitHub, which drops the <code>runs-on:</code> target and interrupts whatever was running.
         * Every field below can change without that happening.
         *
         * <p>## What the operator does with each field - **<code>min_runners</code> / <code>
         * max_runners</code>** — a live resize. ARC moves the target count on the existing <code>
         * AutoscalingRunnerSet</code>; no pod is recreated and no running job is touched. - **
         * <code>flavor</code> / <code>runner_image</code>** — a template change. The runner pod
         * spec is rewritten, so jobs already executing finish on the old template and the next ones
         * start on the new one. Nothing is killed mid-job. - **<code>runner_group</code>** —
         * re-registers the scale set into another GitHub runner group. Brief, and the scale-set
         * name is unchanged, so <code>runs-on:</code> keeps working. - **<code>runs_on</code>** —
         * deregisters the scale set and registers it again under a new name. The one edit here that
         * workflows can see, and the one with downtime: GitHub will not move a registration's
         * runner label in place, so the <code>AutoscalingRunnerSet</code> is deleted and re-applied
         * (its Kubernetes name is unchanged, as is every other object). ARC drains in-flight
         * runners first, so no job is killed, but the pool accepts nothing until the new
         * registration is live, and a workflow still naming the old value queues until it is
         * updated. <code>""</code> hands the name back to the derived one. - **<code>
         * extra_egress_fqdns</code>** — the pool's network policy is re-rendered. It replaces the
         * previous list wholesale rather than merging into it. Entries are <code>host</code>
         * (443/TCP) or <code>host:port</code>. - **<code>egress_mode</code>** — the pool's network
         * policy is re-rendered, in place and without recreating a pod. Cilium applies the new
         * policy to the live endpoints, so a job already running keeps its established connections
         * and only its *next* connect is judged by the new posture. - **<code>connection</code>** —
         * the pool's config secret is re-projected from the new credential. This is the rotation
         * path: swap in a fresh App key or PAT without the scale set ever leaving GitHub. <code>
         * scope</code> is deliberately not editable; see [<code>UpdateGithubRunnerRequest</code>].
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
         * <p>Exists because the alternative — delete and recreate — deregisters the scale set from
         * GitHub, which drops the <code>runs-on:</code> target and interrupts whatever was running.
         * Every field below can change without that happening.
         *
         * <p>## What the operator does with each field - **<code>min_runners</code> / <code>
         * max_runners</code>** — a live resize. ARC moves the target count on the existing <code>
         * AutoscalingRunnerSet</code>; no pod is recreated and no running job is touched. - **
         * <code>flavor</code> / <code>runner_image</code>** — a template change. The runner pod
         * spec is rewritten, so jobs already executing finish on the old template and the next ones
         * start on the new one. Nothing is killed mid-job. - **<code>runner_group</code>** —
         * re-registers the scale set into another GitHub runner group. Brief, and the scale-set
         * name is unchanged, so <code>runs-on:</code> keeps working. - **<code>runs_on</code>** —
         * deregisters the scale set and registers it again under a new name. The one edit here that
         * workflows can see, and the one with downtime: GitHub will not move a registration's
         * runner label in place, so the <code>AutoscalingRunnerSet</code> is deleted and re-applied
         * (its Kubernetes name is unchanged, as is every other object). ARC drains in-flight
         * runners first, so no job is killed, but the pool accepts nothing until the new
         * registration is live, and a workflow still naming the old value queues until it is
         * updated. <code>""</code> hands the name back to the derived one. - **<code>
         * extra_egress_fqdns</code>** — the pool's network policy is re-rendered. It replaces the
         * previous list wholesale rather than merging into it. Entries are <code>host</code>
         * (443/TCP) or <code>host:port</code>. - **<code>egress_mode</code>** — the pool's network
         * policy is re-rendered, in place and without recreating a pod. Cilium applies the new
         * policy to the live endpoints, so a job already running keeps its established connections
         * and only its *next* connect is judged by the new posture. - **<code>connection</code>** —
         * the pool's config secret is re-projected from the new credential. This is the rotation
         * path: swap in a fresh App key or PAT without the scale set ever leaving GitHub. <code>
         * scope</code> is deliberately not editable; see [<code>UpdateGithubRunnerRequest</code>].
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
