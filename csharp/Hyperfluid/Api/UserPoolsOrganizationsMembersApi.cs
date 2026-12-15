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

/// <summary>The <c>user_pools.organizations.members</c> operations, as <see cref="IUserPoolsOrganizationsApi.Members"/> exposes them; mock it in tests.</summary>
public interface IUserPoolsOrganizationsMembersApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IUserPoolsOrganizationsMembersApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PageMember> ListAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        UserPoolsOrganizationsMembersListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="memberAdd">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task CreateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        MemberAdd memberAdd,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        string userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}/roles</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="memberRoles">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task UpdateRolesAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        string userId,
        MemberRoles memberRoles,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>user_pools.organizations.members</c> operations, returning the status and headers of the response with its body.</summary>
public interface IUserPoolsOrganizationsMembersApiWithRawResponse
{
    /// <summary><see cref="IUserPoolsOrganizationsMembersApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PageMember>> ListAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        UserPoolsOrganizationsMembersListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserPoolsOrganizationsMembersApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="memberAdd">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> CreateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        MemberAdd memberAdd,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserPoolsOrganizationsMembersApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        string userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserPoolsOrganizationsMembersApi.UpdateRolesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="memberRoles">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> UpdateRolesAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        string userId,
        MemberRoles memberRoles,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>user_pools.organizations.members</c> operations. Get it from <see cref="UserPoolsOrganizationsApi.Members"/>.</summary>
public sealed partial class UserPoolsOrganizationsMembersApi : IUserPoolsOrganizationsMembersApi
{
    internal UserPoolsOrganizationsMembersApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IUserPoolsOrganizationsMembersApi.WithRawResponse"/>
    public UserPoolsOrganizationsMembersApiWithRawResponse WithRawResponse { get; }

    IUserPoolsOrganizationsMembersApiWithRawResponse IUserPoolsOrganizationsMembersApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<PageMember> ListAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        UserPoolsOrganizationsMembersListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, harborId, poolName, orgId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task CreateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        MemberAdd memberAdd,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.CreateAsync(
            organizationId,
            harborId,
            poolName,
            orgId,
            memberAdd,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        string userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.DeleteAsync(
            organizationId,
            harborId,
            poolName,
            orgId,
            userId,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public Task UpdateRolesAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        string userId,
        MemberRoles memberRoles,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.UpdateRolesAsync(
            organizationId,
            harborId,
            poolName,
            orgId,
            userId,
            memberRoles,
            requestOptions,
            cancellationToken
        );
}

/// <summary>The <c>user_pools.organizations.members</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class UserPoolsOrganizationsMembersApiWithRawResponse : IUserPoolsOrganizationsMembersApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal UserPoolsOrganizationsMembersApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<PageMember>> ListAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        UserPoolsOrganizationsMembersListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(poolName);
        ArgumentException.ThrowIfNullOrEmpty(orgId);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/organizations/{Uri.EscapeDataString(orgId)}/members",
            "user_pools_organizations_members.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("search", options?.Search);
        request.AddQuery("first", options?.First);
        request.AddQuery("max", options?.Max);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PageMember,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> CreateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        MemberAdd memberAdd,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(poolName);
        ArgumentException.ThrowIfNullOrEmpty(orgId);
        ArgumentNullException.ThrowIfNull(memberAdd);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/organizations/{Uri.EscapeDataString(orgId)}/members",
            "user_pools_organizations_members.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(memberAdd, HyperfluidJsonContext.Default.MemberAdd);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        string userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(poolName);
        ArgumentException.ThrowIfNullOrEmpty(orgId);
        ArgumentException.ThrowIfNullOrEmpty(userId);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/organizations/{Uri.EscapeDataString(orgId)}/members/{Uri.EscapeDataString(userId)}",
            "user_pools_organizations_members.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse> UpdateRolesAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        string userId,
        MemberRoles memberRoles,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(poolName);
        ArgumentException.ThrowIfNullOrEmpty(orgId);
        ArgumentException.ThrowIfNullOrEmpty(userId);
        ArgumentNullException.ThrowIfNull(memberRoles);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/organizations/{Uri.EscapeDataString(orgId)}/members/{Uri.EscapeDataString(userId)}/roles",
            "user_pools_organizations_members.update_roles"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(memberRoles, HyperfluidJsonContext.Default.MemberRoles);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
