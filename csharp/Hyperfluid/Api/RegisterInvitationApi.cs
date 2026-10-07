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

/// <summary>The <c>register_invitation</c> operations, as <see cref="IHyperfluidClient.RegisterInvitation"/> exposes them; mock it in tests.</summary>
public interface IRegisterInvitationApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IRegisterInvitationApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/invitations/{token}/register</c>.</summary>
    /// <param name="token">The <c>token</c> path parameter.</param>
    /// <param name="registerInvitationRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task RegisterInvitationAsync(
        string token,
        RegisterInvitationRequest registerInvitationRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>register_invitation</c> operations, returning the status and headers of the response with its body.</summary>
public interface IRegisterInvitationApiWithRawResponse
{
    /// <summary><see cref="IRegisterInvitationApi.RegisterInvitationAsync"/>, with the status and headers of the response.</summary>
    /// <param name="token">The <c>token</c> path parameter.</param>
    /// <param name="registerInvitationRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> RegisterInvitationAsync(
        string token,
        RegisterInvitationRequest registerInvitationRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>register_invitation</c> operations. Get it from <see cref="HyperfluidClient.RegisterInvitation"/>.</summary>
public sealed partial class RegisterInvitationApi : IRegisterInvitationApi
{
    internal RegisterInvitationApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IRegisterInvitationApi.WithRawResponse"/>
    public RegisterInvitationApiWithRawResponse WithRawResponse { get; }

    IRegisterInvitationApiWithRawResponse IRegisterInvitationApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public Task RegisterInvitationAsync(
        string token,
        RegisterInvitationRequest registerInvitationRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.RegisterInvitationAsync(token, registerInvitationRequest, requestOptions, cancellationToken);
}

/// <summary>The <c>register_invitation</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class RegisterInvitationApiWithRawResponse : IRegisterInvitationApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal RegisterInvitationApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse> RegisterInvitationAsync(
        string token,
        RegisterInvitationRequest registerInvitationRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(token);
        ArgumentNullException.ThrowIfNull(registerInvitationRequest);

        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/invitations/{Uri.EscapeDataString(token)}/register",
            "register_invitation.register_invitation"
        );
        request.Security = [];
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(registerInvitationRequest, HyperfluidJsonContext.Default.RegisterInvitationRequest);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
