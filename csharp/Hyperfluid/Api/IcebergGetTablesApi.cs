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

/// <summary>The <c>iceberg_get_tables</c> operations, as <see cref="IHyperfluidClient.IcebergGetTables"/> exposes them; mock it in tests.</summary>
public interface IIcebergGetTablesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IIcebergGetTablesApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/data-containers/iceberg/{data_container_id}/tables</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<IcebergTableResponseData>> ListDataContainerIcebergTablesAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_get_tables</c> operations, returning the status and headers of the response with its body.</summary>
public interface IIcebergGetTablesApiWithRawResponse
{
    /// <summary><see cref="IIcebergGetTablesApi.ListDataContainerIcebergTablesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<IcebergTableResponseData>>> ListDataContainerIcebergTablesAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_get_tables</c> operations. Get it from <see cref="HyperfluidClient.IcebergGetTables"/>.</summary>
public sealed partial class IcebergGetTablesApi : IIcebergGetTablesApi
{
    internal IcebergGetTablesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IIcebergGetTablesApi.WithRawResponse"/>
    public IcebergGetTablesApiWithRawResponse WithRawResponse { get; }

    IIcebergGetTablesApiWithRawResponse IIcebergGetTablesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<IcebergTableResponseData>> ListDataContainerIcebergTablesAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDataContainerIcebergTablesAsync(dataContainerId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>iceberg_get_tables</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class IcebergGetTablesApiWithRawResponse : IIcebergGetTablesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal IcebergGetTablesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<IcebergTableResponseData>>> ListDataContainerIcebergTablesAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var dataContainerIdSegment = ApiRequest.EncodePathParam(
            "data_container_id",
            dataContainerId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/data-containers/iceberg/{dataContainerIdSegment}/tables",
            "iceberg_get_tables.list_data_container_iceberg_tables"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListIcebergTableResponseData,
            requestOptions,
            cancellationToken
        );
    }
}
