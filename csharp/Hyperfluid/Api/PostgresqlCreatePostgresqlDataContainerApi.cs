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

/// <summary>The <c>postgresql_create_postgresql_data_container</c> operations, as <see cref="IHyperfluidClient.PostgresqlCreatePostgresqlDataContainer"/> exposes them; mock it in tests.</summary>
public interface IPostgresqlCreatePostgresqlDataContainerApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IPostgresqlCreatePostgresqlDataContainerApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Create a PostgreSQL data container, and wait for its catalog to be ready.
    /// </summary>
    /// <remarks>
    /// Deprecated: <c>POST /api/v1/data-docks/{data_dock_id}/catalogs</c> declares the
    /// same catalog without blocking.
    /// </remarks>
    /// <param name="createPostgresqlDataContainerRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    [Obsolete("Deprecated by the API.")]
    Task<DataContainerOverview> CreatePostgresqlDataContainerAsync(
        CreatePostgresqlDataContainerRequestBody createPostgresqlDataContainerRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>postgresql_create_postgresql_data_container</c> operations, returning the status and headers of the response with its body.</summary>
public interface IPostgresqlCreatePostgresqlDataContainerApiWithRawResponse
{
    /// <summary><see cref="IPostgresqlCreatePostgresqlDataContainerApi.CreatePostgresqlDataContainerAsync"/>, with the status and headers of the response.</summary>
    /// <param name="createPostgresqlDataContainerRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    [Obsolete("Deprecated by the API.")]
    Task<ApiResponse<DataContainerOverview>> CreatePostgresqlDataContainerAsync(
        CreatePostgresqlDataContainerRequestBody createPostgresqlDataContainerRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>postgresql_create_postgresql_data_container</c> operations. Get it from <see cref="HyperfluidClient.PostgresqlCreatePostgresqlDataContainer"/>.</summary>
public sealed partial class PostgresqlCreatePostgresqlDataContainerApi : IPostgresqlCreatePostgresqlDataContainerApi
{
    internal PostgresqlCreatePostgresqlDataContainerApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IPostgresqlCreatePostgresqlDataContainerApi.WithRawResponse"/>
    public PostgresqlCreatePostgresqlDataContainerApiWithRawResponse WithRawResponse { get; }

    IPostgresqlCreatePostgresqlDataContainerApiWithRawResponse IPostgresqlCreatePostgresqlDataContainerApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    [Obsolete("Deprecated by the API.")]
    public async Task<DataContainerOverview> CreatePostgresqlDataContainerAsync(
        CreatePostgresqlDataContainerRequestBody createPostgresqlDataContainerRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreatePostgresqlDataContainerAsync(
                createPostgresqlDataContainerRequestBody,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>postgresql_create_postgresql_data_container</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class PostgresqlCreatePostgresqlDataContainerApiWithRawResponse
    : IPostgresqlCreatePostgresqlDataContainerApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal PostgresqlCreatePostgresqlDataContainerApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    [Obsolete("Deprecated by the API.")]
    public Task<ApiResponse<DataContainerOverview>> CreatePostgresqlDataContainerAsync(
        CreatePostgresqlDataContainerRequestBody createPostgresqlDataContainerRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createPostgresqlDataContainerRequestBody);

        var request = new ApiRequest(
            HttpMethod.Post,
            "/api/v1/data-containers/postgresql",
            "postgresql_create_postgresql_data_container.create_postgresql_data_container"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            createPostgresqlDataContainerRequestBody,
            HyperfluidJsonContext.Default.CreatePostgresqlDataContainerRequestBody
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.DataContainerOverview,
            requestOptions,
            cancellationToken
        );
    }
}
