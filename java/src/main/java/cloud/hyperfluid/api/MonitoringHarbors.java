// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ContainerAppsUsageResponse;
import cloud.hyperfluid.models.MetricsRange;
import cloud.hyperfluid.models.VirtualMachinesUsageResponse;
import cloud.hyperfluid.models.VolumesUsageResponse;

import okhttp3.HttpUrl;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code monitoring.harbors} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class MonitoringHarbors {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final MonitoringHarborsGithubRunners githubRunners;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public MonitoringHarbors(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.githubRunners = new MonitoringHarborsGithubRunners(client);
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
    public MonitoringHarborsGithubRunners githubRunners() {
        return githubRunners;
    }

    /**
     * Resource usage of every container app of an environment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public ContainerAppsUsageResponse retrieveContainerAppsUsage(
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
     * @return the response body
     */
    public ContainerAppsUsageResponse retrieveContainerAppsUsage(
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
     * @return the response body
     */
    public ContainerAppsUsageResponse retrieveContainerAppsUsage(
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
     * @return the response body
     */
    public ContainerAppsUsageResponse retrieveContainerAppsUsage(
            final UUID organizationId,
            final UUID harborId,
            final MonitoringHarborsRetrieveContainerAppsUsageOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveContainerAppsUsage(organizationId, harborId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ContainerAppsUsageResponse> exchangeRetrieveContainerAppsUsage(
            final UUID organizationId,
            final UUID harborId,
            final MonitoringHarborsRetrieveContainerAppsUsageOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("monitoring/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("container-apps/usage");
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
                .returning(ContainerAppsUsageResponse.class);
    }

    /**
     * CPU and memory of every virtual machine of an environment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public VirtualMachinesUsageResponse retrieveVirtualMachinesUsage(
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
     * @return the response body
     */
    public VirtualMachinesUsageResponse retrieveVirtualMachinesUsage(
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
     * @return the response body
     */
    public VirtualMachinesUsageResponse retrieveVirtualMachinesUsage(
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
     * @return the response body
     */
    public VirtualMachinesUsageResponse retrieveVirtualMachinesUsage(
            final UUID organizationId,
            final UUID harborId,
            final MonitoringHarborsRetrieveVirtualMachinesUsageOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveVirtualMachinesUsage(
                        organizationId, harborId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<VirtualMachinesUsageResponse>
            exchangeRetrieveVirtualMachinesUsage(
                    final UUID organizationId,
                    final UUID harborId,
                    final MonitoringHarborsRetrieveVirtualMachinesUsageOptions options,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("monitoring/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("virtual-machines/usage");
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
                .returning(VirtualMachinesUsageResponse.class);
    }

    /**
     * Current fill of every volume of an environment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public VolumesUsageResponse retrieveVolumesUsage(
            final UUID organizationId, final UUID harborId) {
        return retrieveVolumesUsage(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Current fill of every volume of an environment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public VolumesUsageResponse retrieveVolumesUsage(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeRetrieveVolumesUsage(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<VolumesUsageResponse> exchangeRetrieveVolumesUsage(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("monitoring/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("volumes/usage")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(VolumesUsageResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code github_runners} operations.
         *
         * @return the operations
         */
        public MonitoringHarborsGithubRunners.WithRawResponse githubRunners() {
            return MonitoringHarbors.this.githubRunners.withRawResponse();
        }

        /**
         * Resource usage of every container app of an environment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ContainerAppsUsageResponse> retrieveContainerAppsUsage(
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
         * @return the status, headers and body
         */
        public ApiResponse<ContainerAppsUsageResponse> retrieveContainerAppsUsage(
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
         * @return the status, headers and body
         */
        public ApiResponse<ContainerAppsUsageResponse> retrieveContainerAppsUsage(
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
         * @return the status, headers and body
         */
        public ApiResponse<ContainerAppsUsageResponse> retrieveContainerAppsUsage(
                final UUID organizationId,
                final UUID harborId,
                final MonitoringHarborsRetrieveContainerAppsUsageOptions options,
                final RequestOptions requestOptions) {
            return MonitoringHarbors.this
                    .exchangeRetrieveContainerAppsUsage(
                            organizationId, harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * CPU and memory of every virtual machine of an environment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachinesUsageResponse> retrieveVirtualMachinesUsage(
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
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachinesUsageResponse> retrieveVirtualMachinesUsage(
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
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachinesUsageResponse> retrieveVirtualMachinesUsage(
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
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachinesUsageResponse> retrieveVirtualMachinesUsage(
                final UUID organizationId,
                final UUID harborId,
                final MonitoringHarborsRetrieveVirtualMachinesUsageOptions options,
                final RequestOptions requestOptions) {
            return MonitoringHarbors.this
                    .exchangeRetrieveVirtualMachinesUsage(
                            organizationId, harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Current fill of every volume of an environment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<VolumesUsageResponse> retrieveVolumesUsage(
                final UUID organizationId, final UUID harborId) {
            return retrieveVolumesUsage(organizationId, harborId, RequestOptions.none());
        }

        /**
         * Current fill of every volume of an environment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<VolumesUsageResponse> retrieveVolumesUsage(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return MonitoringHarbors.this
                    .exchangeRetrieveVolumesUsage(organizationId, harborId, requestOptions)
                    .sendRaw();
        }
    }
}
