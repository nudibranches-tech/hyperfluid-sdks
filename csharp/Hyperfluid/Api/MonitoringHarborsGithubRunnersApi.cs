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

/// <summary>The <c>monitoring.harbors.github_runners</c> operations, as <see cref="IMonitoringHarborsApi.GithubRunners"/> exposes them; mock it in tests.</summary>
public interface IMonitoringHarborsGithubRunnersApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IMonitoringHarborsGithubRunnersApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Get aggregated egress flows for one CI Farm runner pool.
    /// </summary>
    /// <remarks>
    /// A <c>dropped</c> row is a destination the pool's egress policy refuses: the job waits for
    /// its connection timeout instead of failing at once. Add the row's <c>fqdn</c> to the pool's
    /// <c>extra_egress_fqdns</c> (<c>PATCH</c> on the pool) to allow it.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<GithubRunnerPoolEgressFlowsResponse> ListEgressFlowsAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        MonitoringHarborsGithubRunnersListEgressFlowsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get logs for one CI Farm runner pool.
    /// </summary>
    /// <remarks>
    /// Only the runners of this pool are read, not those of the environment's other pools.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ResourceLogsResponse> ListLogsAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        MonitoringHarborsGithubRunnersListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get metrics for one CI Farm runner pool.
    /// </summary>
    /// <remarks>
    /// A pool that is still provisioning answers 200 with every panel present and each
    /// <c>series</c> empty. A pool that does not exist, or belongs to another environment or
    /// organization, is a 404.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ResourceMetricsResponse> ListMetricsAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        MonitoringHarborsGithubRunnersListMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>monitoring.harbors.github_runners</c> operations, returning the status and headers of the response with its body.</summary>
public interface IMonitoringHarborsGithubRunnersApiWithRawResponse
{
    /// <summary><see cref="IMonitoringHarborsGithubRunnersApi.ListEgressFlowsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<GithubRunnerPoolEgressFlowsResponse>> ListEgressFlowsAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        MonitoringHarborsGithubRunnersListEgressFlowsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IMonitoringHarborsGithubRunnersApi.ListLogsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ResourceLogsResponse>> ListLogsAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        MonitoringHarborsGithubRunnersListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IMonitoringHarborsGithubRunnersApi.ListMetricsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ResourceMetricsResponse>> ListMetricsAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        MonitoringHarborsGithubRunnersListMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>monitoring.harbors.github_runners</c> operations. Get it from <see cref="MonitoringHarborsApi.GithubRunners"/>.</summary>
public sealed partial class MonitoringHarborsGithubRunnersApi : IMonitoringHarborsGithubRunnersApi
{
    internal MonitoringHarborsGithubRunnersApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IMonitoringHarborsGithubRunnersApi.WithRawResponse"/>
    public MonitoringHarborsGithubRunnersApiWithRawResponse WithRawResponse { get; }

    IMonitoringHarborsGithubRunnersApiWithRawResponse IMonitoringHarborsGithubRunnersApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<GithubRunnerPoolEgressFlowsResponse> ListEgressFlowsAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        MonitoringHarborsGithubRunnersListEgressFlowsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListEgressFlowsAsync(organizationId, harborId, name, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ResourceLogsResponse> ListLogsAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        MonitoringHarborsGithubRunnersListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListLogsAsync(organizationId, harborId, name, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ResourceMetricsResponse> ListMetricsAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        MonitoringHarborsGithubRunnersListMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListMetricsAsync(organizationId, harborId, name, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>monitoring.harbors.github_runners</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class MonitoringHarborsGithubRunnersApiWithRawResponse : IMonitoringHarborsGithubRunnersApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal MonitoringHarborsGithubRunnersApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<GithubRunnerPoolEgressFlowsResponse>> ListEgressFlowsAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        MonitoringHarborsGithubRunnersListEgressFlowsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/harbors/{harborIdSegment}/github-runners/{Uri.EscapeDataString(name)}/egress-flows",
            "monitoring_harbors_github_runners.list_egress_flows"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("since_secs", options?.SinceSecs);
        request.AddQuery("verdict", options?.Verdict);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.GithubRunnerPoolEgressFlowsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ResourceLogsResponse>> ListLogsAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        MonitoringHarborsGithubRunnersListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/harbors/{harborIdSegment}/github-runners/{Uri.EscapeDataString(name)}/logs",
            "monitoring_harbors_github_runners.list_logs"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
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

    /// <inheritdoc/>
    public Task<ApiResponse<ResourceMetricsResponse>> ListMetricsAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        MonitoringHarborsGithubRunnersListMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/harbors/{harborIdSegment}/github-runners/{Uri.EscapeDataString(name)}/metrics",
            "monitoring_harbors_github_runners.list_metrics"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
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
