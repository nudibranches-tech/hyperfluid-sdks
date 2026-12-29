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

/// <summary>The <c>buckets.objects</c> operations, as <see cref="IBucketsApi.Objects"/> exposes them; mock it in tests.</summary>
public interface IBucketsObjectsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IBucketsObjectsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>versions</c> operations.</summary>
    IBucketsObjectsVersionsApi Versions { get; }

    /// <summary>Calls <c>GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<BucketObjectListing> ListAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsDeleteOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/details</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<BucketObjectDetails> ListDetailsAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsListDetailsOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Streams an object. A <c>Range</c> header (<c>bytes=0-1023</c>) reads only these bytes.
    /// </summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>The response once its headers arrive, its body streaming in: dispose of it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ApiException">416: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<BinaryResponse> DownloadAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsDownloadOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/prefix</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<DeletePrefixResult> DeletePrefixAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsDeletePrefixOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="body">The request body.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ApiException">413: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task UploadAsync(
        Guid harborId,
        string bucketName,
        Upload body,
        BucketsObjectsUploadOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>buckets.objects</c> operations, returning the status and headers of the response with its body.</summary>
public interface IBucketsObjectsApiWithRawResponse
{
    /// <summary>The <c>versions</c> operations, returning the status and headers of the response with its body.</summary>
    IBucketsObjectsVersionsApiWithRawResponse Versions { get; }

    /// <summary><see cref="IBucketsObjectsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BucketObjectListing>> ListAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IBucketsObjectsApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsDeleteOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IBucketsObjectsApi.ListDetailsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BucketObjectDetails>> ListDetailsAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsListDetailsOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IBucketsObjectsApi.DownloadAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BinaryResponse>> DownloadAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsDownloadOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IBucketsObjectsApi.DeletePrefixAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<DeletePrefixResult>> DeletePrefixAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsDeletePrefixOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IBucketsObjectsApi.UploadAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="body">The request body.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> UploadAsync(
        Guid harborId,
        string bucketName,
        Upload body,
        BucketsObjectsUploadOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>buckets.objects</c> operations. Get it from <see cref="BucketsApi.Objects"/>.</summary>
public sealed partial class BucketsObjectsApi : IBucketsObjectsApi
{
    internal BucketsObjectsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Versions = new(transport);
    }

    /// <inheritdoc cref="IBucketsObjectsApi.WithRawResponse"/>
    public BucketsObjectsApiWithRawResponse WithRawResponse { get; }

    IBucketsObjectsApiWithRawResponse IBucketsObjectsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IBucketsObjectsApi.Versions"/>
    public BucketsObjectsVersionsApi Versions { get; }

    IBucketsObjectsVersionsApi IBucketsObjectsApi.Versions => Versions;

    /// <inheritdoc/>
    public async Task<BucketObjectListing> ListAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(harborId, bucketName, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsDeleteOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(harborId, bucketName, options, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<BucketObjectDetails> ListDetailsAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsListDetailsOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDetailsAsync(harborId, bucketName, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<BinaryResponse> DownloadAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsDownloadOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .DownloadAsync(harborId, bucketName, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<DeletePrefixResult> DeletePrefixAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsDeletePrefixOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .DeletePrefixAsync(harborId, bucketName, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task UploadAsync(
        Guid harborId,
        string bucketName,
        Upload body,
        BucketsObjectsUploadOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.UploadAsync(harborId, bucketName, body, options, requestOptions, cancellationToken);
}

/// <summary>The <c>buckets.objects</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class BucketsObjectsApiWithRawResponse : IBucketsObjectsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal BucketsObjectsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Versions = new(transport);
    }

    /// <inheritdoc cref="IBucketsObjectsApiWithRawResponse.Versions"/>
    public BucketsObjectsVersionsApiWithRawResponse Versions { get; }

    IBucketsObjectsVersionsApiWithRawResponse IBucketsObjectsApiWithRawResponse.Versions => Versions;

    /// <inheritdoc/>
    public Task<ApiResponse<BucketObjectListing>> ListAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsListOptions? options = null,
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
            HttpMethod.Get,
            $"/api/v1/harbors/{harborIdSegment}/buckets/{Uri.EscapeDataString(bucketName)}/objects",
            "buckets_objects.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("prefix", options?.Prefix);
        request.AddQuery("delimiter", options?.Delimiter);
        request.AddQuery("continuation_token", options?.ContinuationToken);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.BucketObjectListing,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsDeleteOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(bucketName);
        ArgumentNullException.ThrowIfNull(options);

        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/harbors/{harborIdSegment}/buckets/{Uri.EscapeDataString(bucketName)}/objects",
            "buckets_objects.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("key", options.Key);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<BucketObjectDetails>> ListDetailsAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsListDetailsOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(bucketName);
        ArgumentNullException.ThrowIfNull(options);

        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/harbors/{harborIdSegment}/buckets/{Uri.EscapeDataString(bucketName)}/objects/details",
            "buckets_objects.list_details"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("key", options.Key);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.BucketObjectDetails,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<BinaryResponse>> DownloadAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsDownloadOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(bucketName);
        ArgumentNullException.ThrowIfNull(options);

        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/harbors/{harborIdSegment}/buckets/{Uri.EscapeDataString(bucketName)}/objects/download",
            "buckets_objects.download"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("416", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("key", options.Key);
        request.AddQuery("version_id", options.VersionId);
        return _transport.SendBinaryAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<DeletePrefixResult>> DeletePrefixAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsDeletePrefixOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(bucketName);
        ArgumentNullException.ThrowIfNull(options);

        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/harbors/{harborIdSegment}/buckets/{Uri.EscapeDataString(bucketName)}/objects/prefix",
            "buckets_objects.delete_prefix"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("prefix", options.Prefix);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.DeletePrefixResult,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> UploadAsync(
        Guid harborId,
        string bucketName,
        Upload body,
        BucketsObjectsUploadOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(bucketName);
        ArgumentNullException.ThrowIfNull(body);
        ArgumentNullException.ThrowIfNull(options);

        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/harbors/{harborIdSegment}/buckets/{Uri.EscapeDataString(bucketName)}/objects/upload",
            "buckets_objects.upload"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("413", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("key", options.Key);
        request.SetUploadBody(body);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
