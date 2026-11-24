// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ContainerAppsUsageResponse;
import cloud.hyperfluid.models.VirtualMachinesUsageResponse;
import cloud.hyperfluid.models.VolumesUsageResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code monitoring.harbors} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class MonitoringHarborsAsync {
    private final MonitoringHarbors sync;
    private final WithRawResponse withRawResponse;

    private final MonitoringHarborsGithubRunnersAsync githubRunners;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public MonitoringHarborsAsync(MonitoringHarbors sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.githubRunners = new MonitoringHarborsGithubRunnersAsync(sync.githubRunners());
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
     * The {@code github_runners} operations.
     *
     * @return the operations
     */
    public MonitoringHarborsGithubRunnersAsync githubRunners() {
        return githubRunners;
    }

    /**
     * Resource usage of every container app of an environment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ContainerAppsUsageResponse> retrieveContainerAppsUsage(
            final UUID organizationId, final UUID harborId) {
        return retrieveContainerAppsUsage(
                organizationId,
                harborId,
                MonitoringHarborsRetrieveContainerAppsUsageOptions.none(),
                RequestOptions.none());
    }

    /**
     * Resource usage of every container app of an environment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ContainerAppsUsageResponse> retrieveContainerAppsUsage(
            final UUID organizationId,
            final UUID harborId,
            final MonitoringHarborsRetrieveContainerAppsUsageOptions options) {
        return retrieveContainerAppsUsage(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * Resource usage of every container app of an environment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ContainerAppsUsageResponse> retrieveContainerAppsUsage(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return retrieveContainerAppsUsage(
                organizationId,
                harborId,
                MonitoringHarborsRetrieveContainerAppsUsageOptions.none(),
                requestOptions);
    }

    /**
     * Resource usage of every container app of an environment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ContainerAppsUsageResponse> retrieveContainerAppsUsage(
            final UUID organizationId,
            final UUID harborId,
            final MonitoringHarborsRetrieveContainerAppsUsageOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveContainerAppsUsage(
                        organizationId, harborId, options, requestOptions)
                .sendAsync();
    }

    /**
     * CPU and memory of every virtual machine of an environment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachinesUsageResponse> retrieveVirtualMachinesUsage(
            final UUID organizationId, final UUID harborId) {
        return retrieveVirtualMachinesUsage(
                organizationId,
                harborId,
                MonitoringHarborsRetrieveVirtualMachinesUsageOptions.none(),
                RequestOptions.none());
    }

    /**
     * CPU and memory of every virtual machine of an environment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachinesUsageResponse> retrieveVirtualMachinesUsage(
            final UUID organizationId,
            final UUID harborId,
            final MonitoringHarborsRetrieveVirtualMachinesUsageOptions options) {
        return retrieveVirtualMachinesUsage(
                organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * CPU and memory of every virtual machine of an environment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachinesUsageResponse> retrieveVirtualMachinesUsage(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return retrieveVirtualMachinesUsage(
                organizationId,
                harborId,
                MonitoringHarborsRetrieveVirtualMachinesUsageOptions.none(),
                requestOptions);
    }

    /**
     * CPU and memory of every virtual machine of an environment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachinesUsageResponse> retrieveVirtualMachinesUsage(
            final UUID organizationId,
            final UUID harborId,
            final MonitoringHarborsRetrieveVirtualMachinesUsageOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveVirtualMachinesUsage(
                        organizationId, harborId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Current fill of every volume of an environment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<VolumesUsageResponse> retrieveVolumesUsage(
            final UUID organizationId, final UUID harborId) {
        return retrieveVolumesUsage(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Current fill of every volume of an environment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VolumesUsageResponse> retrieveVolumesUsage(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveVolumesUsage(organizationId, harborId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code github_runners} operations.
         *
         * @return the operations
         */
        public MonitoringHarborsGithubRunnersAsync.WithRawResponse githubRunners() {
            return MonitoringHarborsAsync.this.githubRunners.withRawResponse();
        }

        /**
         * Resource usage of every container app of an environment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContainerAppsUsageResponse>>
                retrieveContainerAppsUsage(final UUID organizationId, final UUID harborId) {
            return retrieveContainerAppsUsage(
                    organizationId,
                    harborId,
                    MonitoringHarborsRetrieveContainerAppsUsageOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Resource usage of every container app of an environment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContainerAppsUsageResponse>>
                retrieveContainerAppsUsage(
                        final UUID organizationId,
                        final UUID harborId,
                        final MonitoringHarborsRetrieveContainerAppsUsageOptions options) {
            return retrieveContainerAppsUsage(
                    organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * Resource usage of every container app of an environment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContainerAppsUsageResponse>>
                retrieveContainerAppsUsage(
                        final UUID organizationId,
                        final UUID harborId,
                        final RequestOptions requestOptions) {
            return retrieveContainerAppsUsage(
                    organizationId,
                    harborId,
                    MonitoringHarborsRetrieveContainerAppsUsageOptions.none(),
                    requestOptions);
        }

        /**
         * Resource usage of every container app of an environment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContainerAppsUsageResponse>>
                retrieveContainerAppsUsage(
                        final UUID organizationId,
                        final UUID harborId,
                        final MonitoringHarborsRetrieveContainerAppsUsageOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveContainerAppsUsage(
                            organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * CPU and memory of every virtual machine of an environment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachinesUsageResponse>>
                retrieveVirtualMachinesUsage(final UUID organizationId, final UUID harborId) {
            return retrieveVirtualMachinesUsage(
                    organizationId,
                    harborId,
                    MonitoringHarborsRetrieveVirtualMachinesUsageOptions.none(),
                    RequestOptions.none());
        }

        /**
         * CPU and memory of every virtual machine of an environment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachinesUsageResponse>>
                retrieveVirtualMachinesUsage(
                        final UUID organizationId,
                        final UUID harborId,
                        final MonitoringHarborsRetrieveVirtualMachinesUsageOptions options) {
            return retrieveVirtualMachinesUsage(
                    organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * CPU and memory of every virtual machine of an environment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachinesUsageResponse>>
                retrieveVirtualMachinesUsage(
                        final UUID organizationId,
                        final UUID harborId,
                        final RequestOptions requestOptions) {
            return retrieveVirtualMachinesUsage(
                    organizationId,
                    harborId,
                    MonitoringHarborsRetrieveVirtualMachinesUsageOptions.none(),
                    requestOptions);
        }

        /**
         * CPU and memory of every virtual machine of an environment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachinesUsageResponse>>
                retrieveVirtualMachinesUsage(
                        final UUID organizationId,
                        final UUID harborId,
                        final MonitoringHarborsRetrieveVirtualMachinesUsageOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveVirtualMachinesUsage(
                            organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Current fill of every volume of an environment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VolumesUsageResponse>> retrieveVolumesUsage(
                final UUID organizationId, final UUID harborId) {
            return retrieveVolumesUsage(organizationId, harborId, RequestOptions.none());
        }

        /**
         * Current fill of every volume of an environment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VolumesUsageResponse>> retrieveVolumesUsage(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveVolumesUsage(organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }
    }
}
