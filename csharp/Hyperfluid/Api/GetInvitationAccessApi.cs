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

/// <summary>The <c>get_invitation_access</c> operations, as <see cref="IHyperfluidClient.GetInvitationAccess"/> exposes them; mock it in tests.</summary>
public interface IGetInvitationAccessApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IGetInvitationAccessApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// What an invitation will give, whole: every environment of every role, with its id, name
    /// and slug, and every group. A legacy invitation shows its <c>role_id</c> as one
    /// organization-wide row.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="invitationId">The <c>invitation_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<InvitationAccessView> RetrieveOrganizationInvitationAccessAsync(
        Guid organizationId,
        Guid invitationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>get_invitation_access</c> operations, returning the status and headers of the response with its body.</summary>
public interface IGetInvitationAccessApiWithRawResponse
{
    /// <summary><see cref="IGetInvitationAccessApi.RetrieveOrganizationInvitationAccessAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="invitationId">The <c>invitation_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<InvitationAccessView>> RetrieveOrganizationInvitationAccessAsync(
        Guid organizationId,
        Guid invitationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>get_invitation_access</c> operations. Get it from <see cref="HyperfluidClient.GetInvitationAccess"/>.</summary>
public sealed partial class GetInvitationAccessApi : IGetInvitationAccessApi
{
    internal GetInvitationAccessApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IGetInvitationAccessApi.WithRawResponse"/>
    public GetInvitationAccessApiWithRawResponse WithRawResponse { get; }

    IGetInvitationAccessApiWithRawResponse IGetInvitationAccessApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<InvitationAccessView> RetrieveOrganizationInvitationAccessAsync(
        Guid organizationId,
        Guid invitationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationInvitationAccessAsync(organizationId, invitationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>get_invitation_access</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class GetInvitationAccessApiWithRawResponse : IGetInvitationAccessApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal GetInvitationAccessApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<InvitationAccessView>> RetrieveOrganizationInvitationAccessAsync(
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
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/invitations/{invitationIdSegment}/access",
            "get_invitation_access.retrieve_organization_invitation_access"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.InvitationAccessView,
            requestOptions,
            cancellationToken
        );
    }
}
