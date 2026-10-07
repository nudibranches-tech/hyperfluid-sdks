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

/// <summary>The <c>alert_rules</c> operations, as <see cref="IHyperfluidClient.AlertRules"/> exposes them; mock it in tests.</summary>
public interface IAlertRulesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAlertRulesApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/alerting/alertable-panels</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<AlertablePanelDto>> ListOrganizationAlertingAlertablePanelsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/alerting/rules</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<AlertRuleDto>> ListOrganizationAlertingRulesAsync(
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
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AlertRuleDto> CreateOrganizationAlertingRuleAsync(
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
    Task<AlertRuleDto> UpdateOrganizationAlertingRuleAsync(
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
    Task DeleteOrganizationAlertingRuleAsync(
        Guid organizationId,
        Guid ruleId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>alert_rules</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAlertRulesApiWithRawResponse
{
    /// <summary><see cref="IAlertRulesApi.ListOrganizationAlertingAlertablePanelsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<AlertablePanelDto>>> ListOrganizationAlertingAlertablePanelsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAlertRulesApi.ListOrganizationAlertingRulesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<AlertRuleDto>>> ListOrganizationAlertingRulesAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAlertRulesApi.CreateOrganizationAlertingRuleAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="alertRuleBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AlertRuleDto>> CreateOrganizationAlertingRuleAsync(
        Guid organizationId,
        AlertRuleBody alertRuleBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAlertRulesApi.UpdateOrganizationAlertingRuleAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="ruleId">The <c>rule_id</c> path parameter.</param>
    /// <param name="alertRuleBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AlertRuleDto>> UpdateOrganizationAlertingRuleAsync(
        Guid organizationId,
        Guid ruleId,
        AlertRuleBody alertRuleBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAlertRulesApi.DeleteOrganizationAlertingRuleAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="ruleId">The <c>rule_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteOrganizationAlertingRuleAsync(
        Guid organizationId,
        Guid ruleId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>alert_rules</c> operations. Get it from <see cref="HyperfluidClient.AlertRules"/>.</summary>
public sealed partial class AlertRulesApi : IAlertRulesApi
{
    internal AlertRulesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IAlertRulesApi.WithRawResponse"/>
    public AlertRulesApiWithRawResponse WithRawResponse { get; }

    IAlertRulesApiWithRawResponse IAlertRulesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<AlertablePanelDto>> ListOrganizationAlertingAlertablePanelsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationAlertingAlertablePanelsAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<AlertRuleDto>> ListOrganizationAlertingRulesAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationAlertingRulesAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AlertRuleDto> CreateOrganizationAlertingRuleAsync(
        Guid organizationId,
        AlertRuleBody alertRuleBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateOrganizationAlertingRuleAsync(organizationId, alertRuleBody, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AlertRuleDto> UpdateOrganizationAlertingRuleAsync(
        Guid organizationId,
        Guid ruleId,
        AlertRuleBody alertRuleBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateOrganizationAlertingRuleAsync(
                organizationId,
                ruleId,
                alertRuleBody,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteOrganizationAlertingRuleAsync(
        Guid organizationId,
        Guid ruleId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteOrganizationAlertingRuleAsync(organizationId, ruleId, requestOptions, cancellationToken);
}

/// <summary>The <c>alert_rules</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AlertRulesApiWithRawResponse : IAlertRulesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AlertRulesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<AlertablePanelDto>>> ListOrganizationAlertingAlertablePanelsAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/alerting/alertable-panels",
            "alert_rules.list_organization_alerting_alertable_panels"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListAlertablePanelDto,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<AlertRuleDto>>> ListOrganizationAlertingRulesAsync(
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
            "alert_rules.list_organization_alerting_rules"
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
    public Task<ApiResponse<AlertRuleDto>> CreateOrganizationAlertingRuleAsync(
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
            "alert_rules.create_organization_alerting_rule"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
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
    public Task<ApiResponse<AlertRuleDto>> UpdateOrganizationAlertingRuleAsync(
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
            "alert_rules.update_organization_alerting_rule"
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
    public Task<ApiResponse> DeleteOrganizationAlertingRuleAsync(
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
            "alert_rules.delete_organization_alerting_rule"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
