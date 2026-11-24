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

/// <summary>The <c>buckets.objects.versions</c> operations, as <see cref="IBucketsObjectsApi.Versions"/> exposes them; mock it in tests.</summary>
public interface IBucketsObjectsVersionsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IBucketsObjectsVersionsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<BucketObjectVersionListing> ListAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsVersionsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Deletes one version for good, or removes a delete marker (which makes the
    /// version under it current again). Nothing brings a deleted version back.
    /// </summary>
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
        BucketsObjectsVersionsDeleteOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Makes an old version the current one again by copying it onto its key: the
    /// history keeps every version, the restored one included. Objects over 5 GiB
    /// cannot be restored this way (the single-request copy limit).
    /// </summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task RestoreAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsVersionsRestoreOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>buckets.objects.versions</c> operations, returning the status and headers of the response with its body.</summary>
public interface IBucketsObjectsVersionsApiWithRawResponse
{
    /// <summary><see cref="IBucketsObjectsVersionsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BucketObjectVersionListing>> ListAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsVersionsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IBucketsObjectsVersionsApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsVersionsDeleteOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IBucketsObjectsVersionsApi.RestoreAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="bucketName">The <c>bucket_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> RestoreAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsVersionsRestoreOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>buckets.objects.versions</c> operations. Get it from <see cref="BucketsObjectsApi.Versions"/>.</summary>
public sealed partial class BucketsObjectsVersionsApi : IBucketsObjectsVersionsApi
{
    internal BucketsObjectsVersionsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IBucketsObjectsVersionsApi.WithRawResponse"/>
    public BucketsObjectsVersionsApiWithRawResponse WithRawResponse { get; }

    IBucketsObjectsVersionsApiWithRawResponse IBucketsObjectsVersionsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<BucketObjectVersionListing> ListAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsVersionsListOptions? options = null,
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
        BucketsObjectsVersionsDeleteOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(harborId, bucketName, options, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public Task RestoreAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsVersionsRestoreOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.RestoreAsync(harborId, bucketName, options, requestOptions, cancellationToken);
}

/// <summary>The <c>buckets.objects.versions</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class BucketsObjectsVersionsApiWithRawResponse : IBucketsObjectsVersionsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal BucketsObjectsVersionsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<BucketObjectVersionListing>> ListAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsVersionsListOptions? options = null,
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
            $"/api/v1/harbors/{harborIdSegment}/buckets/{Uri.EscapeDataString(bucketName)}/objects/versions",
            "buckets_objects_versions.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("prefix", options?.Prefix);
        request.AddQuery("delimiter", options?.Delimiter);
        request.AddQuery("key_marker", options?.KeyMarker);
        request.AddQuery("version_id_marker", options?.VersionIdMarker);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.BucketObjectVersionListing,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsVersionsDeleteOptions options,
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
            $"/api/v1/harbors/{harborIdSegment}/buckets/{Uri.EscapeDataString(bucketName)}/objects/versions",
            "buckets_objects_versions.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("key", options.Key);
        request.AddQuery("version_id", options.VersionId);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse> RestoreAsync(
        Guid harborId,
        string bucketName,
        BucketsObjectsVersionsRestoreOptions options,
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
            HttpMethod.Post,
            $"/api/v1/harbors/{harborIdSegment}/buckets/{Uri.EscapeDataString(bucketName)}/objects/versions/restore",
            "buckets_objects_versions.restore"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("key", options.Key);
        request.AddQuery("version_id", options.VersionId);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
