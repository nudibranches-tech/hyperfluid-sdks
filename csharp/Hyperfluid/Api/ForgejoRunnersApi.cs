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

/// <summary>The <c>forgejo_runners</c> operations, as <see cref="IHyperfluidClient.ForgejoRunners"/> exposes them; mock it in tests.</summary>
public interface IForgejoRunnersApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IForgejoRunnersApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// List all <c>ForgejoRunner</c> CRs for the harbor.
    /// </summary>
    /// <remarks>
    /// Filters by the <c>hyperfluid.nudibranches.tech/harbor-id</c> label set on
    /// creation, so runners from other harbors sharing the same org namespace are
    /// excluded.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<ForgejoRunnerResponse>> ListAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Create a <c>ForgejoRunner</c> CR for the harbor's forge.
    /// </summary>
    /// <remarks>
    /// <para>
    /// The forge coordinates are resolved automatically from <c>harbor_id</c> —
    /// the caller never supplies <c>forge_namespace</c> or <c>forge_container_app</c>
    /// directly.  Returns 201 on success; 409 if a runner with that name already
    /// exists in the forge namespace.
    /// </para>
    /// <para>
    /// ## CI registry wiring (best-effort, console-internal)
    /// </para>
    /// <para>
    /// After the CR is created the console automatically:
    /// 1. Creates (or rotates) a harbor-scoped service account with the <c>editor</c>
    ///    role so CI jobs can pull, push, and delete images within the harbor's
    ///    registry projects.
    /// 2. Sets three org-level Forgejo Actions secrets (<c>REGISTRY_HOST</c>,
    ///    <c>REGISTRY_USERNAME</c>, <c>REGISTRY_PASSWORD</c>) so workflow steps can
    ///    <c>docker login</c> without any manual configuration.
    /// </para>
    /// <para>
    /// The registry host (<c>&lt;org&gt;.rg.&lt;base-domain&gt;</c>) is injected into
    /// <c>spec.extra_egress_fqdns</c> so the operator's <c>CiliumNetworkPolicy</c> allows
    /// outbound HTTPS to the registry from inside the Kata microVM.
    /// </para>
    /// <para>
    /// On clusters with a private platform CA (mkcert / corporate PKI) the
    /// operator additionally mounts the CA cert into the <c>dind</c> sidecar at
    /// <c>/etc/docker/certs.d/&lt;registry_host&gt;/ca.crt</c>; this is driven by
    /// <c>spec.registry_host</c> (set here) and the operator's <c>platform_ca_cert_b64</c>.
    /// </para>
    /// <para>
    /// **Provisioning failures do not roll back the CR.** The runner itself is
    /// functional regardless. If provisioning fails it is logged as a warning;
    /// deleting and re-creating the runner retries it (idempotent via Vault).
    /// The best-effort choice matches the operator's own pattern of decoupling
    /// CR creation from reconciliation: the CR is the authority, wiring is async.
    /// </para>
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createForgejoRunnerRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ForgejoRunnerResponse> CreateAsync(
        Guid organizationId,
        Guid harborId,
        CreateForgejoRunnerRequest createForgejoRunnerRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get a single <c>ForgejoRunner</c> CR by name.
    /// </summary>
    /// <remarks>
    /// Useful for polling status while the operator provisions the runner.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ForgejoRunnerResponse> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Delete a <c>ForgejoRunner</c> CR by name.
    /// </summary>
    /// <remarks>
    /// Idempotent: returns 204 even when the CR does not exist (already deleted or
    /// never created).  The operator's finalizer will clean up the Pod and
    /// <c>CiliumNetworkPolicy</c> before the CR is fully removed.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Partially update a <c>ForgejoRunner</c> CR.
    /// </summary>
    /// <remarks>
    /// Only the fields present in the body are written. Sizing and label changes
    /// roll the runner Deployment; egress changes re-render the network policy in
    /// place. The platform registry host stays in <c>extra_egress_fqdns</c> whatever the
    /// caller sends, and every attached allow-list must exist in this harbor.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="updateForgejoRunnerRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ForgejoRunnerResponse> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        UpdateForgejoRunnerRequest updateForgejoRunnerRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>forgejo_runners</c> operations, returning the status and headers of the response with its body.</summary>
public interface IForgejoRunnersApiWithRawResponse
{
    /// <summary><see cref="IForgejoRunnersApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<ForgejoRunnerResponse>>> ListAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IForgejoRunnersApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createForgejoRunnerRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ForgejoRunnerResponse>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        CreateForgejoRunnerRequest createForgejoRunnerRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IForgejoRunnersApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ForgejoRunnerResponse>> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IForgejoRunnersApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IForgejoRunnersApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="updateForgejoRunnerRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ForgejoRunnerResponse>> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        UpdateForgejoRunnerRequest updateForgejoRunnerRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>forgejo_runners</c> operations. Get it from <see cref="HyperfluidClient.ForgejoRunners"/>.</summary>
public sealed partial class ForgejoRunnersApi : IForgejoRunnersApi
{
    internal ForgejoRunnersApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IForgejoRunnersApi.WithRawResponse"/>
    public ForgejoRunnersApiWithRawResponse WithRawResponse { get; }

    IForgejoRunnersApiWithRawResponse IForgejoRunnersApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<ForgejoRunnerResponse>> ListAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ForgejoRunnerResponse> CreateAsync(
        Guid organizationId,
        Guid harborId,
        CreateForgejoRunnerRequest createForgejoRunnerRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(organizationId, harborId, createForgejoRunnerRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ForgejoRunnerResponse> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, harborId, name, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(organizationId, harborId, name, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<ForgejoRunnerResponse> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        UpdateForgejoRunnerRequest updateForgejoRunnerRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(organizationId, harborId, name, updateForgejoRunnerRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>forgejo_runners</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ForgejoRunnersApiWithRawResponse : IForgejoRunnersApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ForgejoRunnersApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<ForgejoRunnerResponse>>> ListAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/forgejo-runners",
            "forgejo_runners.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListForgejoRunnerResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ForgejoRunnerResponse>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        CreateForgejoRunnerRequest createForgejoRunnerRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createForgejoRunnerRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/forgejo-runners",
            "forgejo_runners.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createForgejoRunnerRequest, HyperfluidJsonContext.Default.CreateForgejoRunnerRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ForgejoRunnerResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ForgejoRunnerResponse>> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/forgejo-runners/{Uri.EscapeDataString(name)}",
            "forgejo_runners.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ForgejoRunnerResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);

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
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/forgejo-runners/{Uri.EscapeDataString(name)}",
            "forgejo_runners.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ForgejoRunnerResponse>> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string name,
        UpdateForgejoRunnerRequest updateForgejoRunnerRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);
        ArgumentNullException.ThrowIfNull(updateForgejoRunnerRequest);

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
            HttpMethod.Patch,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/forgejo-runners/{Uri.EscapeDataString(name)}",
            "forgejo_runners.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(updateForgejoRunnerRequest, HyperfluidJsonContext.Default.UpdateForgejoRunnerRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ForgejoRunnerResponse,
            requestOptions,
            cancellationToken
        );
    }
}
