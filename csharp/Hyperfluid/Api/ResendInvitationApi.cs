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

/// <summary>The <c>resend_invitation</c> operations, as <see cref="IHyperfluidClient.ResendInvitation"/> exposes them; mock it in tests.</summary>
public interface IResendInvitationApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IResendInvitationApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="invitationId">The <c>invitation_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<OrganizationInvitation> ResendOrganizationInvitationAsync(
        Guid organizationId,
        Guid invitationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>resend_invitation</c> operations, returning the status and headers of the response with its body.</summary>
public interface IResendInvitationApiWithRawResponse
{
    /// <summary><see cref="IResendInvitationApi.ResendOrganizationInvitationAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="invitationId">The <c>invitation_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<OrganizationInvitation>> ResendOrganizationInvitationAsync(
        Guid organizationId,
        Guid invitationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>resend_invitation</c> operations. Get it from <see cref="HyperfluidClient.ResendInvitation"/>.</summary>
public sealed partial class ResendInvitationApi : IResendInvitationApi
{
    internal ResendInvitationApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IResendInvitationApi.WithRawResponse"/>
    public ResendInvitationApiWithRawResponse WithRawResponse { get; }

    IResendInvitationApiWithRawResponse IResendInvitationApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<OrganizationInvitation> ResendOrganizationInvitationAsync(
        Guid organizationId,
        Guid invitationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ResendOrganizationInvitationAsync(organizationId, invitationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>resend_invitation</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ResendInvitationApiWithRawResponse : IResendInvitationApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ResendInvitationApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<OrganizationInvitation>> ResendOrganizationInvitationAsync(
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
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/invitations/{invitationIdSegment}/resend",
            "resend_invitation.resend_organization_invitation"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.OrganizationInvitation,
            requestOptions,
            cancellationToken
        );
    }
}
