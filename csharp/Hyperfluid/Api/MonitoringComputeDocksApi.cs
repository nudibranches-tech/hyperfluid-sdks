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

/// <summary>The <c>monitoring.compute_docks</c> operations, as <see cref="IMonitoringApi.ComputeDocks"/> exposes them; mock it in tests.</summary>
public interface IMonitoringComputeDocksApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IMonitoringComputeDocksApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Get historical logs for a Compute Dock (all its pods in the org namespace).
    /// </summary>
    /// <remarks>
    /// Ownership check is copied verbatim from the metrics twin; scoping filters by
    /// the harbor's workload namespace and the
    /// <c>hyperfluid.nudibranches.tech/compute-dock</c> pod label.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="computeDockId">The <c>compute_dock_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ResourceLogsResponse> ListLogsAsync(
        Guid organizationId,
        Guid computeDockId,
        MonitoringComputeDocksListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get historical resource metrics for a Compute Dock.
    /// </summary>
    /// <remarks>
    /// A dock spans many pods (login, REST API, slurmctld, worker <c>slurmd</c>), all
    /// stamped with the <c>hyperfluid.nudibranches.tech/compute-dock</c> pod label; the
    /// PromQL panels join series against that label in the org namespace.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="computeDockId">The <c>compute_dock_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ResourceMetricsResponse> ListMetricsAsync(
        Guid organizationId,
        Guid computeDockId,
        MonitoringComputeDocksListMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>monitoring.compute_docks</c> operations, returning the status and headers of the response with its body.</summary>
public interface IMonitoringComputeDocksApiWithRawResponse
{
    /// <summary><see cref="IMonitoringComputeDocksApi.ListLogsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="computeDockId">The <c>compute_dock_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ResourceLogsResponse>> ListLogsAsync(
        Guid organizationId,
        Guid computeDockId,
        MonitoringComputeDocksListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IMonitoringComputeDocksApi.ListMetricsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="computeDockId">The <c>compute_dock_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ResourceMetricsResponse>> ListMetricsAsync(
        Guid organizationId,
        Guid computeDockId,
        MonitoringComputeDocksListMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>monitoring.compute_docks</c> operations. Get it from <see cref="MonitoringApi.ComputeDocks"/>.</summary>
public sealed partial class MonitoringComputeDocksApi : IMonitoringComputeDocksApi
{
    internal MonitoringComputeDocksApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IMonitoringComputeDocksApi.WithRawResponse"/>
    public MonitoringComputeDocksApiWithRawResponse WithRawResponse { get; }

    IMonitoringComputeDocksApiWithRawResponse IMonitoringComputeDocksApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<ResourceLogsResponse> ListLogsAsync(
        Guid organizationId,
        Guid computeDockId,
        MonitoringComputeDocksListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListLogsAsync(organizationId, computeDockId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ResourceMetricsResponse> ListMetricsAsync(
        Guid organizationId,
        Guid computeDockId,
        MonitoringComputeDocksListMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListMetricsAsync(organizationId, computeDockId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>monitoring.compute_docks</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class MonitoringComputeDocksApiWithRawResponse : IMonitoringComputeDocksApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal MonitoringComputeDocksApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ResourceLogsResponse>> ListLogsAsync(
        Guid organizationId,
        Guid computeDockId,
        MonitoringComputeDocksListLogsOptions? options = null,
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
        var computeDockIdSegment = ApiRequest.EncodePathParam(
            "compute_dock_id",
            computeDockId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/compute-docks/{computeDockIdSegment}/logs",
            "monitoring_compute_docks.list_logs"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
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

    /// <inheritdoc/>
    public Task<ApiResponse<ResourceMetricsResponse>> ListMetricsAsync(
        Guid organizationId,
        Guid computeDockId,
        MonitoringComputeDocksListMetricsOptions? options = null,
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
        var computeDockIdSegment = ApiRequest.EncodePathParam(
            "compute_dock_id",
            computeDockId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/compute-docks/{computeDockIdSegment}/metrics",
            "monitoring_compute_docks.list_metrics"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("range", options?.Range);
        request.AddQuery("from", options?.From);
        request.AddQuery("to", options?.To);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ResourceMetricsResponse,
            requestOptions,
            cancellationToken
        );
    }
}
