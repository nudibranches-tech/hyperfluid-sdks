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

/// <summary>The <c>monitoring.container_apps.custom_metrics</c> operations, as <see cref="IMonitoringContainerAppsApi.CustomMetrics"/> exposes them; mock it in tests.</summary>
public interface IMonitoringContainerAppsCustomMetricsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IMonitoringContainerAppsCustomMetricsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// List the metric names a container app exposes.
    /// </summary>
    /// <remarks>
    /// Names come from the app's own <c>spec.metrics</c> endpoint, as collected by the
    /// <c>tenant-apps</c> scrape job. Empty when the app declares no metrics endpoint or
    /// has not been scraped in the window.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CustomMetricNamesResponse> ListNamesAsync(
        Guid organizationId,
        Guid appId,
        MonitoringContainerAppsCustomMetricsListNamesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Run a PromQL query over a container app's own custom metrics.
    /// </summary>
    /// <remarks>
    /// This is the one place a caller-written PromQL expression reaches the metrics
    /// store (ADR-0051). It cannot read anything but this app's series: the store
    /// applies <c>{job="tenant-apps",namespace=…,container_app=…}</c> to every selector
    /// of the query. Malformed PromQL is a 400 carrying the store's message.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
    /// <param name="customMetricsQueryRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CustomMetricsQueryResponse> QueryAsync(
        Guid organizationId,
        Guid appId,
        CustomMetricsQueryRequest customMetricsQueryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>monitoring.container_apps.custom_metrics</c> operations, returning the status and headers of the response with its body.</summary>
public interface IMonitoringContainerAppsCustomMetricsApiWithRawResponse
{
    /// <summary><see cref="IMonitoringContainerAppsCustomMetricsApi.ListNamesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CustomMetricNamesResponse>> ListNamesAsync(
        Guid organizationId,
        Guid appId,
        MonitoringContainerAppsCustomMetricsListNamesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IMonitoringContainerAppsCustomMetricsApi.QueryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
    /// <param name="customMetricsQueryRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CustomMetricsQueryResponse>> QueryAsync(
        Guid organizationId,
        Guid appId,
        CustomMetricsQueryRequest customMetricsQueryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>monitoring.container_apps.custom_metrics</c> operations. Get it from <see cref="MonitoringContainerAppsApi.CustomMetrics"/>.</summary>
public sealed partial class MonitoringContainerAppsCustomMetricsApi : IMonitoringContainerAppsCustomMetricsApi
{
    internal MonitoringContainerAppsCustomMetricsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IMonitoringContainerAppsCustomMetricsApi.WithRawResponse"/>
    public MonitoringContainerAppsCustomMetricsApiWithRawResponse WithRawResponse { get; }

    IMonitoringContainerAppsCustomMetricsApiWithRawResponse IMonitoringContainerAppsCustomMetricsApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<CustomMetricNamesResponse> ListNamesAsync(
        Guid organizationId,
        Guid appId,
        MonitoringContainerAppsCustomMetricsListNamesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListNamesAsync(organizationId, appId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CustomMetricsQueryResponse> QueryAsync(
        Guid organizationId,
        Guid appId,
        CustomMetricsQueryRequest customMetricsQueryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .QueryAsync(organizationId, appId, customMetricsQueryRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>monitoring.container_apps.custom_metrics</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class MonitoringContainerAppsCustomMetricsApiWithRawResponse
    : IMonitoringContainerAppsCustomMetricsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal MonitoringContainerAppsCustomMetricsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CustomMetricNamesResponse>> ListNamesAsync(
        Guid organizationId,
        Guid appId,
        MonitoringContainerAppsCustomMetricsListNamesOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/container-apps/{appIdSegment}/custom-metrics/names",
            "monitoring_container_apps_custom_metrics.list_names"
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
            HyperfluidJsonContext.Default.CustomMetricNamesResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CustomMetricsQueryResponse>> QueryAsync(
        Guid organizationId,
        Guid appId,
        CustomMetricsQueryRequest customMetricsQueryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(customMetricsQueryRequest);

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
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/container-apps/{appIdSegment}/custom-metrics/query",
            "monitoring_container_apps_custom_metrics.query"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(customMetricsQueryRequest, HyperfluidJsonContext.Default.CustomMetricsQueryRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CustomMetricsQueryResponse,
            requestOptions,
            cancellationToken
        );
    }
}
