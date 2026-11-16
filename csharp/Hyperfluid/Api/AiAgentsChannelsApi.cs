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

/// <summary>The <c>ai_agents.channels</c> operations, as <see cref="IAiAgentsApi.Channels"/> exposes them; mock it in tests.</summary>
public interface IAiAgentsChannelsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAiAgentsChannelsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>matrix</c> operations.</summary>
    IAiAgentsChannelsMatrixApi Matrix { get; }

    /// <summary>The <c>slack</c> operations.</summary>
    IAiAgentsChannelsSlackApi Slack { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/ai-agents/{id}/channels</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AiAgentChannelsResponse> ListAsync(
        Guid organizationId,
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="aiAgentDiscordChannelConfig">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AiAgentChannelsResponse> UpdateDiscordAsync(
        Guid organizationId,
        Guid id,
        AiAgentDiscordChannelConfig aiAgentDiscordChannelConfig,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AiAgentChannelsResponse> DeleteDiscordAsync(
        Guid organizationId,
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>ai_agents.channels</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAiAgentsChannelsApiWithRawResponse
{
    /// <summary>The <c>matrix</c> operations, returning the status and headers of the response with its body.</summary>
    IAiAgentsChannelsMatrixApiWithRawResponse Matrix { get; }

    /// <summary>The <c>slack</c> operations, returning the status and headers of the response with its body.</summary>
    IAiAgentsChannelsSlackApiWithRawResponse Slack { get; }

    /// <summary><see cref="IAiAgentsChannelsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AiAgentChannelsResponse>> ListAsync(
        Guid organizationId,
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAiAgentsChannelsApi.UpdateDiscordAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="aiAgentDiscordChannelConfig">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AiAgentChannelsResponse>> UpdateDiscordAsync(
        Guid organizationId,
        Guid id,
        AiAgentDiscordChannelConfig aiAgentDiscordChannelConfig,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAiAgentsChannelsApi.DeleteDiscordAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AiAgentChannelsResponse>> DeleteDiscordAsync(
        Guid organizationId,
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>ai_agents.channels</c> operations. Get it from <see cref="AiAgentsApi.Channels"/>.</summary>
public sealed partial class AiAgentsChannelsApi : IAiAgentsChannelsApi
{
    internal AiAgentsChannelsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Matrix = new(transport);
        Slack = new(transport);
    }

    /// <inheritdoc cref="IAiAgentsChannelsApi.WithRawResponse"/>
    public AiAgentsChannelsApiWithRawResponse WithRawResponse { get; }

    IAiAgentsChannelsApiWithRawResponse IAiAgentsChannelsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IAiAgentsChannelsApi.Matrix"/>
    public AiAgentsChannelsMatrixApi Matrix { get; }

    IAiAgentsChannelsMatrixApi IAiAgentsChannelsApi.Matrix => Matrix;

    /// <inheritdoc cref="IAiAgentsChannelsApi.Slack"/>
    public AiAgentsChannelsSlackApi Slack { get; }

    IAiAgentsChannelsSlackApi IAiAgentsChannelsApi.Slack => Slack;

    /// <inheritdoc/>
    public async Task<AiAgentChannelsResponse> ListAsync(
        Guid organizationId,
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, id, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AiAgentChannelsResponse> UpdateDiscordAsync(
        Guid organizationId,
        Guid id,
        AiAgentDiscordChannelConfig aiAgentDiscordChannelConfig,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateDiscordAsync(organizationId, id, aiAgentDiscordChannelConfig, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AiAgentChannelsResponse> DeleteDiscordAsync(
        Guid organizationId,
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .DeleteDiscordAsync(organizationId, id, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>ai_agents.channels</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AiAgentsChannelsApiWithRawResponse : IAiAgentsChannelsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AiAgentsChannelsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Matrix = new(transport);
        Slack = new(transport);
    }

    /// <inheritdoc cref="IAiAgentsChannelsApiWithRawResponse.Matrix"/>
    public AiAgentsChannelsMatrixApiWithRawResponse Matrix { get; }

    IAiAgentsChannelsMatrixApiWithRawResponse IAiAgentsChannelsApiWithRawResponse.Matrix => Matrix;

    /// <inheritdoc cref="IAiAgentsChannelsApiWithRawResponse.Slack"/>
    public AiAgentsChannelsSlackApiWithRawResponse Slack { get; }

    IAiAgentsChannelsSlackApiWithRawResponse IAiAgentsChannelsApiWithRawResponse.Slack => Slack;

    /// <inheritdoc/>
    public Task<ApiResponse<AiAgentChannelsResponse>> ListAsync(
        Guid organizationId,
        Guid id,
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
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/ai-agents/{idSegment}/channels",
            "ai_agents_channels.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AiAgentChannelsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AiAgentChannelsResponse>> UpdateDiscordAsync(
        Guid organizationId,
        Guid id,
        AiAgentDiscordChannelConfig aiAgentDiscordChannelConfig,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(aiAgentDiscordChannelConfig);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/ai-agents/{idSegment}/channels/discord",
            "ai_agents_channels.update_discord"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(aiAgentDiscordChannelConfig, HyperfluidJsonContext.Default.AiAgentDiscordChannelConfig);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AiAgentChannelsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AiAgentChannelsResponse>> DeleteDiscordAsync(
        Guid organizationId,
        Guid id,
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
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/ai-agents/{idSegment}/channels/discord",
            "ai_agents_channels.delete_discord"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AiAgentChannelsResponse,
            requestOptions,
            cancellationToken
        );
    }
}
