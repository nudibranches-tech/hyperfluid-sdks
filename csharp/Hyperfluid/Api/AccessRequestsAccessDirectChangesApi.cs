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

/// <summary>The <c>access_requests.access.direct_changes</c> operations, as <see cref="IAccessRequestsAccessApi.DirectChanges"/> exposes them; mock it in tests.</summary>
public interface IAccessRequestsAccessDirectChangesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAccessRequestsAccessDirectChangesApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// The changes of access made outside a request, newest first.
    /// </summary>
    /// <remarks>
    /// Every grant, removal, role binding, group member, role edit, invitation role,
    /// lifted deny, attribute write and guardrail removal an organization
    /// member or service account made without a request, with the approval rule it
    /// stepped around when it handed out access a rule asks two approvers for. What
    /// the member wrote (<c>reason</c>, the acknowledgement note) is under
    /// <c>untrusted_text</c>. Addresses are never returned. <c>sort</c> and <c>dir</c> order
    /// the changes otherwise; <c>cursor</c> is an offset, so a new order starts again
    /// from the first page.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="AccessRequestsAccessDirectChangesListPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<AccessRequestsAccessDirectChangesListPage, DirectAccessChangeResponse> ListAsync(
        Guid organizationId,
        AccessRequestsAccessDirectChangesListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Acknowledges a change of access made outside a request.
    /// </summary>
    /// <remarks>
    /// For a member who holds <c>grant:read</c> and <c>organization:update</c>. The note says
    /// why the change stands; the member's name and the time are kept with it and
    /// the acknowledgement is audited. The member who made the change cannot
    /// acknowledge it (403 <c>SELF_ACKNOWLEDGE_REFUSED</c>), and a change acknowledged
    /// already answers 409 <c>REQUEST_STATE_CHANGED</c>.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="changeId">The <c>change_id</c> path parameter.</param>
    /// <param name="acknowledgeDirectAccessChangeBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<DirectAccessChangeResponse> AcknowledgeAsync(
        Guid organizationId,
        Guid changeId,
        AcknowledgeDirectAccessChangeBody acknowledgeDirectAccessChangeBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>access_requests.access.direct_changes</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAccessRequestsAccessDirectChangesApiWithRawResponse
{
    /// <summary>The single request of a page of <see cref="IAccessRequestsAccessDirectChangesApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<DirectAccessChangePage>> ListAsync(
        Guid organizationId,
        AccessRequestsAccessDirectChangesListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAccessRequestsAccessDirectChangesApi.AcknowledgeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="changeId">The <c>change_id</c> path parameter.</param>
    /// <param name="acknowledgeDirectAccessChangeBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<DirectAccessChangeResponse>> AcknowledgeAsync(
        Guid organizationId,
        Guid changeId,
        AcknowledgeDirectAccessChangeBody acknowledgeDirectAccessChangeBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>access_requests.access.direct_changes</c> operations. Get it from <see cref="AccessRequestsAccessApi.DirectChanges"/>.</summary>
public sealed partial class AccessRequestsAccessDirectChangesApi : IAccessRequestsAccessDirectChangesApi
{
    internal AccessRequestsAccessDirectChangesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IAccessRequestsAccessDirectChangesApi.WithRawResponse"/>
    public AccessRequestsAccessDirectChangesApiWithRawResponse WithRawResponse { get; }

    IAccessRequestsAccessDirectChangesApiWithRawResponse IAccessRequestsAccessDirectChangesApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public AsyncPager<AccessRequestsAccessDirectChangesListPage, DirectAccessChangeResponse> ListAsync(
        Guid organizationId,
        AccessRequestsAccessDirectChangesListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Cursor<
            AccessRequestsAccessDirectChangesListPage,
            DirectAccessChangePage,
            DirectAccessChangeResponse
        >(
            options?.Cursor,
            (cursor, ct) =>
                WithRawResponse.ListAsync(
                    organizationId,
                    (options ?? new()) with
                    {
                        Cursor = cursor,
                    },
                    requestOptions,
                    ct
                ),
            (body, items, next) => new(body, items, next),
            body => body.Changes,
            null,
            (body, _) => body.NextCursor,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public async Task<DirectAccessChangeResponse> AcknowledgeAsync(
        Guid organizationId,
        Guid changeId,
        AcknowledgeDirectAccessChangeBody acknowledgeDirectAccessChangeBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .AcknowledgeAsync(
                organizationId,
                changeId,
                acknowledgeDirectAccessChangeBody,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>access_requests.access.direct_changes</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AccessRequestsAccessDirectChangesApiWithRawResponse
    : IAccessRequestsAccessDirectChangesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AccessRequestsAccessDirectChangesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<DirectAccessChangePage>> ListAsync(
        Guid organizationId,
        AccessRequestsAccessDirectChangesListOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/access/direct-changes",
            "access_requests_access_direct_changes.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("acknowledged", options?.Acknowledged);
        request.AddQuery("cursor", options?.Cursor);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("sort", options?.Sort);
        request.AddQuery("dir", options?.Dir);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.DirectAccessChangePage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<DirectAccessChangeResponse>> AcknowledgeAsync(
        Guid organizationId,
        Guid changeId,
        AcknowledgeDirectAccessChangeBody acknowledgeDirectAccessChangeBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(acknowledgeDirectAccessChangeBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var changeIdSegment = ApiRequest.EncodePathParam(
            "change_id",
            changeId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/access/direct-changes/{changeIdSegment}/acknowledge",
            "access_requests_access_direct_changes.acknowledge"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            acknowledgeDirectAccessChangeBody,
            HyperfluidJsonContext.Default.AcknowledgeDirectAccessChangeBody
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.DirectAccessChangeResponse,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>A page of <see cref="AccessRequestsAccessDirectChangesApi.ListAsync"/>: its <see cref="DirectAccessChangePage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class AccessRequestsAccessDirectChangesListPage
    : Page<AccessRequestsAccessDirectChangesListPage, DirectAccessChangePage, DirectAccessChangeResponse>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public AccessRequestsAccessDirectChangesListPage(
        DirectAccessChangePage body,
        IReadOnlyList<DirectAccessChangeResponse> items,
        Func<CancellationToken, Task<AccessRequestsAccessDirectChangesListPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="DirectAccessChangePage.Changes"/>
    public IReadOnlyList<DirectAccessChangeResponse> Changes => Body.Changes;

    /// <inheritdoc cref="DirectAccessChangePage.NextCursor"/>
    public string? NextCursor => Body.NextCursor;

    /// <inheritdoc cref="DirectAccessChangePage.Unacknowledged"/>
    public int Unacknowledged => Body.Unacknowledged;
}
