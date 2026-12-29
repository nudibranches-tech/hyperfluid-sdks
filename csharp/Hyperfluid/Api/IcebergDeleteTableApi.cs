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

/// <summary>The <c>iceberg_delete_table</c> operations, as <see cref="IHyperfluidClient.IcebergDeleteTable"/> exposes them; mock it in tests.</summary>
public interface IIcebergDeleteTableApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IIcebergDeleteTableApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Drops an Iceberg table and its declaration.
    /// </summary>
    /// <remarks>
    /// Runs with the caller's own privileges: a refused drop changes nothing.
    /// </remarks>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="schemaName">The <c>schema_name</c> path parameter.</param>
    /// <param name="tableName">The <c>table_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteDataContainerIcebergSchemaTableAsync(
        Guid dataContainerId,
        string schemaName,
        string tableName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_delete_table</c> operations, returning the status and headers of the response with its body.</summary>
public interface IIcebergDeleteTableApiWithRawResponse
{
    /// <summary><see cref="IIcebergDeleteTableApi.DeleteDataContainerIcebergSchemaTableAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="schemaName">The <c>schema_name</c> path parameter.</param>
    /// <param name="tableName">The <c>table_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteDataContainerIcebergSchemaTableAsync(
        Guid dataContainerId,
        string schemaName,
        string tableName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_delete_table</c> operations. Get it from <see cref="HyperfluidClient.IcebergDeleteTable"/>.</summary>
public sealed partial class IcebergDeleteTableApi : IIcebergDeleteTableApi
{
    internal IcebergDeleteTableApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IIcebergDeleteTableApi.WithRawResponse"/>
    public IcebergDeleteTableApiWithRawResponse WithRawResponse { get; }

    IIcebergDeleteTableApiWithRawResponse IIcebergDeleteTableApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public Task DeleteDataContainerIcebergSchemaTableAsync(
        Guid dataContainerId,
        string schemaName,
        string tableName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.DeleteDataContainerIcebergSchemaTableAsync(
            dataContainerId,
            schemaName,
            tableName,
            requestOptions,
            cancellationToken
        );
}

/// <summary>The <c>iceberg_delete_table</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class IcebergDeleteTableApiWithRawResponse : IIcebergDeleteTableApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal IcebergDeleteTableApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteDataContainerIcebergSchemaTableAsync(
        Guid dataContainerId,
        string schemaName,
        string tableName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(schemaName);
        ArgumentException.ThrowIfNullOrEmpty(tableName);

        var dataContainerIdSegment = ApiRequest.EncodePathParam(
            "data_container_id",
            dataContainerId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/data-containers/iceberg/{dataContainerIdSegment}/schemas/{Uri.EscapeDataString(schemaName)}/tables/{Uri.EscapeDataString(tableName)}",
            "iceberg_delete_table.delete_data_container_iceberg_schema_table"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
