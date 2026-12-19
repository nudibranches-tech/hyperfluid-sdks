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

/// <summary>The <c>update_invitation_access</c> operations, as <see cref="IHyperfluidClient.UpdateInvitationAccess"/> exposes them; mock it in tests.</summary>
public interface IUpdateInvitationAccessApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IUpdateInvitationAccessApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Replaces the whole access of a pending invitation. Rows that stay keep their author;
    /// removing a row is always allowed, adding one needs the rights to give it. A legacy
    /// invitation becomes explicit: the list sent is all it will give from then on.
    /// </summary>
    /// <remarks>
    /// Widening a <c>link</c> invitation (a row, an environment or a group added) replaces its token:
    /// the old link stops working, and <c>invite_url</c> carries the new one when the editor may hand
    /// out every row, otherwise it is <c>null</c> and <c>token_rotated</c> is true.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="invitationId">The <c>invitation_id</c> path parameter.</param>
    /// <param name="invitationAccessRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<UpdatedInvitationAccess> UpdateOrganizationInvitationAccessAsync(
        Guid organizationId,
        Guid invitationId,
        InvitationAccessRequest invitationAccessRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>update_invitation_access</c> operations, returning the status and headers of the response with its body.</summary>
public interface IUpdateInvitationAccessApiWithRawResponse
{
    /// <summary><see cref="IUpdateInvitationAccessApi.UpdateOrganizationInvitationAccessAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="invitationId">The <c>invitation_id</c> path parameter.</param>
    /// <param name="invitationAccessRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<UpdatedInvitationAccess>> UpdateOrganizationInvitationAccessAsync(
        Guid organizationId,
        Guid invitationId,
        InvitationAccessRequest invitationAccessRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>update_invitation_access</c> operations. Get it from <see cref="HyperfluidClient.UpdateInvitationAccess"/>.</summary>
public sealed partial class UpdateInvitationAccessApi : IUpdateInvitationAccessApi
{
    internal UpdateInvitationAccessApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IUpdateInvitationAccessApi.WithRawResponse"/>
    public UpdateInvitationAccessApiWithRawResponse WithRawResponse { get; }

    IUpdateInvitationAccessApiWithRawResponse IUpdateInvitationAccessApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<UpdatedInvitationAccess> UpdateOrganizationInvitationAccessAsync(
        Guid organizationId,
        Guid invitationId,
        InvitationAccessRequest invitationAccessRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateOrganizationInvitationAccessAsync(
                organizationId,
                invitationId,
                invitationAccessRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>update_invitation_access</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class UpdateInvitationAccessApiWithRawResponse : IUpdateInvitationAccessApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal UpdateInvitationAccessApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<UpdatedInvitationAccess>> UpdateOrganizationInvitationAccessAsync(
        Guid organizationId,
        Guid invitationId,
        InvitationAccessRequest invitationAccessRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(invitationAccessRequest);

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
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/invitations/{invitationIdSegment}/access",
            "update_invitation_access.update_organization_invitation_access"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(invitationAccessRequest, HyperfluidJsonContext.Default.InvitationAccessRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.UpdatedInvitationAccess,
            requestOptions,
            cancellationToken
        );
    }
}
