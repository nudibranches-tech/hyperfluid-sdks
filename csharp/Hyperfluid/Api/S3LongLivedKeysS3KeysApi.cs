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

/// <summary>The <c>s3_long_lived_keys.s3_keys</c> operations, as <see cref="IS3LongLivedKeysApi.S3Keys"/> exposes them; mock it in tests.</summary>
public interface IS3LongLivedKeysS3KeysApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IS3LongLivedKeysS3KeysApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/harbors/{harbor_id}/s3-keys</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<S3KeyListEntry>> ListAsync(
        Guid harborId,
        S3LongLivedKeysS3KeysListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/harbors/{harbor_id}/s3-keys</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="issueS3KeyRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IssuedS3Key> CreateAsync(
        Guid harborId,
        IssueS3KeyRequest issueS3KeyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="keyId">The <c>key_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<RevokedS3Key> RevokeAsync(
        Guid harborId,
        Guid keyId,
        S3LongLivedKeysS3KeysRevokeOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>s3_long_lived_keys.s3_keys</c> operations, returning the status and headers of the response with its body.</summary>
public interface IS3LongLivedKeysS3KeysApiWithRawResponse
{
    /// <summary><see cref="IS3LongLivedKeysS3KeysApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<S3KeyListEntry>>> ListAsync(
        Guid harborId,
        S3LongLivedKeysS3KeysListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IS3LongLivedKeysS3KeysApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="issueS3KeyRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IssuedS3Key>> CreateAsync(
        Guid harborId,
        IssueS3KeyRequest issueS3KeyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IS3LongLivedKeysS3KeysApi.RevokeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="keyId">The <c>key_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<RevokedS3Key>> RevokeAsync(
        Guid harborId,
        Guid keyId,
        S3LongLivedKeysS3KeysRevokeOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>s3_long_lived_keys.s3_keys</c> operations. Get it from <see cref="S3LongLivedKeysApi.S3Keys"/>.</summary>
public sealed partial class S3LongLivedKeysS3KeysApi : IS3LongLivedKeysS3KeysApi
{
    internal S3LongLivedKeysS3KeysApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IS3LongLivedKeysS3KeysApi.WithRawResponse"/>
    public S3LongLivedKeysS3KeysApiWithRawResponse WithRawResponse { get; }

    IS3LongLivedKeysS3KeysApiWithRawResponse IS3LongLivedKeysS3KeysApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<S3KeyListEntry>> ListAsync(
        Guid harborId,
        S3LongLivedKeysS3KeysListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(harborId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<IssuedS3Key> CreateAsync(
        Guid harborId,
        IssueS3KeyRequest issueS3KeyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(harborId, issueS3KeyRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<RevokedS3Key> RevokeAsync(
        Guid harborId,
        Guid keyId,
        S3LongLivedKeysS3KeysRevokeOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RevokeAsync(harborId, keyId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>s3_long_lived_keys.s3_keys</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class S3LongLivedKeysS3KeysApiWithRawResponse : IS3LongLivedKeysS3KeysApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal S3LongLivedKeysS3KeysApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<S3KeyListEntry>>> ListAsync(
        Guid harborId,
        S3LongLivedKeysS3KeysListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/harbors/{harborIdSegment}/s3-keys",
            "s3_long_lived_keys_s3_keys.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("zone_id", options?.ZoneId);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListS3KeyListEntry,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<IssuedS3Key>> CreateAsync(
        Guid harborId,
        IssueS3KeyRequest issueS3KeyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(issueS3KeyRequest);

        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/harbors/{harborIdSegment}/s3-keys",
            "s3_long_lived_keys_s3_keys.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(issueS3KeyRequest, HyperfluidJsonContext.Default.IssueS3KeyRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.IssuedS3Key,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<RevokedS3Key>> RevokeAsync(
        Guid harborId,
        Guid keyId,
        S3LongLivedKeysS3KeysRevokeOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var keyIdSegment = ApiRequest.EncodePathParam(
            "key_id",
            keyId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/harbors/{harborIdSegment}/s3-keys/{keyIdSegment}",
            "s3_long_lived_keys_s3_keys.revoke"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("zone_id", options?.ZoneId);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.RevokedS3Key,
            requestOptions,
            cancellationToken
        );
    }
}
