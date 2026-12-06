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

/// <summary>The <c>access_requests</c> operations, as <see cref="IHyperfluidClient.AccessRequests"/> exposes them; mock it in tests.</summary>
public interface IAccessRequestsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAccessRequestsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>access</c> operations.</summary>
    IAccessRequestsAccessApi Access { get; }

    /// <summary>The <c>approval_rules</c> operations.</summary>
    IAccessRequestsApprovalRulesApi ApprovalRules { get; }

    /// <summary>The <c>requests</c> operations.</summary>
    IAccessRequestsRequestsApi Requests { get; }

    /// <summary>
    /// The access of a service account and who can act as it.
    /// </summary>
    /// <remarks>
    /// For a holder of <c>grant:read</c>: every line, and the members who hold
    /// <c>service_account:manage_credentials</c> or <c>service_account:update</c> on the
    /// account. An account of another organization answers 404.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="serviceAccountId">The <c>service_account_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ServiceAccountAccess> ListOrganizationServiceAccountAccessAsync(
        Guid organizationId,
        Guid serviceAccountId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>access_requests</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAccessRequestsApiWithRawResponse
{
    /// <summary>The <c>access</c> operations, returning the status and headers of the response with its body.</summary>
    IAccessRequestsAccessApiWithRawResponse Access { get; }

    /// <summary>The <c>approval_rules</c> operations, returning the status and headers of the response with its body.</summary>
    IAccessRequestsApprovalRulesApiWithRawResponse ApprovalRules { get; }

    /// <summary>The <c>requests</c> operations, returning the status and headers of the response with its body.</summary>
    IAccessRequestsRequestsApiWithRawResponse Requests { get; }

    /// <summary><see cref="IAccessRequestsApi.ListOrganizationServiceAccountAccessAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="serviceAccountId">The <c>service_account_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ServiceAccountAccess>> ListOrganizationServiceAccountAccessAsync(
        Guid organizationId,
        Guid serviceAccountId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>access_requests</c> operations. Get it from <see cref="HyperfluidClient.AccessRequests"/>.</summary>
public sealed partial class AccessRequestsApi : IAccessRequestsApi
{
    internal AccessRequestsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Access = new(transport);
        ApprovalRules = new(transport);
        Requests = new(transport);
    }

    /// <inheritdoc cref="IAccessRequestsApi.WithRawResponse"/>
    public AccessRequestsApiWithRawResponse WithRawResponse { get; }

    IAccessRequestsApiWithRawResponse IAccessRequestsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IAccessRequestsApi.Access"/>
    public AccessRequestsAccessApi Access { get; }

    IAccessRequestsAccessApi IAccessRequestsApi.Access => Access;

    /// <inheritdoc cref="IAccessRequestsApi.ApprovalRules"/>
    public AccessRequestsApprovalRulesApi ApprovalRules { get; }

    IAccessRequestsApprovalRulesApi IAccessRequestsApi.ApprovalRules => ApprovalRules;

    /// <inheritdoc cref="IAccessRequestsApi.Requests"/>
    public AccessRequestsRequestsApi Requests { get; }

    IAccessRequestsRequestsApi IAccessRequestsApi.Requests => Requests;

    /// <inheritdoc/>
    public async Task<ServiceAccountAccess> ListOrganizationServiceAccountAccessAsync(
        Guid organizationId,
        Guid serviceAccountId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationServiceAccountAccessAsync(
                organizationId,
                serviceAccountId,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>access_requests</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AccessRequestsApiWithRawResponse : IAccessRequestsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AccessRequestsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Access = new(transport);
        ApprovalRules = new(transport);
        Requests = new(transport);
    }

    /// <inheritdoc cref="IAccessRequestsApiWithRawResponse.Access"/>
    public AccessRequestsAccessApiWithRawResponse Access { get; }

    IAccessRequestsAccessApiWithRawResponse IAccessRequestsApiWithRawResponse.Access => Access;

    /// <inheritdoc cref="IAccessRequestsApiWithRawResponse.ApprovalRules"/>
    public AccessRequestsApprovalRulesApiWithRawResponse ApprovalRules { get; }

    IAccessRequestsApprovalRulesApiWithRawResponse IAccessRequestsApiWithRawResponse.ApprovalRules => ApprovalRules;

    /// <inheritdoc cref="IAccessRequestsApiWithRawResponse.Requests"/>
    public AccessRequestsRequestsApiWithRawResponse Requests { get; }

    IAccessRequestsRequestsApiWithRawResponse IAccessRequestsApiWithRawResponse.Requests => Requests;

    /// <inheritdoc/>
    public Task<ApiResponse<ServiceAccountAccess>> ListOrganizationServiceAccountAccessAsync(
        Guid organizationId,
        Guid serviceAccountId,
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
        var serviceAccountIdSegment = ApiRequest.EncodePathParam(
            "service_account_id",
            serviceAccountId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/service-accounts/{serviceAccountIdSegment}/access",
            "access_requests.list_organization_service_account_access"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ServiceAccountAccess,
            requestOptions,
            cancellationToken
        );
    }
}
