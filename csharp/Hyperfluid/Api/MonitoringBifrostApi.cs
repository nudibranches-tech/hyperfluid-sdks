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

/// <summary>The <c>monitoring.bifrost</c> operations, as <see cref="IMonitoringApi.Bifrost"/> exposes them; mock it in tests.</summary>
public interface IMonitoringBifrostApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IMonitoringBifrostApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Get the Bifrost data-consumption audit event feed (paginated, newest
    /// first). Restricted to organization editors/admins — the per-event feed
    /// names who touched sensitive data (mirrors <c>get_monitoring_logs</c>'s gate).
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="MonitoringBifrostListEventsPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<MonitoringBifrostListEventsPage, BifrostEventDto> ListEventsAsync(
        Guid organizationId,
        MonitoringBifrostListEventsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get Bifrost data-consumption KPI aggregates for an organization.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<BifrostOverviewResponse> RetrieveOverviewAsync(
        Guid organizationId,
        MonitoringBifrostRetrieveOverviewOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get Bifrost data-consumption volume over time, broken down by protocol.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<BifrostTimeseriesResponse> ListTimeseriesAsync(
        Guid organizationId,
        MonitoringBifrostListTimeseriesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get Bifrost data-consumption top-N breakdown by table, principal,
    /// protocol, or sensitivity tier.
    /// </summary>
    /// <remarks>
    /// <c>dimension=tier</c> is NOT a LogsQL grouping (Bifrost events carry no
    /// sensitivity tier — classification lives in Console/Vauban, not Bifrost):
    /// this handler runs the <c>table</c> grouping and joins each table's tier from
    /// <c>table_classifications_service</c> at read time (ADR-0022), bucketing any
    /// table with no classification row as <c>"unclassified"</c> — never fabricated.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<BifrostTopResponse> RetrieveTopAsync(
        Guid organizationId,
        MonitoringBifrostRetrieveTopOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>monitoring.bifrost</c> operations, returning the status and headers of the response with its body.</summary>
public interface IMonitoringBifrostApiWithRawResponse
{
    /// <summary>The single request of a page of <see cref="IMonitoringBifrostApi.ListEventsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BifrostEventsResponse>> ListEventsAsync(
        Guid organizationId,
        MonitoringBifrostListEventsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IMonitoringBifrostApi.RetrieveOverviewAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BifrostOverviewResponse>> RetrieveOverviewAsync(
        Guid organizationId,
        MonitoringBifrostRetrieveOverviewOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IMonitoringBifrostApi.ListTimeseriesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BifrostTimeseriesResponse>> ListTimeseriesAsync(
        Guid organizationId,
        MonitoringBifrostListTimeseriesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IMonitoringBifrostApi.RetrieveTopAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BifrostTopResponse>> RetrieveTopAsync(
        Guid organizationId,
        MonitoringBifrostRetrieveTopOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>monitoring.bifrost</c> operations. Get it from <see cref="MonitoringApi.Bifrost"/>.</summary>
public sealed partial class MonitoringBifrostApi : IMonitoringBifrostApi
{
    internal MonitoringBifrostApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IMonitoringBifrostApi.WithRawResponse"/>
    public MonitoringBifrostApiWithRawResponse WithRawResponse { get; }

    IMonitoringBifrostApiWithRawResponse IMonitoringBifrostApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public AsyncPager<MonitoringBifrostListEventsPage, BifrostEventDto> ListEventsAsync(
        Guid organizationId,
        MonitoringBifrostListEventsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Cursor<MonitoringBifrostListEventsPage, BifrostEventsResponse, BifrostEventDto>(
            options?.Cursor,
            (cursor, ct) =>
                WithRawResponse.ListEventsAsync(
                    organizationId,
                    (options ?? new()) with
                    {
                        Cursor = cursor,
                    },
                    requestOptions,
                    ct
                ),
            (body, items, next) => new(body, items, next),
            body => body.Events,
            null,
            (body, _) => body.NextCursor,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public async Task<BifrostOverviewResponse> RetrieveOverviewAsync(
        Guid organizationId,
        MonitoringBifrostRetrieveOverviewOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOverviewAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<BifrostTimeseriesResponse> ListTimeseriesAsync(
        Guid organizationId,
        MonitoringBifrostListTimeseriesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListTimeseriesAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<BifrostTopResponse> RetrieveTopAsync(
        Guid organizationId,
        MonitoringBifrostRetrieveTopOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveTopAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>monitoring.bifrost</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class MonitoringBifrostApiWithRawResponse : IMonitoringBifrostApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal MonitoringBifrostApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<BifrostEventsResponse>> ListEventsAsync(
        Guid organizationId,
        MonitoringBifrostListEventsOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/bifrost/events",
            "monitoring_bifrost.list_events"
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
        request.AddQuery("from", options?.From);
        request.AddQuery("to", options?.To);
        request.AddQuery("search", options?.Search);
        request.AddQuery("protocol", options?.Protocol);
        request.AddQuery("status", options?.Status);
        request.AddQuery("cursor", options?.Cursor);
        request.AddQuery("limit", options?.Limit);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.BifrostEventsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<BifrostOverviewResponse>> RetrieveOverviewAsync(
        Guid organizationId,
        MonitoringBifrostRetrieveOverviewOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/bifrost/overview",
            "monitoring_bifrost.retrieve_overview"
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
        request.AddQuery("from", options?.From);
        request.AddQuery("to", options?.To);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.BifrostOverviewResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<BifrostTimeseriesResponse>> ListTimeseriesAsync(
        Guid organizationId,
        MonitoringBifrostListTimeseriesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(options);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/bifrost/timeseries",
            "monitoring_bifrost.list_timeseries"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
            new("504", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("range", options.Range);
        request.AddQuery("from", options.From);
        request.AddQuery("to", options.To);
        request.AddQuery("metric", options.Metric);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.BifrostTimeseriesResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<BifrostTopResponse>> RetrieveTopAsync(
        Guid organizationId,
        MonitoringBifrostRetrieveTopOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(options);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/bifrost/top",
            "monitoring_bifrost.retrieve_top"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
            new("504", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("range", options.Range);
        request.AddQuery("from", options.From);
        request.AddQuery("to", options.To);
        request.AddQuery("dimension", options.Dimension);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.BifrostTopResponse,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>A page of <see cref="MonitoringBifrostApi.ListEventsAsync"/>: its <see cref="BifrostEventsResponse"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class MonitoringBifrostListEventsPage
    : Page<MonitoringBifrostListEventsPage, BifrostEventsResponse, BifrostEventDto>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public MonitoringBifrostListEventsPage(
        BifrostEventsResponse body,
        IReadOnlyList<BifrostEventDto> items,
        Func<CancellationToken, Task<MonitoringBifrostListEventsPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="BifrostEventsResponse.End"/>
    public long End => Body.End;

    /// <inheritdoc cref="BifrostEventsResponse.Events"/>
    public IReadOnlyList<BifrostEventDto> Events => Body.Events;

    /// <inheritdoc cref="BifrostEventsResponse.NextCursor"/>
    public string? NextCursor => Body.NextCursor;

    /// <inheritdoc cref="BifrostEventsResponse.Range"/>
    public string Range => Body.Range;

    /// <inheritdoc cref="BifrostEventsResponse.Start"/>
    public long Start => Body.Start;
}
