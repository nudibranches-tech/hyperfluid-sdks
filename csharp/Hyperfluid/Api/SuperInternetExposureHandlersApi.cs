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

/// <summary>The <c>super_internet_exposure_handlers</c> operations, as <see cref="IHyperfluidClient.SuperInternetExposureHandlers"/> exposes them; mock it in tests.</summary>
public interface ISuperInternetExposureHandlersApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ISuperInternetExposureHandlersApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/data-docks/{data_dock_id}/internet-exposure</c>.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<DataDockInternetExposureResponse> RetrieveDataDockInternetExposureAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PUT /api/v1/data-docks/{data_dock_id}/internet-exposure</c>.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="updateDataDockInternetExposureRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task UpdateDataDockInternetExposureAsync(
        Guid dataDockId,
        UpdateDataDockInternetExposureRequestBody updateDataDockInternetExposureRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>super_internet_exposure_handlers</c> operations, returning the status and headers of the response with its body.</summary>
public interface ISuperInternetExposureHandlersApiWithRawResponse
{
    /// <summary><see cref="ISuperInternetExposureHandlersApi.RetrieveDataDockInternetExposureAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<DataDockInternetExposureResponse>> RetrieveDataDockInternetExposureAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISuperInternetExposureHandlersApi.UpdateDataDockInternetExposureAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="updateDataDockInternetExposureRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> UpdateDataDockInternetExposureAsync(
        Guid dataDockId,
        UpdateDataDockInternetExposureRequestBody updateDataDockInternetExposureRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>super_internet_exposure_handlers</c> operations. Get it from <see cref="HyperfluidClient.SuperInternetExposureHandlers"/>.</summary>
public sealed partial class SuperInternetExposureHandlersApi : ISuperInternetExposureHandlersApi
{
    internal SuperInternetExposureHandlersApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ISuperInternetExposureHandlersApi.WithRawResponse"/>
    public SuperInternetExposureHandlersApiWithRawResponse WithRawResponse { get; }

    ISuperInternetExposureHandlersApiWithRawResponse ISuperInternetExposureHandlersApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<DataDockInternetExposureResponse> RetrieveDataDockInternetExposureAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveDataDockInternetExposureAsync(dataDockId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task UpdateDataDockInternetExposureAsync(
        Guid dataDockId,
        UpdateDataDockInternetExposureRequestBody updateDataDockInternetExposureRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.UpdateDataDockInternetExposureAsync(
            dataDockId,
            updateDataDockInternetExposureRequestBody,
            requestOptions,
            cancellationToken
        );
}

/// <summary>The <c>super_internet_exposure_handlers</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class SuperInternetExposureHandlersApiWithRawResponse : ISuperInternetExposureHandlersApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal SuperInternetExposureHandlersApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<DataDockInternetExposureResponse>> RetrieveDataDockInternetExposureAsync(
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
            $"/api/v1/data-docks/{dataDockIdSegment}/internet-exposure",
            "super_internet_exposure_handlers.retrieve_data_dock_internet_exposure"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.DataDockInternetExposureResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> UpdateDataDockInternetExposureAsync(
        Guid dataDockId,
        UpdateDataDockInternetExposureRequestBody updateDataDockInternetExposureRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateDataDockInternetExposureRequestBody);

        var dataDockIdSegment = ApiRequest.EncodePathParam(
            "data_dock_id",
            dataDockId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/data-docks/{dataDockIdSegment}/internet-exposure",
            "super_internet_exposure_handlers.update_data_dock_internet_exposure"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            updateDataDockInternetExposureRequestBody,
            HyperfluidJsonContext.Default.UpdateDataDockInternetExposureRequestBody
        );
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
