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

/// <summary>The <c>user_attributes</c> operations, as <see cref="IHyperfluidClient.UserAttributes"/> exposes them; mock it in tests.</summary>
public interface IUserAttributesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IUserAttributesApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// List all user attributes for an organization.
    /// </summary>
    /// <remarks>
    /// Returns all users and their attributes for the specified organization.
    /// This is useful for administrative views showing all user access configurations.
    /// Only organization viewers and above can access this endpoint.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<OrgUserAttributesResponse> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// List all attributes for a user in an organization.
    /// </summary>
    /// <remarks>
    /// Returns all RLS attributes assigned to the user in the specified organization.
    /// Attributes are in <c>namespace::value</c> format (e.g., <c>region::occitanie</c>).
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ListUserAttributesResponse> ListOrganizationUserAttributesAsync(
        Guid organizationId,
        Guid userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Set all attributes for a user (replaces existing).
    /// </summary>
    /// <remarks>
    /// Replaces all existing attributes for the user with the provided list.
    /// All attributes must be in valid <c>namespace::value</c> format.
    /// Only organization owners can perform this operation.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="setUserAttributesRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task UpdateOrganizationUserAttributesAsync(
        Guid organizationId,
        Guid userId,
        SetUserAttributesRequest setUserAttributesRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Add a single attribute to a user.
    /// </summary>
    /// <remarks>
    /// Adds a new attribute to the user's existing attributes.
    /// The attribute must be in valid <c>namespace::value</c> format.
    /// If the attribute already exists, this is a no-op.
    /// Only organization owners can perform this operation.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="addUserAttributeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task CreateOrganizationUserAttributeAsync(
        Guid organizationId,
        Guid userId,
        AddUserAttributeRequest addUserAttributeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Remove a single attribute from a user.
    /// </summary>
    /// <remarks>
    /// Removes the specified attribute from the user.
    /// The attribute path parameter must be URL-encoded (e.g., <c>region%3A%3Aoccitanie</c>).
    /// Only organization owners can perform this operation.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="attribute">The <c>attribute</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteOrganizationUserAttributeAsync(
        Guid organizationId,
        Guid userId,
        string attribute,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>user_attributes</c> operations, returning the status and headers of the response with its body.</summary>
public interface IUserAttributesApiWithRawResponse
{
    /// <summary><see cref="IUserAttributesApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<OrgUserAttributesResponse>> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserAttributesApi.ListOrganizationUserAttributesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ListUserAttributesResponse>> ListOrganizationUserAttributesAsync(
        Guid organizationId,
        Guid userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserAttributesApi.UpdateOrganizationUserAttributesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="setUserAttributesRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> UpdateOrganizationUserAttributesAsync(
        Guid organizationId,
        Guid userId,
        SetUserAttributesRequest setUserAttributesRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserAttributesApi.CreateOrganizationUserAttributeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="addUserAttributeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> CreateOrganizationUserAttributeAsync(
        Guid organizationId,
        Guid userId,
        AddUserAttributeRequest addUserAttributeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserAttributesApi.DeleteOrganizationUserAttributeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="attribute">The <c>attribute</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteOrganizationUserAttributeAsync(
        Guid organizationId,
        Guid userId,
        string attribute,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>user_attributes</c> operations. Get it from <see cref="HyperfluidClient.UserAttributes"/>.</summary>
public sealed partial class UserAttributesApi : IUserAttributesApi
{
    internal UserAttributesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IUserAttributesApi.WithRawResponse"/>
    public UserAttributesApiWithRawResponse WithRawResponse { get; }

    IUserAttributesApiWithRawResponse IUserAttributesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<OrgUserAttributesResponse> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ListUserAttributesResponse> ListOrganizationUserAttributesAsync(
        Guid organizationId,
        Guid userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationUserAttributesAsync(organizationId, userId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task UpdateOrganizationUserAttributesAsync(
        Guid organizationId,
        Guid userId,
        SetUserAttributesRequest setUserAttributesRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.UpdateOrganizationUserAttributesAsync(
            organizationId,
            userId,
            setUserAttributesRequest,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public Task CreateOrganizationUserAttributeAsync(
        Guid organizationId,
        Guid userId,
        AddUserAttributeRequest addUserAttributeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.CreateOrganizationUserAttributeAsync(
            organizationId,
            userId,
            addUserAttributeRequest,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public Task DeleteOrganizationUserAttributeAsync(
        Guid organizationId,
        Guid userId,
        string attribute,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.DeleteOrganizationUserAttributeAsync(
            organizationId,
            userId,
            attribute,
            requestOptions,
            cancellationToken
        );
}

/// <summary>The <c>user_attributes</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class UserAttributesApiWithRawResponse : IUserAttributesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal UserAttributesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<OrgUserAttributesResponse>> ListAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/user-attributes",
            "user_attributes.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.OrgUserAttributesResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ListUserAttributesResponse>> ListOrganizationUserAttributesAsync(
        Guid organizationId,
        Guid userId,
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
        var userIdSegment = ApiRequest.EncodePathParam(
            "user_id",
            userId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/users/{userIdSegment}/attributes",
            "user_attributes.list_organization_user_attributes"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ListUserAttributesResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> UpdateOrganizationUserAttributesAsync(
        Guid organizationId,
        Guid userId,
        SetUserAttributesRequest setUserAttributesRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(setUserAttributesRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var userIdSegment = ApiRequest.EncodePathParam(
            "user_id",
            userId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/users/{userIdSegment}/attributes",
            "user_attributes.update_organization_user_attributes"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(setUserAttributesRequest, HyperfluidJsonContext.Default.SetUserAttributesRequest);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse> CreateOrganizationUserAttributeAsync(
        Guid organizationId,
        Guid userId,
        AddUserAttributeRequest addUserAttributeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(addUserAttributeRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var userIdSegment = ApiRequest.EncodePathParam(
            "user_id",
            userId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/users/{userIdSegment}/attributes",
            "user_attributes.create_organization_user_attribute"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(addUserAttributeRequest, HyperfluidJsonContext.Default.AddUserAttributeRequest);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteOrganizationUserAttributeAsync(
        Guid organizationId,
        Guid userId,
        string attribute,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(attribute);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var userIdSegment = ApiRequest.EncodePathParam(
            "user_id",
            userId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/users/{userIdSegment}/attributes/{Uri.EscapeDataString(attribute)}",
            "user_attributes.delete_organization_user_attribute"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
