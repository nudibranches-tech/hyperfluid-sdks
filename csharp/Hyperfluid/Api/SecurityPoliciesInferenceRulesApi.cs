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

/// <summary>The <c>security_policies.inference_rules</c> operations, as <see cref="ISecurityPoliciesApi.InferenceRules"/> exposes them; mock it in tests.</summary>
public interface ISecurityPoliciesInferenceRulesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ISecurityPoliciesInferenceRulesApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// The organization's inference routing rules: the value in force of each, where it comes from,
    /// whether the organization may set it, and the platform vocabulary a certification comes from.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<InferenceRulesView> RetrieveAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Set the organization's inference routing rules. Requires <c>organization:set_inference_rules</c>.
    /// </summary>
    /// <remarks>
    /// Only the fields sent change; they are written in dependency order (overflow to the federation
    /// before overflow to external providers), and each change is recorded in the organization's
    /// audit log as <c>SecurityRuleChanged</c>. A value equal to the one in force is not written.
    /// Federation must be enabled on the installation; external overflow turns on only while
    /// federation overflow is on after the save; a certification comes from the platform vocabulary,
    /// and the certifications the platform requires of every organization stay.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="setInferenceRulesBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<InferenceRulesView> UpdateAsync(
        Guid organizationId,
        SetInferenceRulesBody setInferenceRulesBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>security_policies.inference_rules</c> operations, returning the status and headers of the response with its body.</summary>
public interface ISecurityPoliciesInferenceRulesApiWithRawResponse
{
    /// <summary><see cref="ISecurityPoliciesInferenceRulesApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<InferenceRulesView>> RetrieveAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISecurityPoliciesInferenceRulesApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="setInferenceRulesBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<InferenceRulesView>> UpdateAsync(
        Guid organizationId,
        SetInferenceRulesBody setInferenceRulesBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>security_policies.inference_rules</c> operations. Get it from <see cref="SecurityPoliciesApi.InferenceRules"/>.</summary>
public sealed partial class SecurityPoliciesInferenceRulesApi : ISecurityPoliciesInferenceRulesApi
{
    internal SecurityPoliciesInferenceRulesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ISecurityPoliciesInferenceRulesApi.WithRawResponse"/>
    public SecurityPoliciesInferenceRulesApiWithRawResponse WithRawResponse { get; }

    ISecurityPoliciesInferenceRulesApiWithRawResponse ISecurityPoliciesInferenceRulesApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<InferenceRulesView> RetrieveAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<InferenceRulesView> UpdateAsync(
        Guid organizationId,
        SetInferenceRulesBody setInferenceRulesBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(organizationId, setInferenceRulesBody, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>security_policies.inference_rules</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class SecurityPoliciesInferenceRulesApiWithRawResponse : ISecurityPoliciesInferenceRulesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal SecurityPoliciesInferenceRulesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<InferenceRulesView>> RetrieveAsync(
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
            $"/api/v1/orgs/{organizationIdSegment}/security-policies/inference-rules",
            "security_policies_inference_rules.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.InferenceRulesView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<InferenceRulesView>> UpdateAsync(
        Guid organizationId,
        SetInferenceRulesBody setInferenceRulesBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(setInferenceRulesBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/orgs/{organizationIdSegment}/security-policies/inference-rules",
            "security_policies_inference_rules.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(setInferenceRulesBody, HyperfluidJsonContext.Default.SetInferenceRulesBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.InferenceRulesView,
            requestOptions,
            cancellationToken
        );
    }
}
