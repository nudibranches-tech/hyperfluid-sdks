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

/// <summary>The <c>buckets.tags</c> operations, as <see cref="IBucketsApi.Tags"/> exposes them; mock it in tests.</summary>
public interface IBucketsTagsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IBucketsTagsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Replaces the bucket's tag set. The answer comes once the storage backend
    /// holds it, so the returned view is the applied one.
    /// </summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="setBucketTagsRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<BucketTagsView> UpdateAsync(
        Guid harborId,
        string bucketName,
        SetBucketTagsRequest setBucketTagsRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Removes the bucket's tags. With the zone's tagging available the tag set
    /// is emptied; with it unavailable (a create-time tag set the zone refused)
    /// the setting is removed altogether, so the bucket's other changes stop
    /// waiting on it.
    /// </summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid harborId,
        string bucketName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>buckets.tags</c> operations, returning the status and headers of the response with its body.</summary>
public interface IBucketsTagsApiWithRawResponse
{
    /// <summary><see cref="IBucketsTagsApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="setBucketTagsRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BucketTagsView>> UpdateAsync(
        Guid harborId,
        string bucketName,
        SetBucketTagsRequest setBucketTagsRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IBucketsTagsApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid harborId,
        string bucketName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>buckets.tags</c> operations. Get it from <see cref="BucketsApi.Tags"/>.</summary>
public sealed partial class BucketsTagsApi : IBucketsTagsApi
{
    internal BucketsTagsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IBucketsTagsApi.WithRawResponse"/>
    public BucketsTagsApiWithRawResponse WithRawResponse { get; }

    IBucketsTagsApiWithRawResponse IBucketsTagsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<BucketTagsView> UpdateAsync(
        Guid harborId,
        string bucketName,
        SetBucketTagsRequest setBucketTagsRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(harborId, bucketName, setBucketTagsRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid harborId,
        string bucketName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(harborId, bucketName, requestOptions, cancellationToken);
}

/// <summary>The <c>buckets.tags</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class BucketsTagsApiWithRawResponse : IBucketsTagsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal BucketsTagsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<BucketTagsView>> UpdateAsync(
        Guid harborId,
        string bucketName,
        SetBucketTagsRequest setBucketTagsRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(bucketName);
        ArgumentNullException.ThrowIfNull(setBucketTagsRequest);

        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/harbors/{harborIdSegment}/buckets/{Uri.EscapeDataString(bucketName)}/tags",
            "buckets_tags.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(setBucketTagsRequest, HyperfluidJsonContext.Default.SetBucketTagsRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.BucketTagsView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid harborId,
        string bucketName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(bucketName);

        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/harbors/{harborIdSegment}/buckets/{Uri.EscapeDataString(bucketName)}/tags",
            "buckets_tags.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
