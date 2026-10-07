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

/// <summary>The <c>bifrost</c> operations, as <see cref="IHyperfluidClient.Bifrost"/> exposes them; mock it in tests.</summary>
public interface IBifrostApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IBifrostApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Handler to get the current Bifrost feature configuration
    /// </summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<BifrostFeatureStatusResponse> ListFeaturesAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Handler to get Bifrost connection endpoints (REST / pgwire / GraphQL).
    /// </summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<BifrostInfoResponse> RetrieveInfoAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>bifrost</c> operations, returning the status and headers of the response with its body.</summary>
public interface IBifrostApiWithRawResponse
{
    /// <summary><see cref="IBifrostApi.ListFeaturesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BifrostFeatureStatusResponse>> ListFeaturesAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IBifrostApi.RetrieveInfoAsync"/>, with the status and headers of the response.</summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BifrostInfoResponse>> RetrieveInfoAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>bifrost</c> operations. Get it from <see cref="HyperfluidClient.Bifrost"/>.</summary>
public sealed partial class BifrostApi : IBifrostApi
{
    internal BifrostApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IBifrostApi.WithRawResponse"/>
    public BifrostApiWithRawResponse WithRawResponse { get; }

    IBifrostApiWithRawResponse IBifrostApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<BifrostFeatureStatusResponse> ListFeaturesAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse.ListFeaturesAsync(requestOptions, cancellationToken).ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<BifrostInfoResponse> RetrieveInfoAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse.RetrieveInfoAsync(requestOptions, cancellationToken).ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>bifrost</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class BifrostApiWithRawResponse : IBifrostApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal BifrostApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<BifrostFeatureStatusResponse>> ListFeaturesAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var request = new ApiRequest(HttpMethod.Get, "/api/v1/bifrost/features", "bifrost.list_features");
        request.Security = [];
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.BifrostFeatureStatusResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<BifrostInfoResponse>> RetrieveInfoAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var request = new ApiRequest(HttpMethod.Get, "/api/v1/bifrost/info", "bifrost.retrieve_info");
        request.Security = [];
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.BifrostInfoResponse,
            requestOptions,
            cancellationToken
        );
    }
}
