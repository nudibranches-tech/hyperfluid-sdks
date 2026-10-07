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

/// <summary>The <c>audit_logs</c> operations, as <see cref="IHyperfluidClient.AuditLogs"/> exposes them; mock it in tests.</summary>
public interface IAuditLogsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAuditLogsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// List audit-log entries for an organization.
    /// </summary>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="AuditLogsGetAuditLogsHandlerPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<AuditLogsGetAuditLogsHandlerPage, AuditLogPageListAuditLogItemDataItem> GetAuditLogsHandlerAsync(
        AuditLogsGetAuditLogsHandlerOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// List the unified audit log for an organization.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="AuditLogsGetAuditLogHandlerPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<AuditLogsGetAuditLogHandlerPage, AuditLogPageAuditEntryDataItem> GetAuditLogHandlerAsync(
        Guid organizationId,
        AuditLogsGetAuditLogHandlerOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// How far the durable audit log has been rolled up.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AuditLogFreshness> RetrieveFreshnessAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The live tail of the audit log: raw decisions not yet rolled up into the durable log.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<LiveAuditLog> RetrieveLiveAsync(
        Guid organizationId,
        AuditLogsRetrieveLiveOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Query security decision audit logs.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="AuditLogsListSecurityDecisionsPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<AuditLogsListSecurityDecisionsPage, SecurityDecisionLogResponse> ListSecurityDecisionsAsync(
        Guid organizationId,
        AuditLogsListSecurityDecisionsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get security decision summary statistics.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SecuritySummaryResponse> RetrieveSecurityDecisionsSummaryAsync(
        Guid organizationId,
        AuditLogsRetrieveSecurityDecisionsSummaryOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>audit_logs</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAuditLogsApiWithRawResponse
{
    /// <summary>The single request of a page of <see cref="IAuditLogsApi.GetAuditLogsHandlerAsync"/>, with the status and headers of the response.</summary>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AuditLogPageListAuditLogItem>> GetAuditLogsHandlerAsync(
        AuditLogsGetAuditLogsHandlerOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>The single request of a page of <see cref="IAuditLogsApi.GetAuditLogHandlerAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AuditLogPageAuditEntry>> GetAuditLogHandlerAsync(
        Guid organizationId,
        AuditLogsGetAuditLogHandlerOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAuditLogsApi.RetrieveFreshnessAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AuditLogFreshness>> RetrieveFreshnessAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAuditLogsApi.RetrieveLiveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<LiveAuditLog>> RetrieveLiveAsync(
        Guid organizationId,
        AuditLogsRetrieveLiveOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>The single request of a page of <see cref="IAuditLogsApi.ListSecurityDecisionsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ListSecurityDecisionsResponse>> ListSecurityDecisionsAsync(
        Guid organizationId,
        AuditLogsListSecurityDecisionsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAuditLogsApi.RetrieveSecurityDecisionsSummaryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SecuritySummaryResponse>> RetrieveSecurityDecisionsSummaryAsync(
        Guid organizationId,
        AuditLogsRetrieveSecurityDecisionsSummaryOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>audit_logs</c> operations. Get it from <see cref="HyperfluidClient.AuditLogs"/>.</summary>
public sealed partial class AuditLogsApi : IAuditLogsApi
{
    internal AuditLogsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IAuditLogsApi.WithRawResponse"/>
    public AuditLogsApiWithRawResponse WithRawResponse { get; }

    IAuditLogsApiWithRawResponse IAuditLogsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public AsyncPager<AuditLogsGetAuditLogsHandlerPage, AuditLogPageListAuditLogItemDataItem> GetAuditLogsHandlerAsync(
        AuditLogsGetAuditLogsHandlerOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(options);
        return Paging.Cursor<
            AuditLogsGetAuditLogsHandlerPage,
            AuditLogPageListAuditLogItem,
            AuditLogPageListAuditLogItemDataItem
        >(
            options.Cursor,
            (cursor, ct) =>
                WithRawResponse.GetAuditLogsHandlerAsync(options with { Cursor = cursor }, requestOptions, ct),
            (body, items, next) => new(body, items, next),
            body => body.Data,
            null,
            (body, _) => body.NextCursor,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public AsyncPager<AuditLogsGetAuditLogHandlerPage, AuditLogPageAuditEntryDataItem> GetAuditLogHandlerAsync(
        Guid organizationId,
        AuditLogsGetAuditLogHandlerOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Cursor<AuditLogsGetAuditLogHandlerPage, AuditLogPageAuditEntry, AuditLogPageAuditEntryDataItem>(
            options?.Cursor,
            (cursor, ct) =>
                WithRawResponse.GetAuditLogHandlerAsync(
                    organizationId,
                    (options ?? new()) with
                    {
                        Cursor = cursor,
                    },
                    requestOptions,
                    ct
                ),
            (body, items, next) => new(body, items, next),
            body => body.Data,
            null,
            (body, _) => body.NextCursor,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public async Task<AuditLogFreshness> RetrieveFreshnessAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveFreshnessAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<LiveAuditLog> RetrieveLiveAsync(
        Guid organizationId,
        AuditLogsRetrieveLiveOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveLiveAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public AsyncPager<AuditLogsListSecurityDecisionsPage, SecurityDecisionLogResponse> ListSecurityDecisionsAsync(
        Guid organizationId,
        AuditLogsListSecurityDecisionsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Numbered<
            AuditLogsListSecurityDecisionsPage,
            ListSecurityDecisionsResponse,
            SecurityDecisionLogResponse
        >(
            options?.Offset ?? 0,
            1,
            pages: false,
            (param, ct) =>
                WithRawResponse.ListSecurityDecisionsAsync(
                    organizationId,
                    (options ?? new()) with
                    {
                        Offset = (long)param,
                    },
                    requestOptions,
                    ct
                ),
            (body, items, next) => new(body, items, next),
            body => body.Logs,
            null,
            null,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public async Task<SecuritySummaryResponse> RetrieveSecurityDecisionsSummaryAsync(
        Guid organizationId,
        AuditLogsRetrieveSecurityDecisionsSummaryOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveSecurityDecisionsSummaryAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>audit_logs</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AuditLogsApiWithRawResponse : IAuditLogsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AuditLogsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AuditLogPageListAuditLogItem>> GetAuditLogsHandlerAsync(
        AuditLogsGetAuditLogsHandlerOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(options);

        var request = new ApiRequest(HttpMethod.Get, "/api/v1/audit-logs", "audit_logs.get_audit_logs_handler");
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("organization_id", options.OrganizationId);
        request.AddQuery("event_type", options.EventType);
        request.AddQuery("data_dock_type", options.DataDockType);
        request.AddQuery("data_dock_id", options.DataDockId);
        request.AddQuery("user_id", options.UserId);
        request.AddQuery("start_date", options.StartDate);
        request.AddQuery("end_date", options.EndDate);
        request.AddQuery("resource_id", options.ResourceId);
        request.AddQuery("query_id", options.QueryId);
        request.AddQuery("cursor", options.Cursor);
        request.AddQuery("limit", options.Limit);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AuditLogPageListAuditLogItem,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AuditLogPageAuditEntry>> GetAuditLogHandlerAsync(
        Guid organizationId,
        AuditLogsGetAuditLogHandlerOptions? options = null,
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
            $"/api/v1/orgs/{organizationIdSegment}/audit-log",
            "audit_logs.get_audit_log_handler"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("kind", options?.Kind);
        request.AddQuery("source", options?.Source);
        request.AddQuery("user_id", options?.UserId);
        request.AddQuery("service_account_id", options?.ServiceAccountId);
        request.AddQuery("platform", options?.Platform);
        request.AddQuery("from", options?.From);
        request.AddQuery("to", options?.To);
        request.AddQuery("cursor", options?.Cursor);
        request.AddQuery("limit", options?.Limit);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AuditLogPageAuditEntry,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AuditLogFreshness>> RetrieveFreshnessAsync(
        Guid organizationId,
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
            $"/api/v1/orgs/{organizationIdSegment}/audit-log/freshness",
            "audit_logs.retrieve_freshness"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AuditLogFreshness,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<LiveAuditLog>> RetrieveLiveAsync(
        Guid organizationId,
        AuditLogsRetrieveLiveOptions? options = null,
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
            $"/api/v1/orgs/{organizationIdSegment}/audit-log/live",
            "audit_logs.retrieve_live"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("source", options?.Source);
        request.AddQuery("user_id", options?.UserId);
        request.AddQuery("service_account_id", options?.ServiceAccountId);
        request.AddQuery("platform", options?.Platform);
        request.AddQuery("limit", options?.Limit);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.LiveAuditLog,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ListSecurityDecisionsResponse>> ListSecurityDecisionsAsync(
        Guid organizationId,
        AuditLogsListSecurityDecisionsOptions? options = null,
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
            $"/api/v1/orgs/{organizationIdSegment}/audit-logs/security-decisions",
            "audit_logs.list_security_decisions"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("user_id", options?.UserId);
        request.AddQuery("data_dock_id", options?.DataDockId);
        request.AddQuery("resource_path", options?.ResourcePath);
        request.AddQuery("decision", options?.Decision);
        request.AddQuery("from", options?.From);
        request.AddQuery("to", options?.To);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("offset", options?.Offset);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ListSecurityDecisionsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SecuritySummaryResponse>> RetrieveSecurityDecisionsSummaryAsync(
        Guid organizationId,
        AuditLogsRetrieveSecurityDecisionsSummaryOptions options,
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
            $"/api/v1/orgs/{organizationIdSegment}/audit-logs/security-decisions/summary",
            "audit_logs.retrieve_security_decisions_summary"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("from", options.From);
        request.AddQuery("to", options.To);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SecuritySummaryResponse,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>A page of <see cref="AuditLogsApi.GetAuditLogsHandlerAsync"/>: its <see cref="AuditLogPageListAuditLogItem"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class AuditLogsGetAuditLogsHandlerPage
    : Page<AuditLogsGetAuditLogsHandlerPage, AuditLogPageListAuditLogItem, AuditLogPageListAuditLogItemDataItem>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public AuditLogsGetAuditLogsHandlerPage(
        AuditLogPageListAuditLogItem body,
        IReadOnlyList<AuditLogPageListAuditLogItemDataItem> items,
        Func<CancellationToken, Task<AuditLogsGetAuditLogsHandlerPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="AuditLogPageListAuditLogItem.Data"/>
    public IReadOnlyList<AuditLogPageListAuditLogItemDataItem> Data => Body.Data;

    /// <inheritdoc cref="AuditLogPageListAuditLogItem.HasMore"/>
    public bool HasMore => Body.HasMore;

    /// <inheritdoc cref="AuditLogPageListAuditLogItem.NextCursor"/>
    public string? NextCursor => Body.NextCursor;

    /// <inheritdoc cref="AuditLogPageListAuditLogItem.WindowStart"/>
    public DateTimeOffset WindowStart => Body.WindowStart;
}

/// <summary>A page of <see cref="AuditLogsApi.GetAuditLogHandlerAsync"/>: its <see cref="AuditLogPageAuditEntry"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class AuditLogsGetAuditLogHandlerPage
    : Page<AuditLogsGetAuditLogHandlerPage, AuditLogPageAuditEntry, AuditLogPageAuditEntryDataItem>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public AuditLogsGetAuditLogHandlerPage(
        AuditLogPageAuditEntry body,
        IReadOnlyList<AuditLogPageAuditEntryDataItem> items,
        Func<CancellationToken, Task<AuditLogsGetAuditLogHandlerPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="AuditLogPageAuditEntry.Data"/>
    public IReadOnlyList<AuditLogPageAuditEntryDataItem> Data => Body.Data;

    /// <inheritdoc cref="AuditLogPageAuditEntry.HasMore"/>
    public bool HasMore => Body.HasMore;

    /// <inheritdoc cref="AuditLogPageAuditEntry.NextCursor"/>
    public string? NextCursor => Body.NextCursor;

    /// <inheritdoc cref="AuditLogPageAuditEntry.WindowStart"/>
    public DateTimeOffset WindowStart => Body.WindowStart;
}

/// <summary>A page of <see cref="AuditLogsApi.ListSecurityDecisionsAsync"/>: its <see cref="ListSecurityDecisionsResponse"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class AuditLogsListSecurityDecisionsPage
    : Page<AuditLogsListSecurityDecisionsPage, ListSecurityDecisionsResponse, SecurityDecisionLogResponse>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public AuditLogsListSecurityDecisionsPage(
        ListSecurityDecisionsResponse body,
        IReadOnlyList<SecurityDecisionLogResponse> items,
        Func<CancellationToken, Task<AuditLogsListSecurityDecisionsPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="ListSecurityDecisionsResponse.Logs"/>
    public IReadOnlyList<SecurityDecisionLogResponse> Logs => Body.Logs;
}
