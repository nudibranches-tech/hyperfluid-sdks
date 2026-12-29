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

/// <summary>The <c>workload_security.vulnerabilities</c> operations, as <see cref="IWorkloadSecurityApi.Vulnerabilities"/> exposes them; mock it in tests.</summary>
public interface IWorkloadSecurityVulnerabilitiesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IWorkloadSecurityVulnerabilitiesApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Every vulnerability found in one environment's workloads.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<VulnerabilityExport> ExportHarborVulnerabilitiesAsync(
        Guid organizationId,
        Guid harborId,
        WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The vulnerabilities of the named workloads of one environment.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="vulnerabilityExportRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<VulnerabilityExport> ExportSelectedVulnerabilitiesAsync(
        Guid organizationId,
        Guid harborId,
        VulnerabilityExportRequest vulnerabilityExportRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Every vulnerability found in the organization's workloads, one entry per
    /// CVE, package and installed version, with the workloads it affects. Images
    /// without a usable scan are named in the file.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<VulnerabilityExport> ExportOrgVulnerabilitiesAsync(
        Guid organizationId,
        WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>workload_security.vulnerabilities</c> operations, returning the status and headers of the response with its body.</summary>
public interface IWorkloadSecurityVulnerabilitiesApiWithRawResponse
{
    /// <summary><see cref="IWorkloadSecurityVulnerabilitiesApi.ExportHarborVulnerabilitiesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<VulnerabilityExport>> ExportHarborVulnerabilitiesAsync(
        Guid organizationId,
        Guid harborId,
        WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IWorkloadSecurityVulnerabilitiesApi.ExportSelectedVulnerabilitiesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="vulnerabilityExportRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<VulnerabilityExport>> ExportSelectedVulnerabilitiesAsync(
        Guid organizationId,
        Guid harborId,
        VulnerabilityExportRequest vulnerabilityExportRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IWorkloadSecurityVulnerabilitiesApi.ExportOrgVulnerabilitiesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<VulnerabilityExport>> ExportOrgVulnerabilitiesAsync(
        Guid organizationId,
        WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>workload_security.vulnerabilities</c> operations. Get it from <see cref="WorkloadSecurityApi.Vulnerabilities"/>.</summary>
public sealed partial class WorkloadSecurityVulnerabilitiesApi : IWorkloadSecurityVulnerabilitiesApi
{
    internal WorkloadSecurityVulnerabilitiesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IWorkloadSecurityVulnerabilitiesApi.WithRawResponse"/>
    public WorkloadSecurityVulnerabilitiesApiWithRawResponse WithRawResponse { get; }

    IWorkloadSecurityVulnerabilitiesApiWithRawResponse IWorkloadSecurityVulnerabilitiesApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<VulnerabilityExport> ExportHarborVulnerabilitiesAsync(
        Guid organizationId,
        Guid harborId,
        WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ExportHarborVulnerabilitiesAsync(organizationId, harborId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<VulnerabilityExport> ExportSelectedVulnerabilitiesAsync(
        Guid organizationId,
        Guid harborId,
        VulnerabilityExportRequest vulnerabilityExportRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ExportSelectedVulnerabilitiesAsync(
                organizationId,
                harborId,
                vulnerabilityExportRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<VulnerabilityExport> ExportOrgVulnerabilitiesAsync(
        Guid organizationId,
        WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ExportOrgVulnerabilitiesAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>workload_security.vulnerabilities</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class WorkloadSecurityVulnerabilitiesApiWithRawResponse
    : IWorkloadSecurityVulnerabilitiesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal WorkloadSecurityVulnerabilitiesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<VulnerabilityExport>> ExportHarborVulnerabilitiesAsync(
        Guid organizationId,
        Guid harborId,
        WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/workload-security/vulnerabilities/export",
            "workload_security_vulnerabilities.export_harbor_vulnerabilities"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("format", options?.Format);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.VulnerabilityExport,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<VulnerabilityExport>> ExportSelectedVulnerabilitiesAsync(
        Guid organizationId,
        Guid harborId,
        VulnerabilityExportRequest vulnerabilityExportRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(vulnerabilityExportRequest);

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
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/workload-security/vulnerabilities/export",
            "workload_security_vulnerabilities.export_selected_vulnerabilities"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(vulnerabilityExportRequest, HyperfluidJsonContext.Default.VulnerabilityExportRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.VulnerabilityExport,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<VulnerabilityExport>> ExportOrgVulnerabilitiesAsync(
        Guid organizationId,
        WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/workload-security/vulnerabilities/export",
            "workload_security_vulnerabilities.export_org_vulnerabilities"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("format", options?.Format);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.VulnerabilityExport,
            requestOptions,
            cancellationToken
        );
    }
}
