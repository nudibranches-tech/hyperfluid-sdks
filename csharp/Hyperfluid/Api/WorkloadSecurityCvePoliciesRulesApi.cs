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

/// <summary>The <c>workload_security.cve_policies.rules</c> operations, as <see cref="IWorkloadSecurityCvePoliciesApi.Rules"/> exposes them; mock it in tests.</summary>
public interface IWorkloadSecurityCvePoliciesRulesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IWorkloadSecurityCvePoliciesRulesApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Add an organization rule. It applies on top of the platform's: an
    /// organization can tighten its posture, never loosen it.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="cveRuleInput">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CveRule> CreateAsync(
        Guid organizationId,
        CveRuleInput cveRuleInput,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PUT /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="ruleId">The <c>rule_id</c> path parameter.</param>
    /// <param name="cveRuleInput">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CveRule> UpdateAsync(
        Guid organizationId,
        Guid ruleId,
        CveRuleInput cveRuleInput,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="ruleId">The <c>rule_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid organizationId,
        Guid ruleId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>workload_security.cve_policies.rules</c> operations, returning the status and headers of the response with its body.</summary>
public interface IWorkloadSecurityCvePoliciesRulesApiWithRawResponse
{
    /// <summary><see cref="IWorkloadSecurityCvePoliciesRulesApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="cveRuleInput">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CveRule>> CreateAsync(
        Guid organizationId,
        CveRuleInput cveRuleInput,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IWorkloadSecurityCvePoliciesRulesApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="ruleId">The <c>rule_id</c> path parameter.</param>
    /// <param name="cveRuleInput">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CveRule>> UpdateAsync(
        Guid organizationId,
        Guid ruleId,
        CveRuleInput cveRuleInput,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IWorkloadSecurityCvePoliciesRulesApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="ruleId">The <c>rule_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid ruleId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>workload_security.cve_policies.rules</c> operations. Get it from <see cref="WorkloadSecurityCvePoliciesApi.Rules"/>.</summary>
public sealed partial class WorkloadSecurityCvePoliciesRulesApi : IWorkloadSecurityCvePoliciesRulesApi
{
    internal WorkloadSecurityCvePoliciesRulesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IWorkloadSecurityCvePoliciesRulesApi.WithRawResponse"/>
    public WorkloadSecurityCvePoliciesRulesApiWithRawResponse WithRawResponse { get; }

    IWorkloadSecurityCvePoliciesRulesApiWithRawResponse IWorkloadSecurityCvePoliciesRulesApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<CveRule> CreateAsync(
        Guid organizationId,
        CveRuleInput cveRuleInput,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(organizationId, cveRuleInput, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CveRule> UpdateAsync(
        Guid organizationId,
        Guid ruleId,
        CveRuleInput cveRuleInput,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(organizationId, ruleId, cveRuleInput, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid organizationId,
        Guid ruleId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(organizationId, ruleId, requestOptions, cancellationToken);
}

/// <summary>The <c>workload_security.cve_policies.rules</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class WorkloadSecurityCvePoliciesRulesApiWithRawResponse
    : IWorkloadSecurityCvePoliciesRulesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal WorkloadSecurityCvePoliciesRulesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CveRule>> CreateAsync(
        Guid organizationId,
        CveRuleInput cveRuleInput,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(cveRuleInput);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/workload-security/cve-policies/rules",
            "workload_security_cve_policies_rules.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(cveRuleInput, HyperfluidJsonContext.Default.CveRuleInput);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CveRule,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CveRule>> UpdateAsync(
        Guid organizationId,
        Guid ruleId,
        CveRuleInput cveRuleInput,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(cveRuleInput);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var ruleIdSegment = ApiRequest.EncodePathParam(
            "rule_id",
            ruleId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/workload-security/cve-policies/rules/{ruleIdSegment}",
            "workload_security_cve_policies_rules.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(cveRuleInput, HyperfluidJsonContext.Default.CveRuleInput);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CveRule,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid ruleId,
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
        var ruleIdSegment = ApiRequest.EncodePathParam(
            "rule_id",
            ruleId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/workload-security/cve-policies/rules/{ruleIdSegment}",
            "workload_security_cve_policies_rules.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
