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

/// <summary>The <c>iceberg_get_table_columns</c> operations, as <see cref="IHyperfluidClient.IcebergGetTableColumns"/> exposes them; mock it in tests.</summary>
public interface IIcebergGetTableColumnsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IIcebergGetTableColumnsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Returns the live column definitions for a Trino table, formatted so the
    /// "Adopt as CRD" UI flow can prefill its editor and POST straight into the
    /// structured <c>create_table</c> endpoint. Lives separately from <c>get_tables</c> so
    /// the expensive per-column introspection isn't paid on every list refresh.
    /// </summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="schemaName">The <c>schema_name</c> path parameter.</param>
    /// <param name="tableName">The <c>table_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<IcebergColumnDefinition>> ListDataContainerIcebergSchemaTableColumnsAsync(
        Guid dataContainerId,
        string schemaName,
        string tableName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_get_table_columns</c> operations, returning the status and headers of the response with its body.</summary>
public interface IIcebergGetTableColumnsApiWithRawResponse
{
    /// <summary><see cref="IIcebergGetTableColumnsApi.ListDataContainerIcebergSchemaTableColumnsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="schemaName">The <c>schema_name</c> path parameter.</param>
    /// <param name="tableName">The <c>table_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<IcebergColumnDefinition>>> ListDataContainerIcebergSchemaTableColumnsAsync(
        Guid dataContainerId,
        string schemaName,
        string tableName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_get_table_columns</c> operations. Get it from <see cref="HyperfluidClient.IcebergGetTableColumns"/>.</summary>
public sealed partial class IcebergGetTableColumnsApi : IIcebergGetTableColumnsApi
{
    internal IcebergGetTableColumnsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IIcebergGetTableColumnsApi.WithRawResponse"/>
    public IcebergGetTableColumnsApiWithRawResponse WithRawResponse { get; }

    IIcebergGetTableColumnsApiWithRawResponse IIcebergGetTableColumnsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<IcebergColumnDefinition>> ListDataContainerIcebergSchemaTableColumnsAsync(
        Guid dataContainerId,
        string schemaName,
        string tableName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDataContainerIcebergSchemaTableColumnsAsync(
                dataContainerId,
                schemaName,
                tableName,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>iceberg_get_table_columns</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class IcebergGetTableColumnsApiWithRawResponse : IIcebergGetTableColumnsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal IcebergGetTableColumnsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<IcebergColumnDefinition>>> ListDataContainerIcebergSchemaTableColumnsAsync(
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
            HttpMethod.Get,
            $"/api/v1/data-containers/iceberg/{dataContainerIdSegment}/schemas/{Uri.EscapeDataString(schemaName)}/tables/{Uri.EscapeDataString(tableName)}/columns",
            "iceberg_get_table_columns.list_data_container_iceberg_schema_table_columns"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListIcebergColumnDefinition,
            requestOptions,
            cancellationToken
        );
    }
}
