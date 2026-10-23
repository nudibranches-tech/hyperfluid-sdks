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

/// <summary>The <c>data_docks.catalog</c> operations, as <see cref="IDataDocksApi.Catalog"/> exposes them; mock it in tests.</summary>
public interface IDataDocksCatalogApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDataDocksCatalogApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// The part of the stored catalog the caller may see on the dock.
    /// </summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<TrinoMetadata> RetrieveAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/data-docks/{data_dock_id}/catalog/refresh</c>.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task RefreshAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>data_docks.catalog</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDataDocksCatalogApiWithRawResponse
{
    /// <summary><see cref="IDataDocksCatalogApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<TrinoMetadata>> RetrieveAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDataDocksCatalogApi.RefreshAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> RefreshAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>data_docks.catalog</c> operations. Get it from <see cref="DataDocksApi.Catalog"/>.</summary>
public sealed partial class DataDocksCatalogApi : IDataDocksCatalogApi
{
    internal DataDocksCatalogApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDataDocksCatalogApi.WithRawResponse"/>
    public DataDocksCatalogApiWithRawResponse WithRawResponse { get; }

    IDataDocksCatalogApiWithRawResponse IDataDocksCatalogApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<TrinoMetadata> RetrieveAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(dataDockId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task RefreshAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.RefreshAsync(dataDockId, requestOptions, cancellationToken);
}

/// <summary>The <c>data_docks.catalog</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DataDocksCatalogApiWithRawResponse : IDataDocksCatalogApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DataDocksCatalogApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<TrinoMetadata>> RetrieveAsync(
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
            $"/api/v1/data-docks/{dataDockIdSegment}/catalog",
            "data_docks_catalog.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.TrinoMetadata,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> RefreshAsync(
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
            HttpMethod.Post,
            $"/api/v1/data-docks/{dataDockIdSegment}/catalog/refresh",
            "data_docks_catalog.refresh"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
