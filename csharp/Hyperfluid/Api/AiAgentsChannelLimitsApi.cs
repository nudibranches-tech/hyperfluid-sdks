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

/// <summary>The <c>ai_agents.channel_limits</c> operations, as <see cref="IAiAgentsApi.ChannelLimits"/> exposes them; mock it in tests.</summary>
public interface IAiAgentsChannelLimitsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAiAgentsChannelLimitsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="aiAgentChannelLimitsDto">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AiAgentChannelsResponse> UpdateAsync(
        Guid organizationId,
        Guid id,
        AiAgentChannelLimitsDto aiAgentChannelLimitsDto,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits</c>.</summary>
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
}

/// <summary>The <c>ai_agents.channel_limits</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAiAgentsChannelLimitsApiWithRawResponse
{
    /// <summary><see cref="IAiAgentsChannelLimitsApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="aiAgentChannelLimitsDto">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AiAgentChannelsResponse>> UpdateAsync(
        Guid organizationId,
        Guid id,
        AiAgentChannelLimitsDto aiAgentChannelLimitsDto,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAiAgentsChannelLimitsApi.DeleteAsync"/>, with the status and headers of the response.</summary>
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
}

/// <summary>The <c>ai_agents.channel_limits</c> operations. Get it from <see cref="AiAgentsApi.ChannelLimits"/>.</summary>
public sealed partial class AiAgentsChannelLimitsApi : IAiAgentsChannelLimitsApi
{
    internal AiAgentsChannelLimitsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IAiAgentsChannelLimitsApi.WithRawResponse"/>
    public AiAgentsChannelLimitsApiWithRawResponse WithRawResponse { get; }

    IAiAgentsChannelLimitsApiWithRawResponse IAiAgentsChannelLimitsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<AiAgentChannelsResponse> UpdateAsync(
        Guid organizationId,
        Guid id,
        AiAgentChannelLimitsDto aiAgentChannelLimitsDto,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(organizationId, id, aiAgentChannelLimitsDto, requestOptions, cancellationToken)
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
}

/// <summary>The <c>ai_agents.channel_limits</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AiAgentsChannelLimitsApiWithRawResponse : IAiAgentsChannelLimitsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AiAgentsChannelLimitsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AiAgentChannelsResponse>> UpdateAsync(
        Guid organizationId,
        Guid id,
        AiAgentChannelLimitsDto aiAgentChannelLimitsDto,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(aiAgentChannelLimitsDto);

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
            $"/api/v1/organizations/{organizationIdSegment}/ai-agents/{idSegment}/channel-limits",
            "ai_agents_channel_limits.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(aiAgentChannelLimitsDto, HyperfluidJsonContext.Default.AiAgentChannelLimitsDto);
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
            $"/api/v1/organizations/{organizationIdSegment}/ai-agents/{idSegment}/channel-limits",
            "ai_agents_channel_limits.delete"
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
