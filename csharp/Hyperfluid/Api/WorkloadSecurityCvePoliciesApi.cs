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

/// <summary>The <c>workload_security.cve_policies</c> operations, as <see cref="IWorkloadSecurityApi.CvePolicies"/> exposes them; mock it in tests.</summary>
public interface IWorkloadSecurityCvePoliciesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IWorkloadSecurityCvePoliciesApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>rules</c> operations.</summary>
    IWorkloadSecurityCvePoliciesRulesApi Rules { get; }

    /// <summary>
    /// The CVE policy rules that apply to the organization: the platform's
    /// (read-only) and its own.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<OrgCvePolicyView> RetrieveAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The organization's CVE policy violations and what was done about them.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<CveEnforcement>> ListEnforcementsAsync(
        Guid organizationId,
        WorkloadSecurityCvePoliciesListEnforcementsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>workload_security.cve_policies</c> operations, returning the status and headers of the response with its body.</summary>
public interface IWorkloadSecurityCvePoliciesApiWithRawResponse
{
    /// <summary>The <c>rules</c> operations, returning the status and headers of the response with its body.</summary>
    IWorkloadSecurityCvePoliciesRulesApiWithRawResponse Rules { get; }

    /// <summary><see cref="IWorkloadSecurityCvePoliciesApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<OrgCvePolicyView>> RetrieveAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IWorkloadSecurityCvePoliciesApi.ListEnforcementsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<CveEnforcement>>> ListEnforcementsAsync(
        Guid organizationId,
        WorkloadSecurityCvePoliciesListEnforcementsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>workload_security.cve_policies</c> operations. Get it from <see cref="WorkloadSecurityApi.CvePolicies"/>.</summary>
public sealed partial class WorkloadSecurityCvePoliciesApi : IWorkloadSecurityCvePoliciesApi
{
    internal WorkloadSecurityCvePoliciesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Rules = new(transport);
    }

    /// <inheritdoc cref="IWorkloadSecurityCvePoliciesApi.WithRawResponse"/>
    public WorkloadSecurityCvePoliciesApiWithRawResponse WithRawResponse { get; }

    IWorkloadSecurityCvePoliciesApiWithRawResponse IWorkloadSecurityCvePoliciesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IWorkloadSecurityCvePoliciesApi.Rules"/>
    public WorkloadSecurityCvePoliciesRulesApi Rules { get; }

    IWorkloadSecurityCvePoliciesRulesApi IWorkloadSecurityCvePoliciesApi.Rules => Rules;

    /// <inheritdoc/>
    public async Task<OrgCvePolicyView> RetrieveAsync(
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
    public async Task<List<CveEnforcement>> ListEnforcementsAsync(
        Guid organizationId,
        WorkloadSecurityCvePoliciesListEnforcementsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListEnforcementsAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>workload_security.cve_policies</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class WorkloadSecurityCvePoliciesApiWithRawResponse : IWorkloadSecurityCvePoliciesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal WorkloadSecurityCvePoliciesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Rules = new(transport);
    }

    /// <inheritdoc cref="IWorkloadSecurityCvePoliciesApiWithRawResponse.Rules"/>
    public WorkloadSecurityCvePoliciesRulesApiWithRawResponse Rules { get; }

    IWorkloadSecurityCvePoliciesRulesApiWithRawResponse IWorkloadSecurityCvePoliciesApiWithRawResponse.Rules => Rules;

    /// <inheritdoc/>
    public Task<ApiResponse<OrgCvePolicyView>> RetrieveAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/workload-security/cve-policies",
            "workload_security_cve_policies.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.OrgCvePolicyView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<CveEnforcement>>> ListEnforcementsAsync(
        Guid organizationId,
        WorkloadSecurityCvePoliciesListEnforcementsOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/workload-security/cve-policies/enforcements",
            "workload_security_cve_policies.list_enforcements"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("include_released", options?.IncludeReleased);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListCveEnforcement,
            requestOptions,
            cancellationToken
        );
    }
}
