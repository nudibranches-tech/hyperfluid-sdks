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

/// <summary>The <c>container_apps_git_source.container_apps.image_source</c> operations, as <see cref="IContainerAppsGitSourceContainerAppsApi.ImageSource"/> exposes them; mock it in tests.</summary>
public interface IContainerAppsGitSourceContainerAppsImageSourceApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IContainerAppsGitSourceContainerAppsImageSourceApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/check</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CheckImageSourceResponse> CheckAsync(
        Guid organizationId,
        Guid appId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/detach</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
    /// <param name="detachImageSourceRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DetachAsync(
        Guid organizationId,
        Guid appId,
        DetachImageSourceRequest? detachImageSourceRequest = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/sync</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
    /// <param name="syncImageSourceRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SyncImageSourceResponse> SyncAsync(
        Guid organizationId,
        Guid appId,
        SyncImageSourceRequest syncImageSourceRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/syncs</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage, SourceSyncEvent> ListSyncsAsync(
        Guid organizationId,
        Guid appId,
        ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>container_apps_git_source.container_apps.image_source</c> operations, returning the status and headers of the response with its body.</summary>
public interface IContainerAppsGitSourceContainerAppsImageSourceApiWithRawResponse
{
    /// <summary><see cref="IContainerAppsGitSourceContainerAppsImageSourceApi.CheckAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CheckImageSourceResponse>> CheckAsync(
        Guid organizationId,
        Guid appId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IContainerAppsGitSourceContainerAppsImageSourceApi.DetachAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
    /// <param name="detachImageSourceRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DetachAsync(
        Guid organizationId,
        Guid appId,
        DetachImageSourceRequest? detachImageSourceRequest = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IContainerAppsGitSourceContainerAppsImageSourceApi.SyncAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
    /// <param name="syncImageSourceRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SyncImageSourceResponse>> SyncAsync(
        Guid organizationId,
        Guid appId,
        SyncImageSourceRequest syncImageSourceRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>The single request of a page of <see cref="IContainerAppsGitSourceContainerAppsImageSourceApi.ListSyncsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ImageSourceSyncsPage>> ListSyncsAsync(
        Guid organizationId,
        Guid appId,
        ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>container_apps_git_source.container_apps.image_source</c> operations. Get it from <see cref="ContainerAppsGitSourceContainerAppsApi.ImageSource"/>.</summary>
public sealed partial class ContainerAppsGitSourceContainerAppsImageSourceApi
    : IContainerAppsGitSourceContainerAppsImageSourceApi
{
    internal ContainerAppsGitSourceContainerAppsImageSourceApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IContainerAppsGitSourceContainerAppsImageSourceApi.WithRawResponse"/>
    public ContainerAppsGitSourceContainerAppsImageSourceApiWithRawResponse WithRawResponse { get; }

    IContainerAppsGitSourceContainerAppsImageSourceApiWithRawResponse IContainerAppsGitSourceContainerAppsImageSourceApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<CheckImageSourceResponse> CheckAsync(
        Guid organizationId,
        Guid appId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CheckAsync(organizationId, appId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DetachAsync(
        Guid organizationId,
        Guid appId,
        DetachImageSourceRequest? detachImageSourceRequest = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.DetachAsync(organizationId, appId, detachImageSourceRequest, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<SyncImageSourceResponse> SyncAsync(
        Guid organizationId,
        Guid appId,
        SyncImageSourceRequest syncImageSourceRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .SyncAsync(organizationId, appId, syncImageSourceRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public AsyncPager<ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage, SourceSyncEvent> ListSyncsAsync(
        Guid organizationId,
        Guid appId,
        ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Cursor<
            ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage,
            ImageSourceSyncsPage,
            SourceSyncEvent
        >(
            options?.Cursor,
            (cursor, ct) =>
                WithRawResponse.ListSyncsAsync(
                    organizationId,
                    appId,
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
}

/// <summary>The <c>container_apps_git_source.container_apps.image_source</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ContainerAppsGitSourceContainerAppsImageSourceApiWithRawResponse
    : IContainerAppsGitSourceContainerAppsImageSourceApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ContainerAppsGitSourceContainerAppsImageSourceApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CheckImageSourceResponse>> CheckAsync(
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
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/container-apps/{appIdSegment}/image-source/check",
            "container_apps_git_source_container_apps_image_source.check"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CheckImageSourceResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DetachAsync(
        Guid organizationId,
        Guid appId,
        DetachImageSourceRequest? detachImageSourceRequest = null,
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
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/container-apps/{appIdSegment}/image-source/detach",
            "container_apps_git_source_container_apps_image_source.detach"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        if (detachImageSourceRequest is not null)
        {
            request.SetJsonBody(detachImageSourceRequest, HyperfluidJsonContext.Default.DetachImageSourceRequest);
        }
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SyncImageSourceResponse>> SyncAsync(
        Guid organizationId,
        Guid appId,
        SyncImageSourceRequest syncImageSourceRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(syncImageSourceRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/container-apps/{appIdSegment}/image-source/sync",
            "container_apps_git_source_container_apps_image_source.sync"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(syncImageSourceRequest, HyperfluidJsonContext.Default.SyncImageSourceRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SyncImageSourceResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ImageSourceSyncsPage>> ListSyncsAsync(
        Guid organizationId,
        Guid appId,
        ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/container-apps/{appIdSegment}/image-source/syncs",
            "container_apps_git_source_container_apps_image_source.list_syncs"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("cursor", options?.Cursor);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ImageSourceSyncsPage,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>A page of <see cref="ContainerAppsGitSourceContainerAppsImageSourceApi.ListSyncsAsync"/>: its <see cref="ImageSourceSyncsPage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage
    : Page<ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage, ImageSourceSyncsPage, SourceSyncEvent>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage(
        ImageSourceSyncsPage body,
        IReadOnlyList<SourceSyncEvent> items,
        Func<CancellationToken, Task<ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="ImageSourceSyncsPage.NextCursor"/>
    public string? NextCursor => Body.NextCursor;
}
