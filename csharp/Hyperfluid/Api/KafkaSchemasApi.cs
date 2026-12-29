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

/// <summary>The <c>kafka_schemas</c> operations, as <see cref="IHyperfluidClient.KafkaSchemas"/> exposes them; mock it in tests.</summary>
public interface IKafkaSchemasApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IKafkaSchemasApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>schemas</c> operations.</summary>
    IKafkaSchemasSchemasApi Schemas { get; }

    /// <summary>Calls <c>GET /api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/schemas</c>.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="topicName">The <c>topic_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaTopicSchemasResponse> ListKafkaServiceLiveTopicSchemasAsync(
        Guid kafkaServiceId,
        string topicName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_schemas</c> operations, returning the status and headers of the response with its body.</summary>
public interface IKafkaSchemasApiWithRawResponse
{
    /// <summary>The <c>schemas</c> operations, returning the status and headers of the response with its body.</summary>
    IKafkaSchemasSchemasApiWithRawResponse Schemas { get; }

    /// <summary><see cref="IKafkaSchemasApi.ListKafkaServiceLiveTopicSchemasAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="topicName">The <c>topic_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaTopicSchemasResponse>> ListKafkaServiceLiveTopicSchemasAsync(
        Guid kafkaServiceId,
        string topicName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_schemas</c> operations. Get it from <see cref="HyperfluidClient.KafkaSchemas"/>.</summary>
public sealed partial class KafkaSchemasApi : IKafkaSchemasApi
{
    internal KafkaSchemasApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Schemas = new(transport);
    }

    /// <inheritdoc cref="IKafkaSchemasApi.WithRawResponse"/>
    public KafkaSchemasApiWithRawResponse WithRawResponse { get; }

    IKafkaSchemasApiWithRawResponse IKafkaSchemasApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IKafkaSchemasApi.Schemas"/>
    public KafkaSchemasSchemasApi Schemas { get; }

    IKafkaSchemasSchemasApi IKafkaSchemasApi.Schemas => Schemas;

    /// <inheritdoc/>
    public async Task<KafkaTopicSchemasResponse> ListKafkaServiceLiveTopicSchemasAsync(
        Guid kafkaServiceId,
        string topicName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListKafkaServiceLiveTopicSchemasAsync(kafkaServiceId, topicName, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>kafka_schemas</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class KafkaSchemasApiWithRawResponse : IKafkaSchemasApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal KafkaSchemasApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Schemas = new(transport);
    }

    /// <inheritdoc cref="IKafkaSchemasApiWithRawResponse.Schemas"/>
    public KafkaSchemasSchemasApiWithRawResponse Schemas { get; }

    IKafkaSchemasSchemasApiWithRawResponse IKafkaSchemasApiWithRawResponse.Schemas => Schemas;

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaTopicSchemasResponse>> ListKafkaServiceLiveTopicSchemasAsync(
        Guid kafkaServiceId,
        string topicName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(topicName);

        var kafkaServiceIdSegment = ApiRequest.EncodePathParam(
            "kafka_service_id",
            kafkaServiceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/live-topics/{Uri.EscapeDataString(topicName)}/schemas",
            "kafka_schemas.list_kafka_service_live_topic_schemas"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaTopicSchemasResponse,
            requestOptions,
            cancellationToken
        );
    }
}
