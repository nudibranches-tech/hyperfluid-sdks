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

/// <summary>The <c>user_pools.organizations</c> operations, as <see cref="IUserPoolsApi.Organizations"/> exposes them; mock it in tests.</summary>
public interface IUserPoolsOrganizationsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IUserPoolsOrganizationsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>invitations</c> operations.</summary>
    IUserPoolsOrganizationsInvitationsApi Invitations { get; }

    /// <summary>The <c>members</c> operations.</summary>
    IUserPoolsOrganizationsMembersApi Members { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PageCustomerOrganization> ListAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        UserPoolsOrganizationsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="organizationCreate">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CustomerOrganization> CreateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        OrganizationCreate organizationCreate,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CustomerOrganization> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="customerOrganizationUpdate">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CustomerOrganization> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        CustomerOrganizationUpdate customerOrganizationUpdate,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="organizationConnectionSpec">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CustomerOrganization> UpdateConnectionAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        OrganizationConnectionSpec organizationConnectionSpec,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CustomerOrganization> DeleteConnectionAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/domains/{domain}/verify</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="domain">The <c>domain</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CustomerOrganization> VerifyDomainAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        string domain,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>user_pools.organizations</c> operations, returning the status and headers of the response with its body.</summary>
public interface IUserPoolsOrganizationsApiWithRawResponse
{
    /// <summary>The <c>invitations</c> operations, returning the status and headers of the response with its body.</summary>
    IUserPoolsOrganizationsInvitationsApiWithRawResponse Invitations { get; }

    /// <summary>The <c>members</c> operations, returning the status and headers of the response with its body.</summary>
    IUserPoolsOrganizationsMembersApiWithRawResponse Members { get; }

    /// <summary><see cref="IUserPoolsOrganizationsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PageCustomerOrganization>> ListAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        UserPoolsOrganizationsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserPoolsOrganizationsApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="organizationCreate">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CustomerOrganization>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        OrganizationCreate organizationCreate,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserPoolsOrganizationsApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CustomerOrganization>> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserPoolsOrganizationsApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserPoolsOrganizationsApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="customerOrganizationUpdate">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CustomerOrganization>> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        CustomerOrganizationUpdate customerOrganizationUpdate,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserPoolsOrganizationsApi.UpdateConnectionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="organizationConnectionSpec">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CustomerOrganization>> UpdateConnectionAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        OrganizationConnectionSpec organizationConnectionSpec,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserPoolsOrganizationsApi.DeleteConnectionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CustomerOrganization>> DeleteConnectionAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserPoolsOrganizationsApi.VerifyDomainAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="domain">The <c>domain</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CustomerOrganization>> VerifyDomainAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        string domain,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>user_pools.organizations</c> operations. Get it from <see cref="UserPoolsApi.Organizations"/>.</summary>
public sealed partial class UserPoolsOrganizationsApi : IUserPoolsOrganizationsApi
{
    internal UserPoolsOrganizationsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Invitations = new(transport);
        Members = new(transport);
    }

    /// <inheritdoc cref="IUserPoolsOrganizationsApi.WithRawResponse"/>
    public UserPoolsOrganizationsApiWithRawResponse WithRawResponse { get; }

    IUserPoolsOrganizationsApiWithRawResponse IUserPoolsOrganizationsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IUserPoolsOrganizationsApi.Invitations"/>
    public UserPoolsOrganizationsInvitationsApi Invitations { get; }

    IUserPoolsOrganizationsInvitationsApi IUserPoolsOrganizationsApi.Invitations => Invitations;

    /// <inheritdoc cref="IUserPoolsOrganizationsApi.Members"/>
    public UserPoolsOrganizationsMembersApi Members { get; }

    IUserPoolsOrganizationsMembersApi IUserPoolsOrganizationsApi.Members => Members;

    /// <inheritdoc/>
    public async Task<PageCustomerOrganization> ListAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        UserPoolsOrganizationsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, harborId, poolName, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CustomerOrganization> CreateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        OrganizationCreate organizationCreate,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(organizationId, harborId, poolName, organizationCreate, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CustomerOrganization> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, harborId, poolName, orgId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(organizationId, harborId, poolName, orgId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<CustomerOrganization> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        CustomerOrganizationUpdate customerOrganizationUpdate,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(
                organizationId,
                harborId,
                poolName,
                orgId,
                customerOrganizationUpdate,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CustomerOrganization> UpdateConnectionAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        OrganizationConnectionSpec organizationConnectionSpec,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateConnectionAsync(
                organizationId,
                harborId,
                poolName,
                orgId,
                organizationConnectionSpec,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CustomerOrganization> DeleteConnectionAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .DeleteConnectionAsync(organizationId, harborId, poolName, orgId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CustomerOrganization> VerifyDomainAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        string domain,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .VerifyDomainAsync(organizationId, harborId, poolName, orgId, domain, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>user_pools.organizations</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class UserPoolsOrganizationsApiWithRawResponse : IUserPoolsOrganizationsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal UserPoolsOrganizationsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Invitations = new(transport);
        Members = new(transport);
    }

    /// <inheritdoc cref="IUserPoolsOrganizationsApiWithRawResponse.Invitations"/>
    public UserPoolsOrganizationsInvitationsApiWithRawResponse Invitations { get; }

    IUserPoolsOrganizationsInvitationsApiWithRawResponse IUserPoolsOrganizationsApiWithRawResponse.Invitations =>
        Invitations;

    /// <inheritdoc cref="IUserPoolsOrganizationsApiWithRawResponse.Members"/>
    public UserPoolsOrganizationsMembersApiWithRawResponse Members { get; }

    IUserPoolsOrganizationsMembersApiWithRawResponse IUserPoolsOrganizationsApiWithRawResponse.Members => Members;

    /// <inheritdoc/>
    public Task<ApiResponse<PageCustomerOrganization>> ListAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        UserPoolsOrganizationsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(poolName);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/organizations",
            "user_pools_organizations.list"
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
            HyperfluidJsonContext.Default.PageCustomerOrganization,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CustomerOrganization>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        OrganizationCreate organizationCreate,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(poolName);
        ArgumentNullException.ThrowIfNull(organizationCreate);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/organizations",
            "user_pools_organizations.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(organizationCreate, HyperfluidJsonContext.Default.OrganizationCreate);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CustomerOrganization,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CustomerOrganization>> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/organizations/{Uri.EscapeDataString(orgId)}",
            "user_pools_organizations.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CustomerOrganization,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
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
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/organizations/{Uri.EscapeDataString(orgId)}",
            "user_pools_organizations.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CustomerOrganization>> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        CustomerOrganizationUpdate customerOrganizationUpdate,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(poolName);
        ArgumentException.ThrowIfNullOrEmpty(orgId);
        ArgumentNullException.ThrowIfNull(customerOrganizationUpdate);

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
            HttpMethod.Patch,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/organizations/{Uri.EscapeDataString(orgId)}",
            "user_pools_organizations.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(customerOrganizationUpdate, HyperfluidJsonContext.Default.CustomerOrganizationUpdate);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CustomerOrganization,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CustomerOrganization>> UpdateConnectionAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        OrganizationConnectionSpec organizationConnectionSpec,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(poolName);
        ArgumentException.ThrowIfNullOrEmpty(orgId);
        ArgumentNullException.ThrowIfNull(organizationConnectionSpec);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/organizations/{Uri.EscapeDataString(orgId)}/connection",
            "user_pools_organizations.update_connection"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(organizationConnectionSpec, HyperfluidJsonContext.Default.OrganizationConnectionSpec);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CustomerOrganization,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CustomerOrganization>> DeleteConnectionAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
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
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/organizations/{Uri.EscapeDataString(orgId)}/connection",
            "user_pools_organizations.delete_connection"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CustomerOrganization,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CustomerOrganization>> VerifyDomainAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string orgId,
        string domain,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(poolName);
        ArgumentException.ThrowIfNullOrEmpty(orgId);
        ArgumentException.ThrowIfNullOrEmpty(domain);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/organizations/{Uri.EscapeDataString(orgId)}/domains/{Uri.EscapeDataString(domain)}/verify",
            "user_pools_organizations.verify_domain"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CustomerOrganization,
            requestOptions,
            cancellationToken
        );
    }
}
