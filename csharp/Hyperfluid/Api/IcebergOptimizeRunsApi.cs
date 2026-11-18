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

/// <summary>The <c>iceberg_optimize.runs</c> operations, as <see cref="IIcebergOptimizeApi.Runs"/> exposes them; mock it in tests.</summary>
public interface IIcebergOptimizeRunsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IIcebergOptimizeRunsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="runId">The <c>run_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IcebergOptimizeRun> RetrieveAsync(
        Guid dataContainerId,
        Guid runId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The logs of one maintenance run, read from the collected pod stream
    /// (ADR-0020), newest first.
    /// </summary>
    /// <remarks>
    /// <para>
    /// A run is exactly one pod, whose name it recorded when it registered, so this
    /// route resolves <c>run → pod</c> and hands off to <c>MonitoringService::resource_logs</c>
    /// like every other <c>/logs</c> route. The <c>pod</c> query parameter is accepted (the
    /// shared logs parameter set) but ignored — the run already pins one pod.
    /// </para>
    /// <para>
    /// The query window defaults to the run's own span, so no <c>range</c> or
    /// <c>start</c>/<c>end</c> is needed to read an old run; supplying both overrides it.
    /// </para>
    /// </remarks>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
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
        Guid dataContainerId,
        Guid runId,
        IcebergOptimizeRunsListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_optimize.runs</c> operations, returning the status and headers of the response with its body.</summary>
public interface IIcebergOptimizeRunsApiWithRawResponse
{
    /// <summary><see cref="IIcebergOptimizeRunsApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="runId">The <c>run_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IcebergOptimizeRun>> RetrieveAsync(
        Guid dataContainerId,
        Guid runId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IIcebergOptimizeRunsApi.ListLogsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="runId">The <c>run_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ResourceLogsResponse>> ListLogsAsync(
        Guid dataContainerId,
        Guid runId,
        IcebergOptimizeRunsListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_optimize.runs</c> operations. Get it from <see cref="IcebergOptimizeApi.Runs"/>.</summary>
public sealed partial class IcebergOptimizeRunsApi : IIcebergOptimizeRunsApi
{
    internal IcebergOptimizeRunsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IIcebergOptimizeRunsApi.WithRawResponse"/>
    public IcebergOptimizeRunsApiWithRawResponse WithRawResponse { get; }

    IIcebergOptimizeRunsApiWithRawResponse IIcebergOptimizeRunsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<IcebergOptimizeRun> RetrieveAsync(
        Guid dataContainerId,
        Guid runId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(dataContainerId, runId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ResourceLogsResponse> ListLogsAsync(
        Guid dataContainerId,
        Guid runId,
        IcebergOptimizeRunsListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListLogsAsync(dataContainerId, runId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>iceberg_optimize.runs</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class IcebergOptimizeRunsApiWithRawResponse : IIcebergOptimizeRunsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal IcebergOptimizeRunsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<IcebergOptimizeRun>> RetrieveAsync(
        Guid dataContainerId,
        Guid runId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var dataContainerIdSegment = ApiRequest.EncodePathParam(
            "data_container_id",
            dataContainerId,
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
            $"/api/v1/data-containers/{dataContainerIdSegment}/optimize/runs/{runIdSegment}",
            "iceberg_optimize_runs.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.IcebergOptimizeRun,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ResourceLogsResponse>> ListLogsAsync(
        Guid dataContainerId,
        Guid runId,
        IcebergOptimizeRunsListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var dataContainerIdSegment = ApiRequest.EncodePathParam(
            "data_container_id",
            dataContainerId,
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
            $"/api/v1/data-containers/{dataContainerIdSegment}/optimize/runs/{runIdSegment}/logs",
            "iceberg_optimize_runs.list_logs"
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
