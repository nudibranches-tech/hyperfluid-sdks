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

/// <summary>The <c>monitoring.container_apps</c> operations, as <see cref="IMonitoringApi.ContainerApps"/> exposes them; mock it in tests.</summary>
public interface IMonitoringContainerAppsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IMonitoringContainerAppsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>custom_metrics</c> operations.</summary>
    IMonitoringContainerAppsCustomMetricsApi CustomMetrics { get; }

    /// <summary>
    /// Get historical logs for a container app deployment.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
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
        Guid appId,
        MonitoringContainerAppsListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get metrics for a container app deployment.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ResourceMetricsResponse> ListMetricsAsync(
        Guid organizationId,
        Guid appId,
        MonitoringContainerAppsListMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Current fill of each persistent volume of a container app, from the
    /// kubelet's volume stats — the "how full is my disk" figure the Environment
    /// tab shows beside every <c>spec.persistence</c> entry.
    /// </summary>
    /// <remarks>
    /// Claims are addressed by their exact name (<c>&lt;app&gt;-&lt;volume&gt;</c>, the operator's
    /// naming, shared through <c>hf_lib_domain_caas::persistence</c>) rather than by a
    /// label join, so an app whose slug is a prefix of another's never picks up
    /// the neighbour's volume. A volume without a recent sample — the kubelet only
    /// reports a claim while a pod has it mounted, so a stopped app goes quiet —
    /// comes back with <c>null</c> figures; a metrics-store failure is a 5xx, never a
    /// row of nulls.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ContainerAppVolumesResponse> ListVolumesAsync(
        Guid organizationId,
        Guid appId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>monitoring.container_apps</c> operations, returning the status and headers of the response with its body.</summary>
public interface IMonitoringContainerAppsApiWithRawResponse
{
    /// <summary>The <c>custom_metrics</c> operations, returning the status and headers of the response with its body.</summary>
    IMonitoringContainerAppsCustomMetricsApiWithRawResponse CustomMetrics { get; }

    /// <summary><see cref="IMonitoringContainerAppsApi.ListLogsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ResourceLogsResponse>> ListLogsAsync(
        Guid organizationId,
        Guid appId,
        MonitoringContainerAppsListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IMonitoringContainerAppsApi.ListMetricsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ResourceMetricsResponse>> ListMetricsAsync(
        Guid organizationId,
        Guid appId,
        MonitoringContainerAppsListMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IMonitoringContainerAppsApi.ListVolumesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ContainerAppVolumesResponse>> ListVolumesAsync(
        Guid organizationId,
        Guid appId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>monitoring.container_apps</c> operations. Get it from <see cref="MonitoringApi.ContainerApps"/>.</summary>
public sealed partial class MonitoringContainerAppsApi : IMonitoringContainerAppsApi
{
    internal MonitoringContainerAppsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        CustomMetrics = new(transport);
    }

    /// <inheritdoc cref="IMonitoringContainerAppsApi.WithRawResponse"/>
    public MonitoringContainerAppsApiWithRawResponse WithRawResponse { get; }

    IMonitoringContainerAppsApiWithRawResponse IMonitoringContainerAppsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IMonitoringContainerAppsApi.CustomMetrics"/>
    public MonitoringContainerAppsCustomMetricsApi CustomMetrics { get; }

    IMonitoringContainerAppsCustomMetricsApi IMonitoringContainerAppsApi.CustomMetrics => CustomMetrics;

    /// <inheritdoc/>
    public async Task<ResourceLogsResponse> ListLogsAsync(
        Guid organizationId,
        Guid appId,
        MonitoringContainerAppsListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListLogsAsync(organizationId, appId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ResourceMetricsResponse> ListMetricsAsync(
        Guid organizationId,
        Guid appId,
        MonitoringContainerAppsListMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListMetricsAsync(organizationId, appId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ContainerAppVolumesResponse> ListVolumesAsync(
        Guid organizationId,
        Guid appId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListVolumesAsync(organizationId, appId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>monitoring.container_apps</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class MonitoringContainerAppsApiWithRawResponse : IMonitoringContainerAppsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal MonitoringContainerAppsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        CustomMetrics = new(transport);
    }

    /// <inheritdoc cref="IMonitoringContainerAppsApiWithRawResponse.CustomMetrics"/>
    public MonitoringContainerAppsCustomMetricsApiWithRawResponse CustomMetrics { get; }

    IMonitoringContainerAppsCustomMetricsApiWithRawResponse IMonitoringContainerAppsApiWithRawResponse.CustomMetrics =>
        CustomMetrics;

    /// <inheritdoc/>
    public Task<ApiResponse<ResourceLogsResponse>> ListLogsAsync(
        Guid organizationId,
        Guid appId,
        MonitoringContainerAppsListLogsOptions? options = null,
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
        var appIdSegment = ApiRequest.EncodePathParam(
            "app_id",
            appId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/container-apps/{appIdSegment}/logs",
            "monitoring_container_apps.list_logs"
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
        Guid appId,
        MonitoringContainerAppsListMetricsOptions? options = null,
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
        var appIdSegment = ApiRequest.EncodePathParam(
            "app_id",
            appId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/container-apps/{appIdSegment}/metrics",
            "monitoring_container_apps.list_metrics"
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

    /// <inheritdoc/>
    public Task<ApiResponse<ContainerAppVolumesResponse>> ListVolumesAsync(
        Guid organizationId,
        Guid appId,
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
        var appIdSegment = ApiRequest.EncodePathParam(
            "app_id",
            appId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/container-apps/{appIdSegment}/volumes",
            "monitoring_container_apps.list_volumes"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ContainerAppVolumesResponse,
            requestOptions,
            cancellationToken
        );
    }
}
