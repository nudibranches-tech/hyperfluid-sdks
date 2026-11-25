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

/// <summary>The <c>image_trust</c> operations, as <see cref="IHyperfluidClient.ImageTrust"/> exposes them; mock it in tests.</summary>
public interface IImageTrustApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IImageTrustApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Whether each digest is signed by a signer trusted for the organization,
    /// and by whom.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="digestSignaturesRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<DigestSignaturesResponse> CreateDigestAsync(
        Guid organizationId,
        DigestSignaturesRequest digestSignaturesRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>image_trust</c> operations, returning the status and headers of the response with its body.</summary>
public interface IImageTrustApiWithRawResponse
{
    /// <summary><see cref="IImageTrustApi.CreateDigestAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="digestSignaturesRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<DigestSignaturesResponse>> CreateDigestAsync(
        Guid organizationId,
        DigestSignaturesRequest digestSignaturesRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>image_trust</c> operations. Get it from <see cref="HyperfluidClient.ImageTrust"/>.</summary>
public sealed partial class ImageTrustApi : IImageTrustApi
{
    internal ImageTrustApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IImageTrustApi.WithRawResponse"/>
    public ImageTrustApiWithRawResponse WithRawResponse { get; }

    IImageTrustApiWithRawResponse IImageTrustApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<DigestSignaturesResponse> CreateDigestAsync(
        Guid organizationId,
        DigestSignaturesRequest digestSignaturesRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateDigestAsync(organizationId, digestSignaturesRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>image_trust</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ImageTrustApiWithRawResponse : IImageTrustApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ImageTrustApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<DigestSignaturesResponse>> CreateDigestAsync(
        Guid organizationId,
        DigestSignaturesRequest digestSignaturesRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(digestSignaturesRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/orgs/{organizationIdSegment}/image-trust/digests",
            "image_trust.create_digest"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(digestSignaturesRequest, HyperfluidJsonContext.Default.DigestSignaturesRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.DigestSignaturesResponse,
            requestOptions,
            cancellationToken
        );
    }
}
