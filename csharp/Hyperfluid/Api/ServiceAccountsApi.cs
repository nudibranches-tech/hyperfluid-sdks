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

    /// <summary>The <c>attributes</c> operations.</summary>
    IServiceAccountsAttributesApi Attributes { get; }

    /// <summary>The <c>crd</c> operations.</summary>
    IServiceAccountsCrdApi Crd { get; }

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
    /// <summary>The <c>attributes</c> operations, returning the status and headers of the response with its body.</summary>
    IServiceAccountsAttributesApiWithRawResponse Attributes { get; }

    /// <summary>The <c>crd</c> operations, returning the status and headers of the response with its body.</summary>
    IServiceAccountsCrdApiWithRawResponse Crd { get; }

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
        Attributes = new(transport);
        Crd = new(transport);
    }

    /// <inheritdoc cref="IServiceAccountsApi.WithRawResponse"/>
    public ServiceAccountsApiWithRawResponse WithRawResponse { get; }

    IServiceAccountsApiWithRawResponse IServiceAccountsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IServiceAccountsApi.Attributes"/>
    public ServiceAccountsAttributesApi Attributes { get; }

    IServiceAccountsAttributesApi IServiceAccountsApi.Attributes => Attributes;

    /// <inheritdoc cref="IServiceAccountsApi.Crd"/>
    public ServiceAccountsCrdApi Crd { get; }

    IServiceAccountsCrdApi IServiceAccountsApi.Crd => Crd;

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
        Attributes = new(transport);
        Crd = new(transport);
    }

    /// <inheritdoc cref="IServiceAccountsApiWithRawResponse.Attributes"/>
    public ServiceAccountsAttributesApiWithRawResponse Attributes { get; }

    IServiceAccountsAttributesApiWithRawResponse IServiceAccountsApiWithRawResponse.Attributes => Attributes;

    /// <inheritdoc cref="IServiceAccountsApiWithRawResponse.Crd"/>
    public ServiceAccountsCrdApiWithRawResponse Crd { get; }

    IServiceAccountsCrdApiWithRawResponse IServiceAccountsApiWithRawResponse.Crd => Crd;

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
