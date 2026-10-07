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

/// <summary>The <c>unified_catalog</c> operations, as <see cref="IHyperfluidClient.UnifiedCatalog"/> exposes them; mock it in tests.</summary>
public interface IUnifiedCatalogApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IUnifiedCatalogApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Get unified catalog of all tables from Trino DataDocks
    /// </summary>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<UnifiedCatalogResponse> RetrieveAsync(
        UnifiedCatalogRetrieveOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>unified_catalog</c> operations, returning the status and headers of the response with its body.</summary>
public interface IUnifiedCatalogApiWithRawResponse
{
    /// <summary><see cref="IUnifiedCatalogApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<UnifiedCatalogResponse>> RetrieveAsync(
        UnifiedCatalogRetrieveOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>unified_catalog</c> operations. Get it from <see cref="HyperfluidClient.UnifiedCatalog"/>.</summary>
public sealed partial class UnifiedCatalogApi : IUnifiedCatalogApi
{
    internal UnifiedCatalogApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IUnifiedCatalogApi.WithRawResponse"/>
    public UnifiedCatalogApiWithRawResponse WithRawResponse { get; }

    IUnifiedCatalogApiWithRawResponse IUnifiedCatalogApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<UnifiedCatalogResponse> RetrieveAsync(
        UnifiedCatalogRetrieveOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>unified_catalog</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class UnifiedCatalogApiWithRawResponse : IUnifiedCatalogApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal UnifiedCatalogApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<UnifiedCatalogResponse>> RetrieveAsync(
        UnifiedCatalogRetrieveOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var request = new ApiRequest(HttpMethod.Get, "/api/v1/unified-catalog", "unified_catalog.retrieve");
        request.Security =
        [
            ["api_key"],
        ];
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("harbor_id", options?.HarborId);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.UnifiedCatalogResponse,
            requestOptions,
            cancellationToken
        );
    }
}
