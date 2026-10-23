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

/// <summary>The <c>dev_workstations_agent_chat.sessions</c> operations, as <see cref="IDevWorkstationsAgentChatApi.Sessions"/> exposes them; mock it in tests.</summary>
public interface IDevWorkstationsAgentChatSessionsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsAgentChatSessionsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>messages</c> operations.</summary>
    IDevWorkstationsAgentChatSessionsMessagesApi Messages { get; }

    /// <summary>Calls <c>GET /api/dev/workstations/{id}/agent/sessions</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<SessionSummary>> ListAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/dev/workstations/{id}/agent/sessions</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="createSessionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CreateSessionResponse> CreateAsync(
        Guid id,
        CreateSessionRequest createSessionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/dev/workstations/{id}/agent/sessions/{sid}</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="sid">The <c>sid</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid id,
        string sid,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="sid">The <c>sid</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task AbortAsync(
        Guid id,
        string sid,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="sid">The <c>sid</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task CompactAsync(
        Guid id,
        string sid,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="sid">The <c>sid</c> path parameter.</param>
    /// <param name="rid">The <c>rid</c> path parameter.</param>
    /// <param name="permissionReplyRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task ReplyPermissionAsync(
        Guid id,
        string sid,
        string rid,
        PermissionReplyRequest permissionReplyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_agent_chat.sessions</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDevWorkstationsAgentChatSessionsApiWithRawResponse
{
    /// <summary>The <c>messages</c> operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsAgentChatSessionsMessagesApiWithRawResponse Messages { get; }

    /// <summary><see cref="IDevWorkstationsAgentChatSessionsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<SessionSummary>>> ListAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsAgentChatSessionsApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="createSessionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CreateSessionResponse>> CreateAsync(
        Guid id,
        CreateSessionRequest createSessionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsAgentChatSessionsApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="sid">The <c>sid</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid id,
        string sid,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsAgentChatSessionsApi.AbortAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="sid">The <c>sid</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> AbortAsync(
        Guid id,
        string sid,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsAgentChatSessionsApi.CompactAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="sid">The <c>sid</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> CompactAsync(
        Guid id,
        string sid,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsAgentChatSessionsApi.ReplyPermissionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="sid">The <c>sid</c> path parameter.</param>
    /// <param name="rid">The <c>rid</c> path parameter.</param>
    /// <param name="permissionReplyRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> ReplyPermissionAsync(
        Guid id,
        string sid,
        string rid,
        PermissionReplyRequest permissionReplyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_agent_chat.sessions</c> operations. Get it from <see cref="DevWorkstationsAgentChatApi.Sessions"/>.</summary>
public sealed partial class DevWorkstationsAgentChatSessionsApi : IDevWorkstationsAgentChatSessionsApi
{
    internal DevWorkstationsAgentChatSessionsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Messages = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsAgentChatSessionsApi.WithRawResponse"/>
    public DevWorkstationsAgentChatSessionsApiWithRawResponse WithRawResponse { get; }

    IDevWorkstationsAgentChatSessionsApiWithRawResponse IDevWorkstationsAgentChatSessionsApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc cref="IDevWorkstationsAgentChatSessionsApi.Messages"/>
    public DevWorkstationsAgentChatSessionsMessagesApi Messages { get; }

    IDevWorkstationsAgentChatSessionsMessagesApi IDevWorkstationsAgentChatSessionsApi.Messages => Messages;

    /// <inheritdoc/>
    public async Task<List<SessionSummary>> ListAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse.ListAsync(id, requestOptions, cancellationToken).ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CreateSessionResponse> CreateAsync(
        Guid id,
        CreateSessionRequest createSessionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(id, createSessionRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid id,
        string sid,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(id, sid, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public Task AbortAsync(
        Guid id,
        string sid,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.AbortAsync(id, sid, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public Task CompactAsync(
        Guid id,
        string sid,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.CompactAsync(id, sid, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public Task ReplyPermissionAsync(
        Guid id,
        string sid,
        string rid,
        PermissionReplyRequest permissionReplyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.ReplyPermissionAsync(id, sid, rid, permissionReplyRequest, requestOptions, cancellationToken);
}

/// <summary>The <c>dev_workstations_agent_chat.sessions</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DevWorkstationsAgentChatSessionsApiWithRawResponse
    : IDevWorkstationsAgentChatSessionsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DevWorkstationsAgentChatSessionsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Messages = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsAgentChatSessionsApiWithRawResponse.Messages"/>
    public DevWorkstationsAgentChatSessionsMessagesApiWithRawResponse Messages { get; }

    IDevWorkstationsAgentChatSessionsMessagesApiWithRawResponse IDevWorkstationsAgentChatSessionsApiWithRawResponse.Messages =>
        Messages;

    /// <inheritdoc/>
    public Task<ApiResponse<List<SessionSummary>>> ListAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/agent/sessions",
            "dev_workstations_agent_chat_sessions.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListSessionSummary,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CreateSessionResponse>> CreateAsync(
        Guid id,
        CreateSessionRequest createSessionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createSessionRequest);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/dev/workstations/{idSegment}/agent/sessions",
            "dev_workstations_agent_chat_sessions.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createSessionRequest, HyperfluidJsonContext.Default.CreateSessionRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CreateSessionResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid id,
        string sid,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(sid);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/dev/workstations/{idSegment}/agent/sessions/{Uri.EscapeDataString(sid)}",
            "dev_workstations_agent_chat_sessions.delete"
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
    public Task<ApiResponse> AbortAsync(
        Guid id,
        string sid,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(sid);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/dev/workstations/{idSegment}/agent/sessions/{Uri.EscapeDataString(sid)}/abort",
            "dev_workstations_agent_chat_sessions.abort"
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
    public Task<ApiResponse> CompactAsync(
        Guid id,
        string sid,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(sid);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/dev/workstations/{idSegment}/agent/sessions/{Uri.EscapeDataString(sid)}/compact",
            "dev_workstations_agent_chat_sessions.compact"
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
    public Task<ApiResponse> ReplyPermissionAsync(
        Guid id,
        string sid,
        string rid,
        PermissionReplyRequest permissionReplyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(sid);
        ArgumentException.ThrowIfNullOrEmpty(rid);
        ArgumentNullException.ThrowIfNull(permissionReplyRequest);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/dev/workstations/{idSegment}/agent/sessions/{Uri.EscapeDataString(sid)}/permissions/{Uri.EscapeDataString(rid)}/reply",
            "dev_workstations_agent_chat_sessions.reply_permission"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(permissionReplyRequest, HyperfluidJsonContext.Default.PermissionReplyRequest);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
