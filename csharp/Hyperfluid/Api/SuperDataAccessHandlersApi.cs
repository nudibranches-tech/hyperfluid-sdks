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

/// <summary>The <c>super_data_access_handlers</c> operations, as <see cref="IHyperfluidClient.SuperDataAccessHandlers"/> exposes them; mock it in tests.</summary>
public interface ISuperDataAccessHandlersApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ISuperDataAccessHandlersApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// What the caller may do on a table, and why not where they may not.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<EffectiveDataAccessResponse> RetrieveOrgDataDockDataAccessEffectiveAsync(
        Guid organizationId,
        Guid dataDockId,
        SuperDataAccessHandlersRetrieveOrgDataDockDataAccessEffectiveOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>super_data_access_handlers</c> operations, returning the status and headers of the response with its body.</summary>
public interface ISuperDataAccessHandlersApiWithRawResponse
{
    /// <summary><see cref="ISuperDataAccessHandlersApi.RetrieveOrgDataDockDataAccessEffectiveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<EffectiveDataAccessResponse>> RetrieveOrgDataDockDataAccessEffectiveAsync(
        Guid organizationId,
        Guid dataDockId,
        SuperDataAccessHandlersRetrieveOrgDataDockDataAccessEffectiveOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>super_data_access_handlers</c> operations. Get it from <see cref="HyperfluidClient.SuperDataAccessHandlers"/>.</summary>
public sealed partial class SuperDataAccessHandlersApi : ISuperDataAccessHandlersApi
{
    internal SuperDataAccessHandlersApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ISuperDataAccessHandlersApi.WithRawResponse"/>
    public SuperDataAccessHandlersApiWithRawResponse WithRawResponse { get; }

    ISuperDataAccessHandlersApiWithRawResponse ISuperDataAccessHandlersApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<EffectiveDataAccessResponse> RetrieveOrgDataDockDataAccessEffectiveAsync(
        Guid organizationId,
        Guid dataDockId,
        SuperDataAccessHandlersRetrieveOrgDataDockDataAccessEffectiveOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrgDataDockDataAccessEffectiveAsync(
                organizationId,
                dataDockId,
                options,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>super_data_access_handlers</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class SuperDataAccessHandlersApiWithRawResponse : ISuperDataAccessHandlersApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal SuperDataAccessHandlersApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<EffectiveDataAccessResponse>> RetrieveOrgDataDockDataAccessEffectiveAsync(
        Guid organizationId,
        Guid dataDockId,
        SuperDataAccessHandlersRetrieveOrgDataDockDataAccessEffectiveOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(options);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var dataDockIdSegment = ApiRequest.EncodePathParam(
            "data_dock_id",
            dataDockId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/orgs/{organizationIdSegment}/data-docks/{dataDockIdSegment}/data-access/effective",
            "super_data_access_handlers.retrieve_org_data_dock_data_access_effective"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("catalog", options.Catalog);
        request.AddQuery("schema", options.Schema);
        request.AddQuery("table", options.Table);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.EffectiveDataAccessResponse,
            requestOptions,
            cancellationToken
        );
    }
}
