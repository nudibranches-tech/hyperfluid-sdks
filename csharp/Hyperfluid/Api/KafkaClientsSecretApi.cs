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

/// <summary>The <c>kafka_clients.secret</c> operations, as <see cref="IKafkaClientsApi.Secret"/> exposes them; mock it in tests.</summary>
public interface IKafkaClientsSecretApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IKafkaClientsSecretApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/kafka-clients/{client_id}/secret/reveal</c>.</summary>
    /// <param name="clientId">The <c>client_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ApiException">410: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaHfClientSecretResponse> RevealAsync(
        Guid clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/kafka-clients/{client_id}/secret/rotate</c>.</summary>
    /// <param name="clientId">The <c>client_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task RotateAsync(
        Guid clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_clients.secret</c> operations, returning the status and headers of the response with its body.</summary>
public interface IKafkaClientsSecretApiWithRawResponse
{
    /// <summary><see cref="IKafkaClientsSecretApi.RevealAsync"/>, with the status and headers of the response.</summary>
    /// <param name="clientId">The <c>client_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaHfClientSecretResponse>> RevealAsync(
        Guid clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaClientsSecretApi.RotateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="clientId">The <c>client_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> RotateAsync(
        Guid clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_clients.secret</c> operations. Get it from <see cref="KafkaClientsApi.Secret"/>.</summary>
public sealed partial class KafkaClientsSecretApi : IKafkaClientsSecretApi
{
    internal KafkaClientsSecretApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IKafkaClientsSecretApi.WithRawResponse"/>
    public KafkaClientsSecretApiWithRawResponse WithRawResponse { get; }

    IKafkaClientsSecretApiWithRawResponse IKafkaClientsSecretApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<KafkaHfClientSecretResponse> RevealAsync(
        Guid clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RevealAsync(clientId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task RotateAsync(
        Guid clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.RotateAsync(clientId, requestOptions, cancellationToken);
}

/// <summary>The <c>kafka_clients.secret</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class KafkaClientsSecretApiWithRawResponse : IKafkaClientsSecretApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal KafkaClientsSecretApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaHfClientSecretResponse>> RevealAsync(
        Guid clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var clientIdSegment = ApiRequest.EncodePathParam(
            "client_id",
            clientId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/kafka-clients/{clientIdSegment}/secret/reveal",
            "kafka_clients_secret.reveal"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("410", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaHfClientSecretResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> RotateAsync(
        Guid clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var clientIdSegment = ApiRequest.EncodePathParam(
            "client_id",
            clientId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/kafka-clients/{clientIdSegment}/secret/rotate",
            "kafka_clients_secret.rotate"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
