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

/// <summary>The <c>registry</c> operations, as <see cref="IHyperfluidClient.Registry"/> exposes them; mock it in tests.</summary>
public interface IRegistryApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IRegistryApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /registry/token</c>.</summary>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<RegistryTokenResponse> RetrieveTokenAsync(
        RegistryRetrieveTokenOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>registry</c> operations, returning the status and headers of the response with its body.</summary>
public interface IRegistryApiWithRawResponse
{
    /// <summary><see cref="IRegistryApi.RetrieveTokenAsync"/>, with the status and headers of the response.</summary>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<RegistryTokenResponse>> RetrieveTokenAsync(
        RegistryRetrieveTokenOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>registry</c> operations. Get it from <see cref="HyperfluidClient.Registry"/>.</summary>
public sealed partial class RegistryApi : IRegistryApi
{
    internal RegistryApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IRegistryApi.WithRawResponse"/>
    public RegistryApiWithRawResponse WithRawResponse { get; }

    IRegistryApiWithRawResponse IRegistryApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<RegistryTokenResponse> RetrieveTokenAsync(
        RegistryRetrieveTokenOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveTokenAsync(options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>registry</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class RegistryApiWithRawResponse : IRegistryApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal RegistryApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<RegistryTokenResponse>> RetrieveTokenAsync(
        RegistryRetrieveTokenOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var request = new ApiRequest(HttpMethod.Get, "/registry/token", "registry.retrieve_token");
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("service", options?.Service);
        request.AddQuery("scope", options?.Scope);
        request.AddQuery("offline_token", options?.OfflineToken);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.RegistryTokenResponse,
            requestOptions,
            cancellationToken
        );
    }
}
