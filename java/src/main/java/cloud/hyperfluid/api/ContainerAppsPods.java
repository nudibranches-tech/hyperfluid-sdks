// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ContainerAppPodInfo;
import cloud.hyperfluid.streaming.EventStream;
import cloud.hyperfluid.streaming.SseEvent;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code container_apps.pods} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class ContainerAppsPods {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ContainerAppsPods(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body
     */
    public List<ContainerAppPodInfo> list(final UUID organizationId, final UUID appId) {
        return list(organizationId, appId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ContainerAppPodInfo> list(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, appId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ContainerAppPodInfo>> exchangeList(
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
                        .addPathSegments("container-apps")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "app_id",
                                        Utils.encodePathParam("app_id", appId, "simple", false)))
                        .addPathSegments("pods")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<ContainerAppPodInfo>>() {});
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param podName the {@code pod_name} path parameter
     * @return the response body
     */
    public EventStream<SseEvent> listLogs(
            final UUID organizationId, final UUID appId, final String podName) {
        return listLogs(
                organizationId,
                appId,
                podName,
                ContainerAppsPodsListLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param podName the {@code pod_name} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public EventStream<SseEvent> listLogs(
            final UUID organizationId,
            final UUID appId,
            final String podName,
            final ContainerAppsPodsListLogsOptions options) {
        return listLogs(organizationId, appId, podName, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param podName the {@code pod_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EventStream<SseEvent> listLogs(
            final UUID organizationId,
            final UUID appId,
            final String podName,
            final RequestOptions requestOptions) {
        return listLogs(
                organizationId,
                appId,
                podName,
                ContainerAppsPodsListLogsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param podName the {@code pod_name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EventStream<SseEvent> listLogs(
            final UUID organizationId,
            final UUID appId,
            final String podName,
            final ContainerAppsPodsListLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListLogs(organizationId, appId, podName, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<EventStream<SseEvent>> exchangeListLogs(
            final UUID organizationId,
            final UUID appId,
            final String podName,
            final ContainerAppsPodsListLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(appId, "app_id");
        Objects.requireNonNull(podName, "pod_name");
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
                        .addPathSegments("container-apps")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "app_id",
                                        Utils.encodePathParam("app_id", appId, "simple", false)))
                        .addPathSegments("pods")
                        .addPathSegment(Utils.pathSegment("pod_name", podName))
                        .addPathSegments("logs");
        Long value1 = options.tailLines().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("tail_lines", Utils.serializeQueryParam(value1));
        }
        Boolean value2 = options.previous().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("previous", Utils.serializeQueryParam(value2));
        }
        String value3 = options.container().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("container", value3);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningEvents();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ContainerAppPodInfo>> list(
                final UUID organizationId, final UUID appId) {
            return list(organizationId, appId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ContainerAppPodInfo>> list(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return ContainerAppsPods.this
                    .exchangeList(organizationId, appId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param podName the {@code pod_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listLogs(
                final UUID organizationId, final UUID appId, final String podName) {
            return listLogs(
                    organizationId,
                    appId,
                    podName,
                    ContainerAppsPodsListLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param podName the {@code pod_name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listLogs(
                final UUID organizationId,
                final UUID appId,
                final String podName,
                final ContainerAppsPodsListLogsOptions options) {
            return listLogs(organizationId, appId, podName, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param podName the {@code pod_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listLogs(
                final UUID organizationId,
                final UUID appId,
                final String podName,
                final RequestOptions requestOptions) {
            return listLogs(
                    organizationId,
                    appId,
                    podName,
                    ContainerAppsPodsListLogsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param podName the {@code pod_name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listLogs(
                final UUID organizationId,
                final UUID appId,
                final String podName,
                final ContainerAppsPodsListLogsOptions options,
                final RequestOptions requestOptions) {
            return ContainerAppsPods.this
                    .exchangeListLogs(organizationId, appId, podName, options, requestOptions)
                    .sendRaw();
        }
    }
}
