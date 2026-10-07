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

/// <summary>The <c>list_invitations</c> operations, as <see cref="IHyperfluidClient.ListInvitations"/> exposes them; mock it in tests.</summary>
public interface IListInvitationsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IListInvitationsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/invitations</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<OrganizationInvitation>> ListOrganizationInvitationsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>list_invitations</c> operations, returning the status and headers of the response with its body.</summary>
public interface IListInvitationsApiWithRawResponse
{
    /// <summary><see cref="IListInvitationsApi.ListOrganizationInvitationsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<OrganizationInvitation>>> ListOrganizationInvitationsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>list_invitations</c> operations. Get it from <see cref="HyperfluidClient.ListInvitations"/>.</summary>
public sealed partial class ListInvitationsApi : IListInvitationsApi
{
    internal ListInvitationsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IListInvitationsApi.WithRawResponse"/>
    public ListInvitationsApiWithRawResponse WithRawResponse { get; }

    IListInvitationsApiWithRawResponse IListInvitationsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<OrganizationInvitation>> ListOrganizationInvitationsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationInvitationsAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>list_invitations</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ListInvitationsApiWithRawResponse : IListInvitationsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ListInvitationsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<OrganizationInvitation>>> ListOrganizationInvitationsAsync(
        Guid organizationId,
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
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/invitations",
            "list_invitations.list_organization_invitations"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListOrganizationInvitation,
            requestOptions,
            cancellationToken
        );
    }
}
