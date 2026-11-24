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

/// <summary>The <c>red_team</c> operations, as <see cref="IHyperfluidClient.RedTeam"/> exposes them; mock it in tests.</summary>
public interface IRedTeamApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IRedTeamApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>findings</c> operations.</summary>
    IRedTeamFindingsApi Findings { get; }

    /// <summary>The <c>repositories</c> operations.</summary>
    IRedTeamRepositoriesApi Repositories { get; }

    /// <summary>The <c>runs</c> operations.</summary>
    IRedTeamRunsApi Runs { get; }

    /// <summary>The <c>schedules</c> operations.</summary>
    IRedTeamSchedulesApi Schedules { get; }

    /// <summary>The <c>settings</c> operations.</summary>
    IRedTeamSettingsApi Settings { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/overview</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<RedTeamEnvironmentOverview> GetRedTeamEnvironmentOverviewAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/red-team/overview</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<RedTeamOrganizationOverview> GetRedTeamOrganizationOverviewAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>red_team</c> operations, returning the status and headers of the response with its body.</summary>
public interface IRedTeamApiWithRawResponse
{
    /// <summary>The <c>findings</c> operations, returning the status and headers of the response with its body.</summary>
    IRedTeamFindingsApiWithRawResponse Findings { get; }

    /// <summary>The <c>repositories</c> operations, returning the status and headers of the response with its body.</summary>
    IRedTeamRepositoriesApiWithRawResponse Repositories { get; }

    /// <summary>The <c>runs</c> operations, returning the status and headers of the response with its body.</summary>
    IRedTeamRunsApiWithRawResponse Runs { get; }

    /// <summary>The <c>schedules</c> operations, returning the status and headers of the response with its body.</summary>
    IRedTeamSchedulesApiWithRawResponse Schedules { get; }

    /// <summary>The <c>settings</c> operations, returning the status and headers of the response with its body.</summary>
    IRedTeamSettingsApiWithRawResponse Settings { get; }

    /// <summary><see cref="IRedTeamApi.GetRedTeamEnvironmentOverviewAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<RedTeamEnvironmentOverview>> GetRedTeamEnvironmentOverviewAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IRedTeamApi.GetRedTeamOrganizationOverviewAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<RedTeamOrganizationOverview>> GetRedTeamOrganizationOverviewAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>red_team</c> operations. Get it from <see cref="HyperfluidClient.RedTeam"/>.</summary>
public sealed partial class RedTeamApi : IRedTeamApi
{
    internal RedTeamApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Findings = new(transport);
        Repositories = new(transport);
        Runs = new(transport);
        Schedules = new(transport);
        Settings = new(transport);
    }

    /// <inheritdoc cref="IRedTeamApi.WithRawResponse"/>
    public RedTeamApiWithRawResponse WithRawResponse { get; }

    IRedTeamApiWithRawResponse IRedTeamApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IRedTeamApi.Findings"/>
    public RedTeamFindingsApi Findings { get; }

    IRedTeamFindingsApi IRedTeamApi.Findings => Findings;

    /// <inheritdoc cref="IRedTeamApi.Repositories"/>
    public RedTeamRepositoriesApi Repositories { get; }

    IRedTeamRepositoriesApi IRedTeamApi.Repositories => Repositories;

    /// <inheritdoc cref="IRedTeamApi.Runs"/>
    public RedTeamRunsApi Runs { get; }

    IRedTeamRunsApi IRedTeamApi.Runs => Runs;

    /// <inheritdoc cref="IRedTeamApi.Schedules"/>
    public RedTeamSchedulesApi Schedules { get; }

    IRedTeamSchedulesApi IRedTeamApi.Schedules => Schedules;

    /// <inheritdoc cref="IRedTeamApi.Settings"/>
    public RedTeamSettingsApi Settings { get; }

    IRedTeamSettingsApi IRedTeamApi.Settings => Settings;

    /// <inheritdoc/>
    public async Task<RedTeamEnvironmentOverview> GetRedTeamEnvironmentOverviewAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .GetRedTeamEnvironmentOverviewAsync(organizationId, harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<RedTeamOrganizationOverview> GetRedTeamOrganizationOverviewAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .GetRedTeamOrganizationOverviewAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>red_team</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class RedTeamApiWithRawResponse : IRedTeamApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal RedTeamApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Findings = new(transport);
        Repositories = new(transport);
        Runs = new(transport);
        Schedules = new(transport);
        Settings = new(transport);
    }

    /// <inheritdoc cref="IRedTeamApiWithRawResponse.Findings"/>
    public RedTeamFindingsApiWithRawResponse Findings { get; }

    IRedTeamFindingsApiWithRawResponse IRedTeamApiWithRawResponse.Findings => Findings;

    /// <inheritdoc cref="IRedTeamApiWithRawResponse.Repositories"/>
    public RedTeamRepositoriesApiWithRawResponse Repositories { get; }

    IRedTeamRepositoriesApiWithRawResponse IRedTeamApiWithRawResponse.Repositories => Repositories;

    /// <inheritdoc cref="IRedTeamApiWithRawResponse.Runs"/>
    public RedTeamRunsApiWithRawResponse Runs { get; }

    IRedTeamRunsApiWithRawResponse IRedTeamApiWithRawResponse.Runs => Runs;

    /// <inheritdoc cref="IRedTeamApiWithRawResponse.Schedules"/>
    public RedTeamSchedulesApiWithRawResponse Schedules { get; }

    IRedTeamSchedulesApiWithRawResponse IRedTeamApiWithRawResponse.Schedules => Schedules;

    /// <inheritdoc cref="IRedTeamApiWithRawResponse.Settings"/>
    public RedTeamSettingsApiWithRawResponse Settings { get; }

    IRedTeamSettingsApiWithRawResponse IRedTeamApiWithRawResponse.Settings => Settings;

    /// <inheritdoc/>
    public Task<ApiResponse<RedTeamEnvironmentOverview>> GetRedTeamEnvironmentOverviewAsync(
        Guid organizationId,
        Guid harborId,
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
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/red-team/overview",
            "red_team.get_red_team_environment_overview"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.RedTeamEnvironmentOverview,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<RedTeamOrganizationOverview>> GetRedTeamOrganizationOverviewAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/red-team/overview",
            "red_team.get_red_team_organization_overview"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.RedTeamOrganizationOverview,
            requestOptions,
            cancellationToken
        );
    }
}
