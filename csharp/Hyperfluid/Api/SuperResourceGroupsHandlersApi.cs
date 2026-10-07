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

/// <summary>The <c>super_resource_groups_handlers</c> operations, as <see cref="IHyperfluidClient.SuperResourceGroupsHandlers"/> exposes them; mock it in tests.</summary>
public interface ISuperResourceGroupsHandlersApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ISuperResourceGroupsHandlersApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/data-docks/{data_dock_id}/resource-groups</c>.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<DataDockResourceGroupsResponse> ListDataDockResourceGroupsAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PUT /api/v1/data-docks/{data_dock_id}/resource-groups</c>.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="updateDataDockResourceGroupsRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task UpdateDataDockResourceGroupsAsync(
        Guid dataDockId,
        UpdateDataDockResourceGroupsRequestBody updateDataDockResourceGroupsRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>super_resource_groups_handlers</c> operations, returning the status and headers of the response with its body.</summary>
public interface ISuperResourceGroupsHandlersApiWithRawResponse
{
    /// <summary><see cref="ISuperResourceGroupsHandlersApi.ListDataDockResourceGroupsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<DataDockResourceGroupsResponse>> ListDataDockResourceGroupsAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISuperResourceGroupsHandlersApi.UpdateDataDockResourceGroupsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="updateDataDockResourceGroupsRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> UpdateDataDockResourceGroupsAsync(
        Guid dataDockId,
        UpdateDataDockResourceGroupsRequestBody updateDataDockResourceGroupsRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>super_resource_groups_handlers</c> operations. Get it from <see cref="HyperfluidClient.SuperResourceGroupsHandlers"/>.</summary>
public sealed partial class SuperResourceGroupsHandlersApi : ISuperResourceGroupsHandlersApi
{
    internal SuperResourceGroupsHandlersApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ISuperResourceGroupsHandlersApi.WithRawResponse"/>
    public SuperResourceGroupsHandlersApiWithRawResponse WithRawResponse { get; }

    ISuperResourceGroupsHandlersApiWithRawResponse ISuperResourceGroupsHandlersApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<DataDockResourceGroupsResponse> ListDataDockResourceGroupsAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDataDockResourceGroupsAsync(dataDockId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task UpdateDataDockResourceGroupsAsync(
        Guid dataDockId,
        UpdateDataDockResourceGroupsRequestBody updateDataDockResourceGroupsRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.UpdateDataDockResourceGroupsAsync(
            dataDockId,
            updateDataDockResourceGroupsRequestBody,
            requestOptions,
            cancellationToken
        );
}

/// <summary>The <c>super_resource_groups_handlers</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class SuperResourceGroupsHandlersApiWithRawResponse : ISuperResourceGroupsHandlersApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal SuperResourceGroupsHandlersApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<DataDockResourceGroupsResponse>> ListDataDockResourceGroupsAsync(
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
            $"/api/v1/data-docks/{dataDockIdSegment}/resource-groups",
            "super_resource_groups_handlers.list_data_dock_resource_groups"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.DataDockResourceGroupsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> UpdateDataDockResourceGroupsAsync(
        Guid dataDockId,
        UpdateDataDockResourceGroupsRequestBody updateDataDockResourceGroupsRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateDataDockResourceGroupsRequestBody);

        var dataDockIdSegment = ApiRequest.EncodePathParam(
            "data_dock_id",
            dataDockId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/data-docks/{dataDockIdSegment}/resource-groups",
            "super_resource_groups_handlers.update_data_dock_resource_groups"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            updateDataDockResourceGroupsRequestBody,
            HyperfluidJsonContext.Default.UpdateDataDockResourceGroupsRequestBody
        );
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
