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

/// <summary>The <c>ai_agents.channels.matrix</c> operations, as <see cref="IAiAgentsChannelsApi.Matrix"/> exposes them; mock it in tests.</summary>
public interface IAiAgentsChannelsMatrixApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAiAgentsChannelsMatrixApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="aiAgentMatrixChannelConfig">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AiAgentChannelsResponse> UpdateAsync(
        Guid organizationId,
        Guid id,
        AiAgentMatrixChannelConfig aiAgentMatrixChannelConfig,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix</c>.</summary>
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

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix/relogin</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AiAgentChannelsResponse> ReloginAsync(
        Guid organizationId,
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>ai_agents.channels.matrix</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAiAgentsChannelsMatrixApiWithRawResponse
{
    /// <summary><see cref="IAiAgentsChannelsMatrixApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="aiAgentMatrixChannelConfig">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AiAgentChannelsResponse>> UpdateAsync(
        Guid organizationId,
        Guid id,
        AiAgentMatrixChannelConfig aiAgentMatrixChannelConfig,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAiAgentsChannelsMatrixApi.DeleteAsync"/>, with the status and headers of the response.</summary>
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

    /// <summary><see cref="IAiAgentsChannelsMatrixApi.ReloginAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AiAgentChannelsResponse>> ReloginAsync(
        Guid organizationId,
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>ai_agents.channels.matrix</c> operations. Get it from <see cref="AiAgentsChannelsApi.Matrix"/>.</summary>
public sealed partial class AiAgentsChannelsMatrixApi : IAiAgentsChannelsMatrixApi
{
    internal AiAgentsChannelsMatrixApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IAiAgentsChannelsMatrixApi.WithRawResponse"/>
    public AiAgentsChannelsMatrixApiWithRawResponse WithRawResponse { get; }

    IAiAgentsChannelsMatrixApiWithRawResponse IAiAgentsChannelsMatrixApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<AiAgentChannelsResponse> UpdateAsync(
        Guid organizationId,
        Guid id,
        AiAgentMatrixChannelConfig aiAgentMatrixChannelConfig,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(organizationId, id, aiAgentMatrixChannelConfig, requestOptions, cancellationToken)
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
    public async Task<AiAgentChannelsResponse> ReloginAsync(
        Guid organizationId,
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ReloginAsync(organizationId, id, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>ai_agents.channels.matrix</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AiAgentsChannelsMatrixApiWithRawResponse : IAiAgentsChannelsMatrixApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AiAgentsChannelsMatrixApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AiAgentChannelsResponse>> UpdateAsync(
        Guid organizationId,
        Guid id,
        AiAgentMatrixChannelConfig aiAgentMatrixChannelConfig,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(aiAgentMatrixChannelConfig);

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
            $"/api/v1/organizations/{organizationIdSegment}/ai-agents/{idSegment}/channels/matrix",
            "ai_agents_channels_matrix.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(aiAgentMatrixChannelConfig, HyperfluidJsonContext.Default.AiAgentMatrixChannelConfig);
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
            $"/api/v1/organizations/{organizationIdSegment}/ai-agents/{idSegment}/channels/matrix",
            "ai_agents_channels_matrix.delete"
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
    public Task<ApiResponse<AiAgentChannelsResponse>> ReloginAsync(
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
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/ai-agents/{idSegment}/channels/matrix/relogin",
            "ai_agents_channels_matrix.relogin"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AiAgentChannelsResponse,
            requestOptions,
            cancellationToken
        );
    }
}
