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

/// <summary>The <c>code.sessions.files</c> operations, as <see cref="ICodeSessionsApi.Files"/> exposes them; mock it in tests.</summary>
public interface ICodeSessionsFilesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ICodeSessionsFilesApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/file</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CodeFileContent> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        CodeSessionsFilesRetrieveOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/files</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<CodeFileEntry>> ListAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        CodeSessionsFilesListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>code.sessions.files</c> operations, returning the status and headers of the response with its body.</summary>
public interface ICodeSessionsFilesApiWithRawResponse
{
    /// <summary><see cref="ICodeSessionsFilesApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CodeFileContent>> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        CodeSessionsFilesRetrieveOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsFilesApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<CodeFileEntry>>> ListAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        CodeSessionsFilesListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>code.sessions.files</c> operations. Get it from <see cref="CodeSessionsApi.Files"/>.</summary>
public sealed partial class CodeSessionsFilesApi : ICodeSessionsFilesApi
{
    internal CodeSessionsFilesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ICodeSessionsFilesApi.WithRawResponse"/>
    public CodeSessionsFilesApiWithRawResponse WithRawResponse { get; }

    ICodeSessionsFilesApiWithRawResponse ICodeSessionsFilesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<CodeFileContent> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        CodeSessionsFilesRetrieveOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, harborId, sessionId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<CodeFileEntry>> ListAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        CodeSessionsFilesListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, harborId, sessionId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>code.sessions.files</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class CodeSessionsFilesApiWithRawResponse : ICodeSessionsFilesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal CodeSessionsFilesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CodeFileContent>> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        CodeSessionsFilesRetrieveOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/file",
            "code_sessions_files.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("path", options?.Path);
        request.AddQuery("repository", options?.Repository);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CodeFileContent,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<CodeFileEntry>>> ListAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        CodeSessionsFilesListOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/files",
            "code_sessions_files.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("path", options?.Path);
        request.AddQuery("repository", options?.Repository);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListCodeFileEntry,
            requestOptions,
            cancellationToken
        );
    }
}
