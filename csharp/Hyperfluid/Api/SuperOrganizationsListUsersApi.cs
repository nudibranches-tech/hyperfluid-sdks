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

/// <summary>The <c>super_organizations_list_users</c> operations, as <see cref="IHyperfluidClient.SuperOrganizationsListUsers"/> exposes them; mock it in tests.</summary>
public interface ISuperOrganizationsListUsersApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ISuperOrganizationsListUsersApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/users</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<UserWithRoles>> ListOrganizationUsersAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>super_organizations_list_users</c> operations, returning the status and headers of the response with its body.</summary>
public interface ISuperOrganizationsListUsersApiWithRawResponse
{
    /// <summary><see cref="ISuperOrganizationsListUsersApi.ListOrganizationUsersAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<UserWithRoles>>> ListOrganizationUsersAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>super_organizations_list_users</c> operations. Get it from <see cref="HyperfluidClient.SuperOrganizationsListUsers"/>.</summary>
public sealed partial class SuperOrganizationsListUsersApi : ISuperOrganizationsListUsersApi
{
    internal SuperOrganizationsListUsersApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ISuperOrganizationsListUsersApi.WithRawResponse"/>
    public SuperOrganizationsListUsersApiWithRawResponse WithRawResponse { get; }

    ISuperOrganizationsListUsersApiWithRawResponse ISuperOrganizationsListUsersApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<UserWithRoles>> ListOrganizationUsersAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationUsersAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>super_organizations_list_users</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class SuperOrganizationsListUsersApiWithRawResponse : ISuperOrganizationsListUsersApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal SuperOrganizationsListUsersApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<UserWithRoles>>> ListOrganizationUsersAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/users",
            "super_organizations_list_users.list_organization_users"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListUserWithRoles,
            requestOptions,
            cancellationToken
        );
    }
}
