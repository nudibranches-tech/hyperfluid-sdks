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

/// <summary>The <c>super_search_handlers</c> operations, as <see cref="IHyperfluidClient.SuperSearchHandlers"/> exposes them; mock it in tests.</summary>
public interface ISuperSearchHandlersApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ISuperSearchHandlersApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/data-docks/{data_dock_id}/search</c>.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="dataDockSearchRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<DataDockSearchResponse> SearchDataDockAsync(
        Guid dataDockId,
        DataDockSearchRequest dataDockSearchRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>super_search_handlers</c> operations, returning the status and headers of the response with its body.</summary>
public interface ISuperSearchHandlersApiWithRawResponse
{
    /// <summary><see cref="ISuperSearchHandlersApi.SearchDataDockAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="dataDockSearchRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<DataDockSearchResponse>> SearchDataDockAsync(
        Guid dataDockId,
        DataDockSearchRequest dataDockSearchRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>super_search_handlers</c> operations. Get it from <see cref="HyperfluidClient.SuperSearchHandlers"/>.</summary>
public sealed partial class SuperSearchHandlersApi : ISuperSearchHandlersApi
{
    internal SuperSearchHandlersApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ISuperSearchHandlersApi.WithRawResponse"/>
    public SuperSearchHandlersApiWithRawResponse WithRawResponse { get; }

    ISuperSearchHandlersApiWithRawResponse ISuperSearchHandlersApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<DataDockSearchResponse> SearchDataDockAsync(
        Guid dataDockId,
        DataDockSearchRequest dataDockSearchRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .SearchDataDockAsync(dataDockId, dataDockSearchRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>super_search_handlers</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class SuperSearchHandlersApiWithRawResponse : ISuperSearchHandlersApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal SuperSearchHandlersApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<DataDockSearchResponse>> SearchDataDockAsync(
        Guid dataDockId,
        DataDockSearchRequest dataDockSearchRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(dataDockSearchRequest);

        var dataDockIdSegment = ApiRequest.EncodePathParam(
            "data_dock_id",
            dataDockId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/data-docks/{dataDockIdSegment}/search",
            "super_search_handlers.search_data_dock"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(dataDockSearchRequest, HyperfluidJsonContext.Default.DataDockSearchRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.DataDockSearchResponse,
            requestOptions,
            cancellationToken
        );
    }
}
