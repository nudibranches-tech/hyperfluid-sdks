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

    /// <summary>The <c>s3_keys</c> operations.</summary>
    IS3LongLivedKeysS3KeysApi S3Keys { get; }

    /// <summary>
    /// Issue a long-lived S3 key confined to one or more buckets (optionally to
    /// prefixes under each) and a chosen set of data-plane verbs shared across all
    /// of them.
    /// </summary>
    /// <remarks>
    /// A dedicated service account is created with exactly the requested grants, and the key
    /// is issued for it. The account belongs to the organization: revoke the key, or delete
    /// the account, to end the access.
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
    /// <summary>The <c>s3_keys</c> operations, returning the status and headers of the response with its body.</summary>
    IS3LongLivedKeysS3KeysApiWithRawResponse S3Keys { get; }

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
        S3Keys = new(transport);
    }

    /// <inheritdoc cref="IS3LongLivedKeysApi.WithRawResponse"/>
    public S3LongLivedKeysApiWithRawResponse WithRawResponse { get; }

    IS3LongLivedKeysApiWithRawResponse IS3LongLivedKeysApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IS3LongLivedKeysApi.S3Keys"/>
    public S3LongLivedKeysS3KeysApi S3Keys { get; }

    IS3LongLivedKeysS3KeysApi IS3LongLivedKeysApi.S3Keys => S3Keys;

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
        S3Keys = new(transport);
    }

    /// <inheritdoc cref="IS3LongLivedKeysApiWithRawResponse.S3Keys"/>
    public S3LongLivedKeysS3KeysApiWithRawResponse S3Keys { get; }

    IS3LongLivedKeysS3KeysApiWithRawResponse IS3LongLivedKeysApiWithRawResponse.S3Keys => S3Keys;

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
