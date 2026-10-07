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

/// <summary>The <c>shared_models</c> operations, as <see cref="IHyperfluidClient.SharedModels"/> exposes them; mock it in tests.</summary>
public interface ISharedModelsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ISharedModelsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/shared-models</c>.</summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<SharedModelResponse>> ListAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/shared-models/{name}</c>.</summary>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SharedModelResponse> RetrieveAsync(
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>shared_models</c> operations, returning the status and headers of the response with its body.</summary>
public interface ISharedModelsApiWithRawResponse
{
    /// <summary><see cref="ISharedModelsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<SharedModelResponse>>> ListAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISharedModelsApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SharedModelResponse>> RetrieveAsync(
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>shared_models</c> operations. Get it from <see cref="HyperfluidClient.SharedModels"/>.</summary>
public sealed partial class SharedModelsApi : ISharedModelsApi
{
    internal SharedModelsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ISharedModelsApi.WithRawResponse"/>
    public SharedModelsApiWithRawResponse WithRawResponse { get; }

    ISharedModelsApiWithRawResponse ISharedModelsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<SharedModelResponse>> ListAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse.ListAsync(requestOptions, cancellationToken).ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SharedModelResponse> RetrieveAsync(
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(name, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>shared_models</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class SharedModelsApiWithRawResponse : ISharedModelsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal SharedModelsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<SharedModelResponse>>> ListAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var request = new ApiRequest(HttpMethod.Get, "/api/v1/shared-models", "shared_models.list");
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListSharedModelResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SharedModelResponse>> RetrieveAsync(
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);

        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/shared-models/{Uri.EscapeDataString(name)}",
            "shared_models.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SharedModelResponse,
            requestOptions,
            cancellationToken
        );
    }
}
