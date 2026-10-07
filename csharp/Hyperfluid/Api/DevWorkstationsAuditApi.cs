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

/// <summary>The <c>dev_workstations_audit</c> operations, as <see cref="IHyperfluidClient.DevWorkstationsAudit"/> exposes them; mock it in tests.</summary>
public interface IDevWorkstationsAuditApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsAuditApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/dev/workstations/{id}/audit</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<DevWorkstationAuditStatus> RetrieveDevWorkstationAuditAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/dev/workstations/{id}/audit/transcript</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<DevWorkstationTranscriptEntry>> ListDevWorkstationAuditTranscriptAsync(
        Guid id,
        DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_audit</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDevWorkstationsAuditApiWithRawResponse
{
    /// <summary><see cref="IDevWorkstationsAuditApi.RetrieveDevWorkstationAuditAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<DevWorkstationAuditStatus>> RetrieveDevWorkstationAuditAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsAuditApi.ListDevWorkstationAuditTranscriptAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<DevWorkstationTranscriptEntry>>> ListDevWorkstationAuditTranscriptAsync(
        Guid id,
        DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_audit</c> operations. Get it from <see cref="HyperfluidClient.DevWorkstationsAudit"/>.</summary>
public sealed partial class DevWorkstationsAuditApi : IDevWorkstationsAuditApi
{
    internal DevWorkstationsAuditApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsAuditApi.WithRawResponse"/>
    public DevWorkstationsAuditApiWithRawResponse WithRawResponse { get; }

    IDevWorkstationsAuditApiWithRawResponse IDevWorkstationsAuditApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<DevWorkstationAuditStatus> RetrieveDevWorkstationAuditAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveDevWorkstationAuditAsync(id, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<DevWorkstationTranscriptEntry>> ListDevWorkstationAuditTranscriptAsync(
        Guid id,
        DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDevWorkstationAuditTranscriptAsync(id, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>dev_workstations_audit</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DevWorkstationsAuditApiWithRawResponse : IDevWorkstationsAuditApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DevWorkstationsAuditApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<DevWorkstationAuditStatus>> RetrieveDevWorkstationAuditAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/audit",
            "dev_workstations_audit.retrieve_dev_workstation_audit"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.DevWorkstationAuditStatus,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<DevWorkstationTranscriptEntry>>> ListDevWorkstationAuditTranscriptAsync(
        Guid id,
        DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/audit/transcript",
            "dev_workstations_audit.list_dev_workstation_audit_transcript"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("actor", options?.Actor);
        request.AddQuery("start_date", options?.StartDate);
        request.AddQuery("end_date", options?.EndDate);
        request.AddQuery("page", options?.Page);
        request.AddQuery("limit", options?.Limit);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListDevWorkstationTranscriptEntry,
            requestOptions,
            cancellationToken
        );
    }
}
