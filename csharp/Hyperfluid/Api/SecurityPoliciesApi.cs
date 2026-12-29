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

/// <summary>The <c>security_policies</c> operations, as <see cref="IHyperfluidClient.SecurityPolicies"/> exposes them; mock it in tests.</summary>
public interface ISecurityPoliciesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ISecurityPoliciesApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>inference_rules</c> operations.</summary>
    ISecurityPoliciesInferenceRulesApi InferenceRules { get; }

    /// <summary>
    /// Effective security policies for the organization.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<OrgSecurityPoliciesResponse> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>security_policies</c> operations, returning the status and headers of the response with its body.</summary>
public interface ISecurityPoliciesApiWithRawResponse
{
    /// <summary>The <c>inference_rules</c> operations, returning the status and headers of the response with its body.</summary>
    ISecurityPoliciesInferenceRulesApiWithRawResponse InferenceRules { get; }

    /// <summary><see cref="ISecurityPoliciesApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<OrgSecurityPoliciesResponse>> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>security_policies</c> operations. Get it from <see cref="HyperfluidClient.SecurityPolicies"/>.</summary>
public sealed partial class SecurityPoliciesApi : ISecurityPoliciesApi
{
    internal SecurityPoliciesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        InferenceRules = new(transport);
    }

    /// <inheritdoc cref="ISecurityPoliciesApi.WithRawResponse"/>
    public SecurityPoliciesApiWithRawResponse WithRawResponse { get; }

    ISecurityPoliciesApiWithRawResponse ISecurityPoliciesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="ISecurityPoliciesApi.InferenceRules"/>
    public SecurityPoliciesInferenceRulesApi InferenceRules { get; }

    ISecurityPoliciesInferenceRulesApi ISecurityPoliciesApi.InferenceRules => InferenceRules;

    /// <inheritdoc/>
    public async Task<OrgSecurityPoliciesResponse> ListAsync(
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
}

/// <summary>The <c>security_policies</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class SecurityPoliciesApiWithRawResponse : ISecurityPoliciesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal SecurityPoliciesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        InferenceRules = new(transport);
    }

    /// <inheritdoc cref="ISecurityPoliciesApiWithRawResponse.InferenceRules"/>
    public SecurityPoliciesInferenceRulesApiWithRawResponse InferenceRules { get; }

    ISecurityPoliciesInferenceRulesApiWithRawResponse ISecurityPoliciesApiWithRawResponse.InferenceRules =>
        InferenceRules;

    /// <inheritdoc/>
    public Task<ApiResponse<OrgSecurityPoliciesResponse>> ListAsync(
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
            $"/api/v1/orgs/{organizationIdSegment}/security-policies",
            "security_policies.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.OrgSecurityPoliciesResponse,
            requestOptions,
            cancellationToken
        );
    }
}
