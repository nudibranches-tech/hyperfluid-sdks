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

/// <summary>The <c>access_requests.access</c> operations, as <see cref="IAccessRequestsApi.Access"/> exposes them; mock it in tests.</summary>
public interface IAccessRequestsAccessApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAccessRequestsAccessApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>direct_changes</c> operations.</summary>
    IAccessRequestsAccessDirectChangesApi DirectChanges { get; }

    /// <summary>
    /// The access of the whole organization, by person, with who wrote it.
    /// </summary>
    /// <remarks>
    /// For a holder of <c>grant:read</c>: one line per source of access of each member
    /// and service account (the lines of <c>me/access</c>, for everyone), sorted by
    /// principal (or by <c>sort</c> and <c>dir</c>) and paged by <c>cursor</c>, an offset: a new
    /// order starts again from the first page. <c>filter</c> keeps the lines that
    /// answer one question; <c>harbor_id</c> keeps the access that reaches an environment;
    /// <c>principal_type</c> and <c>principal_id</c> keep one principal. <c>counts</c> says how
    /// many lines answer each question over the lines the environment and principal
    /// keep, so a screen can show its tiles without asking five times. A deny is not
    /// access and is not listed. Addresses are never returned.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="AccessRequestsAccessListInventoryPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<AccessRequestsAccessListInventoryPage, AccessLine> ListInventoryAsync(
        Guid organizationId,
        AccessRequestsAccessListInventoryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Every source of your own access, with who wrote it.
    /// </summary>
    /// <remarks>
    /// One line per source: an organization role, a role bound on a scope, a
    /// permission granted to you, and what you hold through a group. Each line
    /// names the request that wrote it (and, where the organization allows, who
    /// decided it), or the member or service account that wrote it without a
    /// request, with the approval rule that write stepped around. <c>can_relinquish</c>
    /// and <c>can_renew</c> are true only on access a request wrote. A deny is not
    /// access and is not listed. Addresses are never returned.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<AccessLine>> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>access_requests.access</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAccessRequestsAccessApiWithRawResponse
{
    /// <summary>The <c>direct_changes</c> operations, returning the status and headers of the response with its body.</summary>
    IAccessRequestsAccessDirectChangesApiWithRawResponse DirectChanges { get; }

    /// <summary>The single request of a page of <see cref="IAccessRequestsAccessApi.ListInventoryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AccessInventoryPage>> ListInventoryAsync(
        Guid organizationId,
        AccessRequestsAccessListInventoryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAccessRequestsAccessApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<AccessLine>>> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>access_requests.access</c> operations. Get it from <see cref="AccessRequestsApi.Access"/>.</summary>
public sealed partial class AccessRequestsAccessApi : IAccessRequestsAccessApi
{
    internal AccessRequestsAccessApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        DirectChanges = new(transport);
    }

    /// <inheritdoc cref="IAccessRequestsAccessApi.WithRawResponse"/>
    public AccessRequestsAccessApiWithRawResponse WithRawResponse { get; }

    IAccessRequestsAccessApiWithRawResponse IAccessRequestsAccessApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IAccessRequestsAccessApi.DirectChanges"/>
    public AccessRequestsAccessDirectChangesApi DirectChanges { get; }

    IAccessRequestsAccessDirectChangesApi IAccessRequestsAccessApi.DirectChanges => DirectChanges;

    /// <inheritdoc/>
    public AsyncPager<AccessRequestsAccessListInventoryPage, AccessLine> ListInventoryAsync(
        Guid organizationId,
        AccessRequestsAccessListInventoryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Cursor<AccessRequestsAccessListInventoryPage, AccessInventoryPage, AccessLine>(
            options?.Cursor,
            (cursor, ct) =>
                WithRawResponse.ListInventoryAsync(
                    organizationId,
                    (options ?? new()) with
                    {
                        Cursor = cursor,
                    },
                    requestOptions,
                    ct
                ),
            (body, items, next) => new(body, items, next),
            body => body.Lines,
            null,
            (body, _) => body.NextCursor,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public async Task<List<AccessLine>> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>access_requests.access</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AccessRequestsAccessApiWithRawResponse : IAccessRequestsAccessApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AccessRequestsAccessApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        DirectChanges = new(transport);
    }

    /// <inheritdoc cref="IAccessRequestsAccessApiWithRawResponse.DirectChanges"/>
    public AccessRequestsAccessDirectChangesApiWithRawResponse DirectChanges { get; }

    IAccessRequestsAccessDirectChangesApiWithRawResponse IAccessRequestsAccessApiWithRawResponse.DirectChanges =>
        DirectChanges;

    /// <inheritdoc/>
    public Task<ApiResponse<AccessInventoryPage>> ListInventoryAsync(
        Guid organizationId,
        AccessRequestsAccessListInventoryOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/access/inventory",
            "access_requests_access.list_inventory"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("filter", options?.Filter);
        request.AddQuery("harbor_id", options?.HarborId);
        request.AddQuery("principal_type", options?.PrincipalType);
        request.AddQuery("principal_id", options?.PrincipalId);
        request.AddQuery("cursor", options?.Cursor);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("sort", options?.Sort);
        request.AddQuery("dir", options?.Dir);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AccessInventoryPage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<AccessLine>>> ListAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/me/access",
            "access_requests_access.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListAccessLine,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>A page of <see cref="AccessRequestsAccessApi.ListInventoryAsync"/>: its <see cref="AccessInventoryPage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class AccessRequestsAccessListInventoryPage
    : Page<AccessRequestsAccessListInventoryPage, AccessInventoryPage, AccessLine>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public AccessRequestsAccessListInventoryPage(
        AccessInventoryPage body,
        IReadOnlyList<AccessLine> items,
        Func<CancellationToken, Task<AccessRequestsAccessListInventoryPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="AccessInventoryPage.Counts"/>
    public InventoryCounts Counts => Body.Counts;

    /// <inheritdoc cref="AccessInventoryPage.Lines"/>
    public IReadOnlyList<AccessLine> Lines => Body.Lines;

    /// <inheritdoc cref="AccessInventoryPage.NextCursor"/>
    public string? NextCursor => Body.NextCursor;

    /// <inheritdoc cref="AccessInventoryPage.People"/>
    public int People => Body.People;

    /// <inheritdoc cref="AccessInventoryPage.ServiceAccounts"/>
    public int ServiceAccounts => Body.ServiceAccounts;

    /// <inheritdoc cref="AccessInventoryPage.Total"/>
    public int Total => Body.Total;
}
