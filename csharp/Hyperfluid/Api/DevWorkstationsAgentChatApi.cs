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

/// <summary>The <c>dev_workstations_agent_chat</c> operations, as <see cref="IHyperfluidClient.DevWorkstationsAgentChat"/> exposes them; mock it in tests.</summary>
public interface IDevWorkstationsAgentChatApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsAgentChatApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>permission_policy</c> operations.</summary>
    IDevWorkstationsAgentChatPermissionPolicyApi PermissionPolicy { get; }

    /// <summary>The <c>questions</c> operations.</summary>
    IDevWorkstationsAgentChatQuestionsApi Questions { get; }

    /// <summary>The <c>sessions</c> operations.</summary>
    IDevWorkstationsAgentChatSessionsApi Sessions { get; }

    /// <summary>The <c>workspaces</c> operations.</summary>
    IDevWorkstationsAgentChatWorkspacesApi Workspaces { get; }

    /// <summary>Calls <c>GET /api/dev/workstations/{id}/agent/catalog</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<CatalogItem>> ListDevWorkstationAgentCatalogAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/dev/workstations/{id}/agent/files</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<WorkstationFile>> ListDevWorkstationAgentFilesAsync(
        Guid id,
        DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/dev/workstations/{id}/agent/models</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<ModelOption>> ListDevWorkstationAgentModelsAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/dev/workstations/{id}/agent/modes</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<AgentMode>> ListDevWorkstationAgentModesAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/dev/workstations/{id}/agent/permissions</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<PendingPermission>> ListDevWorkstationAgentPermissionsAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_agent_chat</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDevWorkstationsAgentChatApiWithRawResponse
{
    /// <summary>The <c>permission_policy</c> operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsAgentChatPermissionPolicyApiWithRawResponse PermissionPolicy { get; }

    /// <summary>The <c>questions</c> operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsAgentChatQuestionsApiWithRawResponse Questions { get; }

    /// <summary>The <c>sessions</c> operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsAgentChatSessionsApiWithRawResponse Sessions { get; }

    /// <summary>The <c>workspaces</c> operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsAgentChatWorkspacesApiWithRawResponse Workspaces { get; }

    /// <summary><see cref="IDevWorkstationsAgentChatApi.ListDevWorkstationAgentCatalogAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<CatalogItem>>> ListDevWorkstationAgentCatalogAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsAgentChatApi.ListDevWorkstationAgentFilesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<WorkstationFile>>> ListDevWorkstationAgentFilesAsync(
        Guid id,
        DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsAgentChatApi.ListDevWorkstationAgentModelsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<ModelOption>>> ListDevWorkstationAgentModelsAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsAgentChatApi.ListDevWorkstationAgentModesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<AgentMode>>> ListDevWorkstationAgentModesAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsAgentChatApi.ListDevWorkstationAgentPermissionsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<PendingPermission>>> ListDevWorkstationAgentPermissionsAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_agent_chat</c> operations. Get it from <see cref="HyperfluidClient.DevWorkstationsAgentChat"/>.</summary>
public sealed partial class DevWorkstationsAgentChatApi : IDevWorkstationsAgentChatApi
{
    internal DevWorkstationsAgentChatApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        PermissionPolicy = new(transport);
        Questions = new(transport);
        Sessions = new(transport);
        Workspaces = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsAgentChatApi.WithRawResponse"/>
    public DevWorkstationsAgentChatApiWithRawResponse WithRawResponse { get; }

    IDevWorkstationsAgentChatApiWithRawResponse IDevWorkstationsAgentChatApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IDevWorkstationsAgentChatApi.PermissionPolicy"/>
    public DevWorkstationsAgentChatPermissionPolicyApi PermissionPolicy { get; }

    IDevWorkstationsAgentChatPermissionPolicyApi IDevWorkstationsAgentChatApi.PermissionPolicy => PermissionPolicy;

    /// <inheritdoc cref="IDevWorkstationsAgentChatApi.Questions"/>
    public DevWorkstationsAgentChatQuestionsApi Questions { get; }

    IDevWorkstationsAgentChatQuestionsApi IDevWorkstationsAgentChatApi.Questions => Questions;

    /// <inheritdoc cref="IDevWorkstationsAgentChatApi.Sessions"/>
    public DevWorkstationsAgentChatSessionsApi Sessions { get; }

    IDevWorkstationsAgentChatSessionsApi IDevWorkstationsAgentChatApi.Sessions => Sessions;

    /// <inheritdoc cref="IDevWorkstationsAgentChatApi.Workspaces"/>
    public DevWorkstationsAgentChatWorkspacesApi Workspaces { get; }

    IDevWorkstationsAgentChatWorkspacesApi IDevWorkstationsAgentChatApi.Workspaces => Workspaces;

    /// <inheritdoc/>
    public async Task<List<CatalogItem>> ListDevWorkstationAgentCatalogAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDevWorkstationAgentCatalogAsync(id, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<WorkstationFile>> ListDevWorkstationAgentFilesAsync(
        Guid id,
        DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDevWorkstationAgentFilesAsync(id, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<ModelOption>> ListDevWorkstationAgentModelsAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDevWorkstationAgentModelsAsync(id, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<AgentMode>> ListDevWorkstationAgentModesAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDevWorkstationAgentModesAsync(id, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<PendingPermission>> ListDevWorkstationAgentPermissionsAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDevWorkstationAgentPermissionsAsync(id, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>dev_workstations_agent_chat</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DevWorkstationsAgentChatApiWithRawResponse : IDevWorkstationsAgentChatApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DevWorkstationsAgentChatApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        PermissionPolicy = new(transport);
        Questions = new(transport);
        Sessions = new(transport);
        Workspaces = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsAgentChatApiWithRawResponse.PermissionPolicy"/>
    public DevWorkstationsAgentChatPermissionPolicyApiWithRawResponse PermissionPolicy { get; }

    IDevWorkstationsAgentChatPermissionPolicyApiWithRawResponse IDevWorkstationsAgentChatApiWithRawResponse.PermissionPolicy =>
        PermissionPolicy;

    /// <inheritdoc cref="IDevWorkstationsAgentChatApiWithRawResponse.Questions"/>
    public DevWorkstationsAgentChatQuestionsApiWithRawResponse Questions { get; }

    IDevWorkstationsAgentChatQuestionsApiWithRawResponse IDevWorkstationsAgentChatApiWithRawResponse.Questions =>
        Questions;

    /// <inheritdoc cref="IDevWorkstationsAgentChatApiWithRawResponse.Sessions"/>
    public DevWorkstationsAgentChatSessionsApiWithRawResponse Sessions { get; }

    IDevWorkstationsAgentChatSessionsApiWithRawResponse IDevWorkstationsAgentChatApiWithRawResponse.Sessions =>
        Sessions;

    /// <inheritdoc cref="IDevWorkstationsAgentChatApiWithRawResponse.Workspaces"/>
    public DevWorkstationsAgentChatWorkspacesApiWithRawResponse Workspaces { get; }

    IDevWorkstationsAgentChatWorkspacesApiWithRawResponse IDevWorkstationsAgentChatApiWithRawResponse.Workspaces =>
        Workspaces;

    /// <inheritdoc/>
    public Task<ApiResponse<List<CatalogItem>>> ListDevWorkstationAgentCatalogAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/agent/catalog",
            "dev_workstations_agent_chat.list_dev_workstation_agent_catalog"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListCatalogItem,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<WorkstationFile>>> ListDevWorkstationAgentFilesAsync(
        Guid id,
        DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/agent/files",
            "dev_workstations_agent_chat.list_dev_workstation_agent_files"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("query", options?.Query);
        request.AddQuery("repo", options?.Repo);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListWorkstationFile,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<ModelOption>>> ListDevWorkstationAgentModelsAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/agent/models",
            "dev_workstations_agent_chat.list_dev_workstation_agent_models"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListModelOption,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<AgentMode>>> ListDevWorkstationAgentModesAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/agent/modes",
            "dev_workstations_agent_chat.list_dev_workstation_agent_modes"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListAgentMode,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<PendingPermission>>> ListDevWorkstationAgentPermissionsAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/agent/permissions",
            "dev_workstations_agent_chat.list_dev_workstation_agent_permissions"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListPendingPermission,
            requestOptions,
            cancellationToken
        );
    }
}
