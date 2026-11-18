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

/// <summary>The <c>pipelines.runs</c> operations, as <see cref="IPipelinesApi.Runs"/> exposes them; mock it in tests.</summary>
public interface IPipelinesRunsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IPipelinesRunsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="pipelineId">The <c>pipeline_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ListRunsResponse> ListAsync(
        Guid organizationId,
        Guid pipelineId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="pipelineId">The <c>pipeline_id</c> path parameter.</param>
    /// <param name="runId">The <c>run_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<GetRunResponse> RetrieveAsync(
        Guid organizationId,
        Guid pipelineId,
        Guid runId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// List the logs of one pipeline run, newest first.
    /// </summary>
    /// <remarks>
    /// Scoped to the pod that executed the run, so the <c>pod</c> query parameter is
    /// accepted (the shared logs parameter set) but **ignored** — the run already
    /// pins exactly one pod. <c>search</c>, <c>level</c>, <c>container</c>, <c>stream</c> and <c>limit</c>
    /// all apply. The query window defaults to the run's own span, so no <c>range</c>
    /// or <c>start</c>/<c>end</c> is needed to read an old run; supplying both <c>start</c> and
    /// <c>end</c> overrides it.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="pipelineId">The <c>pipeline_id</c> path parameter.</param>
    /// <param name="runId">The <c>run_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ResourceLogsResponse> ListLogsAsync(
        Guid organizationId,
        Guid pipelineId,
        Guid runId,
        PipelinesRunsListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>pipelines.runs</c> operations, returning the status and headers of the response with its body.</summary>
public interface IPipelinesRunsApiWithRawResponse
{
    /// <summary><see cref="IPipelinesRunsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="pipelineId">The <c>pipeline_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ListRunsResponse>> ListAsync(
        Guid organizationId,
        Guid pipelineId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IPipelinesRunsApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="pipelineId">The <c>pipeline_id</c> path parameter.</param>
    /// <param name="runId">The <c>run_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<GetRunResponse>> RetrieveAsync(
        Guid organizationId,
        Guid pipelineId,
        Guid runId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IPipelinesRunsApi.ListLogsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="pipelineId">The <c>pipeline_id</c> path parameter.</param>
    /// <param name="runId">The <c>run_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ResourceLogsResponse>> ListLogsAsync(
        Guid organizationId,
        Guid pipelineId,
        Guid runId,
        PipelinesRunsListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>pipelines.runs</c> operations. Get it from <see cref="PipelinesApi.Runs"/>.</summary>
public sealed partial class PipelinesRunsApi : IPipelinesRunsApi
{
    internal PipelinesRunsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IPipelinesRunsApi.WithRawResponse"/>
    public PipelinesRunsApiWithRawResponse WithRawResponse { get; }

    IPipelinesRunsApiWithRawResponse IPipelinesRunsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<ListRunsResponse> ListAsync(
        Guid organizationId,
        Guid pipelineId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, pipelineId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<GetRunResponse> RetrieveAsync(
        Guid organizationId,
        Guid pipelineId,
        Guid runId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, pipelineId, runId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ResourceLogsResponse> ListLogsAsync(
        Guid organizationId,
        Guid pipelineId,
        Guid runId,
        PipelinesRunsListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListLogsAsync(organizationId, pipelineId, runId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>pipelines.runs</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class PipelinesRunsApiWithRawResponse : IPipelinesRunsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal PipelinesRunsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ListRunsResponse>> ListAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/pipelines/{pipelineIdSegment}/runs",
            "pipelines_runs.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ListRunsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<GetRunResponse>> RetrieveAsync(
        Guid organizationId,
        Guid pipelineId,
        Guid runId,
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
        var runIdSegment = ApiRequest.EncodePathParam(
            "run_id",
            runId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/pipelines/{pipelineIdSegment}/runs/{runIdSegment}",
            "pipelines_runs.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.GetRunResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ResourceLogsResponse>> ListLogsAsync(
        Guid organizationId,
        Guid pipelineId,
        Guid runId,
        PipelinesRunsListLogsOptions? options = null,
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
        var runIdSegment = ApiRequest.EncodePathParam(
            "run_id",
            runId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/pipelines/{pipelineIdSegment}/runs/{runIdSegment}/logs",
            "pipelines_runs.list_logs"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
            new("504", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("range", options?.Range);
        request.AddQuery("search", options?.Search);
        request.AddQuery("search_mode", options?.SearchMode);
        request.AddQuery("pod", options?.Pod);
        request.AddQuery("container", options?.Container);
        request.AddQuery("stream", options?.Stream);
        request.AddQuery("level", options?.Level);
        request.AddQuery("start", options?.Start);
        request.AddQuery("end", options?.End);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("include", options?.Include);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ResourceLogsResponse,
            requestOptions,
            cancellationToken
        );
    }
}
