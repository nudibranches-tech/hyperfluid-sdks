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

/// <summary>The <c>faker_get_tables</c> operations, as <see cref="IHyperfluidClient.FakerGetTables"/> exposes them; mock it in tests.</summary>
public interface IFakerGetTablesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IFakerGetTablesApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/data-containers/faker/{data_container_id}/tables</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<GetFakerTablesResponse> ListDataContainerFakerTablesAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>faker_get_tables</c> operations, returning the status and headers of the response with its body.</summary>
public interface IFakerGetTablesApiWithRawResponse
{
    /// <summary><see cref="IFakerGetTablesApi.ListDataContainerFakerTablesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<GetFakerTablesResponse>> ListDataContainerFakerTablesAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>faker_get_tables</c> operations. Get it from <see cref="HyperfluidClient.FakerGetTables"/>.</summary>
public sealed partial class FakerGetTablesApi : IFakerGetTablesApi
{
    internal FakerGetTablesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IFakerGetTablesApi.WithRawResponse"/>
    public FakerGetTablesApiWithRawResponse WithRawResponse { get; }

    IFakerGetTablesApiWithRawResponse IFakerGetTablesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<GetFakerTablesResponse> ListDataContainerFakerTablesAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDataContainerFakerTablesAsync(dataContainerId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>faker_get_tables</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class FakerGetTablesApiWithRawResponse : IFakerGetTablesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal FakerGetTablesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<GetFakerTablesResponse>> ListDataContainerFakerTablesAsync(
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
            $"/api/v1/data-containers/faker/{dataContainerIdSegment}/tables",
            "faker_get_tables.list_data_container_faker_tables"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.GetFakerTablesResponse,
            requestOptions,
            cancellationToken
        );
    }
}
