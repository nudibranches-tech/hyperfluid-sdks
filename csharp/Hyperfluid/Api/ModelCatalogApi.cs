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

/// <summary>The <c>model_catalog</c> operations, as <see cref="IHyperfluidClient.ModelCatalog"/> exposes them; mock it in tests.</summary>
public interface IModelCatalogApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IModelCatalogApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// The models this organization may add, cheapest first.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ModelCatalogResponse> RetrieveAsync(
        Guid organizationId,
        ModelCatalogRetrieveOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Every item of <see cref="RetrieveAsync"/>, fetched page by page as the enumeration goes:
    /// <c>await foreach</c> over it, or over its <c>AsPagesAsync()</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    AsyncPager<ModelCatalogResponse, CatalogModel> RetrieveAutoPagingAsync(
        Guid organizationId,
        ModelCatalogRetrieveOptions? options = null,
        RequestOptions? requestOptions = null
    );
}

/// <summary>The <c>model_catalog</c> operations, returning the status and headers of the response with its body.</summary>
public interface IModelCatalogApiWithRawResponse
{
    /// <summary><see cref="IModelCatalogApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ModelCatalogResponse>> RetrieveAsync(
        Guid organizationId,
        ModelCatalogRetrieveOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>model_catalog</c> operations. Get it from <see cref="HyperfluidClient.ModelCatalog"/>.</summary>
public sealed partial class ModelCatalogApi : IModelCatalogApi
{
    internal ModelCatalogApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IModelCatalogApi.WithRawResponse"/>
    public ModelCatalogApiWithRawResponse WithRawResponse { get; }

    IModelCatalogApiWithRawResponse IModelCatalogApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<ModelCatalogResponse> RetrieveAsync(
        Guid organizationId,
        ModelCatalogRetrieveOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public AsyncPager<ModelCatalogResponse, CatalogModel> RetrieveAutoPagingAsync(
        Guid organizationId,
        ModelCatalogRetrieveOptions? options = null,
        RequestOptions? requestOptions = null
    )
    {
        return Paging.Numbered<ModelCatalogResponse, CatalogModel>(
            options?.Offset ?? 0,
            1,
            pages: false,
            (param, ct) =>
                RetrieveAsync(organizationId, (options ?? new()) with { Offset = (long)param }, requestOptions, ct),
            page => page.Models,
            null,
            page => (long?)page.Total
        );
    }
}

/// <summary>The <c>model_catalog</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ModelCatalogApiWithRawResponse : IModelCatalogApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ModelCatalogApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ModelCatalogResponse>> RetrieveAsync(
        Guid organizationId,
        ModelCatalogRetrieveOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/sapience/model-catalog",
            "model_catalog.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("search", options?.Search);
        request.AddQuery("vendor", options?.Vendor);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("offset", options?.Offset);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ModelCatalogResponse,
            requestOptions,
            cancellationToken
        );
    }
}
