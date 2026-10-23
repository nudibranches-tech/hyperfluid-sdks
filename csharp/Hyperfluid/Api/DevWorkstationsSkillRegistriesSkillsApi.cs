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

/// <summary>The <c>dev_workstations_skill_registries.skills</c> operations, as <see cref="IDevWorkstationsSkillRegistriesApi.Skills"/> exposes them; mock it in tests.</summary>
public interface IDevWorkstationsSkillRegistriesSkillsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsSkillRegistriesSkillsApiWithRawResponse WithRawResponse { get; }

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
    Task<SkillResponse> CreateAsync(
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
    Task DeleteAsync(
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
    Task<SkillResponse> UpdateAsync(
        Guid harborId,
        Guid registryId,
        Guid skillId,
        UpdateSkillRequest updateSkillRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_skill_registries.skills</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDevWorkstationsSkillRegistriesSkillsApiWithRawResponse
{
    /// <summary><see cref="IDevWorkstationsSkillRegistriesSkillsApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="registryId">The <c>registry_id</c> path parameter.</param>
    /// <param name="createSkillRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SkillResponse>> CreateAsync(
        Guid harborId,
        Guid registryId,
        CreateSkillRequest createSkillRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsSkillRegistriesSkillsApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="registryId">The <c>registry_id</c> path parameter.</param>
    /// <param name="skillId">The <c>skill_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid harborId,
        Guid registryId,
        Guid skillId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsSkillRegistriesSkillsApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="registryId">The <c>registry_id</c> path parameter.</param>
    /// <param name="skillId">The <c>skill_id</c> path parameter.</param>
    /// <param name="updateSkillRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SkillResponse>> UpdateAsync(
        Guid harborId,
        Guid registryId,
        Guid skillId,
        UpdateSkillRequest updateSkillRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_skill_registries.skills</c> operations. Get it from <see cref="DevWorkstationsSkillRegistriesApi.Skills"/>.</summary>
public sealed partial class DevWorkstationsSkillRegistriesSkillsApi : IDevWorkstationsSkillRegistriesSkillsApi
{
    internal DevWorkstationsSkillRegistriesSkillsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsSkillRegistriesSkillsApi.WithRawResponse"/>
    public DevWorkstationsSkillRegistriesSkillsApiWithRawResponse WithRawResponse { get; }

    IDevWorkstationsSkillRegistriesSkillsApiWithRawResponse IDevWorkstationsSkillRegistriesSkillsApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<SkillResponse> CreateAsync(
        Guid harborId,
        Guid registryId,
        CreateSkillRequest createSkillRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(harborId, registryId, createSkillRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid harborId,
        Guid registryId,
        Guid skillId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(harborId, registryId, skillId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<SkillResponse> UpdateAsync(
        Guid harborId,
        Guid registryId,
        Guid skillId,
        UpdateSkillRequest updateSkillRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(harborId, registryId, skillId, updateSkillRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>dev_workstations_skill_registries.skills</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DevWorkstationsSkillRegistriesSkillsApiWithRawResponse
    : IDevWorkstationsSkillRegistriesSkillsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DevWorkstationsSkillRegistriesSkillsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SkillResponse>> CreateAsync(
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
            "dev_workstations_skill_registries_skills.create"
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
    public Task<ApiResponse> DeleteAsync(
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
            "dev_workstations_skill_registries_skills.delete"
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
    public Task<ApiResponse<SkillResponse>> UpdateAsync(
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
            "dev_workstations_skill_registries_skills.update"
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
