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
    /// <returns>Awaited, the first <see cref="ModelCatalogRetrievePage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<ModelCatalogRetrievePage, CatalogModel> RetrieveAsync(
        Guid organizationId,
        ModelCatalogRetrieveOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>model_catalog</c> operations, returning the status and headers of the response with its body.</summary>
public interface IModelCatalogApiWithRawResponse
{
    /// <summary>The single request of a page of <see cref="IModelCatalogApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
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
    public AsyncPager<ModelCatalogRetrievePage, CatalogModel> RetrieveAsync(
        Guid organizationId,
        ModelCatalogRetrieveOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Numbered<ModelCatalogRetrievePage, ModelCatalogResponse, CatalogModel>(
            options?.Offset ?? 0,
            1,
            pages: false,
            (param, ct) =>
                WithRawResponse.RetrieveAsync(
                    organizationId,
                    (options ?? new()) with
                    {
                        Offset = (long)param,
                    },
                    requestOptions,
                    ct
                ),
            (body, items, next) => new(body, items, next),
            body => body.Models,
            null,
            body => (long?)body.Total,
            cancellationToken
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

/// <summary>A page of <see cref="ModelCatalogApi.RetrieveAsync"/>: its <see cref="ModelCatalogResponse"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class ModelCatalogRetrievePage : Page<ModelCatalogRetrievePage, ModelCatalogResponse, CatalogModel>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public ModelCatalogRetrievePage(
        ModelCatalogResponse body,
        IReadOnlyList<CatalogModel> items,
        Func<CancellationToken, Task<ModelCatalogRetrievePage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="ModelCatalogResponse.Models"/>
    public IReadOnlyList<CatalogModel> Models => Body.Models;

    /// <inheritdoc cref="ModelCatalogResponse.Total"/>
    public long Total => Body.Total;

    /// <inheritdoc cref="ModelCatalogResponse.Vendors"/>
    public IReadOnlyList<string> Vendors => Body.Vendors;
}
