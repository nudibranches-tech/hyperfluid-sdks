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

/// <summary>The <c>postgresql_get_postgresql_data_container</c> operations, as <see cref="IHyperfluidClient.PostgresqlGetPostgresqlDataContainer"/> exposes them; mock it in tests.</summary>
public interface IPostgresqlGetPostgresqlDataContainerApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IPostgresqlGetPostgresqlDataContainerApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/data-containers/postgresql/{data_container_id}</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PostgresqlConnectorDetail> RetrieveDataContainerPostgresqlAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>postgresql_get_postgresql_data_container</c> operations, returning the status and headers of the response with its body.</summary>
public interface IPostgresqlGetPostgresqlDataContainerApiWithRawResponse
{
    /// <summary><see cref="IPostgresqlGetPostgresqlDataContainerApi.RetrieveDataContainerPostgresqlAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PostgresqlConnectorDetail>> RetrieveDataContainerPostgresqlAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>postgresql_get_postgresql_data_container</c> operations. Get it from <see cref="HyperfluidClient.PostgresqlGetPostgresqlDataContainer"/>.</summary>
public sealed partial class PostgresqlGetPostgresqlDataContainerApi : IPostgresqlGetPostgresqlDataContainerApi
{
    internal PostgresqlGetPostgresqlDataContainerApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IPostgresqlGetPostgresqlDataContainerApi.WithRawResponse"/>
    public PostgresqlGetPostgresqlDataContainerApiWithRawResponse WithRawResponse { get; }

    IPostgresqlGetPostgresqlDataContainerApiWithRawResponse IPostgresqlGetPostgresqlDataContainerApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<PostgresqlConnectorDetail> RetrieveDataContainerPostgresqlAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveDataContainerPostgresqlAsync(dataContainerId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>postgresql_get_postgresql_data_container</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class PostgresqlGetPostgresqlDataContainerApiWithRawResponse
    : IPostgresqlGetPostgresqlDataContainerApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal PostgresqlGetPostgresqlDataContainerApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<PostgresqlConnectorDetail>> RetrieveDataContainerPostgresqlAsync(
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
            $"/api/v1/data-containers/postgresql/{dataContainerIdSegment}",
            "postgresql_get_postgresql_data_container.retrieve_data_container_postgresql"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PostgresqlConnectorDetail,
            requestOptions,
            cancellationToken
        );
    }
}
