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

/// <summary>The <c>kafka_topics</c> operations, as <see cref="IHyperfluidClient.KafkaTopics"/> exposes them; mock it in tests.</summary>
public interface IKafkaTopicsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IKafkaTopicsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>live_topics</c> operations.</summary>
    IKafkaTopicsLiveTopicsApi LiveTopics { get; }

    /// <summary>The <c>topics</c> operations.</summary>
    IKafkaTopicsTopicsApi Topics { get; }

    /// <summary>
    /// The cluster as the broker reports it. A broker that is stopped or sleeping answers 200 with
    /// <c>reachability</c> set and the console's own counts.
    /// </summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaBrokerOverview> RetrieveKafkaServiceBrokerAsync(
        Guid kafkaServiceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_topics</c> operations, returning the status and headers of the response with its body.</summary>
public interface IKafkaTopicsApiWithRawResponse
{
    /// <summary>The <c>live_topics</c> operations, returning the status and headers of the response with its body.</summary>
    IKafkaTopicsLiveTopicsApiWithRawResponse LiveTopics { get; }

    /// <summary>The <c>topics</c> operations, returning the status and headers of the response with its body.</summary>
    IKafkaTopicsTopicsApiWithRawResponse Topics { get; }

    /// <summary><see cref="IKafkaTopicsApi.RetrieveKafkaServiceBrokerAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaBrokerOverview>> RetrieveKafkaServiceBrokerAsync(
        Guid kafkaServiceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_topics</c> operations. Get it from <see cref="HyperfluidClient.KafkaTopics"/>.</summary>
public sealed partial class KafkaTopicsApi : IKafkaTopicsApi
{
    internal KafkaTopicsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        LiveTopics = new(transport);
        Topics = new(transport);
    }

    /// <inheritdoc cref="IKafkaTopicsApi.WithRawResponse"/>
    public KafkaTopicsApiWithRawResponse WithRawResponse { get; }

    IKafkaTopicsApiWithRawResponse IKafkaTopicsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IKafkaTopicsApi.LiveTopics"/>
    public KafkaTopicsLiveTopicsApi LiveTopics { get; }

    IKafkaTopicsLiveTopicsApi IKafkaTopicsApi.LiveTopics => LiveTopics;

    /// <inheritdoc cref="IKafkaTopicsApi.Topics"/>
    public KafkaTopicsTopicsApi Topics { get; }

    IKafkaTopicsTopicsApi IKafkaTopicsApi.Topics => Topics;

    /// <inheritdoc/>
    public async Task<KafkaBrokerOverview> RetrieveKafkaServiceBrokerAsync(
        Guid kafkaServiceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveKafkaServiceBrokerAsync(kafkaServiceId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>kafka_topics</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class KafkaTopicsApiWithRawResponse : IKafkaTopicsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal KafkaTopicsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        LiveTopics = new(transport);
        Topics = new(transport);
    }

    /// <inheritdoc cref="IKafkaTopicsApiWithRawResponse.LiveTopics"/>
    public KafkaTopicsLiveTopicsApiWithRawResponse LiveTopics { get; }

    IKafkaTopicsLiveTopicsApiWithRawResponse IKafkaTopicsApiWithRawResponse.LiveTopics => LiveTopics;

    /// <inheritdoc cref="IKafkaTopicsApiWithRawResponse.Topics"/>
    public KafkaTopicsTopicsApiWithRawResponse Topics { get; }

    IKafkaTopicsTopicsApiWithRawResponse IKafkaTopicsApiWithRawResponse.Topics => Topics;

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaBrokerOverview>> RetrieveKafkaServiceBrokerAsync(
        Guid kafkaServiceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var kafkaServiceIdSegment = ApiRequest.EncodePathParam(
            "kafka_service_id",
            kafkaServiceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/broker",
            "kafka_topics.retrieve_kafka_service_broker"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaBrokerOverview,
            requestOptions,
            cancellationToken
        );
    }
}
