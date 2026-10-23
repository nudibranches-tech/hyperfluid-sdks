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

/// <summary>The <c>service_accounts.attributes</c> operations, as <see cref="IServiceAccountsApi.Attributes"/> exposes them; mock it in tests.</summary>
public interface IServiceAccountsAttributesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IServiceAccountsAttributesApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="serviceAccountId">The <c>service_account_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ServiceAccountAttributesResponse> ListAsync(
        Guid organizationId,
        Guid serviceAccountId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PUT /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="serviceAccountId">The <c>service_account_id</c> path parameter.</param>
    /// <param name="setServiceAccountAttributesRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task UpdateAsync(
        Guid organizationId,
        Guid serviceAccountId,
        SetServiceAccountAttributesRequest setServiceAccountAttributesRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="serviceAccountId">The <c>service_account_id</c> path parameter.</param>
    /// <param name="addServiceAccountAttributeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task CreateAsync(
        Guid organizationId,
        Guid serviceAccountId,
        AddServiceAccountAttributeRequest addServiceAccountAttributeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes/{attribute}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="serviceAccountId">The <c>service_account_id</c> path parameter.</param>
    /// <param name="attribute">The <c>attribute</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid organizationId,
        Guid serviceAccountId,
        string attribute,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>service_accounts.attributes</c> operations, returning the status and headers of the response with its body.</summary>
public interface IServiceAccountsAttributesApiWithRawResponse
{
    /// <summary><see cref="IServiceAccountsAttributesApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="serviceAccountId">The <c>service_account_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ServiceAccountAttributesResponse>> ListAsync(
        Guid organizationId,
        Guid serviceAccountId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IServiceAccountsAttributesApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="serviceAccountId">The <c>service_account_id</c> path parameter.</param>
    /// <param name="setServiceAccountAttributesRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> UpdateAsync(
        Guid organizationId,
        Guid serviceAccountId,
        SetServiceAccountAttributesRequest setServiceAccountAttributesRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IServiceAccountsAttributesApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="serviceAccountId">The <c>service_account_id</c> path parameter.</param>
    /// <param name="addServiceAccountAttributeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> CreateAsync(
        Guid organizationId,
        Guid serviceAccountId,
        AddServiceAccountAttributeRequest addServiceAccountAttributeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IServiceAccountsAttributesApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="serviceAccountId">The <c>service_account_id</c> path parameter.</param>
    /// <param name="attribute">The <c>attribute</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid serviceAccountId,
        string attribute,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>service_accounts.attributes</c> operations. Get it from <see cref="ServiceAccountsApi.Attributes"/>.</summary>
public sealed partial class ServiceAccountsAttributesApi : IServiceAccountsAttributesApi
{
    internal ServiceAccountsAttributesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IServiceAccountsAttributesApi.WithRawResponse"/>
    public ServiceAccountsAttributesApiWithRawResponse WithRawResponse { get; }

    IServiceAccountsAttributesApiWithRawResponse IServiceAccountsAttributesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<ServiceAccountAttributesResponse> ListAsync(
        Guid organizationId,
        Guid serviceAccountId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, serviceAccountId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task UpdateAsync(
        Guid organizationId,
        Guid serviceAccountId,
        SetServiceAccountAttributesRequest setServiceAccountAttributesRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.UpdateAsync(
            organizationId,
            serviceAccountId,
            setServiceAccountAttributesRequest,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public Task CreateAsync(
        Guid organizationId,
        Guid serviceAccountId,
        AddServiceAccountAttributeRequest addServiceAccountAttributeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.CreateAsync(
            organizationId,
            serviceAccountId,
            addServiceAccountAttributeRequest,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid organizationId,
        Guid serviceAccountId,
        string attribute,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(organizationId, serviceAccountId, attribute, requestOptions, cancellationToken);
}

/// <summary>The <c>service_accounts.attributes</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ServiceAccountsAttributesApiWithRawResponse : IServiceAccountsAttributesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ServiceAccountsAttributesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ServiceAccountAttributesResponse>> ListAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/service-accounts/{serviceAccountIdSegment}/attributes",
            "service_accounts_attributes.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ServiceAccountAttributesResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> UpdateAsync(
        Guid organizationId,
        Guid serviceAccountId,
        SetServiceAccountAttributesRequest setServiceAccountAttributesRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(setServiceAccountAttributesRequest);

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
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/service-accounts/{serviceAccountIdSegment}/attributes",
            "service_accounts_attributes.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            setServiceAccountAttributesRequest,
            HyperfluidJsonContext.Default.SetServiceAccountAttributesRequest
        );
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse> CreateAsync(
        Guid organizationId,
        Guid serviceAccountId,
        AddServiceAccountAttributeRequest addServiceAccountAttributeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(addServiceAccountAttributeRequest);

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
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/service-accounts/{serviceAccountIdSegment}/attributes",
            "service_accounts_attributes.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            addServiceAccountAttributeRequest,
            HyperfluidJsonContext.Default.AddServiceAccountAttributeRequest
        );
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid serviceAccountId,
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
        var serviceAccountIdSegment = ApiRequest.EncodePathParam(
            "service_account_id",
            serviceAccountId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/service-accounts/{serviceAccountIdSegment}/attributes/{Uri.EscapeDataString(attribute)}",
            "service_accounts_attributes.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
