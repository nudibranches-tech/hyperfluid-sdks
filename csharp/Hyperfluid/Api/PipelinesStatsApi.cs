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

/// <summary>The <c>pipelines.stats</c> operations, as <see cref="IPipelinesApi.Stats"/> exposes them; mock it in tests.</summary>
public interface IPipelinesStatsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IPipelinesStatsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/pipelines/stats</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PipelinesStats> GetPipelinesStatsAsync(
        Guid organizationId,
        PipelinesStatsApiGetPipelinesStatsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="pipelineId">The <c>pipeline_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PipelineStats> GetPipelineStatsAsync(
        Guid organizationId,
        Guid pipelineId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>pipelines.stats</c> operations, returning the status and headers of the response with its body.</summary>
public interface IPipelinesStatsApiWithRawResponse
{
    /// <summary><see cref="IPipelinesStatsApi.GetPipelinesStatsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PipelinesStats>> GetPipelinesStatsAsync(
        Guid organizationId,
        PipelinesStatsApiGetPipelinesStatsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IPipelinesStatsApi.GetPipelineStatsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="pipelineId">The <c>pipeline_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PipelineStats>> GetPipelineStatsAsync(
        Guid organizationId,
        Guid pipelineId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>pipelines.stats</c> operations. Get it from <see cref="PipelinesApi.Stats"/>.</summary>
public sealed partial class PipelinesStatsApi : IPipelinesStatsApi
{
    internal PipelinesStatsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IPipelinesStatsApi.WithRawResponse"/>
    public PipelinesStatsApiWithRawResponse WithRawResponse { get; }

    IPipelinesStatsApiWithRawResponse IPipelinesStatsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<PipelinesStats> GetPipelinesStatsAsync(
        Guid organizationId,
        PipelinesStatsApiGetPipelinesStatsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .GetPipelinesStatsAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<PipelineStats> GetPipelineStatsAsync(
        Guid organizationId,
        Guid pipelineId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .GetPipelineStatsAsync(organizationId, pipelineId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>pipelines.stats</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class PipelinesStatsApiWithRawResponse : IPipelinesStatsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal PipelinesStatsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<PipelinesStats>> GetPipelinesStatsAsync(
        Guid organizationId,
        PipelinesStatsApiGetPipelinesStatsOptions? options = null,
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
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/pipelines/stats",
            "pipelines_stats_api.get_pipelines_stats"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("harbor_id", options?.HarborId);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PipelinesStats,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<PipelineStats>> GetPipelineStatsAsync(
        Guid organizationId,
        Guid pipelineId,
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
        var pipelineIdSegment = ApiRequest.EncodePathParam(
            "pipeline_id",
            pipelineId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/pipelines/{pipelineIdSegment}/stats",
            "pipelines_stats_api.get_pipeline_stats"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PipelineStats,
            requestOptions,
            cancellationToken
        );
    }
}
