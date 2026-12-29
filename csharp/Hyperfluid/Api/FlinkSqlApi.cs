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

/// <summary>The <c>flink_sql</c> operations, as <see cref="IHyperfluidClient.FlinkSql"/> exposes them; mock it in tests.</summary>
public interface IFlinkSqlApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IFlinkSqlApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>sessions</c> operations.</summary>
    IFlinkSqlSessionsApi Sessions { get; }

    /// <summary>Calls <c>GET /api/v1/flink-deployments/{deployment_id}/sql/catalogs</c>.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<FlinkSqlCatalogsResponse> ListFlinkDeploymentSqlCatalogsAsync(
        Guid deploymentId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/flink-deployments/{deployment_id}/sql/deploy</c>.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="deployFlinkSqlJobRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<FlinkHfDeploymentResponse> SqlDeployFlinkDeploymentAsync(
        Guid deploymentId,
        DeployFlinkSqlJobRequest deployFlinkSqlJobRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>flink_sql</c> operations, returning the status and headers of the response with its body.</summary>
public interface IFlinkSqlApiWithRawResponse
{
    /// <summary>The <c>sessions</c> operations, returning the status and headers of the response with its body.</summary>
    IFlinkSqlSessionsApiWithRawResponse Sessions { get; }

    /// <summary><see cref="IFlinkSqlApi.ListFlinkDeploymentSqlCatalogsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<FlinkSqlCatalogsResponse>> ListFlinkDeploymentSqlCatalogsAsync(
        Guid deploymentId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IFlinkSqlApi.SqlDeployFlinkDeploymentAsync"/>, with the status and headers of the response.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="deployFlinkSqlJobRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<FlinkHfDeploymentResponse>> SqlDeployFlinkDeploymentAsync(
        Guid deploymentId,
        DeployFlinkSqlJobRequest deployFlinkSqlJobRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>flink_sql</c> operations. Get it from <see cref="HyperfluidClient.FlinkSql"/>.</summary>
public sealed partial class FlinkSqlApi : IFlinkSqlApi
{
    internal FlinkSqlApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Sessions = new(transport);
    }

    /// <inheritdoc cref="IFlinkSqlApi.WithRawResponse"/>
    public FlinkSqlApiWithRawResponse WithRawResponse { get; }

    IFlinkSqlApiWithRawResponse IFlinkSqlApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IFlinkSqlApi.Sessions"/>
    public FlinkSqlSessionsApi Sessions { get; }

    IFlinkSqlSessionsApi IFlinkSqlApi.Sessions => Sessions;

    /// <inheritdoc/>
    public async Task<FlinkSqlCatalogsResponse> ListFlinkDeploymentSqlCatalogsAsync(
        Guid deploymentId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListFlinkDeploymentSqlCatalogsAsync(deploymentId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<FlinkHfDeploymentResponse> SqlDeployFlinkDeploymentAsync(
        Guid deploymentId,
        DeployFlinkSqlJobRequest deployFlinkSqlJobRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .SqlDeployFlinkDeploymentAsync(deploymentId, deployFlinkSqlJobRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>flink_sql</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class FlinkSqlApiWithRawResponse : IFlinkSqlApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal FlinkSqlApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Sessions = new(transport);
    }

    /// <inheritdoc cref="IFlinkSqlApiWithRawResponse.Sessions"/>
    public FlinkSqlSessionsApiWithRawResponse Sessions { get; }

    IFlinkSqlSessionsApiWithRawResponse IFlinkSqlApiWithRawResponse.Sessions => Sessions;

    /// <inheritdoc/>
    public Task<ApiResponse<FlinkSqlCatalogsResponse>> ListFlinkDeploymentSqlCatalogsAsync(
        Guid deploymentId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var deploymentIdSegment = ApiRequest.EncodePathParam(
            "deployment_id",
            deploymentId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/flink-deployments/{deploymentIdSegment}/sql/catalogs",
            "flink_sql.list_flink_deployment_sql_catalogs"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.FlinkSqlCatalogsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<FlinkHfDeploymentResponse>> SqlDeployFlinkDeploymentAsync(
        Guid deploymentId,
        DeployFlinkSqlJobRequest deployFlinkSqlJobRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(deployFlinkSqlJobRequest);

        var deploymentIdSegment = ApiRequest.EncodePathParam(
            "deployment_id",
            deploymentId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/flink-deployments/{deploymentIdSegment}/sql/deploy",
            "flink_sql.sql_deploy_flink_deployment"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(deployFlinkSqlJobRequest, HyperfluidJsonContext.Default.DeployFlinkSqlJobRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.FlinkHfDeploymentResponse,
            requestOptions,
            cancellationToken
        );
    }
}
