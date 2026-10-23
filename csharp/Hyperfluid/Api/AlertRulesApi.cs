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

    /// <summary>The <c>rules</c> operations.</summary>
    IAlertRulesRulesApi Rules { get; }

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
}

/// <summary>The <c>alert_rules</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAlertRulesApiWithRawResponse
{
    /// <summary>The <c>rules</c> operations, returning the status and headers of the response with its body.</summary>
    IAlertRulesRulesApiWithRawResponse Rules { get; }

    /// <summary><see cref="IAlertRulesApi.ListOrganizationAlertingAlertablePanelsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<AlertablePanelDto>>> ListOrganizationAlertingAlertablePanelsAsync(
        Guid organizationId,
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
        Rules = new(transport);
    }

    /// <inheritdoc cref="IAlertRulesApi.WithRawResponse"/>
    public AlertRulesApiWithRawResponse WithRawResponse { get; }

    IAlertRulesApiWithRawResponse IAlertRulesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IAlertRulesApi.Rules"/>
    public AlertRulesRulesApi Rules { get; }

    IAlertRulesRulesApi IAlertRulesApi.Rules => Rules;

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
}

/// <summary>The <c>alert_rules</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AlertRulesApiWithRawResponse : IAlertRulesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AlertRulesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Rules = new(transport);
    }

    /// <inheritdoc cref="IAlertRulesApiWithRawResponse.Rules"/>
    public AlertRulesRulesApiWithRawResponse Rules { get; }

    IAlertRulesRulesApiWithRawResponse IAlertRulesApiWithRawResponse.Rules => Rules;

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
}
