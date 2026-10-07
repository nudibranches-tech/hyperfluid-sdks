// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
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

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code container_apps} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ContainerAppsAsync {
    private final ContainerApps sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ContainerAppsAsync(ContainerApps sync) {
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
     * {@code GET /api/v1/caas/resource-tiers}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<ResourceTierCatalogResponse> listCaasResourceTiers() {
        return listCaasResourceTiers(RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/caas/resource-tiers}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceTierCatalogResponse> listCaasResourceTiers(
            final RequestOptions requestOptions) {
        return sync.exchangeListCaasResourceTiers(requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/container-apps/test-oci-login}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param testOciLoginRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<TestOciLoginResponse> testOciLogin(
            final UUID organizationId, final TestOciLoginRequestBody testOciLoginRequestBody) {
        return testOciLogin(organizationId, testOciLoginRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/container-apps/test-oci-login}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param testOciLoginRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<TestOciLoginResponse> testOciLogin(
            final UUID organizationId,
            final TestOciLoginRequestBody testOciLoginRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeTestOciLogin(organizationId, testOciLoginRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ContainerAppResponse> retrieve(
            final UUID organizationId, final UUID appId) {
        return retrieve(organizationId, appId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ContainerAppResponse> retrieve(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, appId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param patchContainerAppRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<ContainerAppResponse> update(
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
     * @return the response body, once received
     */
    public CompletableFuture<ContainerAppResponse> update(
            final UUID organizationId,
            final UUID appId,
            final PatchContainerAppRequestBody patchContainerAppRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, appId, patchContainerAppRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ContainerAppCrdSpecResponse> retrieveCrd(
            final UUID organizationId, final UUID appId) {
        return retrieveCrd(organizationId, appId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ContainerAppCrdSpecResponse> retrieveCrd(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveCrd(organizationId, appId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(final UUID organizationId, final UUID appId) {
        return deleteCrd(organizationId, appId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteCrd(organizationId, appId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param patchContainerAppCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateCrd(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateCrd(
            final UUID organizationId,
            final UUID appId,
            final PatchContainerAppCrdRequestBody patchContainerAppCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateCrd(
                        organizationId, appId, patchContainerAppCrdRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> crdRestart(final UUID organizationId, final UUID appId) {
        return crdRestart(organizationId, appId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> crdRestart(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return sync.exchangeCrdRestart(organizationId, appId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listLogs(
            final UUID organizationId, final UUID appId) {
        return listLogs(organizationId, appId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listLogs(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return sync.exchangeListLogs(organizationId, appId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ContainerAppPodInfo>> listPods(
            final UUID organizationId, final UUID appId) {
        return listPods(organizationId, appId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ContainerAppPodInfo>> listPods(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return sync.exchangeListPods(organizationId, appId, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param podName the {@code pod_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listPodLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listPodLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listPodLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listPodLogs(
            final UUID organizationId,
            final UUID appId,
            final String podName,
            final ContainerAppsListPodLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListPodLogs(organizationId, appId, podName, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/custom-domains/availability}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param fqdn the {@code fqdn} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<CustomDomainAvailabilityResponse> checkCustomDomainAvailability(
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
     * @return the response body, once received
     */
    public CompletableFuture<CustomDomainAvailabilityResponse> checkCustomDomainAvailability(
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
     * @return the response body, once received
     */
    public CompletableFuture<CustomDomainAvailabilityResponse> checkCustomDomainAvailability(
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
     * @return the response body, once received
     */
    public CompletableFuture<CustomDomainAvailabilityResponse> checkCustomDomainAvailability(
            final UUID organizationId,
            final String fqdn,
            final ContainerAppsCheckCustomDomainAvailabilityOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCheckCustomDomainAvailability(
                        organizationId, fqdn, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ContainerAppResponse>> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ContainerAppResponse>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createContainerAppCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateContainerAppCrdRequestBody createContainerAppCrdRequestBody) {
        return createCrd(
                organizationId, harborId, createContainerAppCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createContainerAppCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateContainerAppCrdRequestBody createContainerAppCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(
                        organizationId, harborId, createContainerAppCrdRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/platform-url}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<ContainerAppPlatformUrlResponse> retrievePlatformUrl(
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
     * @return the response body, once received
     */
    public CompletableFuture<ContainerAppPlatformUrlResponse> retrievePlatformUrl(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrievePlatformUrl(organizationId, harborId, name, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/test-image-pull}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param testImagePullRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<TestImagePullResponse> testImagePull(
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
     * @return the response body, once received
     */
    public CompletableFuture<TestImagePullResponse> testImagePull(
            final UUID organizationId,
            final UUID harborId,
            final TestImagePullRequestBody testImagePullRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeTestImagePull(
                        organizationId, harborId, testImagePullRequestBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/caas/resource-tiers}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceTierCatalogResponse>> listCaasResourceTiers() {
            return listCaasResourceTiers(RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/caas/resource-tiers}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceTierCatalogResponse>> listCaasResourceTiers(
                final RequestOptions requestOptions) {
            return sync.exchangeListCaasResourceTiers(requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/container-apps/test-oci-login}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param testOciLoginRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TestOciLoginResponse>> testOciLogin(
                final UUID organizationId, final TestOciLoginRequestBody testOciLoginRequestBody) {
            return testOciLogin(organizationId, testOciLoginRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/container-apps/test-oci-login}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param testOciLoginRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TestOciLoginResponse>> testOciLogin(
                final UUID organizationId,
                final TestOciLoginRequestBody testOciLoginRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeTestOciLogin(
                            organizationId, testOciLoginRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContainerAppResponse>> retrieve(
                final UUID organizationId, final UUID appId) {
            return retrieve(organizationId, appId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContainerAppResponse>> retrieve(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, appId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param patchContainerAppRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContainerAppResponse>> update(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContainerAppResponse>> update(
                final UUID organizationId,
                final UUID appId,
                final PatchContainerAppRequestBody patchContainerAppRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId, appId, patchContainerAppRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContainerAppCrdSpecResponse>> retrieveCrd(
                final UUID organizationId, final UUID appId) {
            return retrieveCrd(organizationId, appId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContainerAppCrdSpecResponse>> retrieveCrd(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveCrd(organizationId, appId, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId, final UUID appId) {
            return deleteCrd(organizationId, appId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return sync.exchangeDeleteCrd(organizationId, appId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param patchContainerAppCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateCrd(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateCrd(
                final UUID organizationId,
                final UUID appId,
                final PatchContainerAppCrdRequestBody patchContainerAppCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateCrd(
                            organizationId, appId, patchContainerAppCrdRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> crdRestart(
                final UUID organizationId, final UUID appId) {
            return crdRestart(organizationId, appId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> crdRestart(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return sync.exchangeCrdRestart(organizationId, appId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listLogs(
                final UUID organizationId, final UUID appId) {
            return listLogs(organizationId, appId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listLogs(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return sync.exchangeListLogs(organizationId, appId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ContainerAppPodInfo>>> listPods(
                final UUID organizationId, final UUID appId) {
            return listPods(organizationId, appId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ContainerAppPodInfo>>> listPods(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return sync.exchangeListPods(organizationId, appId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param podName the {@code pod_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listPodLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listPodLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listPodLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listPodLogs(
                final UUID organizationId,
                final UUID appId,
                final String podName,
                final ContainerAppsListPodLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListPodLogs(organizationId, appId, podName, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/custom-domains/availability}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param fqdn the {@code fqdn} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomDomainAvailabilityResponse>>
                checkCustomDomainAvailability(final UUID organizationId, final String fqdn) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomDomainAvailabilityResponse>>
                checkCustomDomainAvailability(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomDomainAvailabilityResponse>>
                checkCustomDomainAvailability(
                        final UUID organizationId,
                        final String fqdn,
                        final RequestOptions requestOptions) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomDomainAvailabilityResponse>>
                checkCustomDomainAvailability(
                        final UUID organizationId,
                        final String fqdn,
                        final ContainerAppsCheckCustomDomainAvailabilityOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeCheckCustomDomainAvailability(
                            organizationId, fqdn, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ContainerAppResponse>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ContainerAppResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createContainerAppCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> createCrd(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateContainerAppCrdRequestBody createContainerAppCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(
                            organizationId,
                            harborId,
                            createContainerAppCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/platform-url}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContainerAppPlatformUrlResponse>> retrievePlatformUrl(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContainerAppPlatformUrlResponse>> retrievePlatformUrl(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrievePlatformUrl(organizationId, harborId, name, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/test-image-pull}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param testImagePullRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TestImagePullResponse>> testImagePull(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TestImagePullResponse>> testImagePull(
                final UUID organizationId,
                final UUID harborId,
                final TestImagePullRequestBody testImagePullRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeTestImagePull(
                            organizationId, harborId, testImagePullRequestBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
