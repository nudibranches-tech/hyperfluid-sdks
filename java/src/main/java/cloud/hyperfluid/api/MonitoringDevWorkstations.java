// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.DevWorkstationSetupReportResponse;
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
 * The {@code monitoring.dev_workstations} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class MonitoringDevWorkstations {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public MonitoringDevWorkstations(HyperfluidHttpClient client) {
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
     * Get historical logs for a dev workstation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @return the response body
     */
    public ResourceLogsResponse listLogs(final UUID organizationId, final UUID workstationId) {
        return listLogs(
                organizationId,
                workstationId,
                MonitoringDevWorkstationsListLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical logs for a dev workstation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceLogsResponse listLogs(
            final UUID organizationId,
            final UUID workstationId,
            final MonitoringDevWorkstationsListLogsOptions options) {
        return listLogs(organizationId, workstationId, options, RequestOptions.none());
    }

    /**
     * Get historical logs for a dev workstation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listLogs(
            final UUID organizationId,
            final UUID workstationId,
            final RequestOptions requestOptions) {
        return listLogs(
                organizationId,
                workstationId,
                MonitoringDevWorkstationsListLogsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical logs for a dev workstation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listLogs(
            final UUID organizationId,
            final UUID workstationId,
            final MonitoringDevWorkstationsListLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListLogs(organizationId, workstationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ResourceLogsResponse> exchangeListLogs(
            final UUID organizationId,
            final UUID workstationId,
            final MonitoringDevWorkstationsListLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(workstationId, "workstation_id");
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
                        .addPathSegments("monitoring/dev-workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "workstation_id",
                                        Utils.encodePathParam(
                                                "workstation_id", workstationId, "simple", false)))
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
     * Get historical resource metrics for a dev workstation.
     *
     * <p>Distinct from the owner-only live <code>/api/dev/workstations/{id}/metrics</code>
     * endpoint: this serves the same PromQL-backed panel set as every other monitoring resource,
     * scoped to the workstation's single pod.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @return the response body
     */
    public ResourceMetricsResponse listMetrics(
            final UUID organizationId, final UUID workstationId) {
        return listMetrics(
                organizationId,
                workstationId,
                MonitoringDevWorkstationsListMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical resource metrics for a dev workstation.
     *
     * <p>Distinct from the owner-only live <code>/api/dev/workstations/{id}/metrics</code>
     * endpoint: this serves the same PromQL-backed panel set as every other monitoring resource,
     * scoped to the workstation's single pod.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceMetricsResponse listMetrics(
            final UUID organizationId,
            final UUID workstationId,
            final MonitoringDevWorkstationsListMetricsOptions options) {
        return listMetrics(organizationId, workstationId, options, RequestOptions.none());
    }

    /**
     * Get historical resource metrics for a dev workstation.
     *
     * <p>Distinct from the owner-only live <code>/api/dev/workstations/{id}/metrics</code>
     * endpoint: this serves the same PromQL-backed panel set as every other monitoring resource,
     * scoped to the workstation's single pod.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listMetrics(
            final UUID organizationId,
            final UUID workstationId,
            final RequestOptions requestOptions) {
        return listMetrics(
                organizationId,
                workstationId,
                MonitoringDevWorkstationsListMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical resource metrics for a dev workstation.
     *
     * <p>Distinct from the owner-only live <code>/api/dev/workstations/{id}/metrics</code>
     * endpoint: this serves the same PromQL-backed panel set as every other monitoring resource,
     * scoped to the workstation's single pod.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listMetrics(
            final UUID organizationId,
            final UUID workstationId,
            final MonitoringDevWorkstationsListMetricsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListMetrics(organizationId, workstationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ResourceMetricsResponse> exchangeListMetrics(
            final UUID organizationId,
            final UUID workstationId,
            final MonitoringDevWorkstationsListMetricsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(workstationId, "workstation_id");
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
                        .addPathSegments("monitoring/dev-workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "workstation_id",
                                        Utils.encodePathParam(
                                                "workstation_id", workstationId, "simple", false)))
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
     * Report on the latest template-setup-script run of a dev workstation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @return the response body
     */
    public DevWorkstationSetupReportResponse retrieveSetupReport(
            final UUID organizationId, final UUID workstationId) {
        return retrieveSetupReport(organizationId, workstationId, RequestOptions.none());
    }

    /**
     * Report on the latest template-setup-script run of a dev workstation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DevWorkstationSetupReportResponse retrieveSetupReport(
            final UUID organizationId,
            final UUID workstationId,
            final RequestOptions requestOptions) {
        return exchangeRetrieveSetupReport(organizationId, workstationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DevWorkstationSetupReportResponse> exchangeRetrieveSetupReport(
            final UUID organizationId,
            final UUID workstationId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(workstationId, "workstation_id");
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
                        .addPathSegments("monitoring/dev-workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "workstation_id",
                                        Utils.encodePathParam(
                                                "workstation_id", workstationId, "simple", false)))
                        .addPathSegments("setup-report")
                        .build();
        return client.call("GET", url)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "401",
                        "403",
                        "404",
                        "503",
                        "504")
                .options(requestOptions)
                .returning(DevWorkstationSetupReportResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get historical logs for a dev workstation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID organizationId, final UUID workstationId) {
            return listLogs(
                    organizationId,
                    workstationId,
                    MonitoringDevWorkstationsListLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical logs for a dev workstation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID organizationId,
                final UUID workstationId,
                final MonitoringDevWorkstationsListLogsOptions options) {
            return listLogs(organizationId, workstationId, options, RequestOptions.none());
        }

        /**
         * Get historical logs for a dev workstation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID organizationId,
                final UUID workstationId,
                final RequestOptions requestOptions) {
            return listLogs(
                    organizationId,
                    workstationId,
                    MonitoringDevWorkstationsListLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical logs for a dev workstation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID organizationId,
                final UUID workstationId,
                final MonitoringDevWorkstationsListLogsOptions options,
                final RequestOptions requestOptions) {
            return MonitoringDevWorkstations.this
                    .exchangeListLogs(organizationId, workstationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get historical resource metrics for a dev workstation.
         *
         * <p>Distinct from the owner-only live <code>/api/dev/workstations/{id}/metrics</code>
         * endpoint: this serves the same PromQL-backed panel set as every other monitoring
         * resource, scoped to the workstation's single pod.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listMetrics(
                final UUID organizationId, final UUID workstationId) {
            return listMetrics(
                    organizationId,
                    workstationId,
                    MonitoringDevWorkstationsListMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical resource metrics for a dev workstation.
         *
         * <p>Distinct from the owner-only live <code>/api/dev/workstations/{id}/metrics</code>
         * endpoint: this serves the same PromQL-backed panel set as every other monitoring
         * resource, scoped to the workstation's single pod.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listMetrics(
                final UUID organizationId,
                final UUID workstationId,
                final MonitoringDevWorkstationsListMetricsOptions options) {
            return listMetrics(organizationId, workstationId, options, RequestOptions.none());
        }

        /**
         * Get historical resource metrics for a dev workstation.
         *
         * <p>Distinct from the owner-only live <code>/api/dev/workstations/{id}/metrics</code>
         * endpoint: this serves the same PromQL-backed panel set as every other monitoring
         * resource, scoped to the workstation's single pod.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listMetrics(
                final UUID organizationId,
                final UUID workstationId,
                final RequestOptions requestOptions) {
            return listMetrics(
                    organizationId,
                    workstationId,
                    MonitoringDevWorkstationsListMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical resource metrics for a dev workstation.
         *
         * <p>Distinct from the owner-only live <code>/api/dev/workstations/{id}/metrics</code>
         * endpoint: this serves the same PromQL-backed panel set as every other monitoring
         * resource, scoped to the workstation's single pod.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listMetrics(
                final UUID organizationId,
                final UUID workstationId,
                final MonitoringDevWorkstationsListMetricsOptions options,
                final RequestOptions requestOptions) {
            return MonitoringDevWorkstations.this
                    .exchangeListMetrics(organizationId, workstationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Report on the latest template-setup-script run of a dev workstation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationSetupReportResponse> retrieveSetupReport(
                final UUID organizationId, final UUID workstationId) {
            return retrieveSetupReport(organizationId, workstationId, RequestOptions.none());
        }

        /**
         * Report on the latest template-setup-script run of a dev workstation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationSetupReportResponse> retrieveSetupReport(
                final UUID organizationId,
                final UUID workstationId,
                final RequestOptions requestOptions) {
            return MonitoringDevWorkstations.this
                    .exchangeRetrieveSetupReport(organizationId, workstationId, requestOptions)
                    .sendRaw();
        }
    }
}
