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

/// <summary>The <c>dev_workstations_ai</c> operations, as <see cref="IHyperfluidClient.DevWorkstationsAi"/> exposes them; mock it in tests.</summary>
public interface IDevWorkstationsAiApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsAiApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/dev/workstations/{id}/ai/edit</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="aiEditRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AiEditResponse> EditDevWorkstationAsync(
        Guid id,
        AiEditRequest aiEditRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_ai</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDevWorkstationsAiApiWithRawResponse
{
    /// <summary><see cref="IDevWorkstationsAiApi.EditDevWorkstationAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="aiEditRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AiEditResponse>> EditDevWorkstationAsync(
        Guid id,
        AiEditRequest aiEditRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_ai</c> operations. Get it from <see cref="HyperfluidClient.DevWorkstationsAi"/>.</summary>
public sealed partial class DevWorkstationsAiApi : IDevWorkstationsAiApi
{
    internal DevWorkstationsAiApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsAiApi.WithRawResponse"/>
    public DevWorkstationsAiApiWithRawResponse WithRawResponse { get; }

    IDevWorkstationsAiApiWithRawResponse IDevWorkstationsAiApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<AiEditResponse> EditDevWorkstationAsync(
        Guid id,
        AiEditRequest aiEditRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .EditDevWorkstationAsync(id, aiEditRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>dev_workstations_ai</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DevWorkstationsAiApiWithRawResponse : IDevWorkstationsAiApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DevWorkstationsAiApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AiEditResponse>> EditDevWorkstationAsync(
        Guid id,
        AiEditRequest aiEditRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(aiEditRequest);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/dev/workstations/{idSegment}/ai/edit",
            "dev_workstations_ai.edit_dev_workstation"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(aiEditRequest, HyperfluidJsonContext.Default.AiEditRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AiEditResponse,
            requestOptions,
            cancellationToken
        );
    }
}
