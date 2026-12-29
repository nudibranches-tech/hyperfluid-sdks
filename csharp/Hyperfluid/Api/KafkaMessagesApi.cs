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

/// <summary>The <c>kafka_messages</c> operations, as <see cref="IHyperfluidClient.KafkaMessages"/> exposes them; mock it in tests.</summary>
public interface IKafkaMessagesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IKafkaMessagesApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Reads records of a topic without joining a consumer group and without committing.
    /// </summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="topicName">The <c>topic_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="KafkaMessagesListKafkaServiceLiveTopicMessagesPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<KafkaMessagesListKafkaServiceLiveTopicMessagesPage, KafkaMessage> ListKafkaServiceLiveTopicMessagesAsync(
        Guid kafkaServiceId,
        string topicName,
        KafkaMessagesListKafkaServiceLiveTopicMessagesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Produces one test record to a topic.
    /// </summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="topicName">The <c>topic_name</c> path parameter.</param>
    /// <param name="produceKafkaMessageRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ApiException">413: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ProduceKafkaMessageResponse> CreateKafkaServiceLiveTopicMessageAsync(
        Guid kafkaServiceId,
        string topicName,
        ProduceKafkaMessageRequest produceKafkaMessageRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_messages</c> operations, returning the status and headers of the response with its body.</summary>
public interface IKafkaMessagesApiWithRawResponse
{
    /// <summary>The single request of a page of <see cref="IKafkaMessagesApi.ListKafkaServiceLiveTopicMessagesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="topicName">The <c>topic_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaMessagesPage>> ListKafkaServiceLiveTopicMessagesAsync(
        Guid kafkaServiceId,
        string topicName,
        KafkaMessagesListKafkaServiceLiveTopicMessagesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaMessagesApi.CreateKafkaServiceLiveTopicMessageAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="topicName">The <c>topic_name</c> path parameter.</param>
    /// <param name="produceKafkaMessageRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ProduceKafkaMessageResponse>> CreateKafkaServiceLiveTopicMessageAsync(
        Guid kafkaServiceId,
        string topicName,
        ProduceKafkaMessageRequest produceKafkaMessageRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_messages</c> operations. Get it from <see cref="HyperfluidClient.KafkaMessages"/>.</summary>
public sealed partial class KafkaMessagesApi : IKafkaMessagesApi
{
    internal KafkaMessagesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IKafkaMessagesApi.WithRawResponse"/>
    public KafkaMessagesApiWithRawResponse WithRawResponse { get; }

    IKafkaMessagesApiWithRawResponse IKafkaMessagesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public AsyncPager<
        KafkaMessagesListKafkaServiceLiveTopicMessagesPage,
        KafkaMessage
    > ListKafkaServiceLiveTopicMessagesAsync(
        Guid kafkaServiceId,
        string topicName,
        KafkaMessagesListKafkaServiceLiveTopicMessagesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(topicName);
        ArgumentNullException.ThrowIfNull(options);
        return Paging.Numbered<KafkaMessagesListKafkaServiceLiveTopicMessagesPage, KafkaMessagesPage, KafkaMessage>(
            options.Offset ?? 0,
            1,
            pages: false,
            (param, ct) =>
                WithRawResponse.ListKafkaServiceLiveTopicMessagesAsync(
                    kafkaServiceId,
                    topicName,
                    options with
                    {
                        Offset = (long)param,
                    },
                    requestOptions,
                    ct
                ),
            (body, items, next) => new(body, items, next),
            body => body.Messages,
            null,
            null,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public async Task<ProduceKafkaMessageResponse> CreateKafkaServiceLiveTopicMessageAsync(
        Guid kafkaServiceId,
        string topicName,
        ProduceKafkaMessageRequest produceKafkaMessageRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateKafkaServiceLiveTopicMessageAsync(
                kafkaServiceId,
                topicName,
                produceKafkaMessageRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>kafka_messages</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class KafkaMessagesApiWithRawResponse : IKafkaMessagesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal KafkaMessagesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaMessagesPage>> ListKafkaServiceLiveTopicMessagesAsync(
        Guid kafkaServiceId,
        string topicName,
        KafkaMessagesListKafkaServiceLiveTopicMessagesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(topicName);
        ArgumentNullException.ThrowIfNull(options);

        var kafkaServiceIdSegment = ApiRequest.EncodePathParam(
            "kafka_service_id",
            kafkaServiceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/live-topics/{Uri.EscapeDataString(topicName)}/messages",
            "kafka_messages.list_kafka_service_live_topic_messages"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("partition", options.Partition);
        request.AddQuery("from", options.From);
        request.AddQuery("offset", options.Offset);
        request.AddQuery("timestamp_ms", options.TimestampMs);
        request.AddQuery("limit", options.Limit);
        request.AddQuery("max_bytes", options.MaxBytes);
        request.AddQuery("decode", options.Decode);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaMessagesPage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ProduceKafkaMessageResponse>> CreateKafkaServiceLiveTopicMessageAsync(
        Guid kafkaServiceId,
        string topicName,
        ProduceKafkaMessageRequest produceKafkaMessageRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(topicName);
        ArgumentNullException.ThrowIfNull(produceKafkaMessageRequest);

        var kafkaServiceIdSegment = ApiRequest.EncodePathParam(
            "kafka_service_id",
            kafkaServiceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/live-topics/{Uri.EscapeDataString(topicName)}/messages",
            "kafka_messages.create_kafka_service_live_topic_message"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("413", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(produceKafkaMessageRequest, HyperfluidJsonContext.Default.ProduceKafkaMessageRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ProduceKafkaMessageResponse,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>A page of <see cref="KafkaMessagesApi.ListKafkaServiceLiveTopicMessagesAsync"/>: its <see cref="KafkaMessagesPage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class KafkaMessagesListKafkaServiceLiveTopicMessagesPage
    : Page<KafkaMessagesListKafkaServiceLiveTopicMessagesPage, KafkaMessagesPage, KafkaMessage>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public KafkaMessagesListKafkaServiceLiveTopicMessagesPage(
        KafkaMessagesPage body,
        IReadOnlyList<KafkaMessage> items,
        Func<CancellationToken, Task<KafkaMessagesListKafkaServiceLiveTopicMessagesPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="KafkaMessagesPage.Messages"/>
    public IReadOnlyList<KafkaMessage> Messages => Body.Messages;

    /// <inheritdoc cref="KafkaMessagesPage.NextOffsets"/>
    public IReadOnlyDictionary<string, long> NextOffsets => Body.NextOffsets;

    /// <inheritdoc cref="KafkaMessagesPage.Truncated"/>
    public bool Truncated => Body.Truncated;
}
