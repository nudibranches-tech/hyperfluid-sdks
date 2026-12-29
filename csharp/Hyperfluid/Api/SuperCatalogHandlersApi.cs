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

/// <summary>The <c>super_catalog_handlers</c> operations, as <see cref="IHyperfluidClient.SuperCatalogHandlers"/> exposes them; mock it in tests.</summary>
public interface ISuperCatalogHandlersApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ISuperCatalogHandlersApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/data-docks/{data_dock_id}/catalogs</c>.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<DataDockCatalogInfo>> ListDataDockCatalogsAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/data-docks/{data_dock_id}/catalogs</c>.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="createDataDockCatalogRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CreateDataDockCatalogResponse> CreateDataDockCatalogAsync(
        Guid dataDockId,
        CreateDataDockCatalogRequest createDataDockCatalogRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}</c>.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="catalogName">The <c>catalog_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteDataDockCatalogAsync(
        Guid dataDockId,
        string catalogName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}</c>.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="catalogName">The <c>catalog_name</c> path parameter.</param>
    /// <param name="patchDataDockCatalogRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<DataDockCatalogInfo> UpdateDataDockCatalogAsync(
        Guid dataDockId,
        string catalogName,
        PatchDataDockCatalogRequest patchDataDockCatalogRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>super_catalog_handlers</c> operations, returning the status and headers of the response with its body.</summary>
public interface ISuperCatalogHandlersApiWithRawResponse
{
    /// <summary><see cref="ISuperCatalogHandlersApi.ListDataDockCatalogsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<DataDockCatalogInfo>>> ListDataDockCatalogsAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISuperCatalogHandlersApi.CreateDataDockCatalogAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="createDataDockCatalogRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CreateDataDockCatalogResponse>> CreateDataDockCatalogAsync(
        Guid dataDockId,
        CreateDataDockCatalogRequest createDataDockCatalogRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISuperCatalogHandlersApi.DeleteDataDockCatalogAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="catalogName">The <c>catalog_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteDataDockCatalogAsync(
        Guid dataDockId,
        string catalogName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISuperCatalogHandlersApi.UpdateDataDockCatalogAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="catalogName">The <c>catalog_name</c> path parameter.</param>
    /// <param name="patchDataDockCatalogRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<DataDockCatalogInfo>> UpdateDataDockCatalogAsync(
        Guid dataDockId,
        string catalogName,
        PatchDataDockCatalogRequest patchDataDockCatalogRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>super_catalog_handlers</c> operations. Get it from <see cref="HyperfluidClient.SuperCatalogHandlers"/>.</summary>
public sealed partial class SuperCatalogHandlersApi : ISuperCatalogHandlersApi
{
    internal SuperCatalogHandlersApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ISuperCatalogHandlersApi.WithRawResponse"/>
    public SuperCatalogHandlersApiWithRawResponse WithRawResponse { get; }

    ISuperCatalogHandlersApiWithRawResponse ISuperCatalogHandlersApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<DataDockCatalogInfo>> ListDataDockCatalogsAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDataDockCatalogsAsync(dataDockId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CreateDataDockCatalogResponse> CreateDataDockCatalogAsync(
        Guid dataDockId,
        CreateDataDockCatalogRequest createDataDockCatalogRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateDataDockCatalogAsync(dataDockId, createDataDockCatalogRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteDataDockCatalogAsync(
        Guid dataDockId,
        string catalogName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteDataDockCatalogAsync(dataDockId, catalogName, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<DataDockCatalogInfo> UpdateDataDockCatalogAsync(
        Guid dataDockId,
        string catalogName,
        PatchDataDockCatalogRequest patchDataDockCatalogRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateDataDockCatalogAsync(
                dataDockId,
                catalogName,
                patchDataDockCatalogRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>super_catalog_handlers</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class SuperCatalogHandlersApiWithRawResponse : ISuperCatalogHandlersApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal SuperCatalogHandlersApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<DataDockCatalogInfo>>> ListDataDockCatalogsAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var dataDockIdSegment = ApiRequest.EncodePathParam(
            "data_dock_id",
            dataDockId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/data-docks/{dataDockIdSegment}/catalogs",
            "super_catalog_handlers.list_data_dock_catalogs"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListDataDockCatalogInfo,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CreateDataDockCatalogResponse>> CreateDataDockCatalogAsync(
        Guid dataDockId,
        CreateDataDockCatalogRequest createDataDockCatalogRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createDataDockCatalogRequest);

        var dataDockIdSegment = ApiRequest.EncodePathParam(
            "data_dock_id",
            dataDockId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/data-docks/{dataDockIdSegment}/catalogs",
            "super_catalog_handlers.create_data_dock_catalog"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createDataDockCatalogRequest, HyperfluidJsonContext.Default.CreateDataDockCatalogRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CreateDataDockCatalogResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteDataDockCatalogAsync(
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
            HttpMethod.Delete,
            $"/api/v1/data-docks/{dataDockIdSegment}/catalogs/{Uri.EscapeDataString(catalogName)}",
            "super_catalog_handlers.delete_data_dock_catalog"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<DataDockCatalogInfo>> UpdateDataDockCatalogAsync(
        Guid dataDockId,
        string catalogName,
        PatchDataDockCatalogRequest patchDataDockCatalogRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(catalogName);
        ArgumentNullException.ThrowIfNull(patchDataDockCatalogRequest);

        var dataDockIdSegment = ApiRequest.EncodePathParam(
            "data_dock_id",
            dataDockId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/v1/data-docks/{dataDockIdSegment}/catalogs/{Uri.EscapeDataString(catalogName)}",
            "super_catalog_handlers.update_data_dock_catalog"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(patchDataDockCatalogRequest, HyperfluidJsonContext.Default.PatchDataDockCatalogRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.DataDockCatalogInfo,
            requestOptions,
            cancellationToken
        );
    }
}
