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

/// <summary>The <c>revoke_invitation</c> operations, as <see cref="IHyperfluidClient.RevokeInvitation"/> exposes them; mock it in tests.</summary>
public interface IRevokeInvitationApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IRevokeInvitationApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/invitations/{invitation_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="invitationId">The <c>invitation_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task RevokeInvitationAsync(
        Guid organizationId,
        Guid invitationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>revoke_invitation</c> operations, returning the status and headers of the response with its body.</summary>
public interface IRevokeInvitationApiWithRawResponse
{
    /// <summary><see cref="IRevokeInvitationApi.RevokeInvitationAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="invitationId">The <c>invitation_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> RevokeInvitationAsync(
        Guid organizationId,
        Guid invitationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>revoke_invitation</c> operations. Get it from <see cref="HyperfluidClient.RevokeInvitation"/>.</summary>
public sealed partial class RevokeInvitationApi : IRevokeInvitationApi
{
    internal RevokeInvitationApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IRevokeInvitationApi.WithRawResponse"/>
    public RevokeInvitationApiWithRawResponse WithRawResponse { get; }

    IRevokeInvitationApiWithRawResponse IRevokeInvitationApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public Task RevokeInvitationAsync(
        Guid organizationId,
        Guid invitationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.RevokeInvitationAsync(organizationId, invitationId, requestOptions, cancellationToken);
}

/// <summary>The <c>revoke_invitation</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class RevokeInvitationApiWithRawResponse : IRevokeInvitationApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal RevokeInvitationApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse> RevokeInvitationAsync(
        Guid organizationId,
        Guid invitationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var invitationIdSegment = ApiRequest.EncodePathParam(
            "invitation_id",
            invitationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/invitations/{invitationIdSegment}",
            "revoke_invitation.revoke_invitation"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
