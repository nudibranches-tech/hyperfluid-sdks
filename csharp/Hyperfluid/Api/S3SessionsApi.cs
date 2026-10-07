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

/// <summary>The <c>s3_sessions</c> operations, as <see cref="IHyperfluidClient.S3Sessions"/> exposes them; mock it in tests.</summary>
public interface IS3SessionsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IS3SessionsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/harbors/{harbor_id}/s3-sessions</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<S3SessionCredentials> CreateAsync(
        Guid harborId,
        S3SessionsCreateOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>s3_sessions</c> operations, returning the status and headers of the response with its body.</summary>
public interface IS3SessionsApiWithRawResponse
{
    /// <summary><see cref="IS3SessionsApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<S3SessionCredentials>> CreateAsync(
        Guid harborId,
        S3SessionsCreateOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>s3_sessions</c> operations. Get it from <see cref="HyperfluidClient.S3Sessions"/>.</summary>
public sealed partial class S3SessionsApi : IS3SessionsApi
{
    internal S3SessionsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IS3SessionsApi.WithRawResponse"/>
    public S3SessionsApiWithRawResponse WithRawResponse { get; }

    IS3SessionsApiWithRawResponse IS3SessionsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<S3SessionCredentials> CreateAsync(
        Guid harborId,
        S3SessionsCreateOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(harborId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>s3_sessions</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class S3SessionsApiWithRawResponse : IS3SessionsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal S3SessionsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<S3SessionCredentials>> CreateAsync(
        Guid harborId,
        S3SessionsCreateOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/harbors/{harborIdSegment}/s3-sessions",
            "s3_sessions.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("zone_id", options?.ZoneId);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.S3SessionCredentials,
            requestOptions,
            cancellationToken
        );
    }
}
