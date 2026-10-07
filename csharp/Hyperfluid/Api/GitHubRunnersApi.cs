// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Net.Http;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization.Metadata;
using System.Threading;
using System.Threading.Tasks;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>The <c>git_hub_runners</c> operations, as <see cref="IHyperfluidClient.GitHubRunners"/> exposes them; mock it in tests.</summary>
public interface IGitHubRunnersApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IGitHubRunnersApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// List the org's <c>GithubConnection</c>s (metadata only, never credentials).
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<GithubConnectionResponse>> ListOrganizationGithubConnectionsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Create a <c>GithubConnection</c>: an org-scoped user-secret holding the GitHub
    /// credential (PAT or App key). Write-only — no read endpoint ever returns it.
    /// </summary>
    /// <remarks>
    /// <para>
    /// ## The credential is proved against GitHub before it is stored
    /// A credential is only worth storing if GitHub accepts it, and the cost of
    /// finding out later is high: an unusable credential is accepted silently
    /// today, and the first symptom is a pool that never comes online, with the
    /// real reason buried in an ARC listener log the user cannot see. So the
    /// connection is used, once, before anything is written — and if GitHub
    /// refuses it, the 400 carries GitHub's own sentence ("Bad credentials",
    /// "Integration not found", …).
    /// </para>
    /// <para>
    /// The same round trip is what makes <c>installation_id</c> optional for the App
    /// case: <c>GET /app/installations</c> answers it. See [<c>resolve_app_installation</c>].
    /// </para>
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="createGithubConnectionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<GithubConnectionResponse> CreateOrganizationGithubConnectionAsync(
        Guid organizationId,
        CreateGithubConnectionRequest createGithubConnectionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Update a <c>GithubConnection</c> in place: rotate the stored credential, and
    /// optionally move the connection to a different GitHub host.
    /// </summary>
    /// <remarks>
    /// <para>
    /// ## Why the credential is always required
    /// The stored credential is write-only — no endpoint hands one back — so there
    /// is nothing here to partially edit. Requiring it also means every update
    /// re-proves a working credential against the *effective* host before anything
    /// is overwritten, which is what makes the failure mode "GitHub refused this,
    /// nothing changed" instead of "your pools stop renewing their registration
    /// token an hour from now".
    /// </para>
    /// <para>
    /// The name is not editable: it is what every pool's <c>connection_secret_name</c>
    /// resolves through, and renaming it would orphan them. Rename = create the new
    /// one, move the pools, delete the old one.
    /// </para>
    /// <para>
    /// ## Propagation
    /// The operator re-projects each pool's <c>githubConfigSecret</c> from this secret
    /// on every reconcile, so a rotation reaches running pools on their next tick
    /// (~2 minutes for a healthy pool) with no pool edit and no restart.
    /// </para>
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="updateGithubConnectionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<GithubConnectionResponse> UpdateOrganizationGithubConnectionAsync(
        Guid organizationId,
        string name,
        UpdateGithubConnectionRequest updateGithubConnectionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Delete a <c>GithubConnection</c> by name.
    /// </summary>
    /// <remarks>
    /// Refuses while any pool still references it (409): a pool whose connection
    /// disappeared keeps its already-projected <c>githubConfigSecret</c> and then starts
    /// failing token refreshes with no local signal — delete the pools first.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteOrganizationGithubConnectionAsync(
        Guid organizationId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// List every org/user a stored connection can register a runner pool on.
    /// </summary>
    /// <remarks>
    /// <para>
    /// This is what makes the pool-create form fill itself in: the response carries
    /// the organization login (the value <c>scope</c> needs) and, for a GitHub App, the
    /// installation id — the number users were previously copying out of the tail
    /// of a GitHub settings URL.
    /// </para>
    /// <para>
    /// For an App connection the result is filtered to the installation the
    /// connection is pinned to. Offering the App's other installations would be
    /// offering pools that cannot work: ARC authenticates with one installation id,
    /// and a pool registered on a different org than that installation covers fails
    /// at listener startup. An empty result for an App connection therefore means
    /// the installation was removed on GitHub's side — which is itself the signal
    /// the user needs.
    /// </para>
    /// <para>
    /// Requires <c>secret:read</c> on the backing secret in addition to
    /// <c>forgejo_runner:read</c>: nothing is returned *from* the credential, but the
    /// credential is used to act as the organization on GitHub, and an org that
    /// denies <c>secret:read</c> to a role must not have that role drive it.
    /// </para>
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<GithubConnectionTarget>> ListOrganizationGithubConnectionTargetsAsync(
        Guid organizationId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// List all <c>GithubRunner</c> pool CRs for the harbor.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<GithubRunnerResponse>> ListAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Create a <c>GithubRunner</c> pool CR for this harbor.
    /// </summary>
    /// <remarks>
    /// Validates that the referenced <c>GithubConnection</c> exists before creating the
    /// CR (fail fast in the UI rather than at reconcile time). Returns 201; 409 if
    /// a pool with that name already exists.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createGithubRunnerRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<GithubRunnerResponse> CreateAsync(
        Guid organizationId,
        Guid harborId,
        CreateGithubRunnerRequest createGithubRunnerRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get a single <c>GithubRunner</c> pool CR by name (status polling).
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<GithubRunnerResponse> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Delete a <c>GithubRunner</c> pool CR by name.
    /// </summary>
    /// <remarks>
    /// <para>
    /// Idempotent: 204 even when already absent. The operator's finalizer tears
    /// down the <c>AutoscalingRunnerSet</c> (ARC deregisters the scale set from
    /// GitHub), the config secret, and the network policy via ownerReference GC.
    /// </para>
    /// <para>
    /// The 204 is held until the CR is observed gone (bounded — see
    /// [<c>DELETE_SETTLE_BUDGET</c>]). <c>Api::delete</c> only *marks* a finalized object,
    /// so returning on its acknowledgement made the client's post-delete refetch
    /// race the finalizer and re-render the pool it had just deleted.
    /// </para>
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Edit a <c>GithubRunner</c> pool in place.
    /// </summary>
    /// <remarks>
    /// <para>
    /// Exists because the alternative — delete and recreate — deregisters the scale
    /// set from GitHub, which drops the <c>runs-on:</c> target and interrupts whatever
    /// was running. Every field below can change without that happening.
    /// </para>
    /// <para>
    /// ## What the operator does with each field
    /// - **<c>min_runners</c> / <c>max_runners</c>** — a live resize. ARC moves the target
    ///   count on the existing <c>AutoscalingRunnerSet</c>; no pod is recreated and no
    ///   running job is touched.
    /// - **<c>flavor</c> / <c>runner_image</c>** — a template change. The runner pod spec is
    ///   rewritten, so jobs already executing finish on the old template and the
    ///   next ones start on the new one. Nothing is killed mid-job.
    /// - **<c>runner_group</c>** — re-registers the scale set into another GitHub runner
    ///   group. Brief, and the scale-set name is unchanged, so <c>runs-on:</c> keeps
    ///   working.
    /// - **<c>runs_on</c>** — deregisters the scale set and registers it again under a
    ///   new name. The one edit here that workflows can see, and the one with
    ///   downtime: GitHub will not move a registration's runner label in place, so
    ///   the <c>AutoscalingRunnerSet</c> is deleted and re-applied (its Kubernetes name
    ///   is unchanged, as is every other object). ARC drains in-flight runners
    ///   first, so no job is killed, but the pool accepts nothing until the new
    ///   registration is live, and a workflow still naming the old value queues
    ///   until it is updated. <c>""</c> hands the name back to the derived one.
    /// - **<c>extra_egress_fqdns</c>** — the pool's network policy is re-rendered. It
    ///   replaces the previous list wholesale rather than merging into it. Entries
    ///   are <c>host</c> (443/TCP) or <c>host:port</c>.
    /// - **<c>egress_mode</c>** — the pool's network policy is re-rendered, in place and
    ///   without recreating a pod. Cilium applies the new policy to the live
    ///   endpoints, so a job already running keeps its established connections and
    ///   only its *next* connect is judged by the new posture.
    /// - **<c>connection</c>** — the pool's config secret is re-projected from the new
    ///   credential. This is the rotation path: swap in a fresh App key or PAT
    ///   without the scale set ever leaving GitHub.
    /// </para>
    /// <para>
    /// <c>scope</c> is deliberately not editable; see [<c>UpdateGithubRunnerRequest</c>].
    /// </para>
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="updateGithubRunnerRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<GithubRunnerResponse> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        UpdateGithubRunnerRequest updateGithubRunnerRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>git_hub_runners</c> operations, returning the status and headers of the response with its body.</summary>
public interface IGitHubRunnersApiWithRawResponse
{
    /// <summary><see cref="IGitHubRunnersApi.ListOrganizationGithubConnectionsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<GithubConnectionResponse>>> ListOrganizationGithubConnectionsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IGitHubRunnersApi.CreateOrganizationGithubConnectionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="createGithubConnectionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<GithubConnectionResponse>> CreateOrganizationGithubConnectionAsync(
        Guid organizationId,
        CreateGithubConnectionRequest createGithubConnectionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IGitHubRunnersApi.UpdateOrganizationGithubConnectionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="updateGithubConnectionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<GithubConnectionResponse>> UpdateOrganizationGithubConnectionAsync(
        Guid organizationId,
        string name,
        UpdateGithubConnectionRequest updateGithubConnectionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IGitHubRunnersApi.DeleteOrganizationGithubConnectionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteOrganizationGithubConnectionAsync(
        Guid organizationId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IGitHubRunnersApi.ListOrganizationGithubConnectionTargetsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<GithubConnectionTarget>>> ListOrganizationGithubConnectionTargetsAsync(
        Guid organizationId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IGitHubRunnersApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<GithubRunnerResponse>>> ListAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IGitHubRunnersApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createGithubRunnerRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<GithubRunnerResponse>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        CreateGithubRunnerRequest createGithubRunnerRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IGitHubRunnersApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<GithubRunnerResponse>> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IGitHubRunnersApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IGitHubRunnersApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="updateGithubRunnerRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<GithubRunnerResponse>> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        UpdateGithubRunnerRequest updateGithubRunnerRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>git_hub_runners</c> operations. Get it from <see cref="HyperfluidClient.GitHubRunners"/>.</summary>
public sealed partial class GitHubRunnersApi : IGitHubRunnersApi
{
    internal GitHubRunnersApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IGitHubRunnersApi.WithRawResponse"/>
    public GitHubRunnersApiWithRawResponse WithRawResponse { get; }

    IGitHubRunnersApiWithRawResponse IGitHubRunnersApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<GithubConnectionResponse>> ListOrganizationGithubConnectionsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationGithubConnectionsAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<GithubConnectionResponse> CreateOrganizationGithubConnectionAsync(
        Guid organizationId,
        CreateGithubConnectionRequest createGithubConnectionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateOrganizationGithubConnectionAsync(
                organizationId,
                createGithubConnectionRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<GithubConnectionResponse> UpdateOrganizationGithubConnectionAsync(
        Guid organizationId,
        string name,
        UpdateGithubConnectionRequest updateGithubConnectionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateOrganizationGithubConnectionAsync(
                organizationId,
                name,
                updateGithubConnectionRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteOrganizationGithubConnectionAsync(
        Guid organizationId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.DeleteOrganizationGithubConnectionAsync(
            organizationId,
            name,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public async Task<List<GithubConnectionTarget>> ListOrganizationGithubConnectionTargetsAsync(
        Guid organizationId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationGithubConnectionTargetsAsync(organizationId, name, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<GithubRunnerResponse>> ListAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<GithubRunnerResponse> CreateAsync(
        Guid organizationId,
        Guid harborId,
        CreateGithubRunnerRequest createGithubRunnerRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(organizationId, harborId, createGithubRunnerRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<GithubRunnerResponse> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, harborId, name, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(organizationId, harborId, name, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<GithubRunnerResponse> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        UpdateGithubRunnerRequest updateGithubRunnerRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(organizationId, harborId, name, updateGithubRunnerRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>git_hub_runners</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class GitHubRunnersApiWithRawResponse : IGitHubRunnersApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal GitHubRunnersApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<GithubConnectionResponse>>> ListOrganizationGithubConnectionsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/github-connections",
            "git_hub_runners.list_organization_github_connections"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListGithubConnectionResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<GithubConnectionResponse>> CreateOrganizationGithubConnectionAsync(
        Guid organizationId,
        CreateGithubConnectionRequest createGithubConnectionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createGithubConnectionRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/github-connections",
            "git_hub_runners.create_organization_github_connection"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createGithubConnectionRequest, HyperfluidJsonContext.Default.CreateGithubConnectionRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.GithubConnectionResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<GithubConnectionResponse>> UpdateOrganizationGithubConnectionAsync(
        Guid organizationId,
        string name,
        UpdateGithubConnectionRequest updateGithubConnectionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);
        ArgumentNullException.ThrowIfNull(updateGithubConnectionRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/github-connections/{Uri.EscapeDataString(name)}",
            "git_hub_runners.update_organization_github_connection"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(updateGithubConnectionRequest, HyperfluidJsonContext.Default.UpdateGithubConnectionRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.GithubConnectionResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteOrganizationGithubConnectionAsync(
        Guid organizationId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/github-connections/{Uri.EscapeDataString(name)}",
            "git_hub_runners.delete_organization_github_connection"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<GithubConnectionTarget>>> ListOrganizationGithubConnectionTargetsAsync(
        Guid organizationId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/github-connections/{Uri.EscapeDataString(name)}/targets",
            "git_hub_runners.list_organization_github_connection_targets"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListGithubConnectionTarget,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<GithubRunnerResponse>>> ListAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/github-runners",
            "git_hub_runners.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListGithubRunnerResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<GithubRunnerResponse>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        CreateGithubRunnerRequest createGithubRunnerRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createGithubRunnerRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/github-runners",
            "git_hub_runners.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createGithubRunnerRequest, HyperfluidJsonContext.Default.CreateGithubRunnerRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.GithubRunnerResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<GithubRunnerResponse>> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/github-runners/{Uri.EscapeDataString(name)}",
            "git_hub_runners.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.GithubRunnerResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/github-runners/{Uri.EscapeDataString(name)}",
            "git_hub_runners.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<GithubRunnerResponse>> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        UpdateGithubRunnerRequest updateGithubRunnerRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);
        ArgumentNullException.ThrowIfNull(updateGithubRunnerRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/github-runners/{Uri.EscapeDataString(name)}",
            "git_hub_runners.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(updateGithubRunnerRequest, HyperfluidJsonContext.Default.UpdateGithubRunnerRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.GithubRunnerResponse,
            requestOptions,
            cancellationToken
        );
    }
}
