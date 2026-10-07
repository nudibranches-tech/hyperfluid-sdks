// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateServiceLinkRequestBody;
import cloud.hyperfluid.models.EnvironmentMapResponse;
import cloud.hyperfluid.models.ServiceLinkResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code service_links} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ServiceLinksAsync {
    private final ServiceLinks sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ServiceLinksAsync(ServiceLinks sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/environment-map}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<EnvironmentMapResponse> retrieveOrganizationHarborEnvironmentMap(
            final UUID organizationId, final UUID harborId) {
        return retrieveOrganizationHarborEnvironmentMap(
                organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/environment-map}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EnvironmentMapResponse> retrieveOrganizationHarborEnvironmentMap(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationHarborEnvironmentMap(
                        organizationId, harborId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ServiceLinkResponse>> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ServiceLinkResponse>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createServiceLinkRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<ServiceLinkResponse> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateServiceLinkRequestBody createServiceLinkRequestBody) {
        return create(
                organizationId, harborId, createServiceLinkRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createServiceLinkRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ServiceLinkResponse> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateServiceLinkRequestBody createServiceLinkRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, harborId, createServiceLinkRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links/{name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID harborId, final String name) {
        return delete(organizationId, harborId, name, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links/{name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, harborId, name, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/environment-map}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EnvironmentMapResponse>>
                retrieveOrganizationHarborEnvironmentMap(
                        final UUID organizationId, final UUID harborId) {
            return retrieveOrganizationHarborEnvironmentMap(
                    organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/environment-map}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EnvironmentMapResponse>>
                retrieveOrganizationHarborEnvironmentMap(
                        final UUID organizationId,
                        final UUID harborId,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationHarborEnvironmentMap(
                            organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ServiceLinkResponse>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ServiceLinkResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createServiceLinkRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ServiceLinkResponse>> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateServiceLinkRequestBody createServiceLinkRequestBody) {
            return create(
                    organizationId, harborId, createServiceLinkRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createServiceLinkRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ServiceLinkResponse>> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateServiceLinkRequestBody createServiceLinkRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, harborId, createServiceLinkRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links/{name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID harborId, final String name) {
            return delete(organizationId, harborId, name, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links/{name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, harborId, name, requestOptions)
                    .sendRawAsync();
        }
    }
}
