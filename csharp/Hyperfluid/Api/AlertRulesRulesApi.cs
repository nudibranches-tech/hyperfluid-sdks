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

/// <summary>The <c>alert_rules.rules</c> operations, as <see cref="IAlertRulesApi.Rules"/> exposes them; mock it in tests.</summary>
public interface IAlertRulesRulesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAlertRulesRulesApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/alerting/rules</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<AlertRuleDto>> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/alerting/rules</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="alertRuleBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AlertRuleDto> CreateAsync(
        Guid organizationId,
        AlertRuleBody alertRuleBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PUT /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="ruleId">The <c>rule_id</c> path parameter.</param>
    /// <param name="alertRuleBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AlertRuleDto> UpdateAsync(
        Guid organizationId,
        Guid ruleId,
        AlertRuleBody alertRuleBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="ruleId">The <c>rule_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid organizationId,
        Guid ruleId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>alert_rules.rules</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAlertRulesRulesApiWithRawResponse
{
    /// <summary><see cref="IAlertRulesRulesApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<AlertRuleDto>>> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAlertRulesRulesApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="alertRuleBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AlertRuleDto>> CreateAsync(
        Guid organizationId,
        AlertRuleBody alertRuleBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAlertRulesRulesApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="ruleId">The <c>rule_id</c> path parameter.</param>
    /// <param name="alertRuleBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AlertRuleDto>> UpdateAsync(
        Guid organizationId,
        Guid ruleId,
        AlertRuleBody alertRuleBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAlertRulesRulesApi.DeleteAsync"/>, with the status and headers of the response.</summary>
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

/// <summary>The <c>alert_rules.rules</c> operations. Get it from <see cref="AlertRulesApi.Rules"/>.</summary>
public sealed partial class AlertRulesRulesApi : IAlertRulesRulesApi
{
    internal AlertRulesRulesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IAlertRulesRulesApi.WithRawResponse"/>
    public AlertRulesRulesApiWithRawResponse WithRawResponse { get; }

    IAlertRulesRulesApiWithRawResponse IAlertRulesRulesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<AlertRuleDto>> ListAsync(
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
    public async Task<AlertRuleDto> CreateAsync(
        Guid organizationId,
        AlertRuleBody alertRuleBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(organizationId, alertRuleBody, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AlertRuleDto> UpdateAsync(
        Guid organizationId,
        Guid ruleId,
        AlertRuleBody alertRuleBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(organizationId, ruleId, alertRuleBody, requestOptions, cancellationToken)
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

/// <summary>The <c>alert_rules.rules</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AlertRulesRulesApiWithRawResponse : IAlertRulesRulesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AlertRulesRulesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<AlertRuleDto>>> ListAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/alerting/rules",
            "alert_rules_rules.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListAlertRuleDto,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AlertRuleDto>> CreateAsync(
        Guid organizationId,
        AlertRuleBody alertRuleBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(alertRuleBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/alerting/rules",
            "alert_rules_rules.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(alertRuleBody, HyperfluidJsonContext.Default.AlertRuleBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AlertRuleDto,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AlertRuleDto>> UpdateAsync(
        Guid organizationId,
        Guid ruleId,
        AlertRuleBody alertRuleBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(alertRuleBody);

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
            $"/api/v1/organizations/{organizationIdSegment}/alerting/rules/{ruleIdSegment}",
            "alert_rules_rules.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(alertRuleBody, HyperfluidJsonContext.Default.AlertRuleBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AlertRuleDto,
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
            $"/api/v1/organizations/{organizationIdSegment}/alerting/rules/{ruleIdSegment}",
            "alert_rules_rules.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
