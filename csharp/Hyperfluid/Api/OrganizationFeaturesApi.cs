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

/// <summary>The <c>organization_features</c> operations, as <see cref="IHyperfluidClient.OrganizationFeatures"/> exposes them; mock it in tests.</summary>
public interface IOrganizationFeaturesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IOrganizationFeaturesApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Effective feature flags for the organization.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<OrgFeaturesResponse> ListOrgFeaturesAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>organization_features</c> operations, returning the status and headers of the response with its body.</summary>
public interface IOrganizationFeaturesApiWithRawResponse
{
    /// <summary><see cref="IOrganizationFeaturesApi.ListOrgFeaturesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<OrgFeaturesResponse>> ListOrgFeaturesAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>organization_features</c> operations. Get it from <see cref="HyperfluidClient.OrganizationFeatures"/>.</summary>
public sealed partial class OrganizationFeaturesApi : IOrganizationFeaturesApi
{
    internal OrganizationFeaturesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IOrganizationFeaturesApi.WithRawResponse"/>
    public OrganizationFeaturesApiWithRawResponse WithRawResponse { get; }

    IOrganizationFeaturesApiWithRawResponse IOrganizationFeaturesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<OrgFeaturesResponse> ListOrgFeaturesAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrgFeaturesAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>organization_features</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class OrganizationFeaturesApiWithRawResponse : IOrganizationFeaturesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal OrganizationFeaturesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<OrgFeaturesResponse>> ListOrgFeaturesAsync(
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
            $"/api/v1/orgs/{organizationIdSegment}/features",
            "organization_features.list_org_features"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.OrgFeaturesResponse,
            requestOptions,
            cancellationToken
        );
    }
}
