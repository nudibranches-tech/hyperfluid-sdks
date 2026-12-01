// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.LogLevel;
import cloud.hyperfluid.models.LogStream;
import cloud.hyperfluid.models.LogsInclude;
import cloud.hyperfluid.models.MetricsRange;
import cloud.hyperfluid.models.ResourceLogsResponse;
import cloud.hyperfluid.models.ResourceMetricsResponse;
import cloud.hyperfluid.models.SearchMode;

import okhttp3.HttpUrl;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code monitoring.compute_docks} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class MonitoringComputeDocks {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public MonitoringComputeDocks(HyperfluidHttpClient client) {
        this.client = client;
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
     * Get historical logs for a Compute Dock (all its pods in the org namespace).
     *
     * <p>Ownership check is copied verbatim from the metrics twin; scoping filters by the harbor's
     * workload namespace and the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param computeDockId the {@code compute_dock_id} path parameter
     * @return the response body
     */
    public ResourceLogsResponse listLogs(final UUID organizationId, final UUID computeDockId) {
        return listLogs(
                organizationId,
                computeDockId,
                MonitoringComputeDocksListLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical logs for a Compute Dock (all its pods in the org namespace).
     *
     * <p>Ownership check is copied verbatim from the metrics twin; scoping filters by the harbor's
     * workload namespace and the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param computeDockId the {@code compute_dock_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceLogsResponse listLogs(
            final UUID organizationId,
            final UUID computeDockId,
            final MonitoringComputeDocksListLogsOptions options) {
        return listLogs(organizationId, computeDockId, options, RequestOptions.none());
    }

    /**
     * Get historical logs for a Compute Dock (all its pods in the org namespace).
     *
     * <p>Ownership check is copied verbatim from the metrics twin; scoping filters by the harbor's
     * workload namespace and the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param computeDockId the {@code compute_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listLogs(
            final UUID organizationId,
            final UUID computeDockId,
            final RequestOptions requestOptions) {
        return listLogs(
                organizationId,
                computeDockId,
                MonitoringComputeDocksListLogsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical logs for a Compute Dock (all its pods in the org namespace).
     *
     * <p>Ownership check is copied verbatim from the metrics twin; scoping filters by the harbor's
     * workload namespace and the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param computeDockId the {@code compute_dock_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listLogs(
            final UUID organizationId,
            final UUID computeDockId,
            final MonitoringComputeDocksListLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListLogs(organizationId, computeDockId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ResourceLogsResponse> exchangeListLogs(
            final UUID organizationId,
            final UUID computeDockId,
            final MonitoringComputeDocksListLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(computeDockId, "compute_dock_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("monitoring/compute-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "compute_dock_id",
                                        Utils.encodePathParam(
                                                "compute_dock_id", computeDockId, "simple", false)))
                        .addPathSegments("logs");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        String value2 = options.search().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("search", value2);
        }
        SearchMode value3 = options.searchMode().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("search_mode", Utils.serializeQueryParam(value3));
        }
        String value4 = options.pod().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("pod", value4);
        }
        String value5 = options.container().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("container", value5);
        }
        LogStream value6 = options.stream().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("stream", Utils.serializeQueryParam(value6));
        }
        LogLevel value7 = options.level().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("level", Utils.serializeQueryParam(value7));
        }
        Long value8 = options.start().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("start", Utils.serializeQueryParam(value8));
        }
        Long value9 = options.end().orElse(null);
        if (value9 != null) {
            url.addQueryParameter("end", Utils.serializeQueryParam(value9));
        }
        Integer value10 = options.limit().orElse(null);
        if (value10 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value10));
        }
        LogsInclude value11 = options.include().orElse(null);
        if (value11 != null) {
            url.addQueryParameter("include", Utils.serializeQueryParam(value11));
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "401",
                        "403",
                        "404",
                        "503",
                        "504")
                .options(requestOptions)
                .returning(ResourceLogsResponse.class);
    }

    /**
     * Get historical resource metrics for a Compute Dock.
     *
     * <p>A dock spans many pods (login, REST API, slurmctld, worker <code>slurmd</code>), all
     * stamped with the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label; the PromQL
     * panels join series against that label in the org namespace.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param computeDockId the {@code compute_dock_id} path parameter
     * @return the response body
     */
    public ResourceMetricsResponse listMetrics(
            final UUID organizationId, final UUID computeDockId) {
        return listMetrics(
                organizationId,
                computeDockId,
                MonitoringComputeDocksListMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical resource metrics for a Compute Dock.
     *
     * <p>A dock spans many pods (login, REST API, slurmctld, worker <code>slurmd</code>), all
     * stamped with the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label; the PromQL
     * panels join series against that label in the org namespace.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param computeDockId the {@code compute_dock_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceMetricsResponse listMetrics(
            final UUID organizationId,
            final UUID computeDockId,
            final MonitoringComputeDocksListMetricsOptions options) {
        return listMetrics(organizationId, computeDockId, options, RequestOptions.none());
    }

    /**
     * Get historical resource metrics for a Compute Dock.
     *
     * <p>A dock spans many pods (login, REST API, slurmctld, worker <code>slurmd</code>), all
     * stamped with the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label; the PromQL
     * panels join series against that label in the org namespace.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param computeDockId the {@code compute_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listMetrics(
            final UUID organizationId,
            final UUID computeDockId,
            final RequestOptions requestOptions) {
        return listMetrics(
                organizationId,
                computeDockId,
                MonitoringComputeDocksListMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical resource metrics for a Compute Dock.
     *
     * <p>A dock spans many pods (login, REST API, slurmctld, worker <code>slurmd</code>), all
     * stamped with the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label; the PromQL
     * panels join series against that label in the org namespace.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param computeDockId the {@code compute_dock_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listMetrics(
            final UUID organizationId,
            final UUID computeDockId,
            final MonitoringComputeDocksListMetricsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListMetrics(organizationId, computeDockId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ResourceMetricsResponse> exchangeListMetrics(
            final UUID organizationId,
            final UUID computeDockId,
            final MonitoringComputeDocksListMetricsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(computeDockId, "compute_dock_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("monitoring/compute-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "compute_dock_id",
                                        Utils.encodePathParam(
                                                "compute_dock_id", computeDockId, "simple", false)))
                        .addPathSegments("metrics");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        OffsetDateTime value2 = options.from().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("from", Utils.serializeQueryParam(value2));
        }
        OffsetDateTime value3 = options.to().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("to", Utils.serializeQueryParam(value3));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ResourceMetricsResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get historical logs for a Compute Dock (all its pods in the org namespace).
         *
         * <p>Ownership check is copied verbatim from the metrics twin; scoping filters by the
         * harbor's workload namespace and the <code>hyperfluid.nudibranches.tech/compute-dock
         * </code> pod label.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param computeDockId the {@code compute_dock_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID organizationId, final UUID computeDockId) {
            return listLogs(
                    organizationId,
                    computeDockId,
                    MonitoringComputeDocksListLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical logs for a Compute Dock (all its pods in the org namespace).
         *
         * <p>Ownership check is copied verbatim from the metrics twin; scoping filters by the
         * harbor's workload namespace and the <code>hyperfluid.nudibranches.tech/compute-dock
         * </code> pod label.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param computeDockId the {@code compute_dock_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID organizationId,
                final UUID computeDockId,
                final MonitoringComputeDocksListLogsOptions options) {
            return listLogs(organizationId, computeDockId, options, RequestOptions.none());
        }

        /**
         * Get historical logs for a Compute Dock (all its pods in the org namespace).
         *
         * <p>Ownership check is copied verbatim from the metrics twin; scoping filters by the
         * harbor's workload namespace and the <code>hyperfluid.nudibranches.tech/compute-dock
         * </code> pod label.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param computeDockId the {@code compute_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID organizationId,
                final UUID computeDockId,
                final RequestOptions requestOptions) {
            return listLogs(
                    organizationId,
                    computeDockId,
                    MonitoringComputeDocksListLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical logs for a Compute Dock (all its pods in the org namespace).
         *
         * <p>Ownership check is copied verbatim from the metrics twin; scoping filters by the
         * harbor's workload namespace and the <code>hyperfluid.nudibranches.tech/compute-dock
         * </code> pod label.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param computeDockId the {@code compute_dock_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID organizationId,
                final UUID computeDockId,
                final MonitoringComputeDocksListLogsOptions options,
                final RequestOptions requestOptions) {
            return MonitoringComputeDocks.this
                    .exchangeListLogs(organizationId, computeDockId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get historical resource metrics for a Compute Dock.
         *
         * <p>A dock spans many pods (login, REST API, slurmctld, worker <code>slurmd</code>), all
         * stamped with the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label; the
         * PromQL panels join series against that label in the org namespace.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param computeDockId the {@code compute_dock_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listMetrics(
                final UUID organizationId, final UUID computeDockId) {
            return listMetrics(
                    organizationId,
                    computeDockId,
                    MonitoringComputeDocksListMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical resource metrics for a Compute Dock.
         *
         * <p>A dock spans many pods (login, REST API, slurmctld, worker <code>slurmd</code>), all
         * stamped with the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label; the
         * PromQL panels join series against that label in the org namespace.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param computeDockId the {@code compute_dock_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listMetrics(
                final UUID organizationId,
                final UUID computeDockId,
                final MonitoringComputeDocksListMetricsOptions options) {
            return listMetrics(organizationId, computeDockId, options, RequestOptions.none());
        }

        /**
         * Get historical resource metrics for a Compute Dock.
         *
         * <p>A dock spans many pods (login, REST API, slurmctld, worker <code>slurmd</code>), all
         * stamped with the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label; the
         * PromQL panels join series against that label in the org namespace.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param computeDockId the {@code compute_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listMetrics(
                final UUID organizationId,
                final UUID computeDockId,
                final RequestOptions requestOptions) {
            return listMetrics(
                    organizationId,
                    computeDockId,
                    MonitoringComputeDocksListMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical resource metrics for a Compute Dock.
         *
         * <p>A dock spans many pods (login, REST API, slurmctld, worker <code>slurmd</code>), all
         * stamped with the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label; the
         * PromQL panels join series against that label in the org namespace.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param computeDockId the {@code compute_dock_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listMetrics(
                final UUID organizationId,
                final UUID computeDockId,
                final MonitoringComputeDocksListMetricsOptions options,
                final RequestOptions requestOptions) {
            return MonitoringComputeDocks.this
                    .exchangeListMetrics(organizationId, computeDockId, options, requestOptions)
                    .sendRaw();
        }
    }
}
