// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AirflowCrdSpecResponse;
import cloud.hyperfluid.models.AirflowPodResponse;
import cloud.hyperfluid.models.AirflowResponse;
import cloud.hyperfluid.models.CreateAirflowCrdRequestBody;
import cloud.hyperfluid.models.PatchAirflowCrdRequestBody;
import cloud.hyperfluid.streaming.EventStream;
import cloud.hyperfluid.streaming.SseEvent;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code airflows} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Airflows {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Airflows(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body
     */
    public AirflowResponse retrieve(final UUID organizationId, final UUID instanceId) {
        return retrieve(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AirflowResponse retrieve(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, instanceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AirflowResponse> exchangeRetrieve(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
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
                        .addPathSegments("airflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(AirflowResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body
     */
    public AirflowCrdSpecResponse retrieveCrd(final UUID organizationId, final UUID instanceId) {
        return retrieveCrd(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AirflowCrdSpecResponse retrieveCrd(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return exchangeRetrieveCrd(organizationId, instanceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AirflowCrdSpecResponse> exchangeRetrieveCrd(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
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
                        .addPathSegments("airflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(AirflowCrdSpecResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     */
    public void deleteCrd(final UUID organizationId, final UUID instanceId) {
        deleteCrd(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteCrd(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        exchangeDeleteCrd(organizationId, instanceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteCrd(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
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
                        .addPathSegments("airflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param patchAirflowCrdRequestBody the request body
     */
    public void updateCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchAirflowCrdRequestBody patchAirflowCrdRequestBody) {
        updateCrd(organizationId, instanceId, patchAirflowCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param patchAirflowCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchAirflowCrdRequestBody patchAirflowCrdRequestBody,
            final RequestOptions requestOptions) {
        exchangeUpdateCrd(organizationId, instanceId, patchAirflowCrdRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchAirflowCrdRequestBody patchAirflowCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        Objects.requireNonNull(patchAirflowCrdRequestBody, "body");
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
                        .addPathSegments("airflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("PATCH", url)
                .json(patchAirflowCrdRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body
     */
    public EventStream<SseEvent> listLogs(final UUID organizationId, final UUID instanceId) {
        return listLogs(
                organizationId, instanceId, AirflowsListLogsOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public EventStream<SseEvent> listLogs(
            final UUID organizationId,
            final UUID instanceId,
            final AirflowsListLogsOptions options) {
        return listLogs(organizationId, instanceId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EventStream<SseEvent> listLogs(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return listLogs(organizationId, instanceId, AirflowsListLogsOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EventStream<SseEvent> listLogs(
            final UUID organizationId,
            final UUID instanceId,
            final AirflowsListLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListLogs(organizationId, instanceId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<EventStream<SseEvent>> exchangeListLogs(
            final UUID organizationId,
            final UUID instanceId,
            final AirflowsListLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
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
                        .addPathSegments("airflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("logs");
        Long value1 = options.tailLines().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("tail_lines", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningEvents();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body
     */
    public List<AirflowPodResponse> listPods(final UUID organizationId, final UUID instanceId) {
        return listPods(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AirflowPodResponse> listPods(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return exchangeListPods(organizationId, instanceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<AirflowPodResponse>> exchangeListPods(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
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
                        .addPathSegments("airflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("pods")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<AirflowPodResponse>>() {});
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param podName the {@code pod_name} path parameter
     * @return the response body
     */
    public EventStream<SseEvent> listPodLogs(
            final UUID organizationId, final UUID instanceId, final String podName) {
        return listPodLogs(
                organizationId,
                instanceId,
                podName,
                AirflowsListPodLogsOptions.none(),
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
     * @return the response body
     */
    public EventStream<SseEvent> listPodLogs(
            final UUID organizationId,
            final UUID instanceId,
            final String podName,
            final AirflowsListPodLogsOptions options) {
        return listPodLogs(organizationId, instanceId, podName, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param podName the {@code pod_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EventStream<SseEvent> listPodLogs(
            final UUID organizationId,
            final UUID instanceId,
            final String podName,
            final RequestOptions requestOptions) {
        return listPodLogs(
                organizationId,
                instanceId,
                podName,
                AirflowsListPodLogsOptions.none(),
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
     * @return the response body
     */
    public EventStream<SseEvent> listPodLogs(
            final UUID organizationId,
            final UUID instanceId,
            final String podName,
            final AirflowsListPodLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListPodLogs(organizationId, instanceId, podName, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<EventStream<SseEvent>> exchangeListPodLogs(
            final UUID organizationId,
            final UUID instanceId,
            final String podName,
            final AirflowsListPodLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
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
                        .addPathSegments("airflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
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

    /**
     * {@code POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/restart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     */
    public void restart(final UUID organizationId, final UUID instanceId) {
        restart(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/restart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void restart(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        exchangeRestart(organizationId, instanceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeRestart(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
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
                        .addPathSegments("airflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("restart")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<AirflowResponse> list(final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AirflowResponse> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<AirflowResponse>> exchangeList(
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("airflows")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<AirflowResponse>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createAirflowCrdRequestBody the request body
     * @return the response body
     */
    public AirflowResponse createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateAirflowCrdRequestBody createAirflowCrdRequestBody) {
        return createCrd(
                organizationId, harborId, createAirflowCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createAirflowCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AirflowResponse createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateAirflowCrdRequestBody createAirflowCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateCrd(
                        organizationId, harborId, createAirflowCrdRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AirflowResponse> exchangeCreateCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateAirflowCrdRequestBody createAirflowCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createAirflowCrdRequestBody, "body");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("airflows/crd")
                        .build();
        return client.call("POST", url)
                .json(createAirflowCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(AirflowResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AirflowResponse> retrieve(
                final UUID organizationId, final UUID instanceId) {
            return retrieve(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AirflowResponse> retrieve(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return Airflows.this
                    .exchangeRetrieve(organizationId, instanceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AirflowCrdSpecResponse> retrieveCrd(
                final UUID organizationId, final UUID instanceId) {
            return retrieveCrd(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AirflowCrdSpecResponse> retrieveCrd(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return Airflows.this
                    .exchangeRetrieveCrd(organizationId, instanceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(final UUID organizationId, final UUID instanceId) {
            return deleteCrd(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return Airflows.this
                    .exchangeDeleteCrd(organizationId, instanceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param patchAirflowCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateCrd(
                final UUID organizationId,
                final UUID instanceId,
                final PatchAirflowCrdRequestBody patchAirflowCrdRequestBody) {
            return updateCrd(
                    organizationId, instanceId, patchAirflowCrdRequestBody, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param patchAirflowCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateCrd(
                final UUID organizationId,
                final UUID instanceId,
                final PatchAirflowCrdRequestBody patchAirflowCrdRequestBody,
                final RequestOptions requestOptions) {
            return Airflows.this
                    .exchangeUpdateCrd(
                            organizationId, instanceId, patchAirflowCrdRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listLogs(
                final UUID organizationId, final UUID instanceId) {
            return listLogs(
                    organizationId,
                    instanceId,
                    AirflowsListLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listLogs(
                final UUID organizationId,
                final UUID instanceId,
                final AirflowsListLogsOptions options) {
            return listLogs(organizationId, instanceId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listLogs(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return listLogs(
                    organizationId, instanceId, AirflowsListLogsOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listLogs(
                final UUID organizationId,
                final UUID instanceId,
                final AirflowsListLogsOptions options,
                final RequestOptions requestOptions) {
            return Airflows.this
                    .exchangeListLogs(organizationId, instanceId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<AirflowPodResponse>> listPods(
                final UUID organizationId, final UUID instanceId) {
            return listPods(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AirflowPodResponse>> listPods(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return Airflows.this
                    .exchangeListPods(organizationId, instanceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param podName the {@code pod_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listPodLogs(
                final UUID organizationId, final UUID instanceId, final String podName) {
            return listPodLogs(
                    organizationId,
                    instanceId,
                    podName,
                    AirflowsListPodLogsOptions.none(),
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
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listPodLogs(
                final UUID organizationId,
                final UUID instanceId,
                final String podName,
                final AirflowsListPodLogsOptions options) {
            return listPodLogs(organizationId, instanceId, podName, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param podName the {@code pod_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listPodLogs(
                final UUID organizationId,
                final UUID instanceId,
                final String podName,
                final RequestOptions requestOptions) {
            return listPodLogs(
                    organizationId,
                    instanceId,
                    podName,
                    AirflowsListPodLogsOptions.none(),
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
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listPodLogs(
                final UUID organizationId,
                final UUID instanceId,
                final String podName,
                final AirflowsListPodLogsOptions options,
                final RequestOptions requestOptions) {
            return Airflows.this
                    .exchangeListPodLogs(
                            organizationId, instanceId, podName, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/restart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> restart(final UUID organizationId, final UUID instanceId) {
            return restart(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/restart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> restart(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return Airflows.this
                    .exchangeRestart(organizationId, instanceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<AirflowResponse>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AirflowResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return Airflows.this.exchangeList(organizationId, harborId, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createAirflowCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<AirflowResponse> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateAirflowCrdRequestBody createAirflowCrdRequestBody) {
            return createCrd(
                    organizationId, harborId, createAirflowCrdRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createAirflowCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AirflowResponse> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateAirflowCrdRequestBody createAirflowCrdRequestBody,
                final RequestOptions requestOptions) {
            return Airflows.this
                    .exchangeCreateCrd(
                            organizationId, harborId, createAirflowCrdRequestBody, requestOptions)
                    .sendRaw();
        }
    }
}
