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

/// <summary>The <c>crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table</c> operations, as <see cref="IHyperfluidClient.CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable"/> exposes them; mock it in tests.</summary>
public interface ICrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ICrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/data-containers/iceberg/{data_container_id}/tables/clone</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="cloneIcebergTableRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task TablesCloneDataContainerIcebergAsync(
        Guid dataContainerId,
        CloneIcebergTableRequestBody cloneIcebergTableRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table</c> operations, returning the status and headers of the response with its body.</summary>
public interface ICrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableApiWithRawResponse
{
    /// <summary><see cref="ICrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableApi.TablesCloneDataContainerIcebergAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="cloneIcebergTableRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> TablesCloneDataContainerIcebergAsync(
        Guid dataContainerId,
        CloneIcebergTableRequestBody cloneIcebergTableRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table</c> operations. Get it from <see cref="HyperfluidClient.CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable"/>.</summary>
public sealed partial class CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableApi
    : ICrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableApi
{
    internal CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ICrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableApi.WithRawResponse"/>
    public CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableApiWithRawResponse WithRawResponse { get; }

    ICrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableApiWithRawResponse ICrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public Task TablesCloneDataContainerIcebergAsync(
        Guid dataContainerId,
        CloneIcebergTableRequestBody cloneIcebergTableRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.TablesCloneDataContainerIcebergAsync(
            dataContainerId,
            cloneIcebergTableRequestBody,
            requestOptions,
            cancellationToken
        );
}

/// <summary>The <c>crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableApiWithRawResponse
    : ICrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse> TablesCloneDataContainerIcebergAsync(
        Guid dataContainerId,
        CloneIcebergTableRequestBody cloneIcebergTableRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(cloneIcebergTableRequestBody);

        var dataContainerIdSegment = ApiRequest.EncodePathParam(
            "data_container_id",
            dataContainerId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/data-containers/iceberg/{dataContainerIdSegment}/tables/clone",
            "crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table.tables_clone_data_container_iceberg"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(cloneIcebergTableRequestBody, HyperfluidJsonContext.Default.CloneIcebergTableRequestBody);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
