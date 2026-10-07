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

/// <summary>The <c>faker_get_table</c> operations, as <see cref="IHyperfluidClient.FakerGetTable"/> exposes them; mock it in tests.</summary>
public interface IFakerGetTableApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IFakerGetTableApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="tableId">The <c>table_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<GetFakerTableResponse> RetrieveDataContainerFakerTableAsync(
        Guid dataContainerId,
        Guid tableId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>faker_get_table</c> operations, returning the status and headers of the response with its body.</summary>
public interface IFakerGetTableApiWithRawResponse
{
    /// <summary><see cref="IFakerGetTableApi.RetrieveDataContainerFakerTableAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="tableId">The <c>table_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<GetFakerTableResponse>> RetrieveDataContainerFakerTableAsync(
        Guid dataContainerId,
        Guid tableId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>faker_get_table</c> operations. Get it from <see cref="HyperfluidClient.FakerGetTable"/>.</summary>
public sealed partial class FakerGetTableApi : IFakerGetTableApi
{
    internal FakerGetTableApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IFakerGetTableApi.WithRawResponse"/>
    public FakerGetTableApiWithRawResponse WithRawResponse { get; }

    IFakerGetTableApiWithRawResponse IFakerGetTableApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<GetFakerTableResponse> RetrieveDataContainerFakerTableAsync(
        Guid dataContainerId,
        Guid tableId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveDataContainerFakerTableAsync(dataContainerId, tableId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>faker_get_table</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class FakerGetTableApiWithRawResponse : IFakerGetTableApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal FakerGetTableApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<GetFakerTableResponse>> RetrieveDataContainerFakerTableAsync(
        Guid dataContainerId,
        Guid tableId,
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
        var tableIdSegment = ApiRequest.EncodePathParam(
            "table_id",
            tableId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/data-containers/faker/{dataContainerIdSegment}/tables/{tableIdSegment}",
            "faker_get_table.retrieve_data_container_faker_table"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.GetFakerTableResponse,
            requestOptions,
            cancellationToken
        );
    }
}
