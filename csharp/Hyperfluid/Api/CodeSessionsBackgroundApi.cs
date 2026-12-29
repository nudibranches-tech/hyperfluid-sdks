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

/// <summary>The <c>code.sessions.background</c> operations, as <see cref="ICodeSessionsApi.Background"/> exposes them; mock it in tests.</summary>
public interface ICodeSessionsBackgroundApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ICodeSessionsBackgroundApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task CreateAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background/{command_id}/abort</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="commandId">The <c>command_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task AbortAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        string commandId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>code.sessions.background</c> operations, returning the status and headers of the response with its body.</summary>
public interface ICodeSessionsBackgroundApiWithRawResponse
{
    /// <summary><see cref="ICodeSessionsBackgroundApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> CreateAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsBackgroundApi.AbortAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="commandId">The <c>command_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> AbortAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        string commandId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>code.sessions.background</c> operations. Get it from <see cref="CodeSessionsApi.Background"/>.</summary>
public sealed partial class CodeSessionsBackgroundApi : ICodeSessionsBackgroundApi
{
    internal CodeSessionsBackgroundApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ICodeSessionsBackgroundApi.WithRawResponse"/>
    public CodeSessionsBackgroundApiWithRawResponse WithRawResponse { get; }

    ICodeSessionsBackgroundApiWithRawResponse ICodeSessionsBackgroundApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public Task CreateAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.CreateAsync(organizationId, harborId, sessionId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public Task AbortAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        string commandId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.AbortAsync(organizationId, harborId, sessionId, commandId, requestOptions, cancellationToken);
}

/// <summary>The <c>code.sessions.background</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class CodeSessionsBackgroundApiWithRawResponse : ICodeSessionsBackgroundApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal CodeSessionsBackgroundApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse> CreateAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/background",
            "code_sessions_background.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse> AbortAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        string commandId,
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
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/background/{Uri.EscapeDataString(commandId)}/abort",
            "code_sessions_background.abort"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
