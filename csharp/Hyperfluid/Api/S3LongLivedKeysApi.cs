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

/// <summary>The <c>s3_long_lived_keys</c> operations, as <see cref="IHyperfluidClient.S3LongLivedKeys"/> exposes them; mock it in tests.</summary>
public interface IS3LongLivedKeysApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IS3LongLivedKeysApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/harbors/{harbor_id}/s3-keys</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<S3KeyListEntry>> ListHarborS3KeysAsync(
        Guid harborId,
        S3LongLivedKeysListHarborS3KeysOptions? options = null,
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
    Task<IssuedS3Key> CreateHarborS3KeyAsync(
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
    Task<RevokedS3Key> RevokeS3KeyAsync(
        Guid harborId,
        Guid keyId,
        S3LongLivedKeysRevokeS3KeyOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Issue a long-lived S3 key confined to one or more buckets (optionally to
    /// prefixes under each) and a chosen set of data-plane verbs shared across all
    /// of them.
    /// </summary>
    /// <remarks>
    /// <para>
    /// This is the "generate a scoped key" flow: rather than the caller bringing a
    /// service account, the console creates a dedicated, customer-owned one carrying
    /// exactly the requested grants and mints the key for it. The account is a normal
    /// service account — visible in IAM, deletable by the customer — so revoking the
    /// key is either revoking it or deleting the account. The grants are unanchored
    /// (not platform-owned), so the customer keeps full control of them.
    /// </para>
    /// <para>
    /// The route resolves exactly ONE gateway target (one zone, hence one Ceph
    /// <c>target.tenant</c>) for the whole request, so every bucket in <c>scopes</c> is
    /// granted under that same tenant. This is correct only because all requested
    /// buckets belong to that one resolved zone — the frontend must only ever offer
    /// same-zone buckets in the picker. See [<c>scoped_bucket_paths</c>].
    /// </para>
    /// <para>
    /// If anything after the account is created fails, the account is torn down
    /// best-effort so a half-provisioned identity is not left behind.
    /// </para>
    /// </remarks>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="issueScopedS3KeyRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IssuedScopedS3Key> CreateHarborScopedS3KeyAsync(
        Guid harborId,
        IssueScopedS3KeyRequest issueScopedS3KeyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>s3_long_lived_keys</c> operations, returning the status and headers of the response with its body.</summary>
public interface IS3LongLivedKeysApiWithRawResponse
{
    /// <summary><see cref="IS3LongLivedKeysApi.ListHarborS3KeysAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<S3KeyListEntry>>> ListHarborS3KeysAsync(
        Guid harborId,
        S3LongLivedKeysListHarborS3KeysOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IS3LongLivedKeysApi.CreateHarborS3KeyAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="issueS3KeyRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IssuedS3Key>> CreateHarborS3KeyAsync(
        Guid harborId,
        IssueS3KeyRequest issueS3KeyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IS3LongLivedKeysApi.RevokeS3KeyAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="keyId">The <c>key_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<RevokedS3Key>> RevokeS3KeyAsync(
        Guid harborId,
        Guid keyId,
        S3LongLivedKeysRevokeS3KeyOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IS3LongLivedKeysApi.CreateHarborScopedS3KeyAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="issueScopedS3KeyRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IssuedScopedS3Key>> CreateHarborScopedS3KeyAsync(
        Guid harborId,
        IssueScopedS3KeyRequest issueScopedS3KeyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>s3_long_lived_keys</c> operations. Get it from <see cref="HyperfluidClient.S3LongLivedKeys"/>.</summary>
public sealed partial class S3LongLivedKeysApi : IS3LongLivedKeysApi
{
    internal S3LongLivedKeysApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IS3LongLivedKeysApi.WithRawResponse"/>
    public S3LongLivedKeysApiWithRawResponse WithRawResponse { get; }

    IS3LongLivedKeysApiWithRawResponse IS3LongLivedKeysApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<S3KeyListEntry>> ListHarborS3KeysAsync(
        Guid harborId,
        S3LongLivedKeysListHarborS3KeysOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListHarborS3KeysAsync(harborId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<IssuedS3Key> CreateHarborS3KeyAsync(
        Guid harborId,
        IssueS3KeyRequest issueS3KeyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateHarborS3KeyAsync(harborId, issueS3KeyRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<RevokedS3Key> RevokeS3KeyAsync(
        Guid harborId,
        Guid keyId,
        S3LongLivedKeysRevokeS3KeyOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RevokeS3KeyAsync(harborId, keyId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<IssuedScopedS3Key> CreateHarborScopedS3KeyAsync(
        Guid harborId,
        IssueScopedS3KeyRequest issueScopedS3KeyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateHarborScopedS3KeyAsync(harborId, issueScopedS3KeyRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>s3_long_lived_keys</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class S3LongLivedKeysApiWithRawResponse : IS3LongLivedKeysApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal S3LongLivedKeysApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<S3KeyListEntry>>> ListHarborS3KeysAsync(
        Guid harborId,
        S3LongLivedKeysListHarborS3KeysOptions? options = null,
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
            "s3_long_lived_keys.list_harbor_s3_keys"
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
    public Task<ApiResponse<IssuedS3Key>> CreateHarborS3KeyAsync(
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
            "s3_long_lived_keys.create_harbor_s3_key"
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
    public Task<ApiResponse<RevokedS3Key>> RevokeS3KeyAsync(
        Guid harborId,
        Guid keyId,
        S3LongLivedKeysRevokeS3KeyOptions? options = null,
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
            "s3_long_lived_keys.revoke_s3_key"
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

    /// <inheritdoc/>
    public Task<ApiResponse<IssuedScopedS3Key>> CreateHarborScopedS3KeyAsync(
        Guid harborId,
        IssueScopedS3KeyRequest issueScopedS3KeyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(issueScopedS3KeyRequest);

        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/harbors/{harborIdSegment}/scoped-s3-keys",
            "s3_long_lived_keys.create_harbor_scoped_s3_key"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(issueScopedS3KeyRequest, HyperfluidJsonContext.Default.IssueScopedS3KeyRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.IssuedScopedS3Key,
            requestOptions,
            cancellationToken
        );
    }
}
