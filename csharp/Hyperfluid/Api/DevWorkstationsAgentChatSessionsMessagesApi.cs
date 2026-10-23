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

/// <summary>The <c>dev_workstations_agent_chat.sessions.messages</c> operations, as <see cref="IDevWorkstationsAgentChatSessionsApi.Messages"/> exposes them; mock it in tests.</summary>
public interface IDevWorkstationsAgentChatSessionsMessagesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsAgentChatSessionsMessagesApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="sid">The <c>sid</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<NormalizedMessage>> ListAsync(
        Guid id,
        string sid,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="sid">The <c>sid</c> path parameter.</param>
    /// <param name="postMessageRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task CreateAsync(
        Guid id,
        string sid,
        PostMessageRequest postMessageRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="sid">The <c>sid</c> path parameter.</param>
    /// <param name="mid">The <c>mid</c> path parameter.</param>
    /// <param name="pid">The <c>pid</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>The response once its headers arrive, its body streaming in: dispose of it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<BinaryResponse> RetrievePartContentAsync(
        Guid id,
        string sid,
        string mid,
        string pid,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_agent_chat.sessions.messages</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDevWorkstationsAgentChatSessionsMessagesApiWithRawResponse
{
    /// <summary><see cref="IDevWorkstationsAgentChatSessionsMessagesApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="sid">The <c>sid</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<NormalizedMessage>>> ListAsync(
        Guid id,
        string sid,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsAgentChatSessionsMessagesApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="sid">The <c>sid</c> path parameter.</param>
    /// <param name="postMessageRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> CreateAsync(
        Guid id,
        string sid,
        PostMessageRequest postMessageRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsAgentChatSessionsMessagesApi.RetrievePartContentAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="sid">The <c>sid</c> path parameter.</param>
    /// <param name="mid">The <c>mid</c> path parameter.</param>
    /// <param name="pid">The <c>pid</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BinaryResponse>> RetrievePartContentAsync(
        Guid id,
        string sid,
        string mid,
        string pid,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_agent_chat.sessions.messages</c> operations. Get it from <see cref="DevWorkstationsAgentChatSessionsApi.Messages"/>.</summary>
public sealed partial class DevWorkstationsAgentChatSessionsMessagesApi : IDevWorkstationsAgentChatSessionsMessagesApi
{
    internal DevWorkstationsAgentChatSessionsMessagesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsAgentChatSessionsMessagesApi.WithRawResponse"/>
    public DevWorkstationsAgentChatSessionsMessagesApiWithRawResponse WithRawResponse { get; }

    IDevWorkstationsAgentChatSessionsMessagesApiWithRawResponse IDevWorkstationsAgentChatSessionsMessagesApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<NormalizedMessage>> ListAsync(
        Guid id,
        string sid,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(id, sid, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task CreateAsync(
        Guid id,
        string sid,
        PostMessageRequest postMessageRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.CreateAsync(id, sid, postMessageRequest, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<BinaryResponse> RetrievePartContentAsync(
        Guid id,
        string sid,
        string mid,
        string pid,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrievePartContentAsync(id, sid, mid, pid, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>dev_workstations_agent_chat.sessions.messages</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DevWorkstationsAgentChatSessionsMessagesApiWithRawResponse
    : IDevWorkstationsAgentChatSessionsMessagesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DevWorkstationsAgentChatSessionsMessagesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<NormalizedMessage>>> ListAsync(
        Guid id,
        string sid,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(sid);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/agent/sessions/{Uri.EscapeDataString(sid)}/messages",
            "dev_workstations_agent_chat_sessions_messages.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListNormalizedMessage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> CreateAsync(
        Guid id,
        string sid,
        PostMessageRequest postMessageRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(sid);
        ArgumentNullException.ThrowIfNull(postMessageRequest);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/dev/workstations/{idSegment}/agent/sessions/{Uri.EscapeDataString(sid)}/messages",
            "dev_workstations_agent_chat_sessions_messages.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(postMessageRequest, HyperfluidJsonContext.Default.PostMessageRequest);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<BinaryResponse>> RetrievePartContentAsync(
        Guid id,
        string sid,
        string mid,
        string pid,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(sid);
        ArgumentException.ThrowIfNullOrEmpty(mid);
        ArgumentException.ThrowIfNullOrEmpty(pid);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/agent/sessions/{Uri.EscapeDataString(sid)}/messages/{Uri.EscapeDataString(mid)}/parts/{Uri.EscapeDataString(pid)}/content",
            "dev_workstations_agent_chat_sessions_messages.retrieve_part_content"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendBinaryAsync(request, requestOptions, cancellationToken);
    }
}
