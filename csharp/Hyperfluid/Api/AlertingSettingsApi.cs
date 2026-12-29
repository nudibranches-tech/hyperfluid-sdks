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

/// <summary>The <c>alerting_settings</c> operations, as <see cref="IHyperfluidClient.AlertingSettings"/> exposes them; mock it in tests.</summary>
public interface IAlertingSettingsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAlertingSettingsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>bindings</c> operations.</summary>
    IAlertingSettingsBindingsApi Bindings { get; }

    /// <summary>The <c>channels</c> operations.</summary>
    IAlertingSettingsChannelsApi Channels { get; }

    /// <summary>The <c>thresholds</c> operations.</summary>
    IAlertingSettingsThresholdsApi Thresholds { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/alerting/events</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<AlertEventDto>> ListOrganizationAlertingEventsAsync(
        Guid organizationId,
        AlertingSettingsListOrganizationAlertingEventsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>alerting_settings</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAlertingSettingsApiWithRawResponse
{
    /// <summary>The <c>bindings</c> operations, returning the status and headers of the response with its body.</summary>
    IAlertingSettingsBindingsApiWithRawResponse Bindings { get; }

    /// <summary>The <c>channels</c> operations, returning the status and headers of the response with its body.</summary>
    IAlertingSettingsChannelsApiWithRawResponse Channels { get; }

    /// <summary>The <c>thresholds</c> operations, returning the status and headers of the response with its body.</summary>
    IAlertingSettingsThresholdsApiWithRawResponse Thresholds { get; }

    /// <summary><see cref="IAlertingSettingsApi.ListOrganizationAlertingEventsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<AlertEventDto>>> ListOrganizationAlertingEventsAsync(
        Guid organizationId,
        AlertingSettingsListOrganizationAlertingEventsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>alerting_settings</c> operations. Get it from <see cref="HyperfluidClient.AlertingSettings"/>.</summary>
public sealed partial class AlertingSettingsApi : IAlertingSettingsApi
{
    internal AlertingSettingsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Bindings = new(transport);
        Channels = new(transport);
        Thresholds = new(transport);
    }

    /// <inheritdoc cref="IAlertingSettingsApi.WithRawResponse"/>
    public AlertingSettingsApiWithRawResponse WithRawResponse { get; }

    IAlertingSettingsApiWithRawResponse IAlertingSettingsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IAlertingSettingsApi.Bindings"/>
    public AlertingSettingsBindingsApi Bindings { get; }

    IAlertingSettingsBindingsApi IAlertingSettingsApi.Bindings => Bindings;

    /// <inheritdoc cref="IAlertingSettingsApi.Channels"/>
    public AlertingSettingsChannelsApi Channels { get; }

    IAlertingSettingsChannelsApi IAlertingSettingsApi.Channels => Channels;

    /// <inheritdoc cref="IAlertingSettingsApi.Thresholds"/>
    public AlertingSettingsThresholdsApi Thresholds { get; }

    IAlertingSettingsThresholdsApi IAlertingSettingsApi.Thresholds => Thresholds;

    /// <inheritdoc/>
    public async Task<List<AlertEventDto>> ListOrganizationAlertingEventsAsync(
        Guid organizationId,
        AlertingSettingsListOrganizationAlertingEventsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationAlertingEventsAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>alerting_settings</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AlertingSettingsApiWithRawResponse : IAlertingSettingsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AlertingSettingsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Bindings = new(transport);
        Channels = new(transport);
        Thresholds = new(transport);
    }

    /// <inheritdoc cref="IAlertingSettingsApiWithRawResponse.Bindings"/>
    public AlertingSettingsBindingsApiWithRawResponse Bindings { get; }

    IAlertingSettingsBindingsApiWithRawResponse IAlertingSettingsApiWithRawResponse.Bindings => Bindings;

    /// <inheritdoc cref="IAlertingSettingsApiWithRawResponse.Channels"/>
    public AlertingSettingsChannelsApiWithRawResponse Channels { get; }

    IAlertingSettingsChannelsApiWithRawResponse IAlertingSettingsApiWithRawResponse.Channels => Channels;

    /// <inheritdoc cref="IAlertingSettingsApiWithRawResponse.Thresholds"/>
    public AlertingSettingsThresholdsApiWithRawResponse Thresholds { get; }

    IAlertingSettingsThresholdsApiWithRawResponse IAlertingSettingsApiWithRawResponse.Thresholds => Thresholds;

    /// <inheritdoc/>
    public Task<ApiResponse<List<AlertEventDto>>> ListOrganizationAlertingEventsAsync(
        Guid organizationId,
        AlertingSettingsListOrganizationAlertingEventsOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/alerting/events",
            "alerting_settings.list_organization_alerting_events"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("before", options?.Before);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListAlertEventDto,
            requestOptions,
            cancellationToken
        );
    }
}
