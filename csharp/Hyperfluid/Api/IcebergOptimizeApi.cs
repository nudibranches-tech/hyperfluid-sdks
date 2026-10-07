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

/// <summary>The <c>iceberg_optimize</c> operations, as <see cref="IHyperfluidClient.IcebergOptimize"/> exposes them; mock it in tests.</summary>
public interface IIcebergOptimizeApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IIcebergOptimizeApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/data-containers/{data_container_id}/optimize</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IcebergOptimizeConfig> RetrieveDataContainerOptimizeAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PUT /api/v1/data-containers/{data_container_id}/optimize</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="upsertOptimizeConfigRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IcebergOptimizeConfig> UpdateDataContainerOptimizeAsync(
        Guid dataContainerId,
        UpsertOptimizeConfigRequest upsertOptimizeConfigRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/data-containers/{data_container_id}/optimize</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteDataContainerOptimizeAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/data-containers/{data_container_id}/optimize/history</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<IcebergOptimizeRun>> ListDataContainerOptimizeHistoryAsync(
        Guid dataContainerId,
        IcebergOptimizeListDataContainerOptimizeHistoryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="runId">The <c>run_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IcebergOptimizeRun> RetrieveDataContainerOptimizeRunAsync(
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
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ResourceLogsResponse> ListDataContainerOptimizeRunLogsAsync(
        Guid dataContainerId,
        Guid runId,
        IcebergOptimizeListDataContainerOptimizeRunLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Rolling outcome of this catalog's maintenance.
    /// </summary>
    /// <remarks>
    /// Read from the runs the console recorded, not from the metrics store: the
    /// runner is a batch pod that is gone by the time anyone looks, so what it did
    /// is reported to us and kept rather than scraped.
    /// </remarks>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IcebergOptimizeSummary> RetrieveDataContainerOptimizeSummaryAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/data-containers/{data_container_id}/optimize/trigger</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IcebergOptimizeRun> OptimizeTriggerDataContainerAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_optimize</c> operations, returning the status and headers of the response with its body.</summary>
public interface IIcebergOptimizeApiWithRawResponse
{
    /// <summary><see cref="IIcebergOptimizeApi.RetrieveDataContainerOptimizeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IcebergOptimizeConfig>> RetrieveDataContainerOptimizeAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IIcebergOptimizeApi.UpdateDataContainerOptimizeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="upsertOptimizeConfigRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IcebergOptimizeConfig>> UpdateDataContainerOptimizeAsync(
        Guid dataContainerId,
        UpsertOptimizeConfigRequest upsertOptimizeConfigRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IIcebergOptimizeApi.DeleteDataContainerOptimizeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteDataContainerOptimizeAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IIcebergOptimizeApi.ListDataContainerOptimizeHistoryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<IcebergOptimizeRun>>> ListDataContainerOptimizeHistoryAsync(
        Guid dataContainerId,
        IcebergOptimizeListDataContainerOptimizeHistoryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IIcebergOptimizeApi.RetrieveDataContainerOptimizeRunAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="runId">The <c>run_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IcebergOptimizeRun>> RetrieveDataContainerOptimizeRunAsync(
        Guid dataContainerId,
        Guid runId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IIcebergOptimizeApi.ListDataContainerOptimizeRunLogsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="runId">The <c>run_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ResourceLogsResponse>> ListDataContainerOptimizeRunLogsAsync(
        Guid dataContainerId,
        Guid runId,
        IcebergOptimizeListDataContainerOptimizeRunLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IIcebergOptimizeApi.RetrieveDataContainerOptimizeSummaryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IcebergOptimizeSummary>> RetrieveDataContainerOptimizeSummaryAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IIcebergOptimizeApi.OptimizeTriggerDataContainerAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IcebergOptimizeRun>> OptimizeTriggerDataContainerAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_optimize</c> operations. Get it from <see cref="HyperfluidClient.IcebergOptimize"/>.</summary>
public sealed partial class IcebergOptimizeApi : IIcebergOptimizeApi
{
    internal IcebergOptimizeApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IIcebergOptimizeApi.WithRawResponse"/>
    public IcebergOptimizeApiWithRawResponse WithRawResponse { get; }

    IIcebergOptimizeApiWithRawResponse IIcebergOptimizeApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<IcebergOptimizeConfig> RetrieveDataContainerOptimizeAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveDataContainerOptimizeAsync(dataContainerId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<IcebergOptimizeConfig> UpdateDataContainerOptimizeAsync(
        Guid dataContainerId,
        UpsertOptimizeConfigRequest upsertOptimizeConfigRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateDataContainerOptimizeAsync(
                dataContainerId,
                upsertOptimizeConfigRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteDataContainerOptimizeAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteDataContainerOptimizeAsync(dataContainerId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<List<IcebergOptimizeRun>> ListDataContainerOptimizeHistoryAsync(
        Guid dataContainerId,
        IcebergOptimizeListDataContainerOptimizeHistoryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDataContainerOptimizeHistoryAsync(dataContainerId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<IcebergOptimizeRun> RetrieveDataContainerOptimizeRunAsync(
        Guid dataContainerId,
        Guid runId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveDataContainerOptimizeRunAsync(dataContainerId, runId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ResourceLogsResponse> ListDataContainerOptimizeRunLogsAsync(
        Guid dataContainerId,
        Guid runId,
        IcebergOptimizeListDataContainerOptimizeRunLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDataContainerOptimizeRunLogsAsync(dataContainerId, runId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<IcebergOptimizeSummary> RetrieveDataContainerOptimizeSummaryAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveDataContainerOptimizeSummaryAsync(dataContainerId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<IcebergOptimizeRun> OptimizeTriggerDataContainerAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .OptimizeTriggerDataContainerAsync(dataContainerId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>iceberg_optimize</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class IcebergOptimizeApiWithRawResponse : IIcebergOptimizeApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal IcebergOptimizeApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<IcebergOptimizeConfig>> RetrieveDataContainerOptimizeAsync(
        Guid dataContainerId,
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
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/data-containers/{dataContainerIdSegment}/optimize",
            "iceberg_optimize.retrieve_data_container_optimize"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.IcebergOptimizeConfig,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<IcebergOptimizeConfig>> UpdateDataContainerOptimizeAsync(
        Guid dataContainerId,
        UpsertOptimizeConfigRequest upsertOptimizeConfigRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(upsertOptimizeConfigRequest);

        var dataContainerIdSegment = ApiRequest.EncodePathParam(
            "data_container_id",
            dataContainerId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/data-containers/{dataContainerIdSegment}/optimize",
            "iceberg_optimize.update_data_container_optimize"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(upsertOptimizeConfigRequest, HyperfluidJsonContext.Default.UpsertOptimizeConfigRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.IcebergOptimizeConfig,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteDataContainerOptimizeAsync(
        Guid dataContainerId,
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
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/data-containers/{dataContainerIdSegment}/optimize",
            "iceberg_optimize.delete_data_container_optimize"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<IcebergOptimizeRun>>> ListDataContainerOptimizeHistoryAsync(
        Guid dataContainerId,
        IcebergOptimizeListDataContainerOptimizeHistoryOptions? options = null,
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
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/data-containers/{dataContainerIdSegment}/optimize/history",
            "iceberg_optimize.list_data_container_optimize_history"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("offset", options?.Offset);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListIcebergOptimizeRun,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<IcebergOptimizeRun>> RetrieveDataContainerOptimizeRunAsync(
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
            "iceberg_optimize.retrieve_data_container_optimize_run"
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
    public Task<ApiResponse<ResourceLogsResponse>> ListDataContainerOptimizeRunLogsAsync(
        Guid dataContainerId,
        Guid runId,
        IcebergOptimizeListDataContainerOptimizeRunLogsOptions? options = null,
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
            "iceberg_optimize.list_data_container_optimize_run_logs"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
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
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ResourceLogsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<IcebergOptimizeSummary>> RetrieveDataContainerOptimizeSummaryAsync(
        Guid dataContainerId,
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
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/data-containers/{dataContainerIdSegment}/optimize/summary",
            "iceberg_optimize.retrieve_data_container_optimize_summary"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.IcebergOptimizeSummary,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<IcebergOptimizeRun>> OptimizeTriggerDataContainerAsync(
        Guid dataContainerId,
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
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/data-containers/{dataContainerIdSegment}/optimize/trigger",
            "iceberg_optimize.optimize_trigger_data_container"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.IcebergOptimizeRun,
            requestOptions,
            cancellationToken
        );
    }
}
