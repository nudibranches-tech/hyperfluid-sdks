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

/// <summary>The <c>monitoring</c> operations, as <see cref="IHyperfluidClient.Monitoring"/> exposes them; mock it in tests.</summary>
public interface IMonitoringApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IMonitoringApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>bifrost</c> operations.</summary>
    IMonitoringBifrostApi Bifrost { get; }

    /// <summary>The <c>compute_docks</c> operations.</summary>
    IMonitoringComputeDocksApi ComputeDocks { get; }

    /// <summary>The <c>container_apps</c> operations.</summary>
    IMonitoringContainerAppsApi ContainerApps { get; }

    /// <summary>The <c>data_docks</c> operations.</summary>
    IMonitoringDataDocksApi DataDocks { get; }

    /// <summary>The <c>dev_workstations</c> operations.</summary>
    IMonitoringDevWorkstationsApi DevWorkstations { get; }

    /// <summary>The <c>harbors</c> operations.</summary>
    IMonitoringHarborsApi Harbors { get; }

    /// <summary>The <c>hf_key_value_caches</c> operations.</summary>
    IMonitoringHfKeyValueCachesApi HfKeyValueCaches { get; }

    /// <summary>The <c>hf_rabbitmqs</c> operations.</summary>
    IMonitoringHfRabbitmqsApi HfRabbitmqs { get; }

    /// <summary>The <c>kafka_services</c> operations.</summary>
    IMonitoringKafkaServicesApi KafkaServices { get; }

    /// <summary>The <c>managed_postgresqls</c> operations.</summary>
    IMonitoringManagedPostgresqlsApi ManagedPostgresqls { get; }

    /// <summary>The <c>model_servings</c> operations.</summary>
    IMonitoringModelServingsApi ModelServings { get; }

    /// <summary>
    /// Get the historical logs of one Flink deployment, newest first.
    /// </summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ResourceLogsResponse> ListFlinkDeploymentLogsAsync(
        Guid deploymentId,
        MonitoringListFlinkDeploymentLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get the metrics of one Flink deployment.
    /// </summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ResourceMetricsResponse> ListFlinkDeploymentMetricsAsync(
        Guid deploymentId,
        MonitoringListFlinkDeploymentMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get the metrics of one Kafka replication.
    /// </summary>
    /// <param name="replicationId">The <c>replication_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ResourceMetricsResponse> ListKafkaReplicationMetricsAsync(
        Guid replicationId,
        MonitoringListKafkaReplicationMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get metrics for an AI agent — the routing pod and every capability it dispatches to.
    /// </summary>
    /// <remarks>
    /// Covers the agent and each of its capabilities; every series is named after one of
    /// them.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="agentId">The <c>agent_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ResourceMetricsResponse> ListAiAgentMetricsAsync(
        Guid organizationId,
        Guid agentId,
        MonitoringListAiAgentMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get historical logs for an Airflow environment's component pods
    /// (api-server/scheduler/dag-processor/triggerer/db-migrate).
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ResourceLogsResponse> ListAirflowLogsAsync(
        Guid organizationId,
        Guid instanceId,
        MonitoringListAirflowLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get org-level logs across all of the organization's namespaces.
    /// </summary>
    /// <remarks>
    /// For organization editors and admins only. Viewers read the logs of each resource
    /// instead.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ResourceLogsResponse> ListLogsAsync(
        Guid organizationId,
        MonitoringListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get the logs of one Nextflow run: its head, its task pods (including the
    /// ones Nextflow already deleted) and its cleanup Job.
    /// </summary>
    /// <remarks>
    /// A run that has not started yet answers **200 with an empty entry list**.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="nextflowId">The <c>nextflow_id</c> path parameter.</param>
    /// <param name="runId">The <c>run_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ResourceLogsResponse> ListNextflowRunLogsAsync(
        Guid organizationId,
        Guid nextflowId,
        Guid runId,
        MonitoringListNextflowRunLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get org-level monitoring overview.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ResourceMetricsResponse> RetrieveOverviewAsync(
        Guid organizationId,
        MonitoringRetrieveOverviewOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get metrics for a scheduled query.
    /// </summary>
    /// <remarks>
    /// One panel: the query's consecutive failed scheduled runs. A query without a live
    /// schedule answers 200 with an empty series.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="queryId">The <c>query_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ResourceMetricsResponse> ListScheduledQueryMetricsAsync(
        Guid organizationId,
        Guid queryId,
        MonitoringListScheduledQueryMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>monitoring</c> operations, returning the status and headers of the response with its body.</summary>
public interface IMonitoringApiWithRawResponse
{
    /// <summary>The <c>bifrost</c> operations, returning the status and headers of the response with its body.</summary>
    IMonitoringBifrostApiWithRawResponse Bifrost { get; }

    /// <summary>The <c>compute_docks</c> operations, returning the status and headers of the response with its body.</summary>
    IMonitoringComputeDocksApiWithRawResponse ComputeDocks { get; }

    /// <summary>The <c>container_apps</c> operations, returning the status and headers of the response with its body.</summary>
    IMonitoringContainerAppsApiWithRawResponse ContainerApps { get; }

    /// <summary>The <c>data_docks</c> operations, returning the status and headers of the response with its body.</summary>
    IMonitoringDataDocksApiWithRawResponse DataDocks { get; }

    /// <summary>The <c>dev_workstations</c> operations, returning the status and headers of the response with its body.</summary>
    IMonitoringDevWorkstationsApiWithRawResponse DevWorkstations { get; }

    /// <summary>The <c>harbors</c> operations, returning the status and headers of the response with its body.</summary>
    IMonitoringHarborsApiWithRawResponse Harbors { get; }

    /// <summary>The <c>hf_key_value_caches</c> operations, returning the status and headers of the response with its body.</summary>
    IMonitoringHfKeyValueCachesApiWithRawResponse HfKeyValueCaches { get; }

    /// <summary>The <c>hf_rabbitmqs</c> operations, returning the status and headers of the response with its body.</summary>
    IMonitoringHfRabbitmqsApiWithRawResponse HfRabbitmqs { get; }

    /// <summary>The <c>kafka_services</c> operations, returning the status and headers of the response with its body.</summary>
    IMonitoringKafkaServicesApiWithRawResponse KafkaServices { get; }

    /// <summary>The <c>managed_postgresqls</c> operations, returning the status and headers of the response with its body.</summary>
    IMonitoringManagedPostgresqlsApiWithRawResponse ManagedPostgresqls { get; }

    /// <summary>The <c>model_servings</c> operations, returning the status and headers of the response with its body.</summary>
    IMonitoringModelServingsApiWithRawResponse ModelServings { get; }

    /// <summary><see cref="IMonitoringApi.ListFlinkDeploymentLogsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ResourceLogsResponse>> ListFlinkDeploymentLogsAsync(
        Guid deploymentId,
        MonitoringListFlinkDeploymentLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IMonitoringApi.ListFlinkDeploymentMetricsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ResourceMetricsResponse>> ListFlinkDeploymentMetricsAsync(
        Guid deploymentId,
        MonitoringListFlinkDeploymentMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IMonitoringApi.ListKafkaReplicationMetricsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="replicationId">The <c>replication_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ResourceMetricsResponse>> ListKafkaReplicationMetricsAsync(
        Guid replicationId,
        MonitoringListKafkaReplicationMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IMonitoringApi.ListAiAgentMetricsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="agentId">The <c>agent_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ResourceMetricsResponse>> ListAiAgentMetricsAsync(
        Guid organizationId,
        Guid agentId,
        MonitoringListAiAgentMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IMonitoringApi.ListAirflowLogsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ResourceLogsResponse>> ListAirflowLogsAsync(
        Guid organizationId,
        Guid instanceId,
        MonitoringListAirflowLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IMonitoringApi.ListLogsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ResourceLogsResponse>> ListLogsAsync(
        Guid organizationId,
        MonitoringListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IMonitoringApi.ListNextflowRunLogsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="nextflowId">The <c>nextflow_id</c> path parameter.</param>
    /// <param name="runId">The <c>run_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ResourceLogsResponse>> ListNextflowRunLogsAsync(
        Guid organizationId,
        Guid nextflowId,
        Guid runId,
        MonitoringListNextflowRunLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IMonitoringApi.RetrieveOverviewAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ResourceMetricsResponse>> RetrieveOverviewAsync(
        Guid organizationId,
        MonitoringRetrieveOverviewOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IMonitoringApi.ListScheduledQueryMetricsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="queryId">The <c>query_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ResourceMetricsResponse>> ListScheduledQueryMetricsAsync(
        Guid organizationId,
        Guid queryId,
        MonitoringListScheduledQueryMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>monitoring</c> operations. Get it from <see cref="HyperfluidClient.Monitoring"/>.</summary>
public sealed partial class MonitoringApi : IMonitoringApi
{
    internal MonitoringApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Bifrost = new(transport);
        ComputeDocks = new(transport);
        ContainerApps = new(transport);
        DataDocks = new(transport);
        DevWorkstations = new(transport);
        Harbors = new(transport);
        HfKeyValueCaches = new(transport);
        HfRabbitmqs = new(transport);
        KafkaServices = new(transport);
        ManagedPostgresqls = new(transport);
        ModelServings = new(transport);
    }

    /// <inheritdoc cref="IMonitoringApi.WithRawResponse"/>
    public MonitoringApiWithRawResponse WithRawResponse { get; }

    IMonitoringApiWithRawResponse IMonitoringApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IMonitoringApi.Bifrost"/>
    public MonitoringBifrostApi Bifrost { get; }

    IMonitoringBifrostApi IMonitoringApi.Bifrost => Bifrost;

    /// <inheritdoc cref="IMonitoringApi.ComputeDocks"/>
    public MonitoringComputeDocksApi ComputeDocks { get; }

    IMonitoringComputeDocksApi IMonitoringApi.ComputeDocks => ComputeDocks;

    /// <inheritdoc cref="IMonitoringApi.ContainerApps"/>
    public MonitoringContainerAppsApi ContainerApps { get; }

    IMonitoringContainerAppsApi IMonitoringApi.ContainerApps => ContainerApps;

    /// <inheritdoc cref="IMonitoringApi.DataDocks"/>
    public MonitoringDataDocksApi DataDocks { get; }

    IMonitoringDataDocksApi IMonitoringApi.DataDocks => DataDocks;

    /// <inheritdoc cref="IMonitoringApi.DevWorkstations"/>
    public MonitoringDevWorkstationsApi DevWorkstations { get; }

    IMonitoringDevWorkstationsApi IMonitoringApi.DevWorkstations => DevWorkstations;

    /// <inheritdoc cref="IMonitoringApi.Harbors"/>
    public MonitoringHarborsApi Harbors { get; }

    IMonitoringHarborsApi IMonitoringApi.Harbors => Harbors;

    /// <inheritdoc cref="IMonitoringApi.HfKeyValueCaches"/>
    public MonitoringHfKeyValueCachesApi HfKeyValueCaches { get; }

    IMonitoringHfKeyValueCachesApi IMonitoringApi.HfKeyValueCaches => HfKeyValueCaches;

    /// <inheritdoc cref="IMonitoringApi.HfRabbitmqs"/>
    public MonitoringHfRabbitmqsApi HfRabbitmqs { get; }

    IMonitoringHfRabbitmqsApi IMonitoringApi.HfRabbitmqs => HfRabbitmqs;

    /// <inheritdoc cref="IMonitoringApi.KafkaServices"/>
    public MonitoringKafkaServicesApi KafkaServices { get; }

    IMonitoringKafkaServicesApi IMonitoringApi.KafkaServices => KafkaServices;

    /// <inheritdoc cref="IMonitoringApi.ManagedPostgresqls"/>
    public MonitoringManagedPostgresqlsApi ManagedPostgresqls { get; }

    IMonitoringManagedPostgresqlsApi IMonitoringApi.ManagedPostgresqls => ManagedPostgresqls;

    /// <inheritdoc cref="IMonitoringApi.ModelServings"/>
    public MonitoringModelServingsApi ModelServings { get; }

    IMonitoringModelServingsApi IMonitoringApi.ModelServings => ModelServings;

    /// <inheritdoc/>
    public async Task<ResourceLogsResponse> ListFlinkDeploymentLogsAsync(
        Guid deploymentId,
        MonitoringListFlinkDeploymentLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListFlinkDeploymentLogsAsync(deploymentId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ResourceMetricsResponse> ListFlinkDeploymentMetricsAsync(
        Guid deploymentId,
        MonitoringListFlinkDeploymentMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListFlinkDeploymentMetricsAsync(deploymentId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ResourceMetricsResponse> ListKafkaReplicationMetricsAsync(
        Guid replicationId,
        MonitoringListKafkaReplicationMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListKafkaReplicationMetricsAsync(replicationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ResourceMetricsResponse> ListAiAgentMetricsAsync(
        Guid organizationId,
        Guid agentId,
        MonitoringListAiAgentMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAiAgentMetricsAsync(organizationId, agentId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ResourceLogsResponse> ListAirflowLogsAsync(
        Guid organizationId,
        Guid instanceId,
        MonitoringListAirflowLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAirflowLogsAsync(organizationId, instanceId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ResourceLogsResponse> ListLogsAsync(
        Guid organizationId,
        MonitoringListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListLogsAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ResourceLogsResponse> ListNextflowRunLogsAsync(
        Guid organizationId,
        Guid nextflowId,
        Guid runId,
        MonitoringListNextflowRunLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListNextflowRunLogsAsync(organizationId, nextflowId, runId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ResourceMetricsResponse> RetrieveOverviewAsync(
        Guid organizationId,
        MonitoringRetrieveOverviewOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOverviewAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ResourceMetricsResponse> ListScheduledQueryMetricsAsync(
        Guid organizationId,
        Guid queryId,
        MonitoringListScheduledQueryMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListScheduledQueryMetricsAsync(organizationId, queryId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>monitoring</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class MonitoringApiWithRawResponse : IMonitoringApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal MonitoringApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Bifrost = new(transport);
        ComputeDocks = new(transport);
        ContainerApps = new(transport);
        DataDocks = new(transport);
        DevWorkstations = new(transport);
        Harbors = new(transport);
        HfKeyValueCaches = new(transport);
        HfRabbitmqs = new(transport);
        KafkaServices = new(transport);
        ManagedPostgresqls = new(transport);
        ModelServings = new(transport);
    }

    /// <inheritdoc cref="IMonitoringApiWithRawResponse.Bifrost"/>
    public MonitoringBifrostApiWithRawResponse Bifrost { get; }

    IMonitoringBifrostApiWithRawResponse IMonitoringApiWithRawResponse.Bifrost => Bifrost;

    /// <inheritdoc cref="IMonitoringApiWithRawResponse.ComputeDocks"/>
    public MonitoringComputeDocksApiWithRawResponse ComputeDocks { get; }

    IMonitoringComputeDocksApiWithRawResponse IMonitoringApiWithRawResponse.ComputeDocks => ComputeDocks;

    /// <inheritdoc cref="IMonitoringApiWithRawResponse.ContainerApps"/>
    public MonitoringContainerAppsApiWithRawResponse ContainerApps { get; }

    IMonitoringContainerAppsApiWithRawResponse IMonitoringApiWithRawResponse.ContainerApps => ContainerApps;

    /// <inheritdoc cref="IMonitoringApiWithRawResponse.DataDocks"/>
    public MonitoringDataDocksApiWithRawResponse DataDocks { get; }

    IMonitoringDataDocksApiWithRawResponse IMonitoringApiWithRawResponse.DataDocks => DataDocks;

    /// <inheritdoc cref="IMonitoringApiWithRawResponse.DevWorkstations"/>
    public MonitoringDevWorkstationsApiWithRawResponse DevWorkstations { get; }

    IMonitoringDevWorkstationsApiWithRawResponse IMonitoringApiWithRawResponse.DevWorkstations => DevWorkstations;

    /// <inheritdoc cref="IMonitoringApiWithRawResponse.Harbors"/>
    public MonitoringHarborsApiWithRawResponse Harbors { get; }

    IMonitoringHarborsApiWithRawResponse IMonitoringApiWithRawResponse.Harbors => Harbors;

    /// <inheritdoc cref="IMonitoringApiWithRawResponse.HfKeyValueCaches"/>
    public MonitoringHfKeyValueCachesApiWithRawResponse HfKeyValueCaches { get; }

    IMonitoringHfKeyValueCachesApiWithRawResponse IMonitoringApiWithRawResponse.HfKeyValueCaches => HfKeyValueCaches;

    /// <inheritdoc cref="IMonitoringApiWithRawResponse.HfRabbitmqs"/>
    public MonitoringHfRabbitmqsApiWithRawResponse HfRabbitmqs { get; }

    IMonitoringHfRabbitmqsApiWithRawResponse IMonitoringApiWithRawResponse.HfRabbitmqs => HfRabbitmqs;

    /// <inheritdoc cref="IMonitoringApiWithRawResponse.KafkaServices"/>
    public MonitoringKafkaServicesApiWithRawResponse KafkaServices { get; }

    IMonitoringKafkaServicesApiWithRawResponse IMonitoringApiWithRawResponse.KafkaServices => KafkaServices;

    /// <inheritdoc cref="IMonitoringApiWithRawResponse.ManagedPostgresqls"/>
    public MonitoringManagedPostgresqlsApiWithRawResponse ManagedPostgresqls { get; }

    IMonitoringManagedPostgresqlsApiWithRawResponse IMonitoringApiWithRawResponse.ManagedPostgresqls =>
        ManagedPostgresqls;

    /// <inheritdoc cref="IMonitoringApiWithRawResponse.ModelServings"/>
    public MonitoringModelServingsApiWithRawResponse ModelServings { get; }

    IMonitoringModelServingsApiWithRawResponse IMonitoringApiWithRawResponse.ModelServings => ModelServings;

    /// <inheritdoc/>
    public Task<ApiResponse<ResourceLogsResponse>> ListFlinkDeploymentLogsAsync(
        Guid deploymentId,
        MonitoringListFlinkDeploymentLogsOptions? options = null,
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
            $"/api/v1/flink-deployments/{deploymentIdSegment}/logs",
            "monitoring.list_flink_deployment_logs"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
            new("504", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("range", options?.Range);
        request.AddQuery("search", options?.Search);
        request.AddQuery("search_mode", options?.SearchMode);
        request.AddQuery("pod", options?.Pod);
        request.AddQuery("container", options?.Container);
        request.AddQuery("stream", options?.Stream);
        request.AddQuery("level", options?.Level);
        request.AddQuery("start", options?.Start);
        request.AddQuery("end", options?.End);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("include", options?.Include);
        request.AddQuery("component", options?.Component);
        request.AddQuery("tail", options?.Tail);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ResourceLogsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ResourceMetricsResponse>> ListFlinkDeploymentMetricsAsync(
        Guid deploymentId,
        MonitoringListFlinkDeploymentMetricsOptions? options = null,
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
            $"/api/v1/flink-deployments/{deploymentIdSegment}/metrics",
            "monitoring.list_flink_deployment_metrics"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("range", options?.Range);
        request.AddQuery("from", options?.From);
        request.AddQuery("to", options?.To);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ResourceMetricsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ResourceMetricsResponse>> ListKafkaReplicationMetricsAsync(
        Guid replicationId,
        MonitoringListKafkaReplicationMetricsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var replicationIdSegment = ApiRequest.EncodePathParam(
            "replication_id",
            replicationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/kafka-replications/{replicationIdSegment}/metrics",
            "monitoring.list_kafka_replication_metrics"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("range", options?.Range);
        request.AddQuery("from", options?.From);
        request.AddQuery("to", options?.To);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ResourceMetricsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ResourceMetricsResponse>> ListAiAgentMetricsAsync(
        Guid organizationId,
        Guid agentId,
        MonitoringListAiAgentMetricsOptions? options = null,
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
        var agentIdSegment = ApiRequest.EncodePathParam(
            "agent_id",
            agentId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/ai-agents/{agentIdSegment}/metrics",
            "monitoring.list_ai_agent_metrics"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("range", options?.Range);
        request.AddQuery("from", options?.From);
        request.AddQuery("to", options?.To);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ResourceMetricsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ResourceLogsResponse>> ListAirflowLogsAsync(
        Guid organizationId,
        Guid instanceId,
        MonitoringListAirflowLogsOptions? options = null,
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
        var instanceIdSegment = ApiRequest.EncodePathParam(
            "instance_id",
            instanceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/airflows/{instanceIdSegment}/logs",
            "monitoring.list_airflow_logs"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
            new("504", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("range", options?.Range);
        request.AddQuery("search", options?.Search);
        request.AddQuery("search_mode", options?.SearchMode);
        request.AddQuery("pod", options?.Pod);
        request.AddQuery("container", options?.Container);
        request.AddQuery("stream", options?.Stream);
        request.AddQuery("level", options?.Level);
        request.AddQuery("start", options?.Start);
        request.AddQuery("end", options?.End);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("include", options?.Include);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ResourceLogsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ResourceLogsResponse>> ListLogsAsync(
        Guid organizationId,
        MonitoringListLogsOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/logs",
            "monitoring.list_logs"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
            new("504", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("range", options?.Range);
        request.AddQuery("search", options?.Search);
        request.AddQuery("search_mode", options?.SearchMode);
        request.AddQuery("pod", options?.Pod);
        request.AddQuery("container", options?.Container);
        request.AddQuery("stream", options?.Stream);
        request.AddQuery("level", options?.Level);
        request.AddQuery("start", options?.Start);
        request.AddQuery("end", options?.End);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("include", options?.Include);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ResourceLogsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ResourceLogsResponse>> ListNextflowRunLogsAsync(
        Guid organizationId,
        Guid nextflowId,
        Guid runId,
        MonitoringListNextflowRunLogsOptions? options = null,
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
        var nextflowIdSegment = ApiRequest.EncodePathParam(
            "nextflow_id",
            nextflowId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var runIdSegment = ApiRequest.EncodePathParam(
            "run_id",
            runId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/nextflows/{nextflowIdSegment}/runs/{runIdSegment}/logs",
            "monitoring.list_nextflow_run_logs"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
            new("504", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("range", options?.Range);
        request.AddQuery("search", options?.Search);
        request.AddQuery("search_mode", options?.SearchMode);
        request.AddQuery("pod", options?.Pod);
        request.AddQuery("container", options?.Container);
        request.AddQuery("stream", options?.Stream);
        request.AddQuery("level", options?.Level);
        request.AddQuery("start", options?.Start);
        request.AddQuery("end", options?.End);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("include", options?.Include);
        request.AddQuery("role", options?.Role);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ResourceLogsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ResourceMetricsResponse>> RetrieveOverviewAsync(
        Guid organizationId,
        MonitoringRetrieveOverviewOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/overview",
            "monitoring.retrieve_overview"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("range", options?.Range);
        request.AddQuery("from", options?.From);
        request.AddQuery("to", options?.To);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ResourceMetricsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ResourceMetricsResponse>> ListScheduledQueryMetricsAsync(
        Guid organizationId,
        Guid queryId,
        MonitoringListScheduledQueryMetricsOptions? options = null,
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
        var queryIdSegment = ApiRequest.EncodePathParam(
            "query_id",
            queryId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/scheduled-queries/{queryIdSegment}/metrics",
            "monitoring.list_scheduled_query_metrics"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("range", options?.Range);
        request.AddQuery("from", options?.From);
        request.AddQuery("to", options?.To);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ResourceMetricsResponse,
            requestOptions,
            cancellationToken
        );
    }
}
