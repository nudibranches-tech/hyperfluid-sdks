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

/// <summary>The <c>alerting_matrix_bots</c> operations, as <see cref="IHyperfluidClient.AlertingMatrixBots"/> exposes them; mock it in tests.</summary>
public interface IAlertingMatrixBotsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAlertingMatrixBotsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/alerting/matrix-bots</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<MatrixBotDto>> ListOrganizationAlertingMatrixBotsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/alerting/matrix-bots</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="matrixBotBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<MatrixBotDto> CreateOrganizationAlertingMatrixBotAsync(
        Guid organizationId,
        MatrixBotBody matrixBotBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="botId">The <c>bot_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<MatrixBotDto> RetrieveOrganizationAlertingMatrixBotAsync(
        Guid organizationId,
        Guid botId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PUT /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="botId">The <c>bot_id</c> path parameter.</param>
    /// <param name="matrixBotBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<MatrixBotDto> UpdateOrganizationAlertingMatrixBotAsync(
        Guid organizationId,
        Guid botId,
        MatrixBotBody matrixBotBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="botId">The <c>bot_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteOrganizationAlertingMatrixBotAsync(
        Guid organizationId,
        Guid botId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}/relogin</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="botId">The <c>bot_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<MatrixBotDto> ReloginOrganizationAlertingMatrixBotAsync(
        Guid organizationId,
        Guid botId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>alerting_matrix_bots</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAlertingMatrixBotsApiWithRawResponse
{
    /// <summary><see cref="IAlertingMatrixBotsApi.ListOrganizationAlertingMatrixBotsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<MatrixBotDto>>> ListOrganizationAlertingMatrixBotsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAlertingMatrixBotsApi.CreateOrganizationAlertingMatrixBotAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="matrixBotBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<MatrixBotDto>> CreateOrganizationAlertingMatrixBotAsync(
        Guid organizationId,
        MatrixBotBody matrixBotBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAlertingMatrixBotsApi.RetrieveOrganizationAlertingMatrixBotAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="botId">The <c>bot_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<MatrixBotDto>> RetrieveOrganizationAlertingMatrixBotAsync(
        Guid organizationId,
        Guid botId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAlertingMatrixBotsApi.UpdateOrganizationAlertingMatrixBotAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="botId">The <c>bot_id</c> path parameter.</param>
    /// <param name="matrixBotBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<MatrixBotDto>> UpdateOrganizationAlertingMatrixBotAsync(
        Guid organizationId,
        Guid botId,
        MatrixBotBody matrixBotBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAlertingMatrixBotsApi.DeleteOrganizationAlertingMatrixBotAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="botId">The <c>bot_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteOrganizationAlertingMatrixBotAsync(
        Guid organizationId,
        Guid botId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAlertingMatrixBotsApi.ReloginOrganizationAlertingMatrixBotAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="botId">The <c>bot_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<MatrixBotDto>> ReloginOrganizationAlertingMatrixBotAsync(
        Guid organizationId,
        Guid botId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>alerting_matrix_bots</c> operations. Get it from <see cref="HyperfluidClient.AlertingMatrixBots"/>.</summary>
public sealed partial class AlertingMatrixBotsApi : IAlertingMatrixBotsApi
{
    internal AlertingMatrixBotsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IAlertingMatrixBotsApi.WithRawResponse"/>
    public AlertingMatrixBotsApiWithRawResponse WithRawResponse { get; }

    IAlertingMatrixBotsApiWithRawResponse IAlertingMatrixBotsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<MatrixBotDto>> ListOrganizationAlertingMatrixBotsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationAlertingMatrixBotsAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<MatrixBotDto> CreateOrganizationAlertingMatrixBotAsync(
        Guid organizationId,
        MatrixBotBody matrixBotBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateOrganizationAlertingMatrixBotAsync(organizationId, matrixBotBody, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<MatrixBotDto> RetrieveOrganizationAlertingMatrixBotAsync(
        Guid organizationId,
        Guid botId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationAlertingMatrixBotAsync(organizationId, botId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<MatrixBotDto> UpdateOrganizationAlertingMatrixBotAsync(
        Guid organizationId,
        Guid botId,
        MatrixBotBody matrixBotBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateOrganizationAlertingMatrixBotAsync(
                organizationId,
                botId,
                matrixBotBody,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteOrganizationAlertingMatrixBotAsync(
        Guid organizationId,
        Guid botId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.DeleteOrganizationAlertingMatrixBotAsync(
            organizationId,
            botId,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public async Task<MatrixBotDto> ReloginOrganizationAlertingMatrixBotAsync(
        Guid organizationId,
        Guid botId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ReloginOrganizationAlertingMatrixBotAsync(organizationId, botId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>alerting_matrix_bots</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AlertingMatrixBotsApiWithRawResponse : IAlertingMatrixBotsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AlertingMatrixBotsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<MatrixBotDto>>> ListOrganizationAlertingMatrixBotsAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/alerting/matrix-bots",
            "alerting_matrix_bots.list_organization_alerting_matrix_bots"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListMatrixBotDto,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<MatrixBotDto>> CreateOrganizationAlertingMatrixBotAsync(
        Guid organizationId,
        MatrixBotBody matrixBotBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(matrixBotBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/alerting/matrix-bots",
            "alerting_matrix_bots.create_organization_alerting_matrix_bot"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(matrixBotBody, HyperfluidJsonContext.Default.MatrixBotBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.MatrixBotDto,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<MatrixBotDto>> RetrieveOrganizationAlertingMatrixBotAsync(
        Guid organizationId,
        Guid botId,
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
        var botIdSegment = ApiRequest.EncodePathParam(
            "bot_id",
            botId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/alerting/matrix-bots/{botIdSegment}",
            "alerting_matrix_bots.retrieve_organization_alerting_matrix_bot"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.MatrixBotDto,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<MatrixBotDto>> UpdateOrganizationAlertingMatrixBotAsync(
        Guid organizationId,
        Guid botId,
        MatrixBotBody matrixBotBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(matrixBotBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var botIdSegment = ApiRequest.EncodePathParam(
            "bot_id",
            botId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/alerting/matrix-bots/{botIdSegment}",
            "alerting_matrix_bots.update_organization_alerting_matrix_bot"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(matrixBotBody, HyperfluidJsonContext.Default.MatrixBotBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.MatrixBotDto,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteOrganizationAlertingMatrixBotAsync(
        Guid organizationId,
        Guid botId,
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
        var botIdSegment = ApiRequest.EncodePathParam(
            "bot_id",
            botId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/alerting/matrix-bots/{botIdSegment}",
            "alerting_matrix_bots.delete_organization_alerting_matrix_bot"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<MatrixBotDto>> ReloginOrganizationAlertingMatrixBotAsync(
        Guid organizationId,
        Guid botId,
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
        var botIdSegment = ApiRequest.EncodePathParam(
            "bot_id",
            botId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/alerting/matrix-bots/{botIdSegment}/relogin",
            "alerting_matrix_bots.relogin_organization_alerting_matrix_bot"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.MatrixBotDto,
            requestOptions,
            cancellationToken
        );
    }
}
