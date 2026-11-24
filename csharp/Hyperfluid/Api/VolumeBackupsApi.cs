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

/// <summary>The <c>volume_backups</c> operations, as <see cref="IHyperfluidClient.VolumeBackups"/> exposes them; mock it in tests.</summary>
public interface IVolumeBackupsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IVolumeBackupsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Which of the source control forge's restore points its database can come back to: the
    /// database's archive window, the points inside it and the newest of them, the one to propose.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ForgeAlignmentResponse> RetrieveOrganizationHarborVolumeBackupAlignmentAsync(
        Guid organizationId,
        Guid harborId,
        VolumeBackupsRetrieveOrganizationHarborVolumeBackupAlignmentOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The backup state of the environment's live volumes: coverage, last success, next run and
    /// point count. Filter by app or workstation for its Backups tab.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<VolumeBackupCoverageResponse>> ListOrganizationHarborVolumeBackupCoverageAsync(
        Guid organizationId,
        Guid harborId,
        VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The environment's restore points, newest first, deleted apps' and workstations' included.
    /// </summary>
    /// <remarks>
    /// History groups by volume name: a volume deleted and re-created under the same name keeps its
    /// earlier points. Another user's workstation points appear only to a caller holding
    /// <c>volume_backup:manage_workspaces</c>, and that read is audited.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<VolumeBackupResponse>> ListAsync(
        Guid organizationId,
        Guid harborId,
        VolumeBackupsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Back up a volume now. <c>202</c>: the operator takes the point; poll it until it is no longer
    /// <c>in_flight</c>. <c>409</c> while a point of the volume is in flight or the volume is not backed up.
    /// A workstation's volume needs its owner, or <c>volume_backup:manage_workspaces</c> (audited).
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createVolumeBackupRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<VolumeBackupResponse> CreateAsync(
        Guid organizationId,
        Guid harborId,
        CreateVolumeBackupRequest createVolumeBackupRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// One restore point. Another user's workstation point is <c>403</c> without
    /// <c>volume_backup:manage_workspaces</c>; with it, the read is audited.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<VolumeBackupResponse> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The environment's restores, newest first: running, finished and failed ones.
    /// </summary>
    /// <remarks>
    /// A workstation's restore is the user's who asked; another user's appears only to a caller
    /// holding <c>volume_backup:manage_workspaces</c>, and that read is audited.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<VolumeRestoreResponse>> ListOrganizationHarborVolumeRestoresAsync(
        Guid organizationId,
        Guid harborId,
        VolumeBackupsListOrganizationHarborVolumeRestoresOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Restores a restore point. <c>202</c>: the operator does the work; poll the restore until it is
    /// no longer <c>in_flight</c>.
    /// </summary>
    /// <remarks>
    /// <c>InPlace</c> replaces the volume of the stopped app the point was taken from (<c>409</c> while it
    /// runs). With <c>align_database</c>, the source control forge's volume and database come back to
    /// the point's time together; the restore stops and restarts the forge itself, and needs
    /// <c>app_instance:update</c> on its <c>AppInstance</c> (<c>409</c> when the database's archive does not reach
    /// the point, naming the newest point it reaches). <c>NewClaim</c> creates a new volume: a new persistence entry of an app (<c>volume_name</c>), a
    /// new app, or a new workstation. It also needs <c>container_app:update</c> on an existing app, and
    /// the create permission of a new app or workstation. A workstation's point is its owner's, or
    /// <c>volume_backup:manage_workspaces</c>' (audited). An app's point restored into another app also
    /// needs <c>container_app:update</c> on the source app, and the points of the source control forge
    /// and of template-installed apps only go back to their own app. <c>409</c> for a point that is not complete, a
    /// volume another restore still holds, or a volume name already in use; <c>429</c> past the
    /// environment's daily limit of restores.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createVolumeRestoreRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<VolumeRestoreResponse> CreateOrganizationHarborVolumeRestoreAsync(
        Guid organizationId,
        Guid harborId,
        CreateVolumeRestoreRequest createVolumeRestoreRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// One restore. Another user's workstation restore is <c>403</c> without
    /// <c>volume_backup:manage_workspaces</c>; with it, the read is audited.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<VolumeRestoreResponse> RetrieveOrganizationHarborVolumeRestoreAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Releases the hold of a failed restore: "start with an empty volume". Only a restore that
    /// failed after the old volume was deleted, and kept the volume held, can be released (<c>409</c>
    /// otherwise); the operator then lets the app create the volume empty. The release is audited.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteOrganizationHarborVolumeRestoreAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>volume_backups</c> operations, returning the status and headers of the response with its body.</summary>
public interface IVolumeBackupsApiWithRawResponse
{
    /// <summary><see cref="IVolumeBackupsApi.RetrieveOrganizationHarborVolumeBackupAlignmentAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ForgeAlignmentResponse>> RetrieveOrganizationHarborVolumeBackupAlignmentAsync(
        Guid organizationId,
        Guid harborId,
        VolumeBackupsRetrieveOrganizationHarborVolumeBackupAlignmentOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IVolumeBackupsApi.ListOrganizationHarborVolumeBackupCoverageAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<VolumeBackupCoverageResponse>>> ListOrganizationHarborVolumeBackupCoverageAsync(
        Guid organizationId,
        Guid harborId,
        VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IVolumeBackupsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<VolumeBackupResponse>>> ListAsync(
        Guid organizationId,
        Guid harborId,
        VolumeBackupsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IVolumeBackupsApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createVolumeBackupRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<VolumeBackupResponse>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        CreateVolumeBackupRequest createVolumeBackupRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IVolumeBackupsApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<VolumeBackupResponse>> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IVolumeBackupsApi.ListOrganizationHarborVolumeRestoresAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<VolumeRestoreResponse>>> ListOrganizationHarborVolumeRestoresAsync(
        Guid organizationId,
        Guid harborId,
        VolumeBackupsListOrganizationHarborVolumeRestoresOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IVolumeBackupsApi.CreateOrganizationHarborVolumeRestoreAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createVolumeRestoreRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<VolumeRestoreResponse>> CreateOrganizationHarborVolumeRestoreAsync(
        Guid organizationId,
        Guid harborId,
        CreateVolumeRestoreRequest createVolumeRestoreRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IVolumeBackupsApi.RetrieveOrganizationHarborVolumeRestoreAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<VolumeRestoreResponse>> RetrieveOrganizationHarborVolumeRestoreAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IVolumeBackupsApi.DeleteOrganizationHarborVolumeRestoreAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteOrganizationHarborVolumeRestoreAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>volume_backups</c> operations. Get it from <see cref="HyperfluidClient.VolumeBackups"/>.</summary>
public sealed partial class VolumeBackupsApi : IVolumeBackupsApi
{
    internal VolumeBackupsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IVolumeBackupsApi.WithRawResponse"/>
    public VolumeBackupsApiWithRawResponse WithRawResponse { get; }

    IVolumeBackupsApiWithRawResponse IVolumeBackupsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<ForgeAlignmentResponse> RetrieveOrganizationHarborVolumeBackupAlignmentAsync(
        Guid organizationId,
        Guid harborId,
        VolumeBackupsRetrieveOrganizationHarborVolumeBackupAlignmentOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationHarborVolumeBackupAlignmentAsync(
                organizationId,
                harborId,
                options,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<VolumeBackupCoverageResponse>> ListOrganizationHarborVolumeBackupCoverageAsync(
        Guid organizationId,
        Guid harborId,
        VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationHarborVolumeBackupCoverageAsync(
                organizationId,
                harborId,
                options,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<VolumeBackupResponse>> ListAsync(
        Guid organizationId,
        Guid harborId,
        VolumeBackupsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, harborId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<VolumeBackupResponse> CreateAsync(
        Guid organizationId,
        Guid harborId,
        CreateVolumeBackupRequest createVolumeBackupRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(organizationId, harborId, createVolumeBackupRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<VolumeBackupResponse> RetrieveAsync(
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
    public async Task<List<VolumeRestoreResponse>> ListOrganizationHarborVolumeRestoresAsync(
        Guid organizationId,
        Guid harborId,
        VolumeBackupsListOrganizationHarborVolumeRestoresOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationHarborVolumeRestoresAsync(
                organizationId,
                harborId,
                options,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<VolumeRestoreResponse> CreateOrganizationHarborVolumeRestoreAsync(
        Guid organizationId,
        Guid harborId,
        CreateVolumeRestoreRequest createVolumeRestoreRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateOrganizationHarborVolumeRestoreAsync(
                organizationId,
                harborId,
                createVolumeRestoreRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<VolumeRestoreResponse> RetrieveOrganizationHarborVolumeRestoreAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationHarborVolumeRestoreAsync(
                organizationId,
                harborId,
                name,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteOrganizationHarborVolumeRestoreAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.DeleteOrganizationHarborVolumeRestoreAsync(
            organizationId,
            harborId,
            name,
            requestOptions,
            cancellationToken
        );
}

/// <summary>The <c>volume_backups</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class VolumeBackupsApiWithRawResponse : IVolumeBackupsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal VolumeBackupsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ForgeAlignmentResponse>> RetrieveOrganizationHarborVolumeBackupAlignmentAsync(
        Guid organizationId,
        Guid harborId,
        VolumeBackupsRetrieveOrganizationHarborVolumeBackupAlignmentOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(options);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/volume-backup-alignment",
            "volume_backups.retrieve_organization_harbor_volume_backup_alignment"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("consumer_name", options.ConsumerName);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ForgeAlignmentResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<VolumeBackupCoverageResponse>>> ListOrganizationHarborVolumeBackupCoverageAsync(
        Guid organizationId,
        Guid harborId,
        VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/volume-backup-coverage",
            "volume_backups.list_organization_harbor_volume_backup_coverage"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("source_kind", options?.SourceKind);
        request.AddQuery("source_name", options?.SourceName);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListVolumeBackupCoverageResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<VolumeBackupResponse>>> ListAsync(
        Guid organizationId,
        Guid harborId,
        VolumeBackupsListOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/volume-backups",
            "volume_backups.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("source_kind", options?.SourceKind);
        request.AddQuery("source_name", options?.SourceName);
        request.AddQuery("claim_name", options?.ClaimName);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListVolumeBackupResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<VolumeBackupResponse>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        CreateVolumeBackupRequest createVolumeBackupRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createVolumeBackupRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/volume-backups",
            "volume_backups.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createVolumeBackupRequest, HyperfluidJsonContext.Default.CreateVolumeBackupRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.VolumeBackupResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<VolumeBackupResponse>> RetrieveAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/volume-backups/{Uri.EscapeDataString(name)}",
            "volume_backups.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.VolumeBackupResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<VolumeRestoreResponse>>> ListOrganizationHarborVolumeRestoresAsync(
        Guid organizationId,
        Guid harborId,
        VolumeBackupsListOrganizationHarborVolumeRestoresOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/volume-restores",
            "volume_backups.list_organization_harbor_volume_restores"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("consumer_kind", options?.ConsumerKind);
        request.AddQuery("consumer_name", options?.ConsumerName);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListVolumeRestoreResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<VolumeRestoreResponse>> CreateOrganizationHarborVolumeRestoreAsync(
        Guid organizationId,
        Guid harborId,
        CreateVolumeRestoreRequest createVolumeRestoreRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createVolumeRestoreRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/volume-restores",
            "volume_backups.create_organization_harbor_volume_restore"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createVolumeRestoreRequest, HyperfluidJsonContext.Default.CreateVolumeRestoreRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.VolumeRestoreResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<VolumeRestoreResponse>> RetrieveOrganizationHarborVolumeRestoreAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/volume-restores/{Uri.EscapeDataString(name)}",
            "volume_backups.retrieve_organization_harbor_volume_restore"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.VolumeRestoreResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteOrganizationHarborVolumeRestoreAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/volume-restores/{Uri.EscapeDataString(name)}",
            "volume_backups.delete_organization_harbor_volume_restore"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
