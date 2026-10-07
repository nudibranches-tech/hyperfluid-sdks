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

/// <summary>The <c>ci_runners</c> operations, as <see cref="IHyperfluidClient.CiRunners"/> exposes them; mock it in tests.</summary>
public interface ICiRunnersApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ICiRunnersApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/ci/runner-flavors</c>.</summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<RunnerFlavorCatalogResponse> ListRunnerFlavorsAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>ci_runners</c> operations, returning the status and headers of the response with its body.</summary>
public interface ICiRunnersApiWithRawResponse
{
    /// <summary><see cref="ICiRunnersApi.ListRunnerFlavorsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<RunnerFlavorCatalogResponse>> ListRunnerFlavorsAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>ci_runners</c> operations. Get it from <see cref="HyperfluidClient.CiRunners"/>.</summary>
public sealed partial class CiRunnersApi : ICiRunnersApi
{
    internal CiRunnersApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ICiRunnersApi.WithRawResponse"/>
    public CiRunnersApiWithRawResponse WithRawResponse { get; }

    ICiRunnersApiWithRawResponse ICiRunnersApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<RunnerFlavorCatalogResponse> ListRunnerFlavorsAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListRunnerFlavorsAsync(requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>ci_runners</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class CiRunnersApiWithRawResponse : ICiRunnersApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal CiRunnersApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<RunnerFlavorCatalogResponse>> ListRunnerFlavorsAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var request = new ApiRequest(HttpMethod.Get, "/api/v1/ci/runner-flavors", "ci_runners.list_runner_flavors");
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.RunnerFlavorCatalogResponse,
            requestOptions,
            cancellationToken
        );
    }
}
