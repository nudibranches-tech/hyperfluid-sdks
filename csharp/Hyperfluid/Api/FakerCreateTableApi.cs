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

/// <summary>The <c>faker_create_table</c> operations, as <see cref="IHyperfluidClient.FakerCreateTable"/> exposes them; mock it in tests.</summary>
public interface IFakerCreateTableApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IFakerCreateTableApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/tables</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="schemaId">The <c>schema_id</c> path parameter.</param>
    /// <param name="createFakerTableRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<FakerTableOverview> CreateDataContainerFakerSchemaTableAsync(
        Guid dataContainerId,
        Guid schemaId,
        CreateFakerTableRequest createFakerTableRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>faker_create_table</c> operations, returning the status and headers of the response with its body.</summary>
public interface IFakerCreateTableApiWithRawResponse
{
    /// <summary><see cref="IFakerCreateTableApi.CreateDataContainerFakerSchemaTableAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="schemaId">The <c>schema_id</c> path parameter.</param>
    /// <param name="createFakerTableRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<FakerTableOverview>> CreateDataContainerFakerSchemaTableAsync(
        Guid dataContainerId,
        Guid schemaId,
        CreateFakerTableRequest createFakerTableRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>faker_create_table</c> operations. Get it from <see cref="HyperfluidClient.FakerCreateTable"/>.</summary>
public sealed partial class FakerCreateTableApi : IFakerCreateTableApi
{
    internal FakerCreateTableApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IFakerCreateTableApi.WithRawResponse"/>
    public FakerCreateTableApiWithRawResponse WithRawResponse { get; }

    IFakerCreateTableApiWithRawResponse IFakerCreateTableApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<FakerTableOverview> CreateDataContainerFakerSchemaTableAsync(
        Guid dataContainerId,
        Guid schemaId,
        CreateFakerTableRequest createFakerTableRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateDataContainerFakerSchemaTableAsync(
                dataContainerId,
                schemaId,
                createFakerTableRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>faker_create_table</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class FakerCreateTableApiWithRawResponse : IFakerCreateTableApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal FakerCreateTableApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<FakerTableOverview>> CreateDataContainerFakerSchemaTableAsync(
        Guid dataContainerId,
        Guid schemaId,
        CreateFakerTableRequest createFakerTableRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createFakerTableRequest);

        var dataContainerIdSegment = ApiRequest.EncodePathParam(
            "data_container_id",
            dataContainerId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var schemaIdSegment = ApiRequest.EncodePathParam(
            "schema_id",
            schemaId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/data-containers/faker/{dataContainerIdSegment}/schemas/{schemaIdSegment}/tables",
            "faker_create_table.create_data_container_faker_schema_table"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createFakerTableRequest, HyperfluidJsonContext.Default.CreateFakerTableRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.FakerTableOverview,
            requestOptions,
            cancellationToken
        );
    }
}
