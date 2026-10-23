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

/// <summary>The <c>dev_workstations_agent_chat.workspaces</c> operations, as <see cref="IDevWorkstationsAgentChatApi.Workspaces"/> exposes them; mock it in tests.</summary>
public interface IDevWorkstationsAgentChatWorkspacesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsAgentChatWorkspacesApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/dev/workstations/{id}/agent/workspaces</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AgentWorkspaces> ListAsync(
        Guid id,
        DevWorkstationsAgentChatWorkspacesListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/dev/workstations/{id}/agent/workspaces/prepare</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="sessionWorkspaceRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SessionWorkspace> PrepareAsync(
        Guid id,
        SessionWorkspaceRequest sessionWorkspaceRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_agent_chat.workspaces</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDevWorkstationsAgentChatWorkspacesApiWithRawResponse
{
    /// <summary><see cref="IDevWorkstationsAgentChatWorkspacesApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AgentWorkspaces>> ListAsync(
        Guid id,
        DevWorkstationsAgentChatWorkspacesListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsAgentChatWorkspacesApi.PrepareAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="sessionWorkspaceRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SessionWorkspace>> PrepareAsync(
        Guid id,
        SessionWorkspaceRequest sessionWorkspaceRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_agent_chat.workspaces</c> operations. Get it from <see cref="DevWorkstationsAgentChatApi.Workspaces"/>.</summary>
public sealed partial class DevWorkstationsAgentChatWorkspacesApi : IDevWorkstationsAgentChatWorkspacesApi
{
    internal DevWorkstationsAgentChatWorkspacesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsAgentChatWorkspacesApi.WithRawResponse"/>
    public DevWorkstationsAgentChatWorkspacesApiWithRawResponse WithRawResponse { get; }

    IDevWorkstationsAgentChatWorkspacesApiWithRawResponse IDevWorkstationsAgentChatWorkspacesApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<AgentWorkspaces> ListAsync(
        Guid id,
        DevWorkstationsAgentChatWorkspacesListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(id, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SessionWorkspace> PrepareAsync(
        Guid id,
        SessionWorkspaceRequest sessionWorkspaceRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .PrepareAsync(id, sessionWorkspaceRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>dev_workstations_agent_chat.workspaces</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DevWorkstationsAgentChatWorkspacesApiWithRawResponse
    : IDevWorkstationsAgentChatWorkspacesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DevWorkstationsAgentChatWorkspacesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AgentWorkspaces>> ListAsync(
        Guid id,
        DevWorkstationsAgentChatWorkspacesListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/agent/workspaces",
            "dev_workstations_agent_chat_workspaces.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("repo", options?.Repo);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AgentWorkspaces,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SessionWorkspace>> PrepareAsync(
        Guid id,
        SessionWorkspaceRequest sessionWorkspaceRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(sessionWorkspaceRequest);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/dev/workstations/{idSegment}/agent/workspaces/prepare",
            "dev_workstations_agent_chat_workspaces.prepare"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(sessionWorkspaceRequest, HyperfluidJsonContext.Default.SessionWorkspaceRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SessionWorkspace,
            requestOptions,
            cancellationToken
        );
    }
}
