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

/// <summary>The <c>super_catalog_exposure_handlers</c> operations, as <see cref="IHyperfluidClient.SuperCatalogExposureHandlers"/> exposes them; mock it in tests.</summary>
public interface ISuperCatalogExposureHandlersApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ISuperCatalogExposureHandlersApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure</c>.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="catalogName">The <c>catalog_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CatalogExposureResponse> RetrieveDataDockCatalogExposureAsync(
        Guid dataDockId,
        string catalogName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PUT /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure</c>.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="catalogName">The <c>catalog_name</c> path parameter.</param>
    /// <param name="updateCatalogExposureRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task UpdateDataDockCatalogExposureAsync(
        Guid dataDockId,
        string catalogName,
        UpdateCatalogExposureRequestBody updateCatalogExposureRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>super_catalog_exposure_handlers</c> operations, returning the status and headers of the response with its body.</summary>
public interface ISuperCatalogExposureHandlersApiWithRawResponse
{
    /// <summary><see cref="ISuperCatalogExposureHandlersApi.RetrieveDataDockCatalogExposureAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="catalogName">The <c>catalog_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CatalogExposureResponse>> RetrieveDataDockCatalogExposureAsync(
        Guid dataDockId,
        string catalogName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISuperCatalogExposureHandlersApi.UpdateDataDockCatalogExposureAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="catalogName">The <c>catalog_name</c> path parameter.</param>
    /// <param name="updateCatalogExposureRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> UpdateDataDockCatalogExposureAsync(
        Guid dataDockId,
        string catalogName,
        UpdateCatalogExposureRequestBody updateCatalogExposureRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>super_catalog_exposure_handlers</c> operations. Get it from <see cref="HyperfluidClient.SuperCatalogExposureHandlers"/>.</summary>
public sealed partial class SuperCatalogExposureHandlersApi : ISuperCatalogExposureHandlersApi
{
    internal SuperCatalogExposureHandlersApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ISuperCatalogExposureHandlersApi.WithRawResponse"/>
    public SuperCatalogExposureHandlersApiWithRawResponse WithRawResponse { get; }

    ISuperCatalogExposureHandlersApiWithRawResponse ISuperCatalogExposureHandlersApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<CatalogExposureResponse> RetrieveDataDockCatalogExposureAsync(
        Guid dataDockId,
        string catalogName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveDataDockCatalogExposureAsync(dataDockId, catalogName, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task UpdateDataDockCatalogExposureAsync(
        Guid dataDockId,
        string catalogName,
        UpdateCatalogExposureRequestBody updateCatalogExposureRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.UpdateDataDockCatalogExposureAsync(
            dataDockId,
            catalogName,
            updateCatalogExposureRequestBody,
            requestOptions,
            cancellationToken
        );
}

/// <summary>The <c>super_catalog_exposure_handlers</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class SuperCatalogExposureHandlersApiWithRawResponse : ISuperCatalogExposureHandlersApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal SuperCatalogExposureHandlersApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CatalogExposureResponse>> RetrieveDataDockCatalogExposureAsync(
        Guid dataDockId,
        string catalogName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(catalogName);

        var dataDockIdSegment = ApiRequest.EncodePathParam(
            "data_dock_id",
            dataDockId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/data-docks/{dataDockIdSegment}/catalogs/{Uri.EscapeDataString(catalogName)}/exposure",
            "super_catalog_exposure_handlers.retrieve_data_dock_catalog_exposure"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CatalogExposureResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> UpdateDataDockCatalogExposureAsync(
        Guid dataDockId,
        string catalogName,
        UpdateCatalogExposureRequestBody updateCatalogExposureRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(catalogName);
        ArgumentNullException.ThrowIfNull(updateCatalogExposureRequestBody);

        var dataDockIdSegment = ApiRequest.EncodePathParam(
            "data_dock_id",
            dataDockId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/data-docks/{dataDockIdSegment}/catalogs/{Uri.EscapeDataString(catalogName)}/exposure",
            "super_catalog_exposure_handlers.update_data_dock_catalog_exposure"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            updateCatalogExposureRequestBody,
            HyperfluidJsonContext.Default.UpdateCatalogExposureRequestBody
        );
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
