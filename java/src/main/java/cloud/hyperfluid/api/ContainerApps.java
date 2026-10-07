// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ContainerAppCrdSpecResponse;
import cloud.hyperfluid.models.ContainerAppPlatformUrlResponse;
import cloud.hyperfluid.models.ContainerAppPodInfo;
import cloud.hyperfluid.models.ContainerAppResponse;
import cloud.hyperfluid.models.CreateContainerAppCrdRequestBody;
import cloud.hyperfluid.models.CustomDomainAvailabilityResponse;
import cloud.hyperfluid.models.PatchContainerAppCrdRequestBody;
import cloud.hyperfluid.models.PatchContainerAppRequestBody;
import cloud.hyperfluid.models.ResourceTierCatalogResponse;
import cloud.hyperfluid.models.TestImagePullRequestBody;
import cloud.hyperfluid.models.TestImagePullResponse;
import cloud.hyperfluid.models.TestOciLoginRequestBody;
import cloud.hyperfluid.models.TestOciLoginResponse;
import cloud.hyperfluid.streaming.EventStream;
import cloud.hyperfluid.streaming.SseEvent;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code container_apps} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class ContainerApps {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ContainerApps(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/caas/resource-tiers}.
     *
     * @return the response body
     */
    public ResourceTierCatalogResponse listCaasResourceTiers() {
        return listCaasResourceTiers(RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/caas/resource-tiers}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceTierCatalogResponse listCaasResourceTiers(final RequestOptions requestOptions) {
        return exchangeListCaasResourceTiers(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ResourceTierCatalogResponse> exchangeListCaasResourceTiers(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/caas/resource-tiers").build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(ResourceTierCatalogResponse.class);
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/container-apps/test-oci-login}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param testOciLoginRequestBody the request body
     * @return the response body
     */
    public TestOciLoginResponse testOciLogin(
            final UUID organizationId, final TestOciLoginRequestBody testOciLoginRequestBody) {
        return testOciLogin(organizationId, testOciLoginRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/container-apps/test-oci-login}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param testOciLoginRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public TestOciLoginResponse testOciLogin(
            final UUID organizationId,
            final TestOciLoginRequestBody testOciLoginRequestBody,
            final RequestOptions requestOptions) {
        return exchangeTestOciLogin(organizationId, testOciLoginRequestBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<TestOciLoginResponse> exchangeTestOciLogin(
            final UUID organizationId,
            final TestOciLoginRequestBody testOciLoginRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(testOciLoginRequestBody, "body");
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
                        .addPathSegments("container-apps/test-oci-login")
                        .build();
        return client.call("POST", url)
                .json(testOciLoginRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "500")
                .options(requestOptions)
                .returning(TestOciLoginResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body
     */
    public ContainerAppResponse retrieve(final UUID organizationId, final UUID appId) {
        return retrieve(organizationId, appId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ContainerAppResponse retrieve(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, appId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ContainerAppResponse> exchangeRetrieve(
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
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ContainerAppResponse.class);
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param patchContainerAppRequestBody the request body
     * @return the response body
     */
    public ContainerAppResponse update(
            final UUID organizationId,
            final UUID appId,
            final PatchContainerAppRequestBody patchContainerAppRequestBody) {
        return update(organizationId, appId, patchContainerAppRequestBody, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param patchContainerAppRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ContainerAppResponse update(
            final UUID organizationId,
            final UUID appId,
            final PatchContainerAppRequestBody patchContainerAppRequestBody,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, appId, patchContainerAppRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ContainerAppResponse> exchangeUpdate(
            final UUID organizationId,
            final UUID appId,
            final PatchContainerAppRequestBody patchContainerAppRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(appId, "app_id");
        Objects.requireNonNull(patchContainerAppRequestBody, "body");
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
                        .build();
        return client.call("PATCH", url)
                .json(patchContainerAppRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(ContainerAppResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body
     */
    public ContainerAppCrdSpecResponse retrieveCrd(final UUID organizationId, final UUID appId) {
        return retrieveCrd(organizationId, appId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ContainerAppCrdSpecResponse retrieveCrd(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return exchangeRetrieveCrd(organizationId, appId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ContainerAppCrdSpecResponse> exchangeRetrieveCrd(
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
                        .addPathSegments("crd")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ContainerAppCrdSpecResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     */
    public void deleteCrd(final UUID organizationId, final UUID appId) {
        deleteCrd(organizationId, appId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteCrd(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        exchangeDeleteCrd(organizationId, appId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteCrd(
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
                        .addPathSegments("crd")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param patchContainerAppCrdRequestBody the request body
     */
    public void updateCrd(
            final UUID organizationId,
            final UUID appId,
            final PatchContainerAppCrdRequestBody patchContainerAppCrdRequestBody) {
        updateCrd(organizationId, appId, patchContainerAppCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param patchContainerAppCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateCrd(
            final UUID organizationId,
            final UUID appId,
            final PatchContainerAppCrdRequestBody patchContainerAppCrdRequestBody,
            final RequestOptions requestOptions) {
        exchangeUpdateCrd(organizationId, appId, patchContainerAppCrdRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateCrd(
            final UUID organizationId,
            final UUID appId,
            final PatchContainerAppCrdRequestBody patchContainerAppCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(appId, "app_id");
        Objects.requireNonNull(patchContainerAppCrdRequestBody, "body");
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
                        .addPathSegments("crd")
                        .build();
        return client.call("PATCH", url)
                .json(patchContainerAppCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     */
    public void crdRestart(final UUID organizationId, final UUID appId) {
        crdRestart(organizationId, appId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void crdRestart(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        exchangeCrdRestart(organizationId, appId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCrdRestart(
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
                        .addPathSegments("crd/restart")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body
     */
    public EventStream<SseEvent> listLogs(final UUID organizationId, final UUID appId) {
        return listLogs(organizationId, appId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EventStream<SseEvent> listLogs(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return exchangeListLogs(organizationId, appId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<EventStream<SseEvent>> exchangeListLogs(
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
                        .addPathSegments("logs")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningEvents();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body
     */
    public List<ContainerAppPodInfo> listPods(final UUID organizationId, final UUID appId) {
        return listPods(organizationId, appId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ContainerAppPodInfo> listPods(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return exchangeListPods(organizationId, appId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ContainerAppPodInfo>> exchangeListPods(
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
    public EventStream<SseEvent> listPodLogs(
            final UUID organizationId, final UUID appId, final String podName) {
        return listPodLogs(
                organizationId,
                appId,
                podName,
                ContainerAppsListPodLogsOptions.none(),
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
    public EventStream<SseEvent> listPodLogs(
            final UUID organizationId,
            final UUID appId,
            final String podName,
            final ContainerAppsListPodLogsOptions options) {
        return listPodLogs(organizationId, appId, podName, options, RequestOptions.none());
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
    public EventStream<SseEvent> listPodLogs(
            final UUID organizationId,
            final UUID appId,
            final String podName,
            final RequestOptions requestOptions) {
        return listPodLogs(
                organizationId,
                appId,
                podName,
                ContainerAppsListPodLogsOptions.none(),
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
    public EventStream<SseEvent> listPodLogs(
            final UUID organizationId,
            final UUID appId,
            final String podName,
            final ContainerAppsListPodLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListPodLogs(organizationId, appId, podName, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<EventStream<SseEvent>> exchangeListPodLogs(
            final UUID organizationId,
            final UUID appId,
            final String podName,
            final ContainerAppsListPodLogsOptions options,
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
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningEvents();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/custom-domains/availability}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param fqdn the {@code fqdn} required parameter
     * @return the response body
     */
    public CustomDomainAvailabilityResponse checkCustomDomainAvailability(
            final UUID organizationId, final String fqdn) {
        return checkCustomDomainAvailability(
                organizationId,
                fqdn,
                ContainerAppsCheckCustomDomainAvailabilityOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/custom-domains/availability}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param fqdn the {@code fqdn} required parameter
     * @param options the optional parameters
     * @return the response body
     */
    public CustomDomainAvailabilityResponse checkCustomDomainAvailability(
            final UUID organizationId,
            final String fqdn,
            final ContainerAppsCheckCustomDomainAvailabilityOptions options) {
        return checkCustomDomainAvailability(organizationId, fqdn, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/custom-domains/availability}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param fqdn the {@code fqdn} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomDomainAvailabilityResponse checkCustomDomainAvailability(
            final UUID organizationId, final String fqdn, final RequestOptions requestOptions) {
        return checkCustomDomainAvailability(
                organizationId,
                fqdn,
                ContainerAppsCheckCustomDomainAvailabilityOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/custom-domains/availability}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param fqdn the {@code fqdn} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomDomainAvailabilityResponse checkCustomDomainAvailability(
            final UUID organizationId,
            final String fqdn,
            final ContainerAppsCheckCustomDomainAvailabilityOptions options,
            final RequestOptions requestOptions) {
        return exchangeCheckCustomDomainAvailability(organizationId, fqdn, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CustomDomainAvailabilityResponse>
            exchangeCheckCustomDomainAvailability(
                    final UUID organizationId,
                    final String fqdn,
                    final ContainerAppsCheckCustomDomainAvailabilityOptions options,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(fqdn, "fqdn");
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
                        .addPathSegments("custom-domains/availability");
        url.addQueryParameter("fqdn", fqdn);
        UUID value2 = options.appId().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("app_id", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "500")
                .options(requestOptions)
                .returning(CustomDomainAvailabilityResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<ContainerAppResponse> list(final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ContainerAppResponse> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ContainerAppResponse>> exchangeList(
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
                        .addPathSegments("container-apps")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<ContainerAppResponse>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createContainerAppCrdRequestBody the request body
     */
    public void createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateContainerAppCrdRequestBody createContainerAppCrdRequestBody) {
        createCrd(
                organizationId, harborId, createContainerAppCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createContainerAppCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateContainerAppCrdRequestBody createContainerAppCrdRequestBody,
            final RequestOptions requestOptions) {
        exchangeCreateCrd(
                        organizationId, harborId, createContainerAppCrdRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCreateCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateContainerAppCrdRequestBody createContainerAppCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createContainerAppCrdRequestBody, "body");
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
                        .addPathSegments("container-apps/crd")
                        .build();
        return client.call("POST", url)
                .json(createContainerAppCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/platform-url}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} required parameter
     * @return the response body
     */
    public ContainerAppPlatformUrlResponse retrievePlatformUrl(
            final UUID organizationId, final UUID harborId, final String name) {
        return retrievePlatformUrl(organizationId, harborId, name, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/platform-url}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ContainerAppPlatformUrlResponse retrievePlatformUrl(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        return exchangeRetrievePlatformUrl(organizationId, harborId, name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ContainerAppPlatformUrlResponse> exchangeRetrievePlatformUrl(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(name, "name");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("container-apps/platform-url");
        url.addQueryParameter("name", name);
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(ContainerAppPlatformUrlResponse.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/test-image-pull}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param testImagePullRequestBody the request body
     * @return the response body
     */
    public TestImagePullResponse testImagePull(
            final UUID organizationId,
            final UUID harborId,
            final TestImagePullRequestBody testImagePullRequestBody) {
        return testImagePull(
                organizationId, harborId, testImagePullRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/test-image-pull}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param testImagePullRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public TestImagePullResponse testImagePull(
            final UUID organizationId,
            final UUID harborId,
            final TestImagePullRequestBody testImagePullRequestBody,
            final RequestOptions requestOptions) {
        return exchangeTestImagePull(
                        organizationId, harborId, testImagePullRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<TestImagePullResponse> exchangeTestImagePull(
            final UUID organizationId,
            final UUID harborId,
            final TestImagePullRequestBody testImagePullRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(testImagePullRequestBody, "body");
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
                        .addPathSegments("container-apps/test-image-pull")
                        .build();
        return client.call("POST", url)
                .json(testImagePullRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(TestImagePullResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/caas/resource-tiers}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<ResourceTierCatalogResponse> listCaasResourceTiers() {
            return listCaasResourceTiers(RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/caas/resource-tiers}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceTierCatalogResponse> listCaasResourceTiers(
                final RequestOptions requestOptions) {
            return ContainerApps.this.exchangeListCaasResourceTiers(requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/container-apps/test-oci-login}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param testOciLoginRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<TestOciLoginResponse> testOciLogin(
                final UUID organizationId, final TestOciLoginRequestBody testOciLoginRequestBody) {
            return testOciLogin(organizationId, testOciLoginRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/container-apps/test-oci-login}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param testOciLoginRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<TestOciLoginResponse> testOciLogin(
                final UUID organizationId,
                final TestOciLoginRequestBody testOciLoginRequestBody,
                final RequestOptions requestOptions) {
            return ContainerApps.this
                    .exchangeTestOciLogin(organizationId, testOciLoginRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ContainerAppResponse> retrieve(
                final UUID organizationId, final UUID appId) {
            return retrieve(organizationId, appId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ContainerAppResponse> retrieve(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return ContainerApps.this
                    .exchangeRetrieve(organizationId, appId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param patchContainerAppRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<ContainerAppResponse> update(
                final UUID organizationId,
                final UUID appId,
                final PatchContainerAppRequestBody patchContainerAppRequestBody) {
            return update(
                    organizationId, appId, patchContainerAppRequestBody, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param patchContainerAppRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ContainerAppResponse> update(
                final UUID organizationId,
                final UUID appId,
                final PatchContainerAppRequestBody patchContainerAppRequestBody,
                final RequestOptions requestOptions) {
            return ContainerApps.this
                    .exchangeUpdate(
                            organizationId, appId, patchContainerAppRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ContainerAppCrdSpecResponse> retrieveCrd(
                final UUID organizationId, final UUID appId) {
            return retrieveCrd(organizationId, appId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ContainerAppCrdSpecResponse> retrieveCrd(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return ContainerApps.this
                    .exchangeRetrieveCrd(organizationId, appId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(final UUID organizationId, final UUID appId) {
            return deleteCrd(organizationId, appId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return ContainerApps.this
                    .exchangeDeleteCrd(organizationId, appId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param patchContainerAppCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateCrd(
                final UUID organizationId,
                final UUID appId,
                final PatchContainerAppCrdRequestBody patchContainerAppCrdRequestBody) {
            return updateCrd(
                    organizationId, appId, patchContainerAppCrdRequestBody, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param patchContainerAppCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateCrd(
                final UUID organizationId,
                final UUID appId,
                final PatchContainerAppCrdRequestBody patchContainerAppCrdRequestBody,
                final RequestOptions requestOptions) {
            return ContainerApps.this
                    .exchangeUpdateCrd(
                            organizationId, appId, patchContainerAppCrdRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> crdRestart(final UUID organizationId, final UUID appId) {
            return crdRestart(organizationId, appId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> crdRestart(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return ContainerApps.this
                    .exchangeCrdRestart(organizationId, appId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listLogs(
                final UUID organizationId, final UUID appId) {
            return listLogs(organizationId, appId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listLogs(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return ContainerApps.this
                    .exchangeListLogs(organizationId, appId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ContainerAppPodInfo>> listPods(
                final UUID organizationId, final UUID appId) {
            return listPods(organizationId, appId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ContainerAppPodInfo>> listPods(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return ContainerApps.this
                    .exchangeListPods(organizationId, appId, requestOptions)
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
        public ApiResponse<EventStream<SseEvent>> listPodLogs(
                final UUID organizationId, final UUID appId, final String podName) {
            return listPodLogs(
                    organizationId,
                    appId,
                    podName,
                    ContainerAppsListPodLogsOptions.none(),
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
        public ApiResponse<EventStream<SseEvent>> listPodLogs(
                final UUID organizationId,
                final UUID appId,
                final String podName,
                final ContainerAppsListPodLogsOptions options) {
            return listPodLogs(organizationId, appId, podName, options, RequestOptions.none());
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
        public ApiResponse<EventStream<SseEvent>> listPodLogs(
                final UUID organizationId,
                final UUID appId,
                final String podName,
                final RequestOptions requestOptions) {
            return listPodLogs(
                    organizationId,
                    appId,
                    podName,
                    ContainerAppsListPodLogsOptions.none(),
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
        public ApiResponse<EventStream<SseEvent>> listPodLogs(
                final UUID organizationId,
                final UUID appId,
                final String podName,
                final ContainerAppsListPodLogsOptions options,
                final RequestOptions requestOptions) {
            return ContainerApps.this
                    .exchangeListPodLogs(organizationId, appId, podName, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/custom-domains/availability}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param fqdn the {@code fqdn} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<CustomDomainAvailabilityResponse> checkCustomDomainAvailability(
                final UUID organizationId, final String fqdn) {
            return checkCustomDomainAvailability(
                    organizationId,
                    fqdn,
                    ContainerAppsCheckCustomDomainAvailabilityOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/custom-domains/availability}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param fqdn the {@code fqdn} required parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CustomDomainAvailabilityResponse> checkCustomDomainAvailability(
                final UUID organizationId,
                final String fqdn,
                final ContainerAppsCheckCustomDomainAvailabilityOptions options) {
            return checkCustomDomainAvailability(
                    organizationId, fqdn, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/custom-domains/availability}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param fqdn the {@code fqdn} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomDomainAvailabilityResponse> checkCustomDomainAvailability(
                final UUID organizationId, final String fqdn, final RequestOptions requestOptions) {
            return checkCustomDomainAvailability(
                    organizationId,
                    fqdn,
                    ContainerAppsCheckCustomDomainAvailabilityOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/custom-domains/availability}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param fqdn the {@code fqdn} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomDomainAvailabilityResponse> checkCustomDomainAvailability(
                final UUID organizationId,
                final String fqdn,
                final ContainerAppsCheckCustomDomainAvailabilityOptions options,
                final RequestOptions requestOptions) {
            return ContainerApps.this
                    .exchangeCheckCustomDomainAvailability(
                            organizationId, fqdn, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ContainerAppResponse>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ContainerAppResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return ContainerApps.this
                    .exchangeList(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createContainerAppCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateContainerAppCrdRequestBody createContainerAppCrdRequestBody) {
            return createCrd(
                    organizationId,
                    harborId,
                    createContainerAppCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createContainerAppCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateContainerAppCrdRequestBody createContainerAppCrdRequestBody,
                final RequestOptions requestOptions) {
            return ContainerApps.this
                    .exchangeCreateCrd(
                            organizationId,
                            harborId,
                            createContainerAppCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/platform-url}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<ContainerAppPlatformUrlResponse> retrievePlatformUrl(
                final UUID organizationId, final UUID harborId, final String name) {
            return retrievePlatformUrl(organizationId, harborId, name, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/platform-url}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ContainerAppPlatformUrlResponse> retrievePlatformUrl(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return ContainerApps.this
                    .exchangeRetrievePlatformUrl(organizationId, harborId, name, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/test-image-pull}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param testImagePullRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<TestImagePullResponse> testImagePull(
                final UUID organizationId,
                final UUID harborId,
                final TestImagePullRequestBody testImagePullRequestBody) {
            return testImagePull(
                    organizationId, harborId, testImagePullRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/test-image-pull}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param testImagePullRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<TestImagePullResponse> testImagePull(
                final UUID organizationId,
                final UUID harborId,
                final TestImagePullRequestBody testImagePullRequestBody,
                final RequestOptions requestOptions) {
            return ContainerApps.this
                    .exchangeTestImagePull(
                            organizationId, harborId, testImagePullRequestBody, requestOptions)
                    .sendRaw();
        }
    }
}
