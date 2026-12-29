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

/// <summary>The <c>iceberg_create_table</c> operations, as <see cref="IHyperfluidClient.IcebergCreateTable"/> exposes them; mock it in tests.</summary>
public interface IIcebergCreateTableApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IIcebergCreateTableApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/data-containers/iceberg/{data_container_id}/tables</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="createIcebergTableMetadataRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IcebergTableMetadata> CreateDataContainerIcebergTableAsync(
        Guid dataContainerId,
        CreateIcebergTableMetadataRequest createIcebergTableMetadataRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_create_table</c> operations, returning the status and headers of the response with its body.</summary>
public interface IIcebergCreateTableApiWithRawResponse
{
    /// <summary><see cref="IIcebergCreateTableApi.CreateDataContainerIcebergTableAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="createIcebergTableMetadataRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IcebergTableMetadata>> CreateDataContainerIcebergTableAsync(
        Guid dataContainerId,
        CreateIcebergTableMetadataRequest createIcebergTableMetadataRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_create_table</c> operations. Get it from <see cref="HyperfluidClient.IcebergCreateTable"/>.</summary>
public sealed partial class IcebergCreateTableApi : IIcebergCreateTableApi
{
    internal IcebergCreateTableApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IIcebergCreateTableApi.WithRawResponse"/>
    public IcebergCreateTableApiWithRawResponse WithRawResponse { get; }

    IIcebergCreateTableApiWithRawResponse IIcebergCreateTableApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<IcebergTableMetadata> CreateDataContainerIcebergTableAsync(
        Guid dataContainerId,
        CreateIcebergTableMetadataRequest createIcebergTableMetadataRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateDataContainerIcebergTableAsync(
                dataContainerId,
                createIcebergTableMetadataRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>iceberg_create_table</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class IcebergCreateTableApiWithRawResponse : IIcebergCreateTableApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal IcebergCreateTableApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<IcebergTableMetadata>> CreateDataContainerIcebergTableAsync(
        Guid dataContainerId,
        CreateIcebergTableMetadataRequest createIcebergTableMetadataRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createIcebergTableMetadataRequest);

        var dataContainerIdSegment = ApiRequest.EncodePathParam(
            "data_container_id",
            dataContainerId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/data-containers/iceberg/{dataContainerIdSegment}/tables",
            "iceberg_create_table.create_data_container_iceberg_table"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            createIcebergTableMetadataRequest,
            HyperfluidJsonContext.Default.CreateIcebergTableMetadataRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.IcebergTableMetadata,
            requestOptions,
            cancellationToken
        );
    }
}
