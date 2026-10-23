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

/// <summary>The <c>buckets.archive_operations</c> operations, as <see cref="IBucketsApi.ArchiveOperations"/> exposes them; mock it in tests.</summary>
public interface IBucketsArchiveOperationsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IBucketsArchiveOperationsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<BucketArchiveOperation>> ListAsync(
        Guid harborId,
        string bucketName,
        BucketsArchiveOperationsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="operationId">The <c>operation_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<BucketArchiveOperation> RetrieveAsync(
        Guid harborId,
        string bucketName,
        Guid operationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}/download</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="operationId">The <c>operation_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ArchiveDownloadResponse> DownloadAsync(
        Guid harborId,
        string bucketName,
        Guid operationId,
        BucketsArchiveOperationsDownloadOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>buckets.archive_operations</c> operations, returning the status and headers of the response with its body.</summary>
public interface IBucketsArchiveOperationsApiWithRawResponse
{
    /// <summary><see cref="IBucketsArchiveOperationsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<BucketArchiveOperation>>> ListAsync(
        Guid harborId,
        string bucketName,
        BucketsArchiveOperationsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IBucketsArchiveOperationsApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="operationId">The <c>operation_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BucketArchiveOperation>> RetrieveAsync(
        Guid harborId,
        string bucketName,
        Guid operationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IBucketsArchiveOperationsApi.DownloadAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="operationId">The <c>operation_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ArchiveDownloadResponse>> DownloadAsync(
        Guid harborId,
        string bucketName,
        Guid operationId,
        BucketsArchiveOperationsDownloadOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>buckets.archive_operations</c> operations. Get it from <see cref="BucketsApi.ArchiveOperations"/>.</summary>
public sealed partial class BucketsArchiveOperationsApi : IBucketsArchiveOperationsApi
{
    internal BucketsArchiveOperationsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IBucketsArchiveOperationsApi.WithRawResponse"/>
    public BucketsArchiveOperationsApiWithRawResponse WithRawResponse { get; }

    IBucketsArchiveOperationsApiWithRawResponse IBucketsArchiveOperationsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<BucketArchiveOperation>> ListAsync(
        Guid harborId,
        string bucketName,
        BucketsArchiveOperationsListOptions? options = null,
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
    public async Task<BucketArchiveOperation> RetrieveAsync(
        Guid harborId,
        string bucketName,
        Guid operationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(harborId, bucketName, operationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ArchiveDownloadResponse> DownloadAsync(
        Guid harborId,
        string bucketName,
        Guid operationId,
        BucketsArchiveOperationsDownloadOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .DownloadAsync(harborId, bucketName, operationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>buckets.archive_operations</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class BucketsArchiveOperationsApiWithRawResponse : IBucketsArchiveOperationsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal BucketsArchiveOperationsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<BucketArchiveOperation>>> ListAsync(
        Guid harborId,
        string bucketName,
        BucketsArchiveOperationsListOptions? options = null,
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
            $"/api/v1/harbors/{harborIdSegment}/buckets/{Uri.EscapeDataString(bucketName)}/archive-operations",
            "buckets_archive_operations.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("offset", options?.Offset);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListBucketArchiveOperation,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<BucketArchiveOperation>> RetrieveAsync(
        Guid harborId,
        string bucketName,
        Guid operationId,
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
        var operationIdSegment = ApiRequest.EncodePathParam(
            "operation_id",
            operationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/harbors/{harborIdSegment}/buckets/{Uri.EscapeDataString(bucketName)}/archive-operations/{operationIdSegment}",
            "buckets_archive_operations.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.BucketArchiveOperation,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ArchiveDownloadResponse>> DownloadAsync(
        Guid harborId,
        string bucketName,
        Guid operationId,
        BucketsArchiveOperationsDownloadOptions? options = null,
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
        var operationIdSegment = ApiRequest.EncodePathParam(
            "operation_id",
            operationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/harbors/{harborIdSegment}/buckets/{Uri.EscapeDataString(bucketName)}/archive-operations/{operationIdSegment}/download",
            "buckets_archive_operations.download"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("expires_in", options?.ExpiresIn);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ArchiveDownloadResponse,
            requestOptions,
            cancellationToken
        );
    }
}
