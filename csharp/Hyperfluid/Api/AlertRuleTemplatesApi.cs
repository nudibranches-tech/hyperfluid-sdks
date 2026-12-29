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

/// <summary>The <c>alert_rule_templates</c> operations, as <see cref="IHyperfluidClient.AlertRuleTemplates"/> exposes them; mock it in tests.</summary>
public interface IAlertRuleTemplatesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAlertRuleTemplatesApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/alert-rule-templates</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AlertRuleTemplatesResponse> ListAsync(
        Guid organizationId,
        AlertRuleTemplatesListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/alert-rule-templates/{template_id}/instantiate</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="templateId">The <c>template_id</c> path parameter.</param>
    /// <param name="instantiateAlertRuleTemplateBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AlertRuleDto> InstantiateAsync(
        Guid organizationId,
        string templateId,
        InstantiateAlertRuleTemplateBody instantiateAlertRuleTemplateBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>alert_rule_templates</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAlertRuleTemplatesApiWithRawResponse
{
    /// <summary><see cref="IAlertRuleTemplatesApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AlertRuleTemplatesResponse>> ListAsync(
        Guid organizationId,
        AlertRuleTemplatesListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAlertRuleTemplatesApi.InstantiateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="templateId">The <c>template_id</c> path parameter.</param>
    /// <param name="instantiateAlertRuleTemplateBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AlertRuleDto>> InstantiateAsync(
        Guid organizationId,
        string templateId,
        InstantiateAlertRuleTemplateBody instantiateAlertRuleTemplateBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>alert_rule_templates</c> operations. Get it from <see cref="HyperfluidClient.AlertRuleTemplates"/>.</summary>
public sealed partial class AlertRuleTemplatesApi : IAlertRuleTemplatesApi
{
    internal AlertRuleTemplatesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IAlertRuleTemplatesApi.WithRawResponse"/>
    public AlertRuleTemplatesApiWithRawResponse WithRawResponse { get; }

    IAlertRuleTemplatesApiWithRawResponse IAlertRuleTemplatesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<AlertRuleTemplatesResponse> ListAsync(
        Guid organizationId,
        AlertRuleTemplatesListOptions? options = null,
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
    public async Task<AlertRuleDto> InstantiateAsync(
        Guid organizationId,
        string templateId,
        InstantiateAlertRuleTemplateBody instantiateAlertRuleTemplateBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .InstantiateAsync(
                organizationId,
                templateId,
                instantiateAlertRuleTemplateBody,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>alert_rule_templates</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AlertRuleTemplatesApiWithRawResponse : IAlertRuleTemplatesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AlertRuleTemplatesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AlertRuleTemplatesResponse>> ListAsync(
        Guid organizationId,
        AlertRuleTemplatesListOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/alert-rule-templates",
            "alert_rule_templates.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("resource_kind", options?.ResourceKind);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AlertRuleTemplatesResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AlertRuleDto>> InstantiateAsync(
        Guid organizationId,
        string templateId,
        InstantiateAlertRuleTemplateBody instantiateAlertRuleTemplateBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(templateId);
        ArgumentNullException.ThrowIfNull(instantiateAlertRuleTemplateBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/alert-rule-templates/{Uri.EscapeDataString(templateId)}/instantiate",
            "alert_rule_templates.instantiate"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            instantiateAlertRuleTemplateBody,
            HyperfluidJsonContext.Default.InstantiateAlertRuleTemplateBody
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AlertRuleDto,
            requestOptions,
            cancellationToken
        );
    }
}
