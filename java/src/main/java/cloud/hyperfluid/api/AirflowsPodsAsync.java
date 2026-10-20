// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AirflowPodResponse;
import cloud.hyperfluid.streaming.EventStream;
import cloud.hyperfluid.streaming.SseEvent;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code airflows.pods} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AirflowsPodsAsync {
    private final AirflowsPods sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AirflowsPodsAsync(AirflowsPods sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();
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
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<AirflowPodResponse>> list(
            final UUID organizationId, final UUID instanceId) {
        return list(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<AirflowPodResponse>> list(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, instanceId, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param podName the {@code pod_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listLogs(
            final UUID organizationId, final UUID instanceId, final String podName) {
        return listLogs(
                organizationId,
                instanceId,
                podName,
                AirflowsPodsListLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param podName the {@code pod_name} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listLogs(
            final UUID organizationId,
            final UUID instanceId,
            final String podName,
            final AirflowsPodsListLogsOptions options) {
        return listLogs(organizationId, instanceId, podName, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param podName the {@code pod_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listLogs(
            final UUID organizationId,
            final UUID instanceId,
            final String podName,
            final RequestOptions requestOptions) {
        return listLogs(
                organizationId,
                instanceId,
                podName,
                AirflowsPodsListLogsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param podName the {@code pod_name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listLogs(
            final UUID organizationId,
            final UUID instanceId,
            final String podName,
            final AirflowsPodsListLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListLogs(organizationId, instanceId, podName, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AirflowPodResponse>>> list(
                final UUID organizationId, final UUID instanceId) {
            return list(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AirflowPodResponse>>> list(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, instanceId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param podName the {@code pod_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listLogs(
                final UUID organizationId, final UUID instanceId, final String podName) {
            return listLogs(
                    organizationId,
                    instanceId,
                    podName,
                    AirflowsPodsListLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param podName the {@code pod_name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listLogs(
                final UUID organizationId,
                final UUID instanceId,
                final String podName,
                final AirflowsPodsListLogsOptions options) {
            return listLogs(organizationId, instanceId, podName, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param podName the {@code pod_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listLogs(
                final UUID organizationId,
                final UUID instanceId,
                final String podName,
                final RequestOptions requestOptions) {
            return listLogs(
                    organizationId,
                    instanceId,
                    podName,
                    AirflowsPodsListLogsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param podName the {@code pod_name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listLogs(
                final UUID organizationId,
                final UUID instanceId,
                final String podName,
                final AirflowsPodsListLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListLogs(
                            organizationId, instanceId, podName, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
