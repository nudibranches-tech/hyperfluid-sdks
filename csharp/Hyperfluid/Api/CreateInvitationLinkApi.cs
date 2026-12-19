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

/// <summary>The <c>create_invitation_link</c> operations, as <see cref="IHyperfluidClient.CreateInvitationLink"/> exposes them; mock it in tests.</summary>
public interface ICreateInvitationLinkApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ICreateInvitationLinkApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Mint a shareable link for an existing invitation, for an invitee who can't
    /// receive the email. Nothing is sent. The invitation gets a new token, so
    /// any link emailed or copied before stops working.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="invitationId">The <c>invitation_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<InvitationLink> CreateInvitationLinkAsync(
        Guid organizationId,
        Guid invitationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>create_invitation_link</c> operations, returning the status and headers of the response with its body.</summary>
public interface ICreateInvitationLinkApiWithRawResponse
{
    /// <summary><see cref="ICreateInvitationLinkApi.CreateInvitationLinkAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="invitationId">The <c>invitation_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<InvitationLink>> CreateInvitationLinkAsync(
        Guid organizationId,
        Guid invitationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>create_invitation_link</c> operations. Get it from <see cref="HyperfluidClient.CreateInvitationLink"/>.</summary>
public sealed partial class CreateInvitationLinkApi : ICreateInvitationLinkApi
{
    internal CreateInvitationLinkApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ICreateInvitationLinkApi.WithRawResponse"/>
    public CreateInvitationLinkApiWithRawResponse WithRawResponse { get; }

    ICreateInvitationLinkApiWithRawResponse ICreateInvitationLinkApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<InvitationLink> CreateInvitationLinkAsync(
        Guid organizationId,
        Guid invitationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateInvitationLinkAsync(organizationId, invitationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>create_invitation_link</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class CreateInvitationLinkApiWithRawResponse : ICreateInvitationLinkApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal CreateInvitationLinkApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<InvitationLink>> CreateInvitationLinkAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/invitations/{invitationIdSegment}/link",
            "create_invitation_link.create_invitation_link"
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
            HyperfluidJsonContext.Default.InvitationLink,
            requestOptions,
            cancellationToken
        );
    }
}
