// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ContainerAppVolumesResponse;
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
 * The {@code monitoring.container_apps} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class MonitoringContainerApps {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final MonitoringContainerAppsCustomMetrics customMetrics;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public MonitoringContainerApps(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.customMetrics = new MonitoringContainerAppsCustomMetrics(client);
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
     * The {@code custom_metrics} operations.
     *
     * @return the operations
     */
    public MonitoringContainerAppsCustomMetrics customMetrics() {
        return customMetrics;
    }

    /**
     * Get historical logs for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body
     */
    public ResourceLogsResponse listLogs(final UUID organizationId, final UUID appId) {
        return listLogs(
                organizationId,
                appId,
                MonitoringContainerAppsListLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical logs for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceLogsResponse listLogs(
            final UUID organizationId,
            final UUID appId,
            final MonitoringContainerAppsListLogsOptions options) {
        return listLogs(organizationId, appId, options, RequestOptions.none());
    }

    /**
     * Get historical logs for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listLogs(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return listLogs(
                organizationId,
                appId,
                MonitoringContainerAppsListLogsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical logs for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listLogs(
            final UUID organizationId,
            final UUID appId,
            final MonitoringContainerAppsListLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListLogs(organizationId, appId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ResourceLogsResponse> exchangeListLogs(
            final UUID organizationId,
            final UUID appId,
            final MonitoringContainerAppsListLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(appId, "app_id");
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
                        .addPathSegments("monitoring/container-apps")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "app_id",
                                        Utils.encodePathParam("app_id", appId, "simple", false)))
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
     * Get metrics for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body
     */
    public ResourceMetricsResponse listMetrics(final UUID organizationId, final UUID appId) {
        return listMetrics(
                organizationId,
                appId,
                MonitoringContainerAppsListMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get metrics for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceMetricsResponse listMetrics(
            final UUID organizationId,
            final UUID appId,
            final MonitoringContainerAppsListMetricsOptions options) {
        return listMetrics(organizationId, appId, options, RequestOptions.none());
    }

    /**
     * Get metrics for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listMetrics(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return listMetrics(
                organizationId,
                appId,
                MonitoringContainerAppsListMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get metrics for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listMetrics(
            final UUID organizationId,
            final UUID appId,
            final MonitoringContainerAppsListMetricsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListMetrics(organizationId, appId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ResourceMetricsResponse> exchangeListMetrics(
            final UUID organizationId,
            final UUID appId,
            final MonitoringContainerAppsListMetricsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(appId, "app_id");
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
                        .addPathSegments("monitoring/container-apps")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "app_id",
                                        Utils.encodePathParam("app_id", appId, "simple", false)))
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

    /**
     * Current fill of each persistent volume of a container app, from the kubelet's volume stats —
     * the "how full is my disk" figure the Environment tab shows beside every <code>
     * spec.persistence</code> entry.
     *
     * <p>Claims are addressed by their exact name (<code>&lt;app&gt;-&lt;volume&gt;</code>, the
     * operator's naming, shared through <code>hf_lib_domain_caas::persistence</code>) rather than
     * by a label join, so an app whose slug is a prefix of another's never picks up the neighbour's
     * volume. A volume without a recent sample — the kubelet only reports a claim while a pod has
     * it mounted, so a stopped app goes quiet — comes back with <code>null</code> figures; a
     * metrics-store failure is a 5xx, never a row of nulls.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body
     */
    public ContainerAppVolumesResponse listVolumes(final UUID organizationId, final UUID appId) {
        return listVolumes(organizationId, appId, RequestOptions.none());
    }

    /**
     * Current fill of each persistent volume of a container app, from the kubelet's volume stats —
     * the "how full is my disk" figure the Environment tab shows beside every <code>
     * spec.persistence</code> entry.
     *
     * <p>Claims are addressed by their exact name (<code>&lt;app&gt;-&lt;volume&gt;</code>, the
     * operator's naming, shared through <code>hf_lib_domain_caas::persistence</code>) rather than
     * by a label join, so an app whose slug is a prefix of another's never picks up the neighbour's
     * volume. A volume without a recent sample — the kubelet only reports a claim while a pod has
     * it mounted, so a stopped app goes quiet — comes back with <code>null</code> figures; a
     * metrics-store failure is a 5xx, never a row of nulls.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ContainerAppVolumesResponse listVolumes(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return exchangeListVolumes(organizationId, appId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ContainerAppVolumesResponse> exchangeListVolumes(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(appId, "app_id");
        HttpUrl url =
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
                        .addPathSegments("monitoring/container-apps")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "app_id",
                                        Utils.encodePathParam("app_id", appId, "simple", false)))
                        .addPathSegments("volumes")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ContainerAppVolumesResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code custom_metrics} operations.
         *
         * @return the operations
         */
        public MonitoringContainerAppsCustomMetrics.WithRawResponse customMetrics() {
            return MonitoringContainerApps.this.customMetrics.withRawResponse();
        }

        /**
         * Get historical logs for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID organizationId, final UUID appId) {
            return listLogs(
                    organizationId,
                    appId,
                    MonitoringContainerAppsListLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical logs for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID organizationId,
                final UUID appId,
                final MonitoringContainerAppsListLogsOptions options) {
            return listLogs(organizationId, appId, options, RequestOptions.none());
        }

        /**
         * Get historical logs for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return listLogs(
                    organizationId,
                    appId,
                    MonitoringContainerAppsListLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical logs for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID organizationId,
                final UUID appId,
                final MonitoringContainerAppsListLogsOptions options,
                final RequestOptions requestOptions) {
            return MonitoringContainerApps.this
                    .exchangeListLogs(organizationId, appId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get metrics for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listMetrics(
                final UUID organizationId, final UUID appId) {
            return listMetrics(
                    organizationId,
                    appId,
                    MonitoringContainerAppsListMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get metrics for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listMetrics(
                final UUID organizationId,
                final UUID appId,
                final MonitoringContainerAppsListMetricsOptions options) {
            return listMetrics(organizationId, appId, options, RequestOptions.none());
        }

        /**
         * Get metrics for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listMetrics(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return listMetrics(
                    organizationId,
                    appId,
                    MonitoringContainerAppsListMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get metrics for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listMetrics(
                final UUID organizationId,
                final UUID appId,
                final MonitoringContainerAppsListMetricsOptions options,
                final RequestOptions requestOptions) {
            return MonitoringContainerApps.this
                    .exchangeListMetrics(organizationId, appId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Current fill of each persistent volume of a container app, from the kubelet's volume
         * stats — the "how full is my disk" figure the Environment tab shows beside every <code>
         * spec.persistence</code> entry.
         *
         * <p>Claims are addressed by their exact name (<code>&lt;app&gt;-&lt;volume&gt;</code>, the
         * operator's naming, shared through <code>hf_lib_domain_caas::persistence</code>) rather
         * than by a label join, so an app whose slug is a prefix of another's never picks up the
         * neighbour's volume. A volume without a recent sample — the kubelet only reports a claim
         * while a pod has it mounted, so a stopped app goes quiet — comes back with <code>null
         * </code> figures; a metrics-store failure is a 5xx, never a row of nulls.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ContainerAppVolumesResponse> listVolumes(
                final UUID organizationId, final UUID appId) {
            return listVolumes(organizationId, appId, RequestOptions.none());
        }

        /**
         * Current fill of each persistent volume of a container app, from the kubelet's volume
         * stats — the "how full is my disk" figure the Environment tab shows beside every <code>
         * spec.persistence</code> entry.
         *
         * <p>Claims are addressed by their exact name (<code>&lt;app&gt;-&lt;volume&gt;</code>, the
         * operator's naming, shared through <code>hf_lib_domain_caas::persistence</code>) rather
         * than by a label join, so an app whose slug is a prefix of another's never picks up the
         * neighbour's volume. A volume without a recent sample — the kubelet only reports a claim
         * while a pod has it mounted, so a stopped app goes quiet — comes back with <code>null
         * </code> figures; a metrics-store failure is a 5xx, never a row of nulls.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ContainerAppVolumesResponse> listVolumes(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return MonitoringContainerApps.this
                    .exchangeListVolumes(organizationId, appId, requestOptions)
                    .sendRaw();
        }
    }
}
