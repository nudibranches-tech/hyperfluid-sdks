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

/// <summary>The <c>kafka_topics.topics</c> operations, as <see cref="IKafkaTopicsApi.Topics"/> exposes them; mock it in tests.</summary>
public interface IKafkaTopicsTopicsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IKafkaTopicsTopicsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/kafka-services/{kafka_service_id}/topics</c>.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<KafkaHfTopicResponse>> ListAsync(
        Guid kafkaServiceId,
        KafkaTopicsTopicsListOptions? options = null,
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
    Task<KafkaHfTopicResponse> CreateAsync(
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
    Task<KafkaHfTopicResponse> RetrieveAsync(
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
    Task DeleteAsync(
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
    Task<KafkaHfTopicResponse> UpdateAsync(
        Guid kafkaServiceId,
        Guid topicId,
        UpdateKafkaHfTopicRequest updateKafkaHfTopicRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_topics.topics</c> operations, returning the status and headers of the response with its body.</summary>
public interface IKafkaTopicsTopicsApiWithRawResponse
{
    /// <summary><see cref="IKafkaTopicsTopicsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<KafkaHfTopicResponse>>> ListAsync(
        Guid kafkaServiceId,
        KafkaTopicsTopicsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaTopicsTopicsApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="createKafkaHfTopicRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaHfTopicResponse>> CreateAsync(
        Guid kafkaServiceId,
        CreateKafkaHfTopicRequest createKafkaHfTopicRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaTopicsTopicsApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="topicId">The <c>topic_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaHfTopicResponse>> RetrieveAsync(
        Guid kafkaServiceId,
        Guid topicId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaTopicsTopicsApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="topicId">The <c>topic_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid kafkaServiceId,
        Guid topicId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaTopicsTopicsApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="topicId">The <c>topic_id</c> path parameter.</param>
    /// <param name="updateKafkaHfTopicRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaHfTopicResponse>> UpdateAsync(
        Guid kafkaServiceId,
        Guid topicId,
        UpdateKafkaHfTopicRequest updateKafkaHfTopicRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_topics.topics</c> operations. Get it from <see cref="KafkaTopicsApi.Topics"/>.</summary>
public sealed partial class KafkaTopicsTopicsApi : IKafkaTopicsTopicsApi
{
    internal KafkaTopicsTopicsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IKafkaTopicsTopicsApi.WithRawResponse"/>
    public KafkaTopicsTopicsApiWithRawResponse WithRawResponse { get; }

    IKafkaTopicsTopicsApiWithRawResponse IKafkaTopicsTopicsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<KafkaHfTopicResponse>> ListAsync(
        Guid kafkaServiceId,
        KafkaTopicsTopicsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(kafkaServiceId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<KafkaHfTopicResponse> CreateAsync(
        Guid kafkaServiceId,
        CreateKafkaHfTopicRequest createKafkaHfTopicRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(kafkaServiceId, createKafkaHfTopicRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<KafkaHfTopicResponse> RetrieveAsync(
        Guid kafkaServiceId,
        Guid topicId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(kafkaServiceId, topicId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid kafkaServiceId,
        Guid topicId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(kafkaServiceId, topicId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<KafkaHfTopicResponse> UpdateAsync(
        Guid kafkaServiceId,
        Guid topicId,
        UpdateKafkaHfTopicRequest updateKafkaHfTopicRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(kafkaServiceId, topicId, updateKafkaHfTopicRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>kafka_topics.topics</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class KafkaTopicsTopicsApiWithRawResponse : IKafkaTopicsTopicsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal KafkaTopicsTopicsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<KafkaHfTopicResponse>>> ListAsync(
        Guid kafkaServiceId,
        KafkaTopicsTopicsListOptions? options = null,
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
            "kafka_topics_topics.list"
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
    public Task<ApiResponse<KafkaHfTopicResponse>> CreateAsync(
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
            "kafka_topics_topics.create"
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
    public Task<ApiResponse<KafkaHfTopicResponse>> RetrieveAsync(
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
            "kafka_topics_topics.retrieve"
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
    public Task<ApiResponse> DeleteAsync(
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
            "kafka_topics_topics.delete"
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
    public Task<ApiResponse<KafkaHfTopicResponse>> UpdateAsync(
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
            "kafka_topics_topics.update"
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
