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

/// <summary>The <c>kafka_schemas.schemas.subjects</c> operations, as <see cref="IKafkaSchemasSchemasApi.Subjects"/> exposes them; mock it in tests.</summary>
public interface IKafkaSchemasSchemasSubjectsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IKafkaSchemasSchemasSubjectsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects</c>.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaSchemaSubjectsResponse> ListAsync(
        Guid kafkaServiceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PUT /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility</c>.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="subject">The <c>subject</c> path parameter.</param>
    /// <param name="setKafkaSchemaCompatibilityRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaSchemaCompatibilityResponse> UpdateCompatibilityAsync(
        Guid kafkaServiceId,
        string subject,
        SetKafkaSchemaCompatibilityRequest setKafkaSchemaCompatibilityRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility-check</c>.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="subject">The <c>subject</c> path parameter.</param>
    /// <param name="checkKafkaSchemaCompatibilityRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaSchemaCompatibilityCheckResponse> CheckKafkaCompatibilityAsync(
        Guid kafkaServiceId,
        string subject,
        CheckKafkaSchemaCompatibilityRequest checkKafkaSchemaCompatibilityRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions</c>.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="subject">The <c>subject</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaSchemaVersionsResponse> ListVersionsAsync(
        Guid kafkaServiceId,
        string subject,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions</c>.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="subject">The <c>subject</c> path parameter.</param>
    /// <param name="registerKafkaSchemaRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<RegisterKafkaSchemaResponse> CreateVersionAsync(
        Guid kafkaServiceId,
        string subject,
        RegisterKafkaSchemaRequest registerKafkaSchemaRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions/{version}</c>.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="subject">The <c>subject</c> path parameter.</param>
    /// <param name="version">The <c>version</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaSchemaResponse> RetrieveVersionAsync(
        Guid kafkaServiceId,
        string subject,
        string version,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_schemas.schemas.subjects</c> operations, returning the status and headers of the response with its body.</summary>
public interface IKafkaSchemasSchemasSubjectsApiWithRawResponse
{
    /// <summary><see cref="IKafkaSchemasSchemasSubjectsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaSchemaSubjectsResponse>> ListAsync(
        Guid kafkaServiceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaSchemasSchemasSubjectsApi.UpdateCompatibilityAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="subject">The <c>subject</c> path parameter.</param>
    /// <param name="setKafkaSchemaCompatibilityRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaSchemaCompatibilityResponse>> UpdateCompatibilityAsync(
        Guid kafkaServiceId,
        string subject,
        SetKafkaSchemaCompatibilityRequest setKafkaSchemaCompatibilityRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaSchemasSchemasSubjectsApi.CheckKafkaCompatibilityAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="subject">The <c>subject</c> path parameter.</param>
    /// <param name="checkKafkaSchemaCompatibilityRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaSchemaCompatibilityCheckResponse>> CheckKafkaCompatibilityAsync(
        Guid kafkaServiceId,
        string subject,
        CheckKafkaSchemaCompatibilityRequest checkKafkaSchemaCompatibilityRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaSchemasSchemasSubjectsApi.ListVersionsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="subject">The <c>subject</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaSchemaVersionsResponse>> ListVersionsAsync(
        Guid kafkaServiceId,
        string subject,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaSchemasSchemasSubjectsApi.CreateVersionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="subject">The <c>subject</c> path parameter.</param>
    /// <param name="registerKafkaSchemaRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<RegisterKafkaSchemaResponse>> CreateVersionAsync(
        Guid kafkaServiceId,
        string subject,
        RegisterKafkaSchemaRequest registerKafkaSchemaRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaSchemasSchemasSubjectsApi.RetrieveVersionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="subject">The <c>subject</c> path parameter.</param>
    /// <param name="version">The <c>version</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaSchemaResponse>> RetrieveVersionAsync(
        Guid kafkaServiceId,
        string subject,
        string version,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_schemas.schemas.subjects</c> operations. Get it from <see cref="KafkaSchemasSchemasApi.Subjects"/>.</summary>
public sealed partial class KafkaSchemasSchemasSubjectsApi : IKafkaSchemasSchemasSubjectsApi
{
    internal KafkaSchemasSchemasSubjectsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IKafkaSchemasSchemasSubjectsApi.WithRawResponse"/>
    public KafkaSchemasSchemasSubjectsApiWithRawResponse WithRawResponse { get; }

    IKafkaSchemasSchemasSubjectsApiWithRawResponse IKafkaSchemasSchemasSubjectsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<KafkaSchemaSubjectsResponse> ListAsync(
        Guid kafkaServiceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(kafkaServiceId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<KafkaSchemaCompatibilityResponse> UpdateCompatibilityAsync(
        Guid kafkaServiceId,
        string subject,
        SetKafkaSchemaCompatibilityRequest setKafkaSchemaCompatibilityRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateCompatibilityAsync(
                kafkaServiceId,
                subject,
                setKafkaSchemaCompatibilityRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<KafkaSchemaCompatibilityCheckResponse> CheckKafkaCompatibilityAsync(
        Guid kafkaServiceId,
        string subject,
        CheckKafkaSchemaCompatibilityRequest checkKafkaSchemaCompatibilityRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CheckKafkaCompatibilityAsync(
                kafkaServiceId,
                subject,
                checkKafkaSchemaCompatibilityRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<KafkaSchemaVersionsResponse> ListVersionsAsync(
        Guid kafkaServiceId,
        string subject,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListVersionsAsync(kafkaServiceId, subject, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<RegisterKafkaSchemaResponse> CreateVersionAsync(
        Guid kafkaServiceId,
        string subject,
        RegisterKafkaSchemaRequest registerKafkaSchemaRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateVersionAsync(kafkaServiceId, subject, registerKafkaSchemaRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<KafkaSchemaResponse> RetrieveVersionAsync(
        Guid kafkaServiceId,
        string subject,
        string version,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveVersionAsync(kafkaServiceId, subject, version, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>kafka_schemas.schemas.subjects</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class KafkaSchemasSchemasSubjectsApiWithRawResponse : IKafkaSchemasSchemasSubjectsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal KafkaSchemasSchemasSubjectsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaSchemaSubjectsResponse>> ListAsync(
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
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/schemas/subjects",
            "kafka_schemas_schemas_subjects.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaSchemaSubjectsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaSchemaCompatibilityResponse>> UpdateCompatibilityAsync(
        Guid kafkaServiceId,
        string subject,
        SetKafkaSchemaCompatibilityRequest setKafkaSchemaCompatibilityRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(subject);
        ArgumentNullException.ThrowIfNull(setKafkaSchemaCompatibilityRequest);

        var kafkaServiceIdSegment = ApiRequest.EncodePathParam(
            "kafka_service_id",
            kafkaServiceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/schemas/subjects/{Uri.EscapeDataString(subject)}/compatibility",
            "kafka_schemas_schemas_subjects.update_compatibility"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            setKafkaSchemaCompatibilityRequest,
            HyperfluidJsonContext.Default.SetKafkaSchemaCompatibilityRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaSchemaCompatibilityResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaSchemaCompatibilityCheckResponse>> CheckKafkaCompatibilityAsync(
        Guid kafkaServiceId,
        string subject,
        CheckKafkaSchemaCompatibilityRequest checkKafkaSchemaCompatibilityRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(subject);
        ArgumentNullException.ThrowIfNull(checkKafkaSchemaCompatibilityRequest);

        var kafkaServiceIdSegment = ApiRequest.EncodePathParam(
            "kafka_service_id",
            kafkaServiceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/schemas/subjects/{Uri.EscapeDataString(subject)}/compatibility-check",
            "kafka_schemas_schemas_subjects.check_kafka_compatibility"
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
        request.SetJsonBody(
            checkKafkaSchemaCompatibilityRequest,
            HyperfluidJsonContext.Default.CheckKafkaSchemaCompatibilityRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaSchemaCompatibilityCheckResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaSchemaVersionsResponse>> ListVersionsAsync(
        Guid kafkaServiceId,
        string subject,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(subject);

        var kafkaServiceIdSegment = ApiRequest.EncodePathParam(
            "kafka_service_id",
            kafkaServiceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/schemas/subjects/{Uri.EscapeDataString(subject)}/versions",
            "kafka_schemas_schemas_subjects.list_versions"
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
            HyperfluidJsonContext.Default.KafkaSchemaVersionsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<RegisterKafkaSchemaResponse>> CreateVersionAsync(
        Guid kafkaServiceId,
        string subject,
        RegisterKafkaSchemaRequest registerKafkaSchemaRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(subject);
        ArgumentNullException.ThrowIfNull(registerKafkaSchemaRequest);

        var kafkaServiceIdSegment = ApiRequest.EncodePathParam(
            "kafka_service_id",
            kafkaServiceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/schemas/subjects/{Uri.EscapeDataString(subject)}/versions",
            "kafka_schemas_schemas_subjects.create_version"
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
        request.SetJsonBody(registerKafkaSchemaRequest, HyperfluidJsonContext.Default.RegisterKafkaSchemaRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.RegisterKafkaSchemaResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaSchemaResponse>> RetrieveVersionAsync(
        Guid kafkaServiceId,
        string subject,
        string version,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(subject);
        ArgumentException.ThrowIfNullOrEmpty(version);

        var kafkaServiceIdSegment = ApiRequest.EncodePathParam(
            "kafka_service_id",
            kafkaServiceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/schemas/subjects/{Uri.EscapeDataString(subject)}/versions/{Uri.EscapeDataString(version)}",
            "kafka_schemas_schemas_subjects.retrieve_version"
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
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaSchemaResponse,
            requestOptions,
            cancellationToken
        );
    }
}
