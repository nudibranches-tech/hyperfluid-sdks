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

/// <summary>The <c>service_accounts</c> operations, as <see cref="IHyperfluidClient.ServiceAccounts"/> exposes them; mock it in tests.</summary>
public interface IServiceAccountsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IServiceAccountsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/service-accounts/crd</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="createServiceAccountCrdRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ServiceAccount> CreateCrdAsync(
        Guid organizationId,
        CreateServiceAccountCrdRequestBody createServiceAccountCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Read the Keycloak-client settings of a service account.
    /// </summary>
    /// <remarks>
    /// These live on the <c>ServiceAccount</c> CRD, not in the console database: the
    /// database row holds identity and credential location, the CRD holds the
    /// desired client configuration the operator reconciles into Keycloak.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="clientId">The <c>client_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ServiceAccountCrdConfig> RetrieveCrdAsync(
        Guid organizationId,
        string clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PUT /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="clientId">The <c>client_id</c> path parameter.</param>
    /// <param name="updateServiceAccountCrdRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ServiceAccountCrdConfig> UpdateCrdAsync(
        Guid organizationId,
        string clientId,
        UpdateServiceAccountCrdRequestBody updateServiceAccountCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="clientId">The <c>client_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteCrdAsync(
        Guid organizationId,
        string clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Request a new Keycloak client secret for a service account.
    /// </summary>
    /// <remarks>
    /// <para>
    /// Records the request on the CRD and returns immediately — the operator does
    /// the rotation and republishes the credentials to the secret store. Poll the
    /// client configuration endpoint and wait for <c>secret_rotation_pending</c> to clear
    /// before downloading the new credentials.
    /// </para>
    /// <para>
    /// The previous secret stops working as soon as the operator applies this, so
    /// every consumer has to be handed the new one.
    /// </para>
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="clientId">The <c>client_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ServiceAccountCrdConfig> RotateSecretCrdAsync(
        Guid organizationId,
        string clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="serviceAccountId">The <c>service_account_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ServiceAccountAttributesResponse> ListAttributesAsync(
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
    Task UpdateAttributesAsync(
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
    Task CreateAttributeAsync(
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
    Task DeleteAttributeAsync(
        Guid organizationId,
        Guid serviceAccountId,
        string attribute,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/orgs/{organization_id}/service-accounts</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ListServiceAccountsResponseData> ListAsync(
        Guid organizationId,
        ServiceAccountsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="serviceAccountId">The <c>service_account_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<DownloadServiceAccountResponse> DownloadAsync(
        Guid organizationId,
        Guid serviceAccountId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>service_accounts</c> operations, returning the status and headers of the response with its body.</summary>
public interface IServiceAccountsApiWithRawResponse
{
    /// <summary><see cref="IServiceAccountsApi.CreateCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="createServiceAccountCrdRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ServiceAccount>> CreateCrdAsync(
        Guid organizationId,
        CreateServiceAccountCrdRequestBody createServiceAccountCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IServiceAccountsApi.RetrieveCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="clientId">The <c>client_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ServiceAccountCrdConfig>> RetrieveCrdAsync(
        Guid organizationId,
        string clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IServiceAccountsApi.UpdateCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="clientId">The <c>client_id</c> path parameter.</param>
    /// <param name="updateServiceAccountCrdRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ServiceAccountCrdConfig>> UpdateCrdAsync(
        Guid organizationId,
        string clientId,
        UpdateServiceAccountCrdRequestBody updateServiceAccountCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IServiceAccountsApi.DeleteCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="clientId">The <c>client_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteCrdAsync(
        Guid organizationId,
        string clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IServiceAccountsApi.RotateSecretCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="clientId">The <c>client_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ServiceAccountCrdConfig>> RotateSecretCrdAsync(
        Guid organizationId,
        string clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IServiceAccountsApi.ListAttributesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="serviceAccountId">The <c>service_account_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ServiceAccountAttributesResponse>> ListAttributesAsync(
        Guid organizationId,
        Guid serviceAccountId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IServiceAccountsApi.UpdateAttributesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="serviceAccountId">The <c>service_account_id</c> path parameter.</param>
    /// <param name="setServiceAccountAttributesRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> UpdateAttributesAsync(
        Guid organizationId,
        Guid serviceAccountId,
        SetServiceAccountAttributesRequest setServiceAccountAttributesRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IServiceAccountsApi.CreateAttributeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="serviceAccountId">The <c>service_account_id</c> path parameter.</param>
    /// <param name="addServiceAccountAttributeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> CreateAttributeAsync(
        Guid organizationId,
        Guid serviceAccountId,
        AddServiceAccountAttributeRequest addServiceAccountAttributeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IServiceAccountsApi.DeleteAttributeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="serviceAccountId">The <c>service_account_id</c> path parameter.</param>
    /// <param name="attribute">The <c>attribute</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAttributeAsync(
        Guid organizationId,
        Guid serviceAccountId,
        string attribute,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IServiceAccountsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ListServiceAccountsResponseData>> ListAsync(
        Guid organizationId,
        ServiceAccountsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IServiceAccountsApi.DownloadAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="serviceAccountId">The <c>service_account_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<DownloadServiceAccountResponse>> DownloadAsync(
        Guid organizationId,
        Guid serviceAccountId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>service_accounts</c> operations. Get it from <see cref="HyperfluidClient.ServiceAccounts"/>.</summary>
public sealed partial class ServiceAccountsApi : IServiceAccountsApi
{
    internal ServiceAccountsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IServiceAccountsApi.WithRawResponse"/>
    public ServiceAccountsApiWithRawResponse WithRawResponse { get; }

    IServiceAccountsApiWithRawResponse IServiceAccountsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<ServiceAccount> CreateCrdAsync(
        Guid organizationId,
        CreateServiceAccountCrdRequestBody createServiceAccountCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateCrdAsync(organizationId, createServiceAccountCrdRequestBody, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ServiceAccountCrdConfig> RetrieveCrdAsync(
        Guid organizationId,
        string clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveCrdAsync(organizationId, clientId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ServiceAccountCrdConfig> UpdateCrdAsync(
        Guid organizationId,
        string clientId,
        UpdateServiceAccountCrdRequestBody updateServiceAccountCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateCrdAsync(
                organizationId,
                clientId,
                updateServiceAccountCrdRequestBody,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteCrdAsync(
        Guid organizationId,
        string clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteCrdAsync(organizationId, clientId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<ServiceAccountCrdConfig> RotateSecretCrdAsync(
        Guid organizationId,
        string clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RotateSecretCrdAsync(organizationId, clientId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ServiceAccountAttributesResponse> ListAttributesAsync(
        Guid organizationId,
        Guid serviceAccountId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAttributesAsync(organizationId, serviceAccountId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task UpdateAttributesAsync(
        Guid organizationId,
        Guid serviceAccountId,
        SetServiceAccountAttributesRequest setServiceAccountAttributesRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.UpdateAttributesAsync(
            organizationId,
            serviceAccountId,
            setServiceAccountAttributesRequest,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public Task CreateAttributeAsync(
        Guid organizationId,
        Guid serviceAccountId,
        AddServiceAccountAttributeRequest addServiceAccountAttributeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.CreateAttributeAsync(
            organizationId,
            serviceAccountId,
            addServiceAccountAttributeRequest,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public Task DeleteAttributeAsync(
        Guid organizationId,
        Guid serviceAccountId,
        string attribute,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.DeleteAttributeAsync(
            organizationId,
            serviceAccountId,
            attribute,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public async Task<ListServiceAccountsResponseData> ListAsync(
        Guid organizationId,
        ServiceAccountsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<DownloadServiceAccountResponse> DownloadAsync(
        Guid organizationId,
        Guid serviceAccountId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .DownloadAsync(organizationId, serviceAccountId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>service_accounts</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ServiceAccountsApiWithRawResponse : IServiceAccountsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ServiceAccountsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ServiceAccount>> CreateCrdAsync(
        Guid organizationId,
        CreateServiceAccountCrdRequestBody createServiceAccountCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createServiceAccountCrdRequestBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/service-accounts/crd",
            "service_accounts.create_crd"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            createServiceAccountCrdRequestBody,
            HyperfluidJsonContext.Default.CreateServiceAccountCrdRequestBody
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ServiceAccount,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ServiceAccountCrdConfig>> RetrieveCrdAsync(
        Guid organizationId,
        string clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(clientId);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/service-accounts/crd/{Uri.EscapeDataString(clientId)}",
            "service_accounts.retrieve_crd"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ServiceAccountCrdConfig,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ServiceAccountCrdConfig>> UpdateCrdAsync(
        Guid organizationId,
        string clientId,
        UpdateServiceAccountCrdRequestBody updateServiceAccountCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(clientId);
        ArgumentNullException.ThrowIfNull(updateServiceAccountCrdRequestBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/service-accounts/crd/{Uri.EscapeDataString(clientId)}",
            "service_accounts.update_crd"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            updateServiceAccountCrdRequestBody,
            HyperfluidJsonContext.Default.UpdateServiceAccountCrdRequestBody
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ServiceAccountCrdConfig,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteCrdAsync(
        Guid organizationId,
        string clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(clientId);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/service-accounts/crd/{Uri.EscapeDataString(clientId)}",
            "service_accounts.delete_crd"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ServiceAccountCrdConfig>> RotateSecretCrdAsync(
        Guid organizationId,
        string clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(clientId);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/service-accounts/crd/{Uri.EscapeDataString(clientId)}/rotate-secret",
            "service_accounts.rotate_secret_crd"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ServiceAccountCrdConfig,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ServiceAccountAttributesResponse>> ListAttributesAsync(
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
            "service_accounts.list_attributes"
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
    public Task<ApiResponse> UpdateAttributesAsync(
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
            "service_accounts.update_attributes"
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
    public Task<ApiResponse> CreateAttributeAsync(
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
            "service_accounts.create_attribute"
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
    public Task<ApiResponse> DeleteAttributeAsync(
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
            "service_accounts.delete_attribute"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ListServiceAccountsResponseData>> ListAsync(
        Guid organizationId,
        ServiceAccountsListOptions? options = null,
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
            $"/api/v1/orgs/{organizationIdSegment}/service-accounts",
            "service_accounts.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("name", options?.Name);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ListServiceAccountsResponseData,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<DownloadServiceAccountResponse>> DownloadAsync(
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
            $"/api/v1/orgs/{organizationIdSegment}/service-accounts/{serviceAccountIdSegment}/download",
            "service_accounts.download"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.DownloadServiceAccountResponse,
            requestOptions,
            cancellationToken
        );
    }
}
