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

/// <summary>The <c>code.sessions</c> operations, as <see cref="ICodeApi.Sessions"/> exposes them; mock it in tests.</summary>
public interface ICodeSessionsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ICodeSessionsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>access_asks</c> operations.</summary>
    ICodeSessionsAccessAsksApi AccessAsks { get; }

    /// <summary>The <c>background</c> operations.</summary>
    ICodeSessionsBackgroundApi Background { get; }

    /// <summary>The <c>by_name</c> operations.</summary>
    ICodeSessionsByNameApi ByName { get; }

    /// <summary>The <c>files</c> operations.</summary>
    ICodeSessionsFilesApi Files { get; }

    /// <summary>The <c>messages</c> operations.</summary>
    ICodeSessionsMessagesApi Messages { get; }

    /// <summary>The <c>permissions</c> operations.</summary>
    ICodeSessionsPermissionsApi Permissions { get; }

    /// <summary>The <c>questions</c> operations.</summary>
    ICodeSessionsQuestionsApi Questions { get; }

    /// <summary>The <c>queue</c> operations.</summary>
    ICodeSessionsQueueApi Queue { get; }

    /// <summary>The <c>subagents</c> operations.</summary>
    ICodeSessionsSubagentsApi Subagents { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/code/sessions</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<CodeSessionSummary>> CodeListOrganizationSessionsAsync(
        Guid organizationId,
        CodeSessionsCodeListOrganizationSessionsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<CodeSessionSummary>> CodeListSessionsAsync(
        Guid organizationId,
        Guid harborId,
        CodeSessionsCodeListSessionsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createCodeSessionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CodeSessionResponse> CreateAsync(
        Guid organizationId,
        Guid harborId,
        CreateCodeSessionRequest createCodeSessionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CodeSessionResponse> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="updateCodeSessionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CodeSessionResponse> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        UpdateCodeSessionRequest updateCodeSessionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/abort</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CodeAbortResponse> AbortAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/agents</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<AgentMode>> ListAgentsAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Upload one file into the session's sandbox, to refer to it in a prompt.
    /// </summary>
    /// <remarks>
    /// The request wakes a sleeping sandbox and waits up to two minutes for it to
    /// accept prompts; a sandbox still not ready is a 409 <c>SESSION_NOT_READY</c>,
    /// answered before the body is read, and the browser sends the file again.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="body">The request body.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ApiException">408, 413: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ApiException">408, 413: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AttachmentRef> CreateAttachmentAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        Upload body,
        CodeSessionsCreateAttachmentOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/changes</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CodeChanges> ListChangesAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        CodeSessionsListChangesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/commands</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<CodeSlashCommand>> ListCommandsAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/compact</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task CompactAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/context</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CodeContextUsage> RetrieveContextAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/fork</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="forkCodeSessionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CodeSessionResponse> ForkAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        ForkCodeSessionRequest forkCodeSessionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/network</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CodeSessionNetwork> RetrieveNetworkAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        CodeSessionsRetrieveNetworkOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/ports</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PreviewPortsResponse> ListPortsAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/preview-authorize/{port}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="port">The <c>port</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AuthorizePreviewResponse> UpdatePreviewAuthorizeAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        int port,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/pull-request</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="codePullRequestRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CodePullRequestResponse> PullRequestAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        CodePullRequestRequest codePullRequestRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/resources</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CodeSessionResources> ListResourcesAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/retry</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CodeSessionResponse> RetryAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/shell/{command_id}/output</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="commandId">The <c>command_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CodeCommandOutput> RetrieveShellOutputAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        string commandId,
        CodeSessionsRetrieveShellOutputOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>code.sessions</c> operations, returning the status and headers of the response with its body.</summary>
public interface ICodeSessionsApiWithRawResponse
{
    /// <summary>The <c>access_asks</c> operations, returning the status and headers of the response with its body.</summary>
    ICodeSessionsAccessAsksApiWithRawResponse AccessAsks { get; }

    /// <summary>The <c>background</c> operations, returning the status and headers of the response with its body.</summary>
    ICodeSessionsBackgroundApiWithRawResponse Background { get; }

    /// <summary>The <c>by_name</c> operations, returning the status and headers of the response with its body.</summary>
    ICodeSessionsByNameApiWithRawResponse ByName { get; }

    /// <summary>The <c>files</c> operations, returning the status and headers of the response with its body.</summary>
    ICodeSessionsFilesApiWithRawResponse Files { get; }

    /// <summary>The <c>messages</c> operations, returning the status and headers of the response with its body.</summary>
    ICodeSessionsMessagesApiWithRawResponse Messages { get; }

    /// <summary>The <c>permissions</c> operations, returning the status and headers of the response with its body.</summary>
    ICodeSessionsPermissionsApiWithRawResponse Permissions { get; }

    /// <summary>The <c>questions</c> operations, returning the status and headers of the response with its body.</summary>
    ICodeSessionsQuestionsApiWithRawResponse Questions { get; }

    /// <summary>The <c>queue</c> operations, returning the status and headers of the response with its body.</summary>
    ICodeSessionsQueueApiWithRawResponse Queue { get; }

    /// <summary>The <c>subagents</c> operations, returning the status and headers of the response with its body.</summary>
    ICodeSessionsSubagentsApiWithRawResponse Subagents { get; }

    /// <summary><see cref="ICodeSessionsApi.CodeListOrganizationSessionsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<CodeSessionSummary>>> CodeListOrganizationSessionsAsync(
        Guid organizationId,
        CodeSessionsCodeListOrganizationSessionsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsApi.CodeListSessionsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<CodeSessionSummary>>> CodeListSessionsAsync(
        Guid organizationId,
        Guid harborId,
        CodeSessionsCodeListSessionsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createCodeSessionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CodeSessionResponse>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        CreateCodeSessionRequest createCodeSessionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CodeSessionResponse>> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="updateCodeSessionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CodeSessionResponse>> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        UpdateCodeSessionRequest updateCodeSessionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsApi.AbortAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CodeAbortResponse>> AbortAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsApi.ListAgentsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<AgentMode>>> ListAgentsAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsApi.CreateAttachmentAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="body">The request body.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AttachmentRef>> CreateAttachmentAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        Upload body,
        CodeSessionsCreateAttachmentOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsApi.ListChangesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CodeChanges>> ListChangesAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        CodeSessionsListChangesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsApi.ListCommandsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<CodeSlashCommand>>> ListCommandsAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsApi.CompactAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> CompactAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsApi.RetrieveContextAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CodeContextUsage>> RetrieveContextAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsApi.ForkAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="forkCodeSessionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CodeSessionResponse>> ForkAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        ForkCodeSessionRequest forkCodeSessionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsApi.RetrieveNetworkAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CodeSessionNetwork>> RetrieveNetworkAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        CodeSessionsRetrieveNetworkOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsApi.ListPortsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PreviewPortsResponse>> ListPortsAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsApi.UpdatePreviewAuthorizeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="port">The <c>port</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AuthorizePreviewResponse>> UpdatePreviewAuthorizeAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        int port,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsApi.PullRequestAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="codePullRequestRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CodePullRequestResponse>> PullRequestAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        CodePullRequestRequest codePullRequestRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsApi.ListResourcesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CodeSessionResources>> ListResourcesAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsApi.RetryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CodeSessionResponse>> RetryAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsApi.RetrieveShellOutputAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="commandId">The <c>command_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CodeCommandOutput>> RetrieveShellOutputAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        string commandId,
        CodeSessionsRetrieveShellOutputOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>code.sessions</c> operations. Get it from <see cref="CodeApi.Sessions"/>.</summary>
public sealed partial class CodeSessionsApi : ICodeSessionsApi
{
    internal CodeSessionsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        AccessAsks = new(transport);
        Background = new(transport);
        ByName = new(transport);
        Files = new(transport);
        Messages = new(transport);
        Permissions = new(transport);
        Questions = new(transport);
        Queue = new(transport);
        Subagents = new(transport);
    }

    /// <inheritdoc cref="ICodeSessionsApi.WithRawResponse"/>
    public CodeSessionsApiWithRawResponse WithRawResponse { get; }

    ICodeSessionsApiWithRawResponse ICodeSessionsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="ICodeSessionsApi.AccessAsks"/>
    public CodeSessionsAccessAsksApi AccessAsks { get; }

    ICodeSessionsAccessAsksApi ICodeSessionsApi.AccessAsks => AccessAsks;

    /// <inheritdoc cref="ICodeSessionsApi.Background"/>
    public CodeSessionsBackgroundApi Background { get; }

    ICodeSessionsBackgroundApi ICodeSessionsApi.Background => Background;

    /// <inheritdoc cref="ICodeSessionsApi.ByName"/>
    public CodeSessionsByNameApi ByName { get; }

    ICodeSessionsByNameApi ICodeSessionsApi.ByName => ByName;

    /// <inheritdoc cref="ICodeSessionsApi.Files"/>
    public CodeSessionsFilesApi Files { get; }

    ICodeSessionsFilesApi ICodeSessionsApi.Files => Files;

    /// <inheritdoc cref="ICodeSessionsApi.Messages"/>
    public CodeSessionsMessagesApi Messages { get; }

    ICodeSessionsMessagesApi ICodeSessionsApi.Messages => Messages;

    /// <inheritdoc cref="ICodeSessionsApi.Permissions"/>
    public CodeSessionsPermissionsApi Permissions { get; }

    ICodeSessionsPermissionsApi ICodeSessionsApi.Permissions => Permissions;

    /// <inheritdoc cref="ICodeSessionsApi.Questions"/>
    public CodeSessionsQuestionsApi Questions { get; }

    ICodeSessionsQuestionsApi ICodeSessionsApi.Questions => Questions;

    /// <inheritdoc cref="ICodeSessionsApi.Queue"/>
    public CodeSessionsQueueApi Queue { get; }

    ICodeSessionsQueueApi ICodeSessionsApi.Queue => Queue;

    /// <inheritdoc cref="ICodeSessionsApi.Subagents"/>
    public CodeSessionsSubagentsApi Subagents { get; }

    ICodeSessionsSubagentsApi ICodeSessionsApi.Subagents => Subagents;

    /// <inheritdoc/>
    public async Task<List<CodeSessionSummary>> CodeListOrganizationSessionsAsync(
        Guid organizationId,
        CodeSessionsCodeListOrganizationSessionsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CodeListOrganizationSessionsAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<CodeSessionSummary>> CodeListSessionsAsync(
        Guid organizationId,
        Guid harborId,
        CodeSessionsCodeListSessionsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CodeListSessionsAsync(organizationId, harborId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CodeSessionResponse> CreateAsync(
        Guid organizationId,
        Guid harborId,
        CreateCodeSessionRequest createCodeSessionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(organizationId, harborId, createCodeSessionRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CodeSessionResponse> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, harborId, sessionId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(organizationId, harborId, sessionId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<CodeSessionResponse> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        UpdateCodeSessionRequest updateCodeSessionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(
                organizationId,
                harborId,
                sessionId,
                updateCodeSessionRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CodeAbortResponse> AbortAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .AbortAsync(organizationId, harborId, sessionId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<AgentMode>> ListAgentsAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAgentsAsync(organizationId, harborId, sessionId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AttachmentRef> CreateAttachmentAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        Upload body,
        CodeSessionsCreateAttachmentOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAttachmentAsync(
                organizationId,
                harborId,
                sessionId,
                body,
                options,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CodeChanges> ListChangesAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        CodeSessionsListChangesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListChangesAsync(organizationId, harborId, sessionId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<CodeSlashCommand>> ListCommandsAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListCommandsAsync(organizationId, harborId, sessionId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task CompactAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.CompactAsync(organizationId, harborId, sessionId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<CodeContextUsage> RetrieveContextAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveContextAsync(organizationId, harborId, sessionId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CodeSessionResponse> ForkAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        ForkCodeSessionRequest forkCodeSessionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ForkAsync(organizationId, harborId, sessionId, forkCodeSessionRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CodeSessionNetwork> RetrieveNetworkAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        CodeSessionsRetrieveNetworkOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveNetworkAsync(organizationId, harborId, sessionId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<PreviewPortsResponse> ListPortsAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListPortsAsync(organizationId, harborId, sessionId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AuthorizePreviewResponse> UpdatePreviewAuthorizeAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        int port,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdatePreviewAuthorizeAsync(organizationId, harborId, sessionId, port, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CodePullRequestResponse> PullRequestAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        CodePullRequestRequest codePullRequestRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .PullRequestAsync(
                organizationId,
                harborId,
                sessionId,
                codePullRequestRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CodeSessionResources> ListResourcesAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListResourcesAsync(organizationId, harborId, sessionId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CodeSessionResponse> RetryAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetryAsync(organizationId, harborId, sessionId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CodeCommandOutput> RetrieveShellOutputAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        string commandId,
        CodeSessionsRetrieveShellOutputOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveShellOutputAsync(
                organizationId,
                harborId,
                sessionId,
                commandId,
                options,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>code.sessions</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class CodeSessionsApiWithRawResponse : ICodeSessionsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal CodeSessionsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        AccessAsks = new(transport);
        Background = new(transport);
        ByName = new(transport);
        Files = new(transport);
        Messages = new(transport);
        Permissions = new(transport);
        Questions = new(transport);
        Queue = new(transport);
        Subagents = new(transport);
    }

    /// <inheritdoc cref="ICodeSessionsApiWithRawResponse.AccessAsks"/>
    public CodeSessionsAccessAsksApiWithRawResponse AccessAsks { get; }

    ICodeSessionsAccessAsksApiWithRawResponse ICodeSessionsApiWithRawResponse.AccessAsks => AccessAsks;

    /// <inheritdoc cref="ICodeSessionsApiWithRawResponse.Background"/>
    public CodeSessionsBackgroundApiWithRawResponse Background { get; }

    ICodeSessionsBackgroundApiWithRawResponse ICodeSessionsApiWithRawResponse.Background => Background;

    /// <inheritdoc cref="ICodeSessionsApiWithRawResponse.ByName"/>
    public CodeSessionsByNameApiWithRawResponse ByName { get; }

    ICodeSessionsByNameApiWithRawResponse ICodeSessionsApiWithRawResponse.ByName => ByName;

    /// <inheritdoc cref="ICodeSessionsApiWithRawResponse.Files"/>
    public CodeSessionsFilesApiWithRawResponse Files { get; }

    ICodeSessionsFilesApiWithRawResponse ICodeSessionsApiWithRawResponse.Files => Files;

    /// <inheritdoc cref="ICodeSessionsApiWithRawResponse.Messages"/>
    public CodeSessionsMessagesApiWithRawResponse Messages { get; }

    ICodeSessionsMessagesApiWithRawResponse ICodeSessionsApiWithRawResponse.Messages => Messages;

    /// <inheritdoc cref="ICodeSessionsApiWithRawResponse.Permissions"/>
    public CodeSessionsPermissionsApiWithRawResponse Permissions { get; }

    ICodeSessionsPermissionsApiWithRawResponse ICodeSessionsApiWithRawResponse.Permissions => Permissions;

    /// <inheritdoc cref="ICodeSessionsApiWithRawResponse.Questions"/>
    public CodeSessionsQuestionsApiWithRawResponse Questions { get; }

    ICodeSessionsQuestionsApiWithRawResponse ICodeSessionsApiWithRawResponse.Questions => Questions;

    /// <inheritdoc cref="ICodeSessionsApiWithRawResponse.Queue"/>
    public CodeSessionsQueueApiWithRawResponse Queue { get; }

    ICodeSessionsQueueApiWithRawResponse ICodeSessionsApiWithRawResponse.Queue => Queue;

    /// <inheritdoc cref="ICodeSessionsApiWithRawResponse.Subagents"/>
    public CodeSessionsSubagentsApiWithRawResponse Subagents { get; }

    ICodeSessionsSubagentsApiWithRawResponse ICodeSessionsApiWithRawResponse.Subagents => Subagents;

    /// <inheritdoc/>
    public Task<ApiResponse<List<CodeSessionSummary>>> CodeListOrganizationSessionsAsync(
        Guid organizationId,
        CodeSessionsCodeListOrganizationSessionsOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/code/sessions",
            "code_sessions.code_list_organization_sessions"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("scope", options?.Scope);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListCodeSessionSummary,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<CodeSessionSummary>>> CodeListSessionsAsync(
        Guid organizationId,
        Guid harborId,
        CodeSessionsCodeListSessionsOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions",
            "code_sessions.code_list_sessions"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("scope", options?.Scope);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListCodeSessionSummary,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CodeSessionResponse>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        CreateCodeSessionRequest createCodeSessionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createCodeSessionRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions",
            "code_sessions.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createCodeSessionRequest, HyperfluidJsonContext.Default.CreateCodeSessionRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CodeSessionResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CodeSessionResponse>> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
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
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}",
            "code_sessions.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CodeSessionResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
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
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}",
            "code_sessions.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CodeSessionResponse>> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        UpdateCodeSessionRequest updateCodeSessionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateCodeSessionRequest);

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
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}",
            "code_sessions.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(updateCodeSessionRequest, HyperfluidJsonContext.Default.UpdateCodeSessionRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CodeSessionResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CodeAbortResponse>> AbortAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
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
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/abort",
            "code_sessions.abort"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CodeAbortResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<AgentMode>>> ListAgentsAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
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
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/agents",
            "code_sessions.list_agents"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListAgentMode,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AttachmentRef>> CreateAttachmentAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        Upload body,
        CodeSessionsCreateAttachmentOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(body);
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
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/attachments",
            "code_sessions.create_attachment"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("408", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("413", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("504", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("name", options.Name);
        request.SetUploadBody(body);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AttachmentRef,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CodeChanges>> ListChangesAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        CodeSessionsListChangesOptions? options = null,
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
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/changes",
            "code_sessions.list_changes"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("repository", options?.Repository);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CodeChanges,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<CodeSlashCommand>>> ListCommandsAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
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
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/commands",
            "code_sessions.list_commands"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListCodeSlashCommand,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> CompactAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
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
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/compact",
            "code_sessions.compact"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CodeContextUsage>> RetrieveContextAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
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
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/context",
            "code_sessions.retrieve_context"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CodeContextUsage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CodeSessionResponse>> ForkAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        ForkCodeSessionRequest forkCodeSessionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(forkCodeSessionRequest);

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
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/fork",
            "code_sessions.fork"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(forkCodeSessionRequest, HyperfluidJsonContext.Default.ForkCodeSessionRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CodeSessionResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CodeSessionNetwork>> RetrieveNetworkAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        CodeSessionsRetrieveNetworkOptions? options = null,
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
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/network",
            "code_sessions.retrieve_network"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("since_secs", options?.SinceSecs);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CodeSessionNetwork,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<PreviewPortsResponse>> ListPortsAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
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
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/ports",
            "code_sessions.list_ports"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PreviewPortsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AuthorizePreviewResponse>> UpdatePreviewAuthorizeAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        int port,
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
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var portSegment = ApiRequest.EncodePathParam(
            "port",
            port,
            HyperfluidJsonContext.Default.Int32,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/preview-authorize/{portSegment}",
            "code_sessions.update_preview_authorize"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AuthorizePreviewResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CodePullRequestResponse>> PullRequestAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        CodePullRequestRequest codePullRequestRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(codePullRequestRequest);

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
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/pull-request",
            "code_sessions.pull_request"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(codePullRequestRequest, HyperfluidJsonContext.Default.CodePullRequestRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CodePullRequestResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CodeSessionResources>> ListResourcesAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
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
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/resources",
            "code_sessions.list_resources"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CodeSessionResources,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CodeSessionResponse>> RetryAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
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
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/retry",
            "code_sessions.retry"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CodeSessionResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CodeCommandOutput>> RetrieveShellOutputAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        string commandId,
        CodeSessionsRetrieveShellOutputOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(commandId);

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
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/shell/{Uri.EscapeDataString(commandId)}/output",
            "code_sessions.retrieve_shell_output"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("cursor", options?.Cursor);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CodeCommandOutput,
            requestOptions,
            cancellationToken
        );
    }
}
