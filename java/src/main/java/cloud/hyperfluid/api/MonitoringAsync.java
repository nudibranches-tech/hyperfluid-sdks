// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ResourceLogsResponse;
import cloud.hyperfluid.models.ResourceMetricsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code monitoring} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class MonitoringAsync {
    private final Monitoring sync;
    private final WithRawResponse withRawResponse;

    private final MonitoringBifrostAsync bifrost;

    private final MonitoringComputeDocksAsync computeDocks;

    private final MonitoringContainerAppsAsync containerApps;

    private final MonitoringDataDocksAsync dataDocks;

    private final MonitoringDevWorkstationsAsync devWorkstations;

    private final MonitoringHarborsAsync harbors;

    private final MonitoringHfKeyValueCachesAsync hfKeyValueCaches;

    private final MonitoringHfRabbitmqsAsync hfRabbitmqs;

    private final MonitoringKafkaServicesAsync kafkaServices;

    private final MonitoringManagedPostgresqlsAsync managedPostgresqls;

    private final MonitoringModelServingsAsync modelServings;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public MonitoringAsync(Monitoring sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.bifrost = new MonitoringBifrostAsync(sync.bifrost());

        this.computeDocks = new MonitoringComputeDocksAsync(sync.computeDocks());

        this.containerApps = new MonitoringContainerAppsAsync(sync.containerApps());

        this.dataDocks = new MonitoringDataDocksAsync(sync.dataDocks());

        this.devWorkstations = new MonitoringDevWorkstationsAsync(sync.devWorkstations());

        this.harbors = new MonitoringHarborsAsync(sync.harbors());

        this.hfKeyValueCaches = new MonitoringHfKeyValueCachesAsync(sync.hfKeyValueCaches());

        this.hfRabbitmqs = new MonitoringHfRabbitmqsAsync(sync.hfRabbitmqs());

        this.kafkaServices = new MonitoringKafkaServicesAsync(sync.kafkaServices());

        this.managedPostgresqls = new MonitoringManagedPostgresqlsAsync(sync.managedPostgresqls());

        this.modelServings = new MonitoringModelServingsAsync(sync.modelServings());
    }

    /**
     * The same operations, returning the status and headers along with the body.
     *
     * @return the operations
     */
    public WithRawResponse withRawResponse() {
        return withRawResponse;
    }

    /**
     * The {@code bifrost} operations.
     *
     * @return the operations
     */
    public MonitoringBifrostAsync bifrost() {
        return bifrost;
    }

    /**
     * The {@code compute_docks} operations.
     *
     * @return the operations
     */
    public MonitoringComputeDocksAsync computeDocks() {
        return computeDocks;
    }

    /**
     * The {@code container_apps} operations.
     *
     * @return the operations
     */
    public MonitoringContainerAppsAsync containerApps() {
        return containerApps;
    }

    /**
     * The {@code data_docks} operations.
     *
     * @return the operations
     */
    public MonitoringDataDocksAsync dataDocks() {
        return dataDocks;
    }

    /**
     * The {@code dev_workstations} operations.
     *
     * @return the operations
     */
    public MonitoringDevWorkstationsAsync devWorkstations() {
        return devWorkstations;
    }

    /**
     * The {@code harbors} operations.
     *
     * @return the operations
     */
    public MonitoringHarborsAsync harbors() {
        return harbors;
    }

    /**
     * The {@code hf_key_value_caches} operations.
     *
     * @return the operations
     */
    public MonitoringHfKeyValueCachesAsync hfKeyValueCaches() {
        return hfKeyValueCaches;
    }

    /**
     * The {@code hf_rabbitmqs} operations.
     *
     * @return the operations
     */
    public MonitoringHfRabbitmqsAsync hfRabbitmqs() {
        return hfRabbitmqs;
    }

    /**
     * The {@code kafka_services} operations.
     *
     * @return the operations
     */
    public MonitoringKafkaServicesAsync kafkaServices() {
        return kafkaServices;
    }

    /**
     * The {@code managed_postgresqls} operations.
     *
     * @return the operations
     */
    public MonitoringManagedPostgresqlsAsync managedPostgresqls() {
        return managedPostgresqls;
    }

    /**
     * The {@code model_servings} operations.
     *
     * @return the operations
     */
    public MonitoringModelServingsAsync modelServings() {
        return modelServings;
    }

    /**
     * Get the historical logs of one Flink deployment, newest first.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listFlinkDeploymentLogs(
            final UUID deploymentId) {
        return listFlinkDeploymentLogs(
                deploymentId,
                MonitoringListFlinkDeploymentLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get the historical logs of one Flink deployment, newest first.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listFlinkDeploymentLogs(
            final UUID deploymentId, final MonitoringListFlinkDeploymentLogsOptions options) {
        return listFlinkDeploymentLogs(deploymentId, options, RequestOptions.none());
    }

    /**
     * Get the historical logs of one Flink deployment, newest first.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listFlinkDeploymentLogs(
            final UUID deploymentId, final RequestOptions requestOptions) {
        return listFlinkDeploymentLogs(
                deploymentId, MonitoringListFlinkDeploymentLogsOptions.none(), requestOptions);
    }

    /**
     * Get the historical logs of one Flink deployment, newest first.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listFlinkDeploymentLogs(
            final UUID deploymentId,
            final MonitoringListFlinkDeploymentLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListFlinkDeploymentLogs(deploymentId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get the metrics of one Flink deployment.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listFlinkDeploymentMetrics(
            final UUID deploymentId) {
        return listFlinkDeploymentMetrics(
                deploymentId,
                MonitoringListFlinkDeploymentMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get the metrics of one Flink deployment.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listFlinkDeploymentMetrics(
            final UUID deploymentId, final MonitoringListFlinkDeploymentMetricsOptions options) {
        return listFlinkDeploymentMetrics(deploymentId, options, RequestOptions.none());
    }

    /**
     * Get the metrics of one Flink deployment.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listFlinkDeploymentMetrics(
            final UUID deploymentId, final RequestOptions requestOptions) {
        return listFlinkDeploymentMetrics(
                deploymentId, MonitoringListFlinkDeploymentMetricsOptions.none(), requestOptions);
    }

    /**
     * Get the metrics of one Flink deployment.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listFlinkDeploymentMetrics(
            final UUID deploymentId,
            final MonitoringListFlinkDeploymentMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListFlinkDeploymentMetrics(deploymentId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get the metrics of one Kafka replication.
     *
     * @param replicationId the {@code replication_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listKafkaReplicationMetrics(
            final UUID replicationId) {
        return listKafkaReplicationMetrics(
                replicationId,
                MonitoringListKafkaReplicationMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get the metrics of one Kafka replication.
     *
     * @param replicationId the {@code replication_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listKafkaReplicationMetrics(
            final UUID replicationId, final MonitoringListKafkaReplicationMetricsOptions options) {
        return listKafkaReplicationMetrics(replicationId, options, RequestOptions.none());
    }

    /**
     * Get the metrics of one Kafka replication.
     *
     * @param replicationId the {@code replication_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listKafkaReplicationMetrics(
            final UUID replicationId, final RequestOptions requestOptions) {
        return listKafkaReplicationMetrics(
                replicationId, MonitoringListKafkaReplicationMetricsOptions.none(), requestOptions);
    }

    /**
     * Get the metrics of one Kafka replication.
     *
     * @param replicationId the {@code replication_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listKafkaReplicationMetrics(
            final UUID replicationId,
            final MonitoringListKafkaReplicationMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListKafkaReplicationMetrics(replicationId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get metrics for an AI agent — the routing pod and every capability it dispatches to.
     *
     * <p>Covers the agent and each of its capabilities; every series is named after one of them.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param agentId the {@code agent_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listAiAgentMetrics(
            final UUID organizationId, final UUID agentId) {
        return listAiAgentMetrics(
                organizationId,
                agentId,
                MonitoringListAiAgentMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get metrics for an AI agent — the routing pod and every capability it dispatches to.
     *
     * <p>Covers the agent and each of its capabilities; every series is named after one of them.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param agentId the {@code agent_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listAiAgentMetrics(
            final UUID organizationId,
            final UUID agentId,
            final MonitoringListAiAgentMetricsOptions options) {
        return listAiAgentMetrics(organizationId, agentId, options, RequestOptions.none());
    }

    /**
     * Get metrics for an AI agent — the routing pod and every capability it dispatches to.
     *
     * <p>Covers the agent and each of its capabilities; every series is named after one of them.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param agentId the {@code agent_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listAiAgentMetrics(
            final UUID organizationId, final UUID agentId, final RequestOptions requestOptions) {
        return listAiAgentMetrics(
                organizationId,
                agentId,
                MonitoringListAiAgentMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get metrics for an AI agent — the routing pod and every capability it dispatches to.
     *
     * <p>Covers the agent and each of its capabilities; every series is named after one of them.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param agentId the {@code agent_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listAiAgentMetrics(
            final UUID organizationId,
            final UUID agentId,
            final MonitoringListAiAgentMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListAiAgentMetrics(organizationId, agentId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get historical logs for an Airflow environment's component pods
     * (api-server/scheduler/dag-processor/triggerer/db-migrate).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listAirflowLogs(
            final UUID organizationId, final UUID instanceId) {
        return listAirflowLogs(
                organizationId,
                instanceId,
                MonitoringListAirflowLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical logs for an Airflow environment's component pods
     * (api-server/scheduler/dag-processor/triggerer/db-migrate).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listAirflowLogs(
            final UUID organizationId,
            final UUID instanceId,
            final MonitoringListAirflowLogsOptions options) {
        return listAirflowLogs(organizationId, instanceId, options, RequestOptions.none());
    }

    /**
     * Get historical logs for an Airflow environment's component pods
     * (api-server/scheduler/dag-processor/triggerer/db-migrate).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listAirflowLogs(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return listAirflowLogs(
                organizationId,
                instanceId,
                MonitoringListAirflowLogsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical logs for an Airflow environment's component pods
     * (api-server/scheduler/dag-processor/triggerer/db-migrate).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listAirflowLogs(
            final UUID organizationId,
            final UUID instanceId,
            final MonitoringListAirflowLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListAirflowLogs(organizationId, instanceId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get org-level logs across all of the organization's namespaces.
     *
     * <p>For organization editors and admins only. Viewers read the logs of each resource instead.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(final UUID organizationId) {
        return listLogs(organizationId, MonitoringListLogsOptions.none(), RequestOptions.none());
    }

    /**
     * Get org-level logs across all of the organization's namespaces.
     *
     * <p>For organization editors and admins only. Viewers read the logs of each resource instead.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId, final MonitoringListLogsOptions options) {
        return listLogs(organizationId, options, RequestOptions.none());
    }

    /**
     * Get org-level logs across all of the organization's namespaces.
     *
     * <p>For organization editors and admins only. Viewers read the logs of each resource instead.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listLogs(organizationId, MonitoringListLogsOptions.none(), requestOptions);
    }

    /**
     * Get org-level logs across all of the organization's namespaces.
     *
     * <p>For organization editors and admins only. Viewers read the logs of each resource instead.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final MonitoringListLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListLogs(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * Get the logs of one Nextflow run: its head, its task pods (including the ones Nextflow
     * already deleted) and its cleanup Job.
     *
     * <p>A run that has not started yet answers **200 with an empty entry list**.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listNextflowRunLogs(
            final UUID organizationId, final UUID nextflowId, final UUID runId) {
        return listNextflowRunLogs(
                organizationId,
                nextflowId,
                runId,
                MonitoringListNextflowRunLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get the logs of one Nextflow run: its head, its task pods (including the ones Nextflow
     * already deleted) and its cleanup Job.
     *
     * <p>A run that has not started yet answers **200 with an empty entry list**.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listNextflowRunLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final MonitoringListNextflowRunLogsOptions options) {
        return listNextflowRunLogs(
                organizationId, nextflowId, runId, options, RequestOptions.none());
    }

    /**
     * Get the logs of one Nextflow run: its head, its task pods (including the ones Nextflow
     * already deleted) and its cleanup Job.
     *
     * <p>A run that has not started yet answers **200 with an empty entry list**.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listNextflowRunLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return listNextflowRunLogs(
                organizationId,
                nextflowId,
                runId,
                MonitoringListNextflowRunLogsOptions.none(),
                requestOptions);
    }

    /**
     * Get the logs of one Nextflow run: its head, its task pods (including the ones Nextflow
     * already deleted) and its cleanup Job.
     *
     * <p>A run that has not started yet answers **200 with an empty entry list**.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listNextflowRunLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final MonitoringListNextflowRunLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListNextflowRunLogs(
                        organizationId, nextflowId, runId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get org-level monitoring overview.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> retrieveOverview(final UUID organizationId) {
        return retrieveOverview(
                organizationId, MonitoringRetrieveOverviewOptions.none(), RequestOptions.none());
    }

    /**
     * Get org-level monitoring overview.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> retrieveOverview(
            final UUID organizationId, final MonitoringRetrieveOverviewOptions options) {
        return retrieveOverview(organizationId, options, RequestOptions.none());
    }

    /**
     * Get org-level monitoring overview.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> retrieveOverview(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieveOverview(
                organizationId, MonitoringRetrieveOverviewOptions.none(), requestOptions);
    }

    /**
     * Get org-level monitoring overview.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> retrieveOverview(
            final UUID organizationId,
            final MonitoringRetrieveOverviewOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOverview(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * Get metrics for a scheduled query.
     *
     * <p>One panel: the query's consecutive failed scheduled runs. A query without a live schedule
     * answers 200 with an empty series.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param queryId the {@code query_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listScheduledQueryMetrics(
            final UUID organizationId, final UUID queryId) {
        return listScheduledQueryMetrics(
                organizationId,
                queryId,
                MonitoringListScheduledQueryMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get metrics for a scheduled query.
     *
     * <p>One panel: the query's consecutive failed scheduled runs. A query without a live schedule
     * answers 200 with an empty series.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param queryId the {@code query_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listScheduledQueryMetrics(
            final UUID organizationId,
            final UUID queryId,
            final MonitoringListScheduledQueryMetricsOptions options) {
        return listScheduledQueryMetrics(organizationId, queryId, options, RequestOptions.none());
    }

    /**
     * Get metrics for a scheduled query.
     *
     * <p>One panel: the query's consecutive failed scheduled runs. A query without a live schedule
     * answers 200 with an empty series.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param queryId the {@code query_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listScheduledQueryMetrics(
            final UUID organizationId, final UUID queryId, final RequestOptions requestOptions) {
        return listScheduledQueryMetrics(
                organizationId,
                queryId,
                MonitoringListScheduledQueryMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get metrics for a scheduled query.
     *
     * <p>One panel: the query's consecutive failed scheduled runs. A query without a live schedule
     * answers 200 with an empty series.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param queryId the {@code query_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listScheduledQueryMetrics(
            final UUID organizationId,
            final UUID queryId,
            final MonitoringListScheduledQueryMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListScheduledQueryMetrics(
                        organizationId, queryId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code bifrost} operations.
         *
         * @return the operations
         */
        public MonitoringBifrostAsync.WithRawResponse bifrost() {
            return MonitoringAsync.this.bifrost.withRawResponse();
        }

        /**
         * The {@code compute_docks} operations.
         *
         * @return the operations
         */
        public MonitoringComputeDocksAsync.WithRawResponse computeDocks() {
            return MonitoringAsync.this.computeDocks.withRawResponse();
        }

        /**
         * The {@code container_apps} operations.
         *
         * @return the operations
         */
        public MonitoringContainerAppsAsync.WithRawResponse containerApps() {
            return MonitoringAsync.this.containerApps.withRawResponse();
        }

        /**
         * The {@code data_docks} operations.
         *
         * @return the operations
         */
        public MonitoringDataDocksAsync.WithRawResponse dataDocks() {
            return MonitoringAsync.this.dataDocks.withRawResponse();
        }

        /**
         * The {@code dev_workstations} operations.
         *
         * @return the operations
         */
        public MonitoringDevWorkstationsAsync.WithRawResponse devWorkstations() {
            return MonitoringAsync.this.devWorkstations.withRawResponse();
        }

        /**
         * The {@code harbors} operations.
         *
         * @return the operations
         */
        public MonitoringHarborsAsync.WithRawResponse harbors() {
            return MonitoringAsync.this.harbors.withRawResponse();
        }

        /**
         * The {@code hf_key_value_caches} operations.
         *
         * @return the operations
         */
        public MonitoringHfKeyValueCachesAsync.WithRawResponse hfKeyValueCaches() {
            return MonitoringAsync.this.hfKeyValueCaches.withRawResponse();
        }

        /**
         * The {@code hf_rabbitmqs} operations.
         *
         * @return the operations
         */
        public MonitoringHfRabbitmqsAsync.WithRawResponse hfRabbitmqs() {
            return MonitoringAsync.this.hfRabbitmqs.withRawResponse();
        }

        /**
         * The {@code kafka_services} operations.
         *
         * @return the operations
         */
        public MonitoringKafkaServicesAsync.WithRawResponse kafkaServices() {
            return MonitoringAsync.this.kafkaServices.withRawResponse();
        }

        /**
         * The {@code managed_postgresqls} operations.
         *
         * @return the operations
         */
        public MonitoringManagedPostgresqlsAsync.WithRawResponse managedPostgresqls() {
            return MonitoringAsync.this.managedPostgresqls.withRawResponse();
        }

        /**
         * The {@code model_servings} operations.
         *
         * @return the operations
         */
        public MonitoringModelServingsAsync.WithRawResponse modelServings() {
            return MonitoringAsync.this.modelServings.withRawResponse();
        }

        /**
         * Get the historical logs of one Flink deployment, newest first.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listFlinkDeploymentLogs(
                final UUID deploymentId) {
            return listFlinkDeploymentLogs(
                    deploymentId,
                    MonitoringListFlinkDeploymentLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get the historical logs of one Flink deployment, newest first.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listFlinkDeploymentLogs(
                final UUID deploymentId, final MonitoringListFlinkDeploymentLogsOptions options) {
            return listFlinkDeploymentLogs(deploymentId, options, RequestOptions.none());
        }

        /**
         * Get the historical logs of one Flink deployment, newest first.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listFlinkDeploymentLogs(
                final UUID deploymentId, final RequestOptions requestOptions) {
            return listFlinkDeploymentLogs(
                    deploymentId, MonitoringListFlinkDeploymentLogsOptions.none(), requestOptions);
        }

        /**
         * Get the historical logs of one Flink deployment, newest first.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listFlinkDeploymentLogs(
                final UUID deploymentId,
                final MonitoringListFlinkDeploymentLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListFlinkDeploymentLogs(deploymentId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get the metrics of one Flink deployment.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listFlinkDeploymentMetrics(
                final UUID deploymentId) {
            return listFlinkDeploymentMetrics(
                    deploymentId,
                    MonitoringListFlinkDeploymentMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get the metrics of one Flink deployment.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listFlinkDeploymentMetrics(
                final UUID deploymentId,
                final MonitoringListFlinkDeploymentMetricsOptions options) {
            return listFlinkDeploymentMetrics(deploymentId, options, RequestOptions.none());
        }

        /**
         * Get the metrics of one Flink deployment.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listFlinkDeploymentMetrics(
                final UUID deploymentId, final RequestOptions requestOptions) {
            return listFlinkDeploymentMetrics(
                    deploymentId,
                    MonitoringListFlinkDeploymentMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get the metrics of one Flink deployment.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listFlinkDeploymentMetrics(
                final UUID deploymentId,
                final MonitoringListFlinkDeploymentMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListFlinkDeploymentMetrics(deploymentId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get the metrics of one Kafka replication.
         *
         * @param replicationId the {@code replication_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listKafkaReplicationMetrics(
                final UUID replicationId) {
            return listKafkaReplicationMetrics(
                    replicationId,
                    MonitoringListKafkaReplicationMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get the metrics of one Kafka replication.
         *
         * @param replicationId the {@code replication_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listKafkaReplicationMetrics(
                final UUID replicationId,
                final MonitoringListKafkaReplicationMetricsOptions options) {
            return listKafkaReplicationMetrics(replicationId, options, RequestOptions.none());
        }

        /**
         * Get the metrics of one Kafka replication.
         *
         * @param replicationId the {@code replication_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listKafkaReplicationMetrics(
                final UUID replicationId, final RequestOptions requestOptions) {
            return listKafkaReplicationMetrics(
                    replicationId,
                    MonitoringListKafkaReplicationMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get the metrics of one Kafka replication.
         *
         * @param replicationId the {@code replication_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listKafkaReplicationMetrics(
                final UUID replicationId,
                final MonitoringListKafkaReplicationMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListKafkaReplicationMetrics(replicationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get metrics for an AI agent — the routing pod and every capability it dispatches to.
         *
         * <p>Covers the agent and each of its capabilities; every series is named after one of
         * them.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param agentId the {@code agent_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listAiAgentMetrics(
                final UUID organizationId, final UUID agentId) {
            return listAiAgentMetrics(
                    organizationId,
                    agentId,
                    MonitoringListAiAgentMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get metrics for an AI agent — the routing pod and every capability it dispatches to.
         *
         * <p>Covers the agent and each of its capabilities; every series is named after one of
         * them.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param agentId the {@code agent_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listAiAgentMetrics(
                final UUID organizationId,
                final UUID agentId,
                final MonitoringListAiAgentMetricsOptions options) {
            return listAiAgentMetrics(organizationId, agentId, options, RequestOptions.none());
        }

        /**
         * Get metrics for an AI agent — the routing pod and every capability it dispatches to.
         *
         * <p>Covers the agent and each of its capabilities; every series is named after one of
         * them.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param agentId the {@code agent_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listAiAgentMetrics(
                final UUID organizationId,
                final UUID agentId,
                final RequestOptions requestOptions) {
            return listAiAgentMetrics(
                    organizationId,
                    agentId,
                    MonitoringListAiAgentMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get metrics for an AI agent — the routing pod and every capability it dispatches to.
         *
         * <p>Covers the agent and each of its capabilities; every series is named after one of
         * them.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param agentId the {@code agent_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listAiAgentMetrics(
                final UUID organizationId,
                final UUID agentId,
                final MonitoringListAiAgentMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListAiAgentMetrics(organizationId, agentId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get historical logs for an Airflow environment's component pods
         * (api-server/scheduler/dag-processor/triggerer/db-migrate).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listAirflowLogs(
                final UUID organizationId, final UUID instanceId) {
            return listAirflowLogs(
                    organizationId,
                    instanceId,
                    MonitoringListAirflowLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical logs for an Airflow environment's component pods
         * (api-server/scheduler/dag-processor/triggerer/db-migrate).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listAirflowLogs(
                final UUID organizationId,
                final UUID instanceId,
                final MonitoringListAirflowLogsOptions options) {
            return listAirflowLogs(organizationId, instanceId, options, RequestOptions.none());
        }

        /**
         * Get historical logs for an Airflow environment's component pods
         * (api-server/scheduler/dag-processor/triggerer/db-migrate).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listAirflowLogs(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return listAirflowLogs(
                    organizationId,
                    instanceId,
                    MonitoringListAirflowLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical logs for an Airflow environment's component pods
         * (api-server/scheduler/dag-processor/triggerer/db-migrate).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listAirflowLogs(
                final UUID organizationId,
                final UUID instanceId,
                final MonitoringListAirflowLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListAirflowLogs(organizationId, instanceId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get org-level logs across all of the organization's namespaces.
         *
         * <p>For organization editors and admins only. Viewers read the logs of each resource
         * instead.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId) {
            return listLogs(
                    organizationId, MonitoringListLogsOptions.none(), RequestOptions.none());
        }

        /**
         * Get org-level logs across all of the organization's namespaces.
         *
         * <p>For organization editors and admins only. Viewers read the logs of each resource
         * instead.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId, final MonitoringListLogsOptions options) {
            return listLogs(organizationId, options, RequestOptions.none());
        }

        /**
         * Get org-level logs across all of the organization's namespaces.
         *
         * <p>For organization editors and admins only. Viewers read the logs of each resource
         * instead.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listLogs(organizationId, MonitoringListLogsOptions.none(), requestOptions);
        }

        /**
         * Get org-level logs across all of the organization's namespaces.
         *
         * <p>For organization editors and admins only. Viewers read the logs of each resource
         * instead.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final MonitoringListLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListLogs(organizationId, options, requestOptions).sendRawAsync();
        }

        /**
         * Get the logs of one Nextflow run: its head, its task pods (including the ones Nextflow
         * already deleted) and its cleanup Job.
         *
         * <p>A run that has not started yet answers **200 with an empty entry list**.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listNextflowRunLogs(
                final UUID organizationId, final UUID nextflowId, final UUID runId) {
            return listNextflowRunLogs(
                    organizationId,
                    nextflowId,
                    runId,
                    MonitoringListNextflowRunLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get the logs of one Nextflow run: its head, its task pods (including the ones Nextflow
         * already deleted) and its cleanup Job.
         *
         * <p>A run that has not started yet answers **200 with an empty entry list**.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listNextflowRunLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final MonitoringListNextflowRunLogsOptions options) {
            return listNextflowRunLogs(
                    organizationId, nextflowId, runId, options, RequestOptions.none());
        }

        /**
         * Get the logs of one Nextflow run: its head, its task pods (including the ones Nextflow
         * already deleted) and its cleanup Job.
         *
         * <p>A run that has not started yet answers **200 with an empty entry list**.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listNextflowRunLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return listNextflowRunLogs(
                    organizationId,
                    nextflowId,
                    runId,
                    MonitoringListNextflowRunLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get the logs of one Nextflow run: its head, its task pods (including the ones Nextflow
         * already deleted) and its cleanup Job.
         *
         * <p>A run that has not started yet answers **200 with an empty entry list**.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listNextflowRunLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final MonitoringListNextflowRunLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListNextflowRunLogs(
                            organizationId, nextflowId, runId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get org-level monitoring overview.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> retrieveOverview(
                final UUID organizationId) {
            return retrieveOverview(
                    organizationId,
                    MonitoringRetrieveOverviewOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get org-level monitoring overview.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> retrieveOverview(
                final UUID organizationId, final MonitoringRetrieveOverviewOptions options) {
            return retrieveOverview(organizationId, options, RequestOptions.none());
        }

        /**
         * Get org-level monitoring overview.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> retrieveOverview(
                final UUID organizationId, final RequestOptions requestOptions) {
            return retrieveOverview(
                    organizationId, MonitoringRetrieveOverviewOptions.none(), requestOptions);
        }

        /**
         * Get org-level monitoring overview.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> retrieveOverview(
                final UUID organizationId,
                final MonitoringRetrieveOverviewOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOverview(organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get metrics for a scheduled query.
         *
         * <p>One panel: the query's consecutive failed scheduled runs. A query without a live
         * schedule answers 200 with an empty series.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param queryId the {@code query_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listScheduledQueryMetrics(
                final UUID organizationId, final UUID queryId) {
            return listScheduledQueryMetrics(
                    organizationId,
                    queryId,
                    MonitoringListScheduledQueryMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get metrics for a scheduled query.
         *
         * <p>One panel: the query's consecutive failed scheduled runs. A query without a live
         * schedule answers 200 with an empty series.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param queryId the {@code query_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listScheduledQueryMetrics(
                final UUID organizationId,
                final UUID queryId,
                final MonitoringListScheduledQueryMetricsOptions options) {
            return listScheduledQueryMetrics(
                    organizationId, queryId, options, RequestOptions.none());
        }

        /**
         * Get metrics for a scheduled query.
         *
         * <p>One panel: the query's consecutive failed scheduled runs. A query without a live
         * schedule answers 200 with an empty series.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param queryId the {@code query_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listScheduledQueryMetrics(
                final UUID organizationId,
                final UUID queryId,
                final RequestOptions requestOptions) {
            return listScheduledQueryMetrics(
                    organizationId,
                    queryId,
                    MonitoringListScheduledQueryMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get metrics for a scheduled query.
         *
         * <p>One panel: the query's consecutive failed scheduled runs. A query without a live
         * schedule answers 200 with an empty series.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param queryId the {@code query_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listScheduledQueryMetrics(
                final UUID organizationId,
                final UUID queryId,
                final MonitoringListScheduledQueryMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListScheduledQueryMetrics(
                            organizationId, queryId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
