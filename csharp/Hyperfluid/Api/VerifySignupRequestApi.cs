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

/// <summary>The <c>verify_signup_request</c> operations, as <see cref="IHyperfluidClient.VerifySignupRequest"/> exposes them; mock it in tests.</summary>
public interface IVerifySignupRequestApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IVerifySignupRequestApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Redeem the emailed 6-digit code. Errors are deliberately generic 4xx
    /// messages (invalid/expired code) — never confirming or denying whether a
    /// given id/email exists beyond what the caller already knows (they hold the
    /// id returned by the create call).
    /// </summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="verifySignupRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task VerifySignupRequestAsync(
        Guid id,
        VerifySignupRequestBody verifySignupRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>verify_signup_request</c> operations, returning the status and headers of the response with its body.</summary>
public interface IVerifySignupRequestApiWithRawResponse
{
    /// <summary><see cref="IVerifySignupRequestApi.VerifySignupRequestAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="verifySignupRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> VerifySignupRequestAsync(
        Guid id,
        VerifySignupRequestBody verifySignupRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>verify_signup_request</c> operations. Get it from <see cref="HyperfluidClient.VerifySignupRequest"/>.</summary>
public sealed partial class VerifySignupRequestApi : IVerifySignupRequestApi
{
    internal VerifySignupRequestApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IVerifySignupRequestApi.WithRawResponse"/>
    public VerifySignupRequestApiWithRawResponse WithRawResponse { get; }

    IVerifySignupRequestApiWithRawResponse IVerifySignupRequestApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public Task VerifySignupRequestAsync(
        Guid id,
        VerifySignupRequestBody verifySignupRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.VerifySignupRequestAsync(id, verifySignupRequestBody, requestOptions, cancellationToken);
}

/// <summary>The <c>verify_signup_request</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class VerifySignupRequestApiWithRawResponse : IVerifySignupRequestApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal VerifySignupRequestApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse> VerifySignupRequestAsync(
        Guid id,
        VerifySignupRequestBody verifySignupRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(verifySignupRequestBody);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/signup-requests/{idSegment}/verify",
            "verify_signup_request.verify_signup_request"
        );
        request.Security = [];
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(verifySignupRequestBody, HyperfluidJsonContext.Default.VerifySignupRequestBody);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
