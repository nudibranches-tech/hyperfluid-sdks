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

/// <summary>The <c>data_docks</c> operations, as <see cref="IHyperfluidClient.DataDocks"/> exposes them; mock it in tests.</summary>
public interface IDataDocksApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDataDocksApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/data-docks/crd</c>.</summary>
    /// <param name="createDataDockRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<DataDockExternalResponseData> CreateCrdAsync(
        CreateDataDockRequestBody createDataDockRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/data-docks/{data_dock_id}</c>.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="updateDataDockRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<DataDockExternalResponseData> UpdateAsync(
        Guid dataDockId,
        UpdateDataDockRequest updateDataDockRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/data-docks/{data_dock_id}/catalog</c>.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<TrinoMetadata> RetrieveCatalogAsync(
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
    Task RefreshCatalogAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/data-docks/{data_dock_id}/crd</c>.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteCrdAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/data-docks/{data_dock_id}/sleep</c>.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task SleepAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/data-docks/{data_dock_id}/wake-up</c>.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task WakeUpAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>data_docks</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDataDocksApiWithRawResponse
{
    /// <summary><see cref="IDataDocksApi.CreateCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="createDataDockRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<DataDockExternalResponseData>> CreateCrdAsync(
        CreateDataDockRequestBody createDataDockRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDataDocksApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="updateDataDockRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<DataDockExternalResponseData>> UpdateAsync(
        Guid dataDockId,
        UpdateDataDockRequest updateDataDockRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDataDocksApi.RetrieveCatalogAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<TrinoMetadata>> RetrieveCatalogAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDataDocksApi.RefreshCatalogAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> RefreshCatalogAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDataDocksApi.DeleteCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteCrdAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDataDocksApi.SleepAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> SleepAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDataDocksApi.WakeUpAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> WakeUpAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>data_docks</c> operations. Get it from <see cref="HyperfluidClient.DataDocks"/>.</summary>
public sealed partial class DataDocksApi : IDataDocksApi
{
    internal DataDocksApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDataDocksApi.WithRawResponse"/>
    public DataDocksApiWithRawResponse WithRawResponse { get; }

    IDataDocksApiWithRawResponse IDataDocksApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<DataDockExternalResponseData> CreateCrdAsync(
        CreateDataDockRequestBody createDataDockRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateCrdAsync(createDataDockRequestBody, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<DataDockExternalResponseData> UpdateAsync(
        Guid dataDockId,
        UpdateDataDockRequest updateDataDockRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(dataDockId, updateDataDockRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<TrinoMetadata> RetrieveCatalogAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveCatalogAsync(dataDockId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task RefreshCatalogAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.RefreshCatalogAsync(dataDockId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public Task DeleteCrdAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteCrdAsync(dataDockId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public Task SleepAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.SleepAsync(dataDockId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public Task WakeUpAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.WakeUpAsync(dataDockId, requestOptions, cancellationToken);
}

/// <summary>The <c>data_docks</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DataDocksApiWithRawResponse : IDataDocksApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DataDocksApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<DataDockExternalResponseData>> CreateCrdAsync(
        CreateDataDockRequestBody createDataDockRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createDataDockRequestBody);

        var request = new ApiRequest(HttpMethod.Post, "/api/v1/data-docks/crd", "data_docks.create_crd");
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createDataDockRequestBody, HyperfluidJsonContext.Default.CreateDataDockRequestBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.DataDockExternalResponseData,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<DataDockExternalResponseData>> UpdateAsync(
        Guid dataDockId,
        UpdateDataDockRequest updateDataDockRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateDataDockRequest);

        var dataDockIdSegment = ApiRequest.EncodePathParam(
            "data_dock_id",
            dataDockId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(HttpMethod.Patch, $"/api/v1/data-docks/{dataDockIdSegment}", "data_docks.update");
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(updateDataDockRequest, HyperfluidJsonContext.Default.UpdateDataDockRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.DataDockExternalResponseData,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<TrinoMetadata>> RetrieveCatalogAsync(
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
            "data_docks.retrieve_catalog"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.TrinoMetadata,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> RefreshCatalogAsync(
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
            "data_docks.refresh_catalog"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteCrdAsync(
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
            HttpMethod.Delete,
            $"/api/v1/data-docks/{dataDockIdSegment}/crd",
            "data_docks.delete_crd"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse> SleepAsync(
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
            $"/api/v1/data-docks/{dataDockIdSegment}/sleep",
            "data_docks.sleep"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse> WakeUpAsync(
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
            $"/api/v1/data-docks/{dataDockIdSegment}/wake-up",
            "data_docks.wake_up"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
