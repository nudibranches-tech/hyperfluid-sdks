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

/// <summary>The <c>tags</c> operations, as <see cref="IHyperfluidClient.Tags"/> exposes them; mock it in tests.</summary>
public interface ITagsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ITagsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Every tag of the organization's resources the caller may read, with how
    /// many resources of each kind carry it. Rows are those the environment and
    /// organization read gates let through, as on the kinds' own list pages; a
    /// tag found only on rows outside them is never listed, nor counted.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<OrgTagsResponse> ListAsync(
        Guid organizationId,
        TagsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The resources the caller may read that carry any of <c>tags</c>, across kinds.
    /// Each one is also checked at its own authorization path, so a deny on one
    /// resource hides it here as it does on its own page.
    /// </summary>
    /// <remarks>
    /// A request examines a bounded number of matches. When it reaches the bound
    /// before the page is full, it returns what it found so far with a
    /// <c>next_cursor</c>: a short or an empty page with a <c>next_cursor</c> means "keep
    /// going", not "nothing matches". Only a <c>null</c> <c>next_cursor</c> is the end.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="TagsListResourcesPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<TagsListResourcesPage, TaggedResource> ListResourcesAsync(
        Guid organizationId,
        TagsListResourcesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Renames, merges or deletes tags on every resource the caller may edit, in
    /// one transaction. No permission of its own: the environment and
    /// organization edit gates of each kind pick the candidates, then each row is
    /// checked at the path its own edit route resolves, so a deny on one resource
    /// holds here too. Rows the caller may read but not edit are left as they are
    /// and counted in <c>skipped</c>; rows they cannot read are neither touched nor
    /// counted, so a tag can end up split across environments. Platform secrets
    /// are never touched. <c>dry_run</c> counts without writing.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="tagRewriteRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<TagRewriteResponse> RewriteAsync(
        Guid organizationId,
        TagRewriteRequest tagRewriteRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>tags</c> operations, returning the status and headers of the response with its body.</summary>
public interface ITagsApiWithRawResponse
{
    /// <summary><see cref="ITagsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<OrgTagsResponse>> ListAsync(
        Guid organizationId,
        TagsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>The single request of a page of <see cref="ITagsApi.ListResourcesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<TaggedResourcesResponse>> ListResourcesAsync(
        Guid organizationId,
        TagsListResourcesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ITagsApi.RewriteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="tagRewriteRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<TagRewriteResponse>> RewriteAsync(
        Guid organizationId,
        TagRewriteRequest tagRewriteRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>tags</c> operations. Get it from <see cref="HyperfluidClient.Tags"/>.</summary>
public sealed partial class TagsApi : ITagsApi
{
    internal TagsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ITagsApi.WithRawResponse"/>
    public TagsApiWithRawResponse WithRawResponse { get; }

    ITagsApiWithRawResponse ITagsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<OrgTagsResponse> ListAsync(
        Guid organizationId,
        TagsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public AsyncPager<TagsListResourcesPage, TaggedResource> ListResourcesAsync(
        Guid organizationId,
        TagsListResourcesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Cursor<TagsListResourcesPage, TaggedResourcesResponse, TaggedResource>(
            options?.Cursor,
            (cursor, ct) =>
                WithRawResponse.ListResourcesAsync(
                    organizationId,
                    (options ?? new()) with
                    {
                        Cursor = cursor,
                    },
                    requestOptions,
                    ct
                ),
            (body, items, next) => new(body, items, next),
            body => body.Items,
            null,
            (body, _) => body.NextCursor,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public async Task<TagRewriteResponse> RewriteAsync(
        Guid organizationId,
        TagRewriteRequest tagRewriteRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RewriteAsync(organizationId, tagRewriteRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>tags</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class TagsApiWithRawResponse : ITagsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal TagsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<OrgTagsResponse>> ListAsync(
        Guid organizationId,
        TagsListOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/tags",
            "tags.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("q", options?.Q);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("kind", options?.Kind);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.OrgTagsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<TaggedResourcesResponse>> ListResourcesAsync(
        Guid organizationId,
        TagsListResourcesOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/tags/resources",
            "tags.list_resources"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("cursor", options?.Cursor);
        request.AddQuery("per_page", options?.PerPage);
        request.AddQuery("tags", options?.Tags);
        request.AddQuery("kind", options?.Kind);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.TaggedResourcesResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<TagRewriteResponse>> RewriteAsync(
        Guid organizationId,
        TagRewriteRequest tagRewriteRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(tagRewriteRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/tags/rewrite",
            "tags.rewrite"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(tagRewriteRequest, HyperfluidJsonContext.Default.TagRewriteRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.TagRewriteResponse,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>A page of <see cref="TagsApi.ListResourcesAsync"/>: its <see cref="TaggedResourcesResponse"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class TagsListResourcesPage : Page<TagsListResourcesPage, TaggedResourcesResponse, TaggedResource>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public TagsListResourcesPage(
        TaggedResourcesResponse body,
        IReadOnlyList<TaggedResource> items,
        Func<CancellationToken, Task<TagsListResourcesPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="TaggedResourcesResponse.NextCursor"/>
    public string? NextCursor => Body.NextCursor;
}
