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

/// <summary>The <c>crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers</c> operations, as <see cref="IHyperfluidClient.CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers"/> exposes them; mock it in tests.</summary>
public interface ICrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ICrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/data-docks/{data_dock_id}/data-containers</c>.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<DataContainerOverview>> ListDataDockDataContainersAsync(
        Guid dataDockId,
        CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions? options =
            null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers</c> operations, returning the status and headers of the response with its body.</summary>
public interface ICrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersApiWithRawResponse
{
    /// <summary><see cref="ICrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersApi.ListDataDockDataContainersAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<DataContainerOverview>>> ListDataDockDataContainersAsync(
        Guid dataDockId,
        CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions? options =
            null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers</c> operations. Get it from <see cref="HyperfluidClient.CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers"/>.</summary>
public sealed partial class CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersApi
    : ICrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersApi
{
    internal CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ICrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersApi.WithRawResponse"/>
    public CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersApiWithRawResponse WithRawResponse { get; }

    ICrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersApiWithRawResponse ICrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<DataContainerOverview>> ListDataDockDataContainersAsync(
        Guid dataDockId,
        CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions? options =
            null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDataDockDataContainersAsync(dataDockId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersApiWithRawResponse
    : ICrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<DataContainerOverview>>> ListDataDockDataContainersAsync(
        Guid dataDockId,
        CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions? options =
            null,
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
            $"/api/v1/data-docks/{dataDockIdSegment}/data-containers",
            "crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers.list_data_dock_data_containers"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("name", options?.Name);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListDataContainerOverview,
            requestOptions,
            cancellationToken
        );
    }
}
