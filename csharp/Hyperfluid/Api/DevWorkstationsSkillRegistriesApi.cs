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

/// <summary>The <c>dev_workstations_skill_registries</c> operations, as <see cref="IHyperfluidClient.DevWorkstationsSkillRegistries"/> exposes them; mock it in tests.</summary>
public interface IDevWorkstationsSkillRegistriesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsSkillRegistriesApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// The registry catalog for a harbor: its own registries first, then the
    /// platform's stock ones. Every entry carries <c>scope</c>, <c>read_only</c>,
    /// <c>auto_attach</c> and a skill count — enough to render the Skills tab and the
    /// create wizard's picker without a second call.
    /// </summary>
    /// <remarks>
    /// A harbor registry shadows a platform registry of the same name. The agent
    /// catalog dedups the other way (built-ins win), but here the two cannot
    /// coexist on a workstation regardless of scope: a registry is mounted at
    /// <c>/run/skills/&lt;name&gt;</c>, so attaching both would be two volumes claiming one
    /// path. Hiding the platform row keeps the picker from offering a pair that
    /// cannot both be attached, and the harbor's own authored content is the more
    /// specific answer of the two.
    /// </remarks>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<SkillRegistryCatalogEntry>> ListDevHarborSkillRegistriesAsync(
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Create a registry in this harbor, optionally with its first skills.
    /// </summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createSkillRegistryRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SkillRegistryResponse> CreateDevHarborSkillRegistryAsync(
        Guid harborId,
        CreateSkillRegistryRequest createSkillRegistryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// One platform registry, by name, with every skill body. Read-only: it is a
    /// chart-installed CR with no row behind it, so nothing here can be edited.
    /// </summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SkillRegistryResponse> RetrieveDevHarborSkillRegistryPlatformAsync(
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// One harbor registry with every skill body. A registry id from another harbor
    /// is a 404, not a 403 — the console never confirms that someone else's id
    /// exists.
    /// </summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="registryId">The <c>registry_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SkillRegistryResponse> RetrieveDevHarborSkillRegistryAsync(
        Guid harborId,
        Guid registryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Delete a registry and its projected CR.
    /// </summary>
    /// <remarks>
    /// Workstations that still name it keep the reference: the operator skips a
    /// reference that resolves to nothing rather than failing the reconcile, so a
    /// delete can never wedge a running pod. The console shows such an attachment as
    /// unresolved.
    /// </remarks>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="registryId">The <c>registry_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteDevHarborSkillRegistryAsync(
        Guid harborId,
        Guid registryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Patch a registry's metadata or root doc. <c>name</c> cannot change: it is the CR
    /// name and the in-pod mount directory. Absent fields are untouched; an empty
    /// string clears a nullable one.
    /// </summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="registryId">The <c>registry_id</c> path parameter.</param>
    /// <param name="updateSkillRegistryRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SkillRegistryResponse> UpdateDevHarborSkillRegistryAsync(
        Guid harborId,
        Guid registryId,
        UpdateSkillRegistryRequest updateSkillRegistryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Add a skill to a harbor registry. The body is markdown **without** front
    /// matter — the operator composes it when rendering the file into the pod.
    /// </summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="registryId">The <c>registry_id</c> path parameter.</param>
    /// <param name="createSkillRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SkillResponse> CreateDevHarborSkillRegistrySkillAsync(
        Guid harborId,
        Guid registryId,
        CreateSkillRequest createSkillRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Delete a skill. The registry's revision is bumped and the CR re-applied, so
    /// the skill stops reaching attached pods on the operator's next pass.
    /// </summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="registryId">The <c>registry_id</c> path parameter.</param>
    /// <param name="skillId">The <c>skill_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteDevHarborSkillRegistrySkillAsync(
        Guid harborId,
        Guid registryId,
        Guid skillId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Patch a skill's description or body. <c>name</c> is immutable.
    /// </summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="registryId">The <c>registry_id</c> path parameter.</param>
    /// <param name="skillId">The <c>skill_id</c> path parameter.</param>
    /// <param name="updateSkillRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SkillResponse> UpdateDevHarborSkillRegistrySkillAsync(
        Guid harborId,
        Guid registryId,
        Guid skillId,
        UpdateSkillRequest updateSkillRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_skill_registries</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDevWorkstationsSkillRegistriesApiWithRawResponse
{
    /// <summary><see cref="IDevWorkstationsSkillRegistriesApi.ListDevHarborSkillRegistriesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<SkillRegistryCatalogEntry>>> ListDevHarborSkillRegistriesAsync(
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsSkillRegistriesApi.CreateDevHarborSkillRegistryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createSkillRegistryRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SkillRegistryResponse>> CreateDevHarborSkillRegistryAsync(
        Guid harborId,
        CreateSkillRegistryRequest createSkillRegistryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsSkillRegistriesApi.RetrieveDevHarborSkillRegistryPlatformAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SkillRegistryResponse>> RetrieveDevHarborSkillRegistryPlatformAsync(
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsSkillRegistriesApi.RetrieveDevHarborSkillRegistryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="registryId">The <c>registry_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SkillRegistryResponse>> RetrieveDevHarborSkillRegistryAsync(
        Guid harborId,
        Guid registryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsSkillRegistriesApi.DeleteDevHarborSkillRegistryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="registryId">The <c>registry_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteDevHarborSkillRegistryAsync(
        Guid harborId,
        Guid registryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsSkillRegistriesApi.UpdateDevHarborSkillRegistryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="registryId">The <c>registry_id</c> path parameter.</param>
    /// <param name="updateSkillRegistryRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SkillRegistryResponse>> UpdateDevHarborSkillRegistryAsync(
        Guid harborId,
        Guid registryId,
        UpdateSkillRegistryRequest updateSkillRegistryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsSkillRegistriesApi.CreateDevHarborSkillRegistrySkillAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="registryId">The <c>registry_id</c> path parameter.</param>
    /// <param name="createSkillRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SkillResponse>> CreateDevHarborSkillRegistrySkillAsync(
        Guid harborId,
        Guid registryId,
        CreateSkillRequest createSkillRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsSkillRegistriesApi.DeleteDevHarborSkillRegistrySkillAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="registryId">The <c>registry_id</c> path parameter.</param>
    /// <param name="skillId">The <c>skill_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteDevHarborSkillRegistrySkillAsync(
        Guid harborId,
        Guid registryId,
        Guid skillId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsSkillRegistriesApi.UpdateDevHarborSkillRegistrySkillAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="registryId">The <c>registry_id</c> path parameter.</param>
    /// <param name="skillId">The <c>skill_id</c> path parameter.</param>
    /// <param name="updateSkillRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SkillResponse>> UpdateDevHarborSkillRegistrySkillAsync(
        Guid harborId,
        Guid registryId,
        Guid skillId,
        UpdateSkillRequest updateSkillRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_skill_registries</c> operations. Get it from <see cref="HyperfluidClient.DevWorkstationsSkillRegistries"/>.</summary>
public sealed partial class DevWorkstationsSkillRegistriesApi : IDevWorkstationsSkillRegistriesApi
{
    internal DevWorkstationsSkillRegistriesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsSkillRegistriesApi.WithRawResponse"/>
    public DevWorkstationsSkillRegistriesApiWithRawResponse WithRawResponse { get; }

    IDevWorkstationsSkillRegistriesApiWithRawResponse IDevWorkstationsSkillRegistriesApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<SkillRegistryCatalogEntry>> ListDevHarborSkillRegistriesAsync(
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDevHarborSkillRegistriesAsync(harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SkillRegistryResponse> CreateDevHarborSkillRegistryAsync(
        Guid harborId,
        CreateSkillRegistryRequest createSkillRegistryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateDevHarborSkillRegistryAsync(harborId, createSkillRegistryRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SkillRegistryResponse> RetrieveDevHarborSkillRegistryPlatformAsync(
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveDevHarborSkillRegistryPlatformAsync(harborId, name, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SkillRegistryResponse> RetrieveDevHarborSkillRegistryAsync(
        Guid harborId,
        Guid registryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveDevHarborSkillRegistryAsync(harborId, registryId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteDevHarborSkillRegistryAsync(
        Guid harborId,
        Guid registryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteDevHarborSkillRegistryAsync(harborId, registryId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<SkillRegistryResponse> UpdateDevHarborSkillRegistryAsync(
        Guid harborId,
        Guid registryId,
        UpdateSkillRegistryRequest updateSkillRegistryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateDevHarborSkillRegistryAsync(
                harborId,
                registryId,
                updateSkillRegistryRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SkillResponse> CreateDevHarborSkillRegistrySkillAsync(
        Guid harborId,
        Guid registryId,
        CreateSkillRequest createSkillRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateDevHarborSkillRegistrySkillAsync(
                harborId,
                registryId,
                createSkillRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteDevHarborSkillRegistrySkillAsync(
        Guid harborId,
        Guid registryId,
        Guid skillId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.DeleteDevHarborSkillRegistrySkillAsync(
            harborId,
            registryId,
            skillId,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public async Task<SkillResponse> UpdateDevHarborSkillRegistrySkillAsync(
        Guid harborId,
        Guid registryId,
        Guid skillId,
        UpdateSkillRequest updateSkillRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateDevHarborSkillRegistrySkillAsync(
                harborId,
                registryId,
                skillId,
                updateSkillRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>dev_workstations_skill_registries</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DevWorkstationsSkillRegistriesApiWithRawResponse : IDevWorkstationsSkillRegistriesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DevWorkstationsSkillRegistriesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<SkillRegistryCatalogEntry>>> ListDevHarborSkillRegistriesAsync(
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/harbors/{harborIdSegment}/skill-registries",
            "dev_workstations_skill_registries.list_dev_harbor_skill_registries"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListSkillRegistryCatalogEntry,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SkillRegistryResponse>> CreateDevHarborSkillRegistryAsync(
        Guid harborId,
        CreateSkillRegistryRequest createSkillRegistryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createSkillRegistryRequest);

        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/dev/harbors/{harborIdSegment}/skill-registries",
            "dev_workstations_skill_registries.create_dev_harbor_skill_registry"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createSkillRegistryRequest, HyperfluidJsonContext.Default.CreateSkillRegistryRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SkillRegistryResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SkillRegistryResponse>> RetrieveDevHarborSkillRegistryPlatformAsync(
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);

        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/harbors/{harborIdSegment}/skill-registries/platform/{Uri.EscapeDataString(name)}",
            "dev_workstations_skill_registries.retrieve_dev_harbor_skill_registry_platform"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SkillRegistryResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SkillRegistryResponse>> RetrieveDevHarborSkillRegistryAsync(
        Guid harborId,
        Guid registryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var registryIdSegment = ApiRequest.EncodePathParam(
            "registry_id",
            registryId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/harbors/{harborIdSegment}/skill-registries/{registryIdSegment}",
            "dev_workstations_skill_registries.retrieve_dev_harbor_skill_registry"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SkillRegistryResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteDevHarborSkillRegistryAsync(
        Guid harborId,
        Guid registryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var registryIdSegment = ApiRequest.EncodePathParam(
            "registry_id",
            registryId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/dev/harbors/{harborIdSegment}/skill-registries/{registryIdSegment}",
            "dev_workstations_skill_registries.delete_dev_harbor_skill_registry"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SkillRegistryResponse>> UpdateDevHarborSkillRegistryAsync(
        Guid harborId,
        Guid registryId,
        UpdateSkillRegistryRequest updateSkillRegistryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateSkillRegistryRequest);

        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var registryIdSegment = ApiRequest.EncodePathParam(
            "registry_id",
            registryId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/dev/harbors/{harborIdSegment}/skill-registries/{registryIdSegment}",
            "dev_workstations_skill_registries.update_dev_harbor_skill_registry"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(updateSkillRegistryRequest, HyperfluidJsonContext.Default.UpdateSkillRegistryRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SkillRegistryResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SkillResponse>> CreateDevHarborSkillRegistrySkillAsync(
        Guid harborId,
        Guid registryId,
        CreateSkillRequest createSkillRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createSkillRequest);

        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var registryIdSegment = ApiRequest.EncodePathParam(
            "registry_id",
            registryId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/dev/harbors/{harborIdSegment}/skill-registries/{registryIdSegment}/skills",
            "dev_workstations_skill_registries.create_dev_harbor_skill_registry_skill"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createSkillRequest, HyperfluidJsonContext.Default.CreateSkillRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SkillResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteDevHarborSkillRegistrySkillAsync(
        Guid harborId,
        Guid registryId,
        Guid skillId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var registryIdSegment = ApiRequest.EncodePathParam(
            "registry_id",
            registryId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var skillIdSegment = ApiRequest.EncodePathParam(
            "skill_id",
            skillId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/dev/harbors/{harborIdSegment}/skill-registries/{registryIdSegment}/skills/{skillIdSegment}",
            "dev_workstations_skill_registries.delete_dev_harbor_skill_registry_skill"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SkillResponse>> UpdateDevHarborSkillRegistrySkillAsync(
        Guid harborId,
        Guid registryId,
        Guid skillId,
        UpdateSkillRequest updateSkillRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateSkillRequest);

        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var registryIdSegment = ApiRequest.EncodePathParam(
            "registry_id",
            registryId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var skillIdSegment = ApiRequest.EncodePathParam(
            "skill_id",
            skillId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/dev/harbors/{harborIdSegment}/skill-registries/{registryIdSegment}/skills/{skillIdSegment}",
            "dev_workstations_skill_registries.update_dev_harbor_skill_registry_skill"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(updateSkillRequest, HyperfluidJsonContext.Default.UpdateSkillRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SkillResponse,
            requestOptions,
            cancellationToken
        );
    }
}
