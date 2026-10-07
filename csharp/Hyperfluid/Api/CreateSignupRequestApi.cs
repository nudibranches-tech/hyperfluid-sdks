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

/// <summary>The <c>create_signup_request</c> operations, as <see cref="IHyperfluidClient.CreateSignupRequest"/> exposes them; mock it in tests.</summary>
public interface ICreateSignupRequestApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ICreateSignupRequestApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Submit a public trial-signup request (ADR-0026 signup-v1). Sends a 6-digit
    /// email verification code; the id returned here is used by
    /// <c>/signup-requests/{id}/verify</c>.
    /// </summary>
    /// <param name="createSignupRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CreateSignupRequestResponse> CreateSignupRequestAsync(
        CreateSignupRequestBody createSignupRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>create_signup_request</c> operations, returning the status and headers of the response with its body.</summary>
public interface ICreateSignupRequestApiWithRawResponse
{
    /// <summary><see cref="ICreateSignupRequestApi.CreateSignupRequestAsync"/>, with the status and headers of the response.</summary>
    /// <param name="createSignupRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CreateSignupRequestResponse>> CreateSignupRequestAsync(
        CreateSignupRequestBody createSignupRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>create_signup_request</c> operations. Get it from <see cref="HyperfluidClient.CreateSignupRequest"/>.</summary>
public sealed partial class CreateSignupRequestApi : ICreateSignupRequestApi
{
    internal CreateSignupRequestApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ICreateSignupRequestApi.WithRawResponse"/>
    public CreateSignupRequestApiWithRawResponse WithRawResponse { get; }

    ICreateSignupRequestApiWithRawResponse ICreateSignupRequestApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<CreateSignupRequestResponse> CreateSignupRequestAsync(
        CreateSignupRequestBody createSignupRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateSignupRequestAsync(createSignupRequestBody, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>create_signup_request</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class CreateSignupRequestApiWithRawResponse : ICreateSignupRequestApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal CreateSignupRequestApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CreateSignupRequestResponse>> CreateSignupRequestAsync(
        CreateSignupRequestBody createSignupRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createSignupRequestBody);

        var request = new ApiRequest(
            HttpMethod.Post,
            "/api/v1/signup-requests",
            "create_signup_request.create_signup_request"
        );
        request.Security = [];
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createSignupRequestBody, HyperfluidJsonContext.Default.CreateSignupRequestBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CreateSignupRequestResponse,
            requestOptions,
            cancellationToken
        );
    }
}
