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

/// <summary>The <c>faker_create_table_structured</c> operations, as <see cref="IHyperfluidClient.FakerCreateTableStructured"/> exposes them; mock it in tests.</summary>
public interface IFakerCreateTableStructuredApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IFakerCreateTableStructuredApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/tables/structured</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="schemaId">The <c>schema_id</c> path parameter.</param>
    /// <param name="createFakerTableStructuredRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<FakerTableOverview> CreateFakerTableStructuredAsync(
        Guid dataContainerId,
        Guid schemaId,
        CreateFakerTableStructuredRequest createFakerTableStructuredRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>faker_create_table_structured</c> operations, returning the status and headers of the response with its body.</summary>
public interface IFakerCreateTableStructuredApiWithRawResponse
{
    /// <summary><see cref="IFakerCreateTableStructuredApi.CreateFakerTableStructuredAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="schemaId">The <c>schema_id</c> path parameter.</param>
    /// <param name="createFakerTableStructuredRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<FakerTableOverview>> CreateFakerTableStructuredAsync(
        Guid dataContainerId,
        Guid schemaId,
        CreateFakerTableStructuredRequest createFakerTableStructuredRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>faker_create_table_structured</c> operations. Get it from <see cref="HyperfluidClient.FakerCreateTableStructured"/>.</summary>
public sealed partial class FakerCreateTableStructuredApi : IFakerCreateTableStructuredApi
{
    internal FakerCreateTableStructuredApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IFakerCreateTableStructuredApi.WithRawResponse"/>
    public FakerCreateTableStructuredApiWithRawResponse WithRawResponse { get; }

    IFakerCreateTableStructuredApiWithRawResponse IFakerCreateTableStructuredApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<FakerTableOverview> CreateFakerTableStructuredAsync(
        Guid dataContainerId,
        Guid schemaId,
        CreateFakerTableStructuredRequest createFakerTableStructuredRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateFakerTableStructuredAsync(
                dataContainerId,
                schemaId,
                createFakerTableStructuredRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>faker_create_table_structured</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class FakerCreateTableStructuredApiWithRawResponse : IFakerCreateTableStructuredApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal FakerCreateTableStructuredApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<FakerTableOverview>> CreateFakerTableStructuredAsync(
        Guid dataContainerId,
        Guid schemaId,
        CreateFakerTableStructuredRequest createFakerTableStructuredRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createFakerTableStructuredRequest);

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
            $"/api/v1/data-containers/faker/{dataContainerIdSegment}/schemas/{schemaIdSegment}/tables/structured",
            "faker_create_table_structured.create_faker_table_structured"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            createFakerTableStructuredRequest,
            HyperfluidJsonContext.Default.CreateFakerTableStructuredRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.FakerTableOverview,
            requestOptions,
            cancellationToken
        );
    }
}
