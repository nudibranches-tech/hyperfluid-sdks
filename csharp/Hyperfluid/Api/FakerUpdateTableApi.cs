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

/// <summary>The <c>faker_update_table</c> operations, as <see cref="IHyperfluidClient.FakerUpdateTable"/> exposes them; mock it in tests.</summary>
public interface IFakerUpdateTableApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IFakerUpdateTableApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>PUT /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="tableId">The <c>table_id</c> path parameter.</param>
    /// <param name="updateFakerTableRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<FakerTableOverview> UpdateDataContainerFakerTableAsync(
        Guid dataContainerId,
        Guid tableId,
        UpdateFakerTableRequest updateFakerTableRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>faker_update_table</c> operations, returning the status and headers of the response with its body.</summary>
public interface IFakerUpdateTableApiWithRawResponse
{
    /// <summary><see cref="IFakerUpdateTableApi.UpdateDataContainerFakerTableAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="tableId">The <c>table_id</c> path parameter.</param>
    /// <param name="updateFakerTableRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<FakerTableOverview>> UpdateDataContainerFakerTableAsync(
        Guid dataContainerId,
        Guid tableId,
        UpdateFakerTableRequest updateFakerTableRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>faker_update_table</c> operations. Get it from <see cref="HyperfluidClient.FakerUpdateTable"/>.</summary>
public sealed partial class FakerUpdateTableApi : IFakerUpdateTableApi
{
    internal FakerUpdateTableApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IFakerUpdateTableApi.WithRawResponse"/>
    public FakerUpdateTableApiWithRawResponse WithRawResponse { get; }

    IFakerUpdateTableApiWithRawResponse IFakerUpdateTableApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<FakerTableOverview> UpdateDataContainerFakerTableAsync(
        Guid dataContainerId,
        Guid tableId,
        UpdateFakerTableRequest updateFakerTableRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateDataContainerFakerTableAsync(
                dataContainerId,
                tableId,
                updateFakerTableRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>faker_update_table</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class FakerUpdateTableApiWithRawResponse : IFakerUpdateTableApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal FakerUpdateTableApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<FakerTableOverview>> UpdateDataContainerFakerTableAsync(
        Guid dataContainerId,
        Guid tableId,
        UpdateFakerTableRequest updateFakerTableRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateFakerTableRequest);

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
            HttpMethod.Put,
            $"/api/v1/data-containers/faker/{dataContainerIdSegment}/tables/{tableIdSegment}",
            "faker_update_table.update_data_container_faker_table"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(updateFakerTableRequest, HyperfluidJsonContext.Default.UpdateFakerTableRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.FakerTableOverview,
            requestOptions,
            cancellationToken
        );
    }
}
