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
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PaginatedResponseListAuditLogItem> GetAuditLogsHandlerAsync(
        AuditLogsGetAuditLogsHandlerOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Every item of <see cref="GetAuditLogsHandlerAsync"/>, fetched page by page as the enumeration goes:
    /// <c>await foreach</c> over it, or over its <c>AsPagesAsync()</c>.</summary>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    AsyncPager<
        PaginatedResponseListAuditLogItem,
        PaginatedResponseListAuditLogItemDataItem
    > GetAuditLogsHandlerAutoPagingAsync(
        AuditLogsGetAuditLogsHandlerOptions options,
        RequestOptions? requestOptions = null
    );

    /// <summary>
    /// List the unified audit log for an organization.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PaginatedResponseAuditEntry> GetAuditLogHandlerAsync(
        Guid organizationId,
        AuditLogsGetAuditLogHandlerOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Every item of <see cref="GetAuditLogHandlerAsync"/>, fetched page by page as the enumeration goes:
    /// <c>await foreach</c> over it, or over its <c>AsPagesAsync()</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    AsyncPager<PaginatedResponseAuditEntry, PaginatedResponseAuditEntryDataItem> GetAuditLogHandlerAutoPagingAsync(
        Guid organizationId,
        AuditLogsGetAuditLogHandlerOptions? options = null,
        RequestOptions? requestOptions = null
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
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ListSecurityDecisionsResponse> ListSecurityDecisionsAsync(
        Guid organizationId,
        AuditLogsListSecurityDecisionsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Every item of <see cref="ListSecurityDecisionsAsync"/>, fetched page by page as the enumeration goes:
    /// <c>await foreach</c> over it, or over its <c>AsPagesAsync()</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    AsyncPager<ListSecurityDecisionsResponse, SecurityDecisionLogResponse> ListSecurityDecisionsAutoPagingAsync(
        Guid organizationId,
        AuditLogsListSecurityDecisionsOptions? options = null,
        RequestOptions? requestOptions = null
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
    /// <summary><see cref="IAuditLogsApi.GetAuditLogsHandlerAsync"/>, with the status and headers of the response.</summary>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PaginatedResponseListAuditLogItem>> GetAuditLogsHandlerAsync(
        AuditLogsGetAuditLogsHandlerOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAuditLogsApi.GetAuditLogHandlerAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PaginatedResponseAuditEntry>> GetAuditLogHandlerAsync(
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

    /// <summary><see cref="IAuditLogsApi.ListSecurityDecisionsAsync"/>, with the status and headers of the response.</summary>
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
    public async Task<PaginatedResponseListAuditLogItem> GetAuditLogsHandlerAsync(
        AuditLogsGetAuditLogsHandlerOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .GetAuditLogsHandlerAsync(options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public AsyncPager<
        PaginatedResponseListAuditLogItem,
        PaginatedResponseListAuditLogItemDataItem
    > GetAuditLogsHandlerAutoPagingAsync(
        AuditLogsGetAuditLogsHandlerOptions options,
        RequestOptions? requestOptions = null
    )
    {
        ArgumentNullException.ThrowIfNull(options);
        return Paging.Numbered<PaginatedResponseListAuditLogItem, PaginatedResponseListAuditLogItemDataItem>(
            options.Page ?? 0,
            0,
            pages: true,
            (param, ct) => GetAuditLogsHandlerAsync(options with { Page = (long)param }, requestOptions, ct),
            page => page.Data,
            null,
            null
        );
    }

    /// <inheritdoc/>
    public async Task<PaginatedResponseAuditEntry> GetAuditLogHandlerAsync(
        Guid organizationId,
        AuditLogsGetAuditLogHandlerOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .GetAuditLogHandlerAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public AsyncPager<
        PaginatedResponseAuditEntry,
        PaginatedResponseAuditEntryDataItem
    > GetAuditLogHandlerAutoPagingAsync(
        Guid organizationId,
        AuditLogsGetAuditLogHandlerOptions? options = null,
        RequestOptions? requestOptions = null
    )
    {
        return Paging.Numbered<PaginatedResponseAuditEntry, PaginatedResponseAuditEntryDataItem>(
            options?.Page ?? 0,
            0,
            pages: true,
            (param, ct) =>
                GetAuditLogHandlerAsync(
                    organizationId,
                    (options ?? new()) with
                    {
                        Page = (long)param,
                    },
                    requestOptions,
                    ct
                ),
            page => page.Data,
            null,
            null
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
    public async Task<ListSecurityDecisionsResponse> ListSecurityDecisionsAsync(
        Guid organizationId,
        AuditLogsListSecurityDecisionsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListSecurityDecisionsAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public AsyncPager<ListSecurityDecisionsResponse, SecurityDecisionLogResponse> ListSecurityDecisionsAutoPagingAsync(
        Guid organizationId,
        AuditLogsListSecurityDecisionsOptions? options = null,
        RequestOptions? requestOptions = null
    )
    {
        return Paging.Numbered<ListSecurityDecisionsResponse, SecurityDecisionLogResponse>(
            options?.Offset ?? 0,
            1,
            pages: false,
            (param, ct) =>
                ListSecurityDecisionsAsync(
                    organizationId,
                    (options ?? new()) with
                    {
                        Offset = (long)param,
                    },
                    requestOptions,
                    ct
                ),
            page => page.Logs,
            null,
            null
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
    public Task<ApiResponse<PaginatedResponseListAuditLogItem>> GetAuditLogsHandlerAsync(
        AuditLogsGetAuditLogsHandlerOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(options);

        var request = new ApiRequest(HttpMethod.Get, "/api/v1/audit-logs", "audit_logs.get_audit_logs_handler");
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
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
        request.AddQuery("page", options.Page);
        request.AddQuery("limit", options.Limit);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PaginatedResponseListAuditLogItem,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<PaginatedResponseAuditEntry>> GetAuditLogHandlerAsync(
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
        request.AddQuery("page", options?.Page);
        request.AddQuery("limit", options?.Limit);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PaginatedResponseAuditEntry,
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
