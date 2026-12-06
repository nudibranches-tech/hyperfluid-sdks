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

/// <summary>The <c>audit_logs.security_decisions</c> operations, as <see cref="IAuditLogsApi.SecurityDecisions"/> exposes them; mock it in tests.</summary>
public interface IAuditLogsSecurityDecisionsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAuditLogsSecurityDecisionsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Query security decision audit logs.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="AuditLogsSecurityDecisionsListPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<AuditLogsSecurityDecisionsListPage, SecurityDecisionLogResponse> ListAsync(
        Guid organizationId,
        AuditLogsSecurityDecisionsListOptions? options = null,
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
    Task<SecuritySummaryResponse> RetrieveSummaryAsync(
        Guid organizationId,
        AuditLogsSecurityDecisionsRetrieveSummaryOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>audit_logs.security_decisions</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAuditLogsSecurityDecisionsApiWithRawResponse
{
    /// <summary>The single request of a page of <see cref="IAuditLogsSecurityDecisionsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ListSecurityDecisionsResponse>> ListAsync(
        Guid organizationId,
        AuditLogsSecurityDecisionsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAuditLogsSecurityDecisionsApi.RetrieveSummaryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SecuritySummaryResponse>> RetrieveSummaryAsync(
        Guid organizationId,
        AuditLogsSecurityDecisionsRetrieveSummaryOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>audit_logs.security_decisions</c> operations. Get it from <see cref="AuditLogsApi.SecurityDecisions"/>.</summary>
public sealed partial class AuditLogsSecurityDecisionsApi : IAuditLogsSecurityDecisionsApi
{
    internal AuditLogsSecurityDecisionsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IAuditLogsSecurityDecisionsApi.WithRawResponse"/>
    public AuditLogsSecurityDecisionsApiWithRawResponse WithRawResponse { get; }

    IAuditLogsSecurityDecisionsApiWithRawResponse IAuditLogsSecurityDecisionsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public AsyncPager<AuditLogsSecurityDecisionsListPage, SecurityDecisionLogResponse> ListAsync(
        Guid organizationId,
        AuditLogsSecurityDecisionsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Numbered<
            AuditLogsSecurityDecisionsListPage,
            ListSecurityDecisionsResponse,
            SecurityDecisionLogResponse
        >(
            options?.Offset ?? 0,
            1,
            pages: false,
            (param, ct) =>
                WithRawResponse.ListAsync(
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
    public async Task<SecuritySummaryResponse> RetrieveSummaryAsync(
        Guid organizationId,
        AuditLogsSecurityDecisionsRetrieveSummaryOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveSummaryAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>audit_logs.security_decisions</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AuditLogsSecurityDecisionsApiWithRawResponse : IAuditLogsSecurityDecisionsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AuditLogsSecurityDecisionsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ListSecurityDecisionsResponse>> ListAsync(
        Guid organizationId,
        AuditLogsSecurityDecisionsListOptions? options = null,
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
            "audit_logs_security_decisions.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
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
    public Task<ApiResponse<SecuritySummaryResponse>> RetrieveSummaryAsync(
        Guid organizationId,
        AuditLogsSecurityDecisionsRetrieveSummaryOptions options,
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
            "audit_logs_security_decisions.retrieve_summary"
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

/// <summary>A page of <see cref="AuditLogsSecurityDecisionsApi.ListAsync"/>: its <see cref="ListSecurityDecisionsResponse"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class AuditLogsSecurityDecisionsListPage
    : Page<AuditLogsSecurityDecisionsListPage, ListSecurityDecisionsResponse, SecurityDecisionLogResponse>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public AuditLogsSecurityDecisionsListPage(
        ListSecurityDecisionsResponse body,
        IReadOnlyList<SecurityDecisionLogResponse> items,
        Func<CancellationToken, Task<AuditLogsSecurityDecisionsListPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="ListSecurityDecisionsResponse.Logs"/>
    public IReadOnlyList<SecurityDecisionLogResponse> Logs => Body.Logs;
}
