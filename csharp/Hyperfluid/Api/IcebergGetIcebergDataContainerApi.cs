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

/// <summary>The <c>iceberg_get_iceberg_data_container</c> operations, as <see cref="IHyperfluidClient.IcebergGetIcebergDataContainer"/> exposes them; mock it in tests.</summary>
public interface IIcebergGetIcebergDataContainerApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IIcebergGetIcebergDataContainerApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/data-containers/iceberg/{data_container_id}</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IcebergConnectorDataContainer> RetrieveDataContainerIcebergAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_get_iceberg_data_container</c> operations, returning the status and headers of the response with its body.</summary>
public interface IIcebergGetIcebergDataContainerApiWithRawResponse
{
    /// <summary><see cref="IIcebergGetIcebergDataContainerApi.RetrieveDataContainerIcebergAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IcebergConnectorDataContainer>> RetrieveDataContainerIcebergAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_get_iceberg_data_container</c> operations. Get it from <see cref="HyperfluidClient.IcebergGetIcebergDataContainer"/>.</summary>
public sealed partial class IcebergGetIcebergDataContainerApi : IIcebergGetIcebergDataContainerApi
{
    internal IcebergGetIcebergDataContainerApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IIcebergGetIcebergDataContainerApi.WithRawResponse"/>
    public IcebergGetIcebergDataContainerApiWithRawResponse WithRawResponse { get; }

    IIcebergGetIcebergDataContainerApiWithRawResponse IIcebergGetIcebergDataContainerApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<IcebergConnectorDataContainer> RetrieveDataContainerIcebergAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveDataContainerIcebergAsync(dataContainerId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>iceberg_get_iceberg_data_container</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class IcebergGetIcebergDataContainerApiWithRawResponse : IIcebergGetIcebergDataContainerApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal IcebergGetIcebergDataContainerApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<IcebergConnectorDataContainer>> RetrieveDataContainerIcebergAsync(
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
            $"/api/v1/data-containers/iceberg/{dataContainerIdSegment}",
            "iceberg_get_iceberg_data_container.retrieve_data_container_iceberg"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.IcebergConnectorDataContainer,
            requestOptions,
            cancellationToken
        );
    }
}
