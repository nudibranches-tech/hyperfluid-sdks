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

/// <summary>The <c>accept_invitation</c> operations, as <see cref="IHyperfluidClient.AcceptInvitation"/> exposes them; mock it in tests.</summary>
public interface IAcceptInvitationApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAcceptInvitationApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/invitations/{token}/accept</c>.</summary>
    /// <param name="token">The <c>token</c> path parameter.</param>
    /// <param name="acceptInvitationBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task AcceptInvitationAsync(
        string token,
        AcceptInvitationBody? acceptInvitationBody = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>accept_invitation</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAcceptInvitationApiWithRawResponse
{
    /// <summary><see cref="IAcceptInvitationApi.AcceptInvitationAsync"/>, with the status and headers of the response.</summary>
    /// <param name="token">The <c>token</c> path parameter.</param>
    /// <param name="acceptInvitationBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> AcceptInvitationAsync(
        string token,
        AcceptInvitationBody? acceptInvitationBody = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>accept_invitation</c> operations. Get it from <see cref="HyperfluidClient.AcceptInvitation"/>.</summary>
public sealed partial class AcceptInvitationApi : IAcceptInvitationApi
{
    internal AcceptInvitationApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IAcceptInvitationApi.WithRawResponse"/>
    public AcceptInvitationApiWithRawResponse WithRawResponse { get; }

    IAcceptInvitationApiWithRawResponse IAcceptInvitationApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public Task AcceptInvitationAsync(
        string token,
        AcceptInvitationBody? acceptInvitationBody = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.AcceptInvitationAsync(token, acceptInvitationBody, requestOptions, cancellationToken);
}

/// <summary>The <c>accept_invitation</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AcceptInvitationApiWithRawResponse : IAcceptInvitationApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AcceptInvitationApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse> AcceptInvitationAsync(
        string token,
        AcceptInvitationBody? acceptInvitationBody = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(token);

        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/invitations/{Uri.EscapeDataString(token)}/accept",
            "accept_invitation.accept_invitation"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        if (acceptInvitationBody is not null)
        {
            request.SetJsonBody(acceptInvitationBody, HyperfluidJsonContext.Default.AcceptInvitationBody);
        }
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
