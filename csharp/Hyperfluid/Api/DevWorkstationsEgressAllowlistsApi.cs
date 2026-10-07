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

/// <summary>The <c>dev_workstations_egress_allowlists</c> operations, as <see cref="IHyperfluidClient.DevWorkstationsEgressAllowlists"/> exposes them; mock it in tests.</summary>
public interface IDevWorkstationsEgressAllowlistsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsEgressAllowlistsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// List every <c>EgressAllowlist</c> in a harbor's workstation namespace.
    /// </summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<EgressAllowlistResponse>> ListDevHarborEgressAllowlistsAsync(
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Create a new <c>EgressAllowlist</c> in a harbor's workstation namespace.
    /// </summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createOrUpdateEgressAllowlistRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<EgressAllowlistResponse> CreateDevHarborEgressAllowlistAsync(
        Guid harborId,
        CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get a single <c>EgressAllowlist</c> by name.
    /// </summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<EgressAllowlistResponse> RetrieveDevHarborEgressAllowlistAsync(
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Replace an existing <c>EgressAllowlist</c>'s <c>display_name</c>/<c>description</c>/<c>fqdns</c>.
    /// The name (<c>{name}</c> path segment) is immutable.
    /// </summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="createOrUpdateEgressAllowlistRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<EgressAllowlistResponse> UpdateDevHarborEgressAllowlistAsync(
        Guid harborId,
        string name,
        CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Delete an <c>EgressAllowlist</c> by name. Not idempotent: 404 if it does not
    /// exist (unlike most CRD deletes in this module) so a caller removing a
    /// workstation's reference can distinguish "already gone" from a typo.
    /// </summary>
    /// <remarks>
    /// Refuses (409) when a <c>DevWorkstation</c> or <c>ForgejoRunner</c> still references
    /// this name: deleting it out from under them used to be silent — the CR kept
    /// the dangling name, the operator narrowed the egress policy without
    /// telling anyone, and PATCHing the workload to fix it hit the very
    /// existence check this delete should have applied. The 409 body's <c>fields</c>
    /// names every still-referencing resource as <c>"workstation:&lt;name&gt;"</c> /
    /// <c>"runner:&lt;name&gt;"</c>.
    /// </remarks>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteDevHarborEgressAllowlistAsync(
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_egress_allowlists</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDevWorkstationsEgressAllowlistsApiWithRawResponse
{
    /// <summary><see cref="IDevWorkstationsEgressAllowlistsApi.ListDevHarborEgressAllowlistsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<EgressAllowlistResponse>>> ListDevHarborEgressAllowlistsAsync(
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsEgressAllowlistsApi.CreateDevHarborEgressAllowlistAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createOrUpdateEgressAllowlistRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<EgressAllowlistResponse>> CreateDevHarborEgressAllowlistAsync(
        Guid harborId,
        CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsEgressAllowlistsApi.RetrieveDevHarborEgressAllowlistAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<EgressAllowlistResponse>> RetrieveDevHarborEgressAllowlistAsync(
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsEgressAllowlistsApi.UpdateDevHarborEgressAllowlistAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="createOrUpdateEgressAllowlistRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<EgressAllowlistResponse>> UpdateDevHarborEgressAllowlistAsync(
        Guid harborId,
        string name,
        CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsEgressAllowlistsApi.DeleteDevHarborEgressAllowlistAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteDevHarborEgressAllowlistAsync(
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_egress_allowlists</c> operations. Get it from <see cref="HyperfluidClient.DevWorkstationsEgressAllowlists"/>.</summary>
public sealed partial class DevWorkstationsEgressAllowlistsApi : IDevWorkstationsEgressAllowlistsApi
{
    internal DevWorkstationsEgressAllowlistsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsEgressAllowlistsApi.WithRawResponse"/>
    public DevWorkstationsEgressAllowlistsApiWithRawResponse WithRawResponse { get; }

    IDevWorkstationsEgressAllowlistsApiWithRawResponse IDevWorkstationsEgressAllowlistsApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<EgressAllowlistResponse>> ListDevHarborEgressAllowlistsAsync(
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDevHarborEgressAllowlistsAsync(harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<EgressAllowlistResponse> CreateDevHarborEgressAllowlistAsync(
        Guid harborId,
        CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateDevHarborEgressAllowlistAsync(
                harborId,
                createOrUpdateEgressAllowlistRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<EgressAllowlistResponse> RetrieveDevHarborEgressAllowlistAsync(
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveDevHarborEgressAllowlistAsync(harborId, name, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<EgressAllowlistResponse> UpdateDevHarborEgressAllowlistAsync(
        Guid harborId,
        string name,
        CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateDevHarborEgressAllowlistAsync(
                harborId,
                name,
                createOrUpdateEgressAllowlistRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteDevHarborEgressAllowlistAsync(
        Guid harborId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteDevHarborEgressAllowlistAsync(harborId, name, requestOptions, cancellationToken);
}

/// <summary>The <c>dev_workstations_egress_allowlists</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DevWorkstationsEgressAllowlistsApiWithRawResponse
    : IDevWorkstationsEgressAllowlistsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DevWorkstationsEgressAllowlistsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<EgressAllowlistResponse>>> ListDevHarborEgressAllowlistsAsync(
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
            $"/api/dev/harbors/{harborIdSegment}/egress-allowlists",
            "dev_workstations_egress_allowlists.list_dev_harbor_egress_allowlists"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListEgressAllowlistResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<EgressAllowlistResponse>> CreateDevHarborEgressAllowlistAsync(
        Guid harborId,
        CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createOrUpdateEgressAllowlistRequest);

        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/dev/harbors/{harborIdSegment}/egress-allowlists",
            "dev_workstations_egress_allowlists.create_dev_harbor_egress_allowlist"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            createOrUpdateEgressAllowlistRequest,
            HyperfluidJsonContext.Default.CreateOrUpdateEgressAllowlistRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.EgressAllowlistResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<EgressAllowlistResponse>> RetrieveDevHarborEgressAllowlistAsync(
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
            $"/api/dev/harbors/{harborIdSegment}/egress-allowlists/{Uri.EscapeDataString(name)}",
            "dev_workstations_egress_allowlists.retrieve_dev_harbor_egress_allowlist"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.EgressAllowlistResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<EgressAllowlistResponse>> UpdateDevHarborEgressAllowlistAsync(
        Guid harborId,
        string name,
        CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);
        ArgumentNullException.ThrowIfNull(createOrUpdateEgressAllowlistRequest);

        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/dev/harbors/{harborIdSegment}/egress-allowlists/{Uri.EscapeDataString(name)}",
            "dev_workstations_egress_allowlists.update_dev_harbor_egress_allowlist"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            createOrUpdateEgressAllowlistRequest,
            HyperfluidJsonContext.Default.CreateOrUpdateEgressAllowlistRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.EgressAllowlistResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteDevHarborEgressAllowlistAsync(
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
            HttpMethod.Delete,
            $"/api/dev/harbors/{harborIdSegment}/egress-allowlists/{Uri.EscapeDataString(name)}",
            "dev_workstations_egress_allowlists.delete_dev_harbor_egress_allowlist"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
