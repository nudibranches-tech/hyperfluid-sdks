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

    /// <summary>Calls <c>GET /api/v1/kafka-services/{kafka_service_id}/topics</c>.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<KafkaHfTopicResponse>> ListKafkaServiceTopicsAsync(
        Guid kafkaServiceId,
        KafkaTopicsListKafkaServiceTopicsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/kafka-services/{kafka_service_id}/topics</c>.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="createKafkaHfTopicRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaHfTopicResponse> CreateKafkaServiceTopicAsync(
        Guid kafkaServiceId,
        CreateKafkaHfTopicRequest createKafkaHfTopicRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}</c>.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="topicId">The <c>topic_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaHfTopicResponse> RetrieveKafkaServiceTopicAsync(
        Guid kafkaServiceId,
        Guid topicId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}</c>.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="topicId">The <c>topic_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteKafkaServiceTopicAsync(
        Guid kafkaServiceId,
        Guid topicId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}</c>.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="topicId">The <c>topic_id</c> path parameter.</param>
    /// <param name="updateKafkaHfTopicRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaHfTopicResponse> UpdateKafkaServiceTopicAsync(
        Guid kafkaServiceId,
        Guid topicId,
        UpdateKafkaHfTopicRequest updateKafkaHfTopicRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_topics</c> operations, returning the status and headers of the response with its body.</summary>
public interface IKafkaTopicsApiWithRawResponse
{
    /// <summary><see cref="IKafkaTopicsApi.ListKafkaServiceTopicsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<KafkaHfTopicResponse>>> ListKafkaServiceTopicsAsync(
        Guid kafkaServiceId,
        KafkaTopicsListKafkaServiceTopicsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaTopicsApi.CreateKafkaServiceTopicAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="createKafkaHfTopicRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaHfTopicResponse>> CreateKafkaServiceTopicAsync(
        Guid kafkaServiceId,
        CreateKafkaHfTopicRequest createKafkaHfTopicRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaTopicsApi.RetrieveKafkaServiceTopicAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="topicId">The <c>topic_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaHfTopicResponse>> RetrieveKafkaServiceTopicAsync(
        Guid kafkaServiceId,
        Guid topicId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaTopicsApi.DeleteKafkaServiceTopicAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="topicId">The <c>topic_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteKafkaServiceTopicAsync(
        Guid kafkaServiceId,
        Guid topicId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaTopicsApi.UpdateKafkaServiceTopicAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="topicId">The <c>topic_id</c> path parameter.</param>
    /// <param name="updateKafkaHfTopicRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaHfTopicResponse>> UpdateKafkaServiceTopicAsync(
        Guid kafkaServiceId,
        Guid topicId,
        UpdateKafkaHfTopicRequest updateKafkaHfTopicRequest,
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
    }

    /// <inheritdoc cref="IKafkaTopicsApi.WithRawResponse"/>
    public KafkaTopicsApiWithRawResponse WithRawResponse { get; }

    IKafkaTopicsApiWithRawResponse IKafkaTopicsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<KafkaHfTopicResponse>> ListKafkaServiceTopicsAsync(
        Guid kafkaServiceId,
        KafkaTopicsListKafkaServiceTopicsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListKafkaServiceTopicsAsync(kafkaServiceId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<KafkaHfTopicResponse> CreateKafkaServiceTopicAsync(
        Guid kafkaServiceId,
        CreateKafkaHfTopicRequest createKafkaHfTopicRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateKafkaServiceTopicAsync(kafkaServiceId, createKafkaHfTopicRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<KafkaHfTopicResponse> RetrieveKafkaServiceTopicAsync(
        Guid kafkaServiceId,
        Guid topicId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveKafkaServiceTopicAsync(kafkaServiceId, topicId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteKafkaServiceTopicAsync(
        Guid kafkaServiceId,
        Guid topicId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteKafkaServiceTopicAsync(kafkaServiceId, topicId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<KafkaHfTopicResponse> UpdateKafkaServiceTopicAsync(
        Guid kafkaServiceId,
        Guid topicId,
        UpdateKafkaHfTopicRequest updateKafkaHfTopicRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateKafkaServiceTopicAsync(
                kafkaServiceId,
                topicId,
                updateKafkaHfTopicRequest,
                requestOptions,
                cancellationToken
            )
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
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<KafkaHfTopicResponse>>> ListKafkaServiceTopicsAsync(
        Guid kafkaServiceId,
        KafkaTopicsListKafkaServiceTopicsOptions? options = null,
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
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/topics",
            "kafka_topics.list_kafka_service_topics"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("offset", options?.Offset);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListKafkaHfTopicResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaHfTopicResponse>> CreateKafkaServiceTopicAsync(
        Guid kafkaServiceId,
        CreateKafkaHfTopicRequest createKafkaHfTopicRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createKafkaHfTopicRequest);

        var kafkaServiceIdSegment = ApiRequest.EncodePathParam(
            "kafka_service_id",
            kafkaServiceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/topics",
            "kafka_topics.create_kafka_service_topic"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createKafkaHfTopicRequest, HyperfluidJsonContext.Default.CreateKafkaHfTopicRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaHfTopicResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaHfTopicResponse>> RetrieveKafkaServiceTopicAsync(
        Guid kafkaServiceId,
        Guid topicId,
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
        var topicIdSegment = ApiRequest.EncodePathParam(
            "topic_id",
            topicId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/topics/{topicIdSegment}",
            "kafka_topics.retrieve_kafka_service_topic"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaHfTopicResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteKafkaServiceTopicAsync(
        Guid kafkaServiceId,
        Guid topicId,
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
        var topicIdSegment = ApiRequest.EncodePathParam(
            "topic_id",
            topicId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/topics/{topicIdSegment}",
            "kafka_topics.delete_kafka_service_topic"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaHfTopicResponse>> UpdateKafkaServiceTopicAsync(
        Guid kafkaServiceId,
        Guid topicId,
        UpdateKafkaHfTopicRequest updateKafkaHfTopicRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateKafkaHfTopicRequest);

        var kafkaServiceIdSegment = ApiRequest.EncodePathParam(
            "kafka_service_id",
            kafkaServiceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var topicIdSegment = ApiRequest.EncodePathParam(
            "topic_id",
            topicId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/topics/{topicIdSegment}",
            "kafka_topics.update_kafka_service_topic"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(updateKafkaHfTopicRequest, HyperfluidJsonContext.Default.UpdateKafkaHfTopicRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaHfTopicResponse,
            requestOptions,
            cancellationToken
        );
    }
}
