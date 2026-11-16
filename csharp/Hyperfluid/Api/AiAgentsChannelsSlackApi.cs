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

/// <summary>The <c>ai_agents.channels.slack</c> operations, as <see cref="IAiAgentsChannelsApi.Slack"/> exposes them; mock it in tests.</summary>
public interface IAiAgentsChannelsSlackApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAiAgentsChannelsSlackApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/slack</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="aiAgentSlackChannelConfig">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AiAgentChannelsResponse> UpdateAsync(
        Guid organizationId,
        Guid id,
        AiAgentSlackChannelConfig aiAgentSlackChannelConfig,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/slack</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AiAgentChannelsResponse> DeleteAsync(
        Guid organizationId,
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/slack/manifest</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AiAgentSlackManifestResponse> RetrieveManifestAsync(
        Guid organizationId,
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>ai_agents.channels.slack</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAiAgentsChannelsSlackApiWithRawResponse
{
    /// <summary><see cref="IAiAgentsChannelsSlackApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="aiAgentSlackChannelConfig">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AiAgentChannelsResponse>> UpdateAsync(
        Guid organizationId,
        Guid id,
        AiAgentSlackChannelConfig aiAgentSlackChannelConfig,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAiAgentsChannelsSlackApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AiAgentChannelsResponse>> DeleteAsync(
        Guid organizationId,
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAiAgentsChannelsSlackApi.RetrieveManifestAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AiAgentSlackManifestResponse>> RetrieveManifestAsync(
        Guid organizationId,
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>ai_agents.channels.slack</c> operations. Get it from <see cref="AiAgentsChannelsApi.Slack"/>.</summary>
public sealed partial class AiAgentsChannelsSlackApi : IAiAgentsChannelsSlackApi
{
    internal AiAgentsChannelsSlackApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IAiAgentsChannelsSlackApi.WithRawResponse"/>
    public AiAgentsChannelsSlackApiWithRawResponse WithRawResponse { get; }

    IAiAgentsChannelsSlackApiWithRawResponse IAiAgentsChannelsSlackApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<AiAgentChannelsResponse> UpdateAsync(
        Guid organizationId,
        Guid id,
        AiAgentSlackChannelConfig aiAgentSlackChannelConfig,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(organizationId, id, aiAgentSlackChannelConfig, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AiAgentChannelsResponse> DeleteAsync(
        Guid organizationId,
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .DeleteAsync(organizationId, id, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AiAgentSlackManifestResponse> RetrieveManifestAsync(
        Guid organizationId,
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveManifestAsync(organizationId, id, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>ai_agents.channels.slack</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AiAgentsChannelsSlackApiWithRawResponse : IAiAgentsChannelsSlackApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AiAgentsChannelsSlackApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AiAgentChannelsResponse>> UpdateAsync(
        Guid organizationId,
        Guid id,
        AiAgentSlackChannelConfig aiAgentSlackChannelConfig,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(aiAgentSlackChannelConfig);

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
            $"/api/v1/organizations/{organizationIdSegment}/ai-agents/{idSegment}/channels/slack",
            "ai_agents_channels_slack.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(aiAgentSlackChannelConfig, HyperfluidJsonContext.Default.AiAgentSlackChannelConfig);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AiAgentChannelsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AiAgentChannelsResponse>> DeleteAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/ai-agents/{idSegment}/channels/slack",
            "ai_agents_channels_slack.delete"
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
    public Task<ApiResponse<AiAgentSlackManifestResponse>> RetrieveManifestAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/ai-agents/{idSegment}/channels/slack/manifest",
            "ai_agents_channels_slack.retrieve_manifest"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AiAgentSlackManifestResponse,
            requestOptions,
            cancellationToken
        );
    }
}
