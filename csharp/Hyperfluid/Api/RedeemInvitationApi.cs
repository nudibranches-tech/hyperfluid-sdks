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

/// <summary>The <c>redeem_invitation</c> operations, as <see cref="IHyperfluidClient.RedeemInvitation"/> exposes them; mock it in tests.</summary>
public interface IRedeemInvitationApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IRedeemInvitationApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/invitations/{token}/redeem</c>.</summary>
    /// <param name="token">The <c>token</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task RedeemInvitationAsync(
        string token,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>redeem_invitation</c> operations, returning the status and headers of the response with its body.</summary>
public interface IRedeemInvitationApiWithRawResponse
{
    /// <summary><see cref="IRedeemInvitationApi.RedeemInvitationAsync"/>, with the status and headers of the response.</summary>
    /// <param name="token">The <c>token</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> RedeemInvitationAsync(
        string token,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>redeem_invitation</c> operations. Get it from <see cref="HyperfluidClient.RedeemInvitation"/>.</summary>
public sealed partial class RedeemInvitationApi : IRedeemInvitationApi
{
    internal RedeemInvitationApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IRedeemInvitationApi.WithRawResponse"/>
    public RedeemInvitationApiWithRawResponse WithRawResponse { get; }

    IRedeemInvitationApiWithRawResponse IRedeemInvitationApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public Task RedeemInvitationAsync(
        string token,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.RedeemInvitationAsync(token, requestOptions, cancellationToken);
}

/// <summary>The <c>redeem_invitation</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class RedeemInvitationApiWithRawResponse : IRedeemInvitationApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal RedeemInvitationApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse> RedeemInvitationAsync(
        string token,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(token);

        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/invitations/{Uri.EscapeDataString(token)}/redeem",
            "redeem_invitation.redeem_invitation"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
