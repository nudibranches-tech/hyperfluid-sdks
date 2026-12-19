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

/// <summary>The <c>code.sessions.access_asks</c> operations, as <see cref="ICodeSessionsApi.AccessAsks"/> exposes them; mock it in tests.</summary>
public interface ICodeSessionsAccessAsksApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ICodeSessionsAccessAsksApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<CodeAccessAsk>> ListAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="fileCodeAccessAskRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<CodeAccessAsk>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        FileCodeAccessAskRequest fileCodeAccessAskRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/acknowledge</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="acknowledgeCodeAccessAsksRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task AcknowledgeAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        AcknowledgeCodeAccessAsksRequest acknowledgeCodeAccessAsksRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/approve</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="askId">The <c>ask_id</c> path parameter.</param>
    /// <param name="approveCodeAccessAskRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CodeAccessAsk> ApproveAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        Guid askId,
        ApproveCodeAccessAskRequest approveCodeAccessAskRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/deny</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="askId">The <c>ask_id</c> path parameter.</param>
    /// <param name="denyCodeAccessAskRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CodeAccessAsk> DenyAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        Guid askId,
        DenyCodeAccessAskRequest denyCodeAccessAskRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>code.sessions.access_asks</c> operations, returning the status and headers of the response with its body.</summary>
public interface ICodeSessionsAccessAsksApiWithRawResponse
{
    /// <summary><see cref="ICodeSessionsAccessAsksApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<CodeAccessAsk>>> ListAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsAccessAsksApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="fileCodeAccessAskRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<CodeAccessAsk>>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        FileCodeAccessAskRequest fileCodeAccessAskRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsAccessAsksApi.AcknowledgeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="acknowledgeCodeAccessAsksRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> AcknowledgeAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        AcknowledgeCodeAccessAsksRequest acknowledgeCodeAccessAsksRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsAccessAsksApi.ApproveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="askId">The <c>ask_id</c> path parameter.</param>
    /// <param name="approveCodeAccessAskRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CodeAccessAsk>> ApproveAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        Guid askId,
        ApproveCodeAccessAskRequest approveCodeAccessAskRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ICodeSessionsAccessAsksApi.DenyAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="askId">The <c>ask_id</c> path parameter.</param>
    /// <param name="denyCodeAccessAskRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CodeAccessAsk>> DenyAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        Guid askId,
        DenyCodeAccessAskRequest denyCodeAccessAskRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>code.sessions.access_asks</c> operations. Get it from <see cref="CodeSessionsApi.AccessAsks"/>.</summary>
public sealed partial class CodeSessionsAccessAsksApi : ICodeSessionsAccessAsksApi
{
    internal CodeSessionsAccessAsksApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ICodeSessionsAccessAsksApi.WithRawResponse"/>
    public CodeSessionsAccessAsksApiWithRawResponse WithRawResponse { get; }

    ICodeSessionsAccessAsksApiWithRawResponse ICodeSessionsAccessAsksApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<CodeAccessAsk>> ListAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, harborId, sessionId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<CodeAccessAsk>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        FileCodeAccessAskRequest fileCodeAccessAskRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(
                organizationId,
                harborId,
                sessionId,
                fileCodeAccessAskRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task AcknowledgeAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        AcknowledgeCodeAccessAsksRequest acknowledgeCodeAccessAsksRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.AcknowledgeAsync(
            organizationId,
            harborId,
            sessionId,
            acknowledgeCodeAccessAsksRequest,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public async Task<CodeAccessAsk> ApproveAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        Guid askId,
        ApproveCodeAccessAskRequest approveCodeAccessAskRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ApproveAsync(
                organizationId,
                harborId,
                sessionId,
                askId,
                approveCodeAccessAskRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CodeAccessAsk> DenyAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        Guid askId,
        DenyCodeAccessAskRequest denyCodeAccessAskRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .DenyAsync(
                organizationId,
                harborId,
                sessionId,
                askId,
                denyCodeAccessAskRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>code.sessions.access_asks</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class CodeSessionsAccessAsksApiWithRawResponse : ICodeSessionsAccessAsksApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal CodeSessionsAccessAsksApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<CodeAccessAsk>>> ListAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/access-asks",
            "code_sessions_access_asks.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListCodeAccessAsk,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<CodeAccessAsk>>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        FileCodeAccessAskRequest fileCodeAccessAskRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(fileCodeAccessAskRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/access-asks",
            "code_sessions_access_asks.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(fileCodeAccessAskRequest, HyperfluidJsonContext.Default.FileCodeAccessAskRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListCodeAccessAsk,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> AcknowledgeAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        AcknowledgeCodeAccessAsksRequest acknowledgeCodeAccessAsksRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(acknowledgeCodeAccessAsksRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/access-asks/acknowledge",
            "code_sessions_access_asks.acknowledge"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            acknowledgeCodeAccessAsksRequest,
            HyperfluidJsonContext.Default.AcknowledgeCodeAccessAsksRequest
        );
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CodeAccessAsk>> ApproveAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        Guid askId,
        ApproveCodeAccessAskRequest approveCodeAccessAskRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(approveCodeAccessAskRequest);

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
        var askIdSegment = ApiRequest.EncodePathParam(
            "ask_id",
            askId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/access-asks/{askIdSegment}/approve",
            "code_sessions_access_asks.approve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(approveCodeAccessAskRequest, HyperfluidJsonContext.Default.ApproveCodeAccessAskRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CodeAccessAsk,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CodeAccessAsk>> DenyAsync(
        Guid organizationId,
        Guid harborId,
        Guid sessionId,
        Guid askId,
        DenyCodeAccessAskRequest denyCodeAccessAskRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(denyCodeAccessAskRequest);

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
        var askIdSegment = ApiRequest.EncodePathParam(
            "ask_id",
            askId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/code/sessions/{sessionIdSegment}/access-asks/{askIdSegment}/deny",
            "code_sessions_access_asks.deny"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(denyCodeAccessAskRequest, HyperfluidJsonContext.Default.DenyCodeAccessAskRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CodeAccessAsk,
            requestOptions,
            cancellationToken
        );
    }
}
