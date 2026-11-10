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

/// <summary>The <c>workload_security</c> operations, as <see cref="IHyperfluidClient.WorkloadSecurity"/> exposes them; mock it in tests.</summary>
public interface IWorkloadSecurityApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IWorkloadSecurityApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>cve_policies</c> operations.</summary>
    IWorkloadSecurityCvePoliciesApi CvePolicies { get; }

    /// <summary>The <c>settings</c> operations.</summary>
    IWorkloadSecuritySettingsApi Settings { get; }

    /// <summary>The <c>workloads</c> operations.</summary>
    IWorkloadSecurityWorkloadsApi Workloads { get; }

    /// <summary>
    /// The harbor-aggregate form of the per-workload observed-flow read
    /// (<c>reads::declared_network_and_observed</c>) — same Hubble/VictoriaMetrics
    /// PromQL shape (<c>flows::observed_flows_for_namespaces</c>, reusing
    /// <c>flows.rs</c>), summed across every namespace the harbor's workloads
    /// currently run in (normally one — ADR-0031), and the same <c>available:
    /// false</c> degradation when Hubble metrics are absent.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ObservedFlows> ListFlowsAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<MapBadge>> ListMapBadgesAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// <c>restart_count</c>/<c>last_termination_*</c> come from the latest inventory
    /// snapshot; <c>restarts_1h</c>/<c>restarts_24h</c> are read from VictoriaMetrics
    /// (<c>increase(kube_pod_container_status_restarts_total{...}[window])</c>),
    /// namespace values gated through <c>PromIdent</c> (the same injection guard
    /// every other PromQL builder in this crate uses — see <c>flows.rs</c>'s module
    /// doc). <c>None</c> for both windows when VictoriaMetrics is unreachable or the
    /// metric is absent — degrades, never 500s.
    /// </summary>
    /// <remarks>
    /// <c>?window=1h</c> or <c>?window=24h</c> runs only that one PromQL query, leaving the
    /// other window <c>None</c> in every row (one backend round trip instead of two).
    /// Any other value (including unset) keeps the original both-windows
    /// behaviour — <c>window</c> NEVER reaches the PromQL string itself (that stays a
    /// hardcoded <c>"1h"</c>/<c>"24h"</c> literal either way), only selects which of the
    /// two fixed queries to skip, so this cannot become an injection vector.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<RestartRow>> ListRestartsAsync(
        Guid organizationId,
        Guid harborId,
        WorkloadSecurityListRestartsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/workload-security/images/{digest}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="digest">The <c>digest</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ImageScanDetail> RetrieveImageAsync(
        Guid organizationId,
        string digest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/workload-security/overview</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<OrganizationWorkloadView> RetrieveOverviewAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/workload-security/rescan</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="orgRescanRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<RescanResponse> RescanAsync(
        Guid organizationId,
        OrgRescanRequestBody orgRescanRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>workload_security</c> operations, returning the status and headers of the response with its body.</summary>
public interface IWorkloadSecurityApiWithRawResponse
{
    /// <summary>The <c>cve_policies</c> operations, returning the status and headers of the response with its body.</summary>
    IWorkloadSecurityCvePoliciesApiWithRawResponse CvePolicies { get; }

    /// <summary>The <c>settings</c> operations, returning the status and headers of the response with its body.</summary>
    IWorkloadSecuritySettingsApiWithRawResponse Settings { get; }

    /// <summary>The <c>workloads</c> operations, returning the status and headers of the response with its body.</summary>
    IWorkloadSecurityWorkloadsApiWithRawResponse Workloads { get; }

    /// <summary><see cref="IWorkloadSecurityApi.ListFlowsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ObservedFlows>> ListFlowsAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IWorkloadSecurityApi.ListMapBadgesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<MapBadge>>> ListMapBadgesAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IWorkloadSecurityApi.ListRestartsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<RestartRow>>> ListRestartsAsync(
        Guid organizationId,
        Guid harborId,
        WorkloadSecurityListRestartsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IWorkloadSecurityApi.RetrieveImageAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="digest">The <c>digest</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ImageScanDetail>> RetrieveImageAsync(
        Guid organizationId,
        string digest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IWorkloadSecurityApi.RetrieveOverviewAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<OrganizationWorkloadView>> RetrieveOverviewAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IWorkloadSecurityApi.RescanAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="orgRescanRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<RescanResponse>> RescanAsync(
        Guid organizationId,
        OrgRescanRequestBody orgRescanRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>workload_security</c> operations. Get it from <see cref="HyperfluidClient.WorkloadSecurity"/>.</summary>
public sealed partial class WorkloadSecurityApi : IWorkloadSecurityApi
{
    internal WorkloadSecurityApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        CvePolicies = new(transport);
        Settings = new(transport);
        Workloads = new(transport);
    }

    /// <inheritdoc cref="IWorkloadSecurityApi.WithRawResponse"/>
    public WorkloadSecurityApiWithRawResponse WithRawResponse { get; }

    IWorkloadSecurityApiWithRawResponse IWorkloadSecurityApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IWorkloadSecurityApi.CvePolicies"/>
    public WorkloadSecurityCvePoliciesApi CvePolicies { get; }

    IWorkloadSecurityCvePoliciesApi IWorkloadSecurityApi.CvePolicies => CvePolicies;

    /// <inheritdoc cref="IWorkloadSecurityApi.Settings"/>
    public WorkloadSecuritySettingsApi Settings { get; }

    IWorkloadSecuritySettingsApi IWorkloadSecurityApi.Settings => Settings;

    /// <inheritdoc cref="IWorkloadSecurityApi.Workloads"/>
    public WorkloadSecurityWorkloadsApi Workloads { get; }

    IWorkloadSecurityWorkloadsApi IWorkloadSecurityApi.Workloads => Workloads;

    /// <inheritdoc/>
    public async Task<ObservedFlows> ListFlowsAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListFlowsAsync(organizationId, harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<MapBadge>> ListMapBadgesAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListMapBadgesAsync(organizationId, harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<RestartRow>> ListRestartsAsync(
        Guid organizationId,
        Guid harborId,
        WorkloadSecurityListRestartsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListRestartsAsync(organizationId, harborId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ImageScanDetail> RetrieveImageAsync(
        Guid organizationId,
        string digest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveImageAsync(organizationId, digest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<OrganizationWorkloadView> RetrieveOverviewAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOverviewAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<RescanResponse> RescanAsync(
        Guid organizationId,
        OrgRescanRequestBody orgRescanRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RescanAsync(organizationId, orgRescanRequestBody, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>workload_security</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class WorkloadSecurityApiWithRawResponse : IWorkloadSecurityApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal WorkloadSecurityApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        CvePolicies = new(transport);
        Settings = new(transport);
        Workloads = new(transport);
    }

    /// <inheritdoc cref="IWorkloadSecurityApiWithRawResponse.CvePolicies"/>
    public WorkloadSecurityCvePoliciesApiWithRawResponse CvePolicies { get; }

    IWorkloadSecurityCvePoliciesApiWithRawResponse IWorkloadSecurityApiWithRawResponse.CvePolicies => CvePolicies;

    /// <inheritdoc cref="IWorkloadSecurityApiWithRawResponse.Settings"/>
    public WorkloadSecuritySettingsApiWithRawResponse Settings { get; }

    IWorkloadSecuritySettingsApiWithRawResponse IWorkloadSecurityApiWithRawResponse.Settings => Settings;

    /// <inheritdoc cref="IWorkloadSecurityApiWithRawResponse.Workloads"/>
    public WorkloadSecurityWorkloadsApiWithRawResponse Workloads { get; }

    IWorkloadSecurityWorkloadsApiWithRawResponse IWorkloadSecurityApiWithRawResponse.Workloads => Workloads;

    /// <inheritdoc/>
    public Task<ApiResponse<ObservedFlows>> ListFlowsAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/workload-security/flows",
            "workload_security.list_flows"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ObservedFlows,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<MapBadge>>> ListMapBadgesAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/workload-security/map-badges",
            "workload_security.list_map_badges"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListMapBadge,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<RestartRow>>> ListRestartsAsync(
        Guid organizationId,
        Guid harborId,
        WorkloadSecurityListRestartsOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/workload-security/restarts",
            "workload_security.list_restarts"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("window", options?.Window);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListRestartRow,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ImageScanDetail>> RetrieveImageAsync(
        Guid organizationId,
        string digest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(digest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/workload-security/images/{Uri.EscapeDataString(digest)}",
            "workload_security.retrieve_image"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ImageScanDetail,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<OrganizationWorkloadView>> RetrieveOverviewAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/workload-security/overview",
            "workload_security.retrieve_overview"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.OrganizationWorkloadView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<RescanResponse>> RescanAsync(
        Guid organizationId,
        OrgRescanRequestBody orgRescanRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(orgRescanRequestBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/workload-security/rescan",
            "workload_security.rescan"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(orgRescanRequestBody, HyperfluidJsonContext.Default.OrgRescanRequestBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.RescanResponse,
            requestOptions,
            cancellationToken
        );
    }
}
