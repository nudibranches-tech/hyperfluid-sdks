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

/// <summary>The <c>orgs</c> operations, as <see cref="IHyperfluidClient.Orgs"/> exposes them; mock it in tests.</summary>
public interface IOrgsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IOrgsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/orgs/{organization_id}/data-docks</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<DataDock>> ListDataDocksAsync(
        Guid organizationId,
        OrgsListDataDocksOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/orgs/{organization_id}/data-docks/refresh</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<RefreshDataDocksResponse> RefreshDataDocksAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>orgs</c> operations, returning the status and headers of the response with its body.</summary>
public interface IOrgsApiWithRawResponse
{
    /// <summary><see cref="IOrgsApi.ListDataDocksAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<DataDock>>> ListDataDocksAsync(
        Guid organizationId,
        OrgsListDataDocksOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOrgsApi.RefreshDataDocksAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<RefreshDataDocksResponse>> RefreshDataDocksAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>orgs</c> operations. Get it from <see cref="HyperfluidClient.Orgs"/>.</summary>
public sealed partial class OrgsApi : IOrgsApi
{
    internal OrgsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IOrgsApi.WithRawResponse"/>
    public OrgsApiWithRawResponse WithRawResponse { get; }

    IOrgsApiWithRawResponse IOrgsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<DataDock>> ListDataDocksAsync(
        Guid organizationId,
        OrgsListDataDocksOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDataDocksAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<RefreshDataDocksResponse> RefreshDataDocksAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RefreshDataDocksAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>orgs</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class OrgsApiWithRawResponse : IOrgsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal OrgsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<DataDock>>> ListDataDocksAsync(
        Guid organizationId,
        OrgsListDataDocksOptions? options = null,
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
            $"/api/v1/orgs/{organizationIdSegment}/data-docks",
            "orgs.list_data_docks"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("slug", options?.Slug);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListDataDock,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<RefreshDataDocksResponse>> RefreshDataDocksAsync(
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
            HttpMethod.Post,
            $"/api/v1/orgs/{organizationIdSegment}/data-docks/refresh",
            "orgs.refresh_data_docks"
        );
        request.Security =
        [
            ["api_key"],
        ];
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.RefreshDataDocksResponse,
            requestOptions,
            cancellationToken
        );
    }
}
