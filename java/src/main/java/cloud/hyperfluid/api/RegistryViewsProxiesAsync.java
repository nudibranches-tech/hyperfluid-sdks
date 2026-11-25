// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateRegistryProxyRequestBody;
import cloud.hyperfluid.models.RegistryProxiesResponse;
import cloud.hyperfluid.models.RegistryProxyImagesResponse;
import cloud.hyperfluid.models.RegistryProxyResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code registry_views.proxies} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RegistryViewsProxiesAsync {
    private final RegistryViewsProxies sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RegistryViewsProxiesAsync(RegistryViewsProxies sync) {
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
     * List the harbor's registry proxies with their state. Member role.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RegistryProxiesResponse> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * List the harbor's registry proxies with their state. Member role.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RegistryProxiesResponse> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * Declare a registry proxy: writes the <code>RegistryProxy</code> CR, which the operator
     * reconciles. Editor role.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createRegistryProxyRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<RegistryProxyResponse> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateRegistryProxyRequestBody createRegistryProxyRequestBody) {
        return create(
                organizationId, harborId, createRegistryProxyRequestBody, RequestOptions.none());
    }

    /**
     * Declare a registry proxy: writes the <code>RegistryProxy</code> CR, which the operator
     * reconciles. Editor role.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createRegistryProxyRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RegistryProxyResponse> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateRegistryProxyRequestBody createRegistryProxyRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, harborId, createRegistryProxyRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * Remove a registry proxy: deletes the CR, the operator's children go with it. What it cached
     * is no longer reachable: its tags leave the admission index, the traceability record stays
     * until the registry is deleted. Editor role.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param upstream the {@code upstream} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID harborId, final String upstream) {
        return delete(organizationId, harborId, upstream, RequestOptions.none());
    }

    /**
     * Remove a registry proxy: deletes the CR, the operator's children go with it. What it cached
     * is no longer reachable: its tags leave the admission index, the traceability record stays
     * until the registry is deleted. Editor role.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param upstream the {@code upstream} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final String upstream,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, harborId, upstream, requestOptions).sendAsync();
    }

    /**
     * The images a proxy cached, most recently synced first, with their upstream reference, digest,
     * sync times and scan state. Member role.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param upstream the {@code upstream} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RegistryProxyImagesResponse> listImages(
            final UUID organizationId, final UUID harborId, final String upstream) {
        return listImages(organizationId, harborId, upstream, RequestOptions.none());
    }

    /**
     * The images a proxy cached, most recently synced first, with their upstream reference, digest,
     * sync times and scan state. Member role.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param upstream the {@code upstream} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RegistryProxyImagesResponse> listImages(
            final UUID organizationId,
            final UUID harborId,
            final String upstream,
            final RequestOptions requestOptions) {
        return sync.exchangeListImages(organizationId, harborId, upstream, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List the harbor's registry proxies with their state. Member role.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryProxiesResponse>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * List the harbor's registry proxies with their state. Member role.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryProxiesResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * Declare a registry proxy: writes the <code>RegistryProxy</code> CR, which the operator
         * reconciles. Editor role.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createRegistryProxyRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryProxyResponse>> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateRegistryProxyRequestBody createRegistryProxyRequestBody) {
            return create(
                    organizationId,
                    harborId,
                    createRegistryProxyRequestBody,
                    RequestOptions.none());
        }

        /**
         * Declare a registry proxy: writes the <code>RegistryProxy</code> CR, which the operator
         * reconciles. Editor role.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createRegistryProxyRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryProxyResponse>> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateRegistryProxyRequestBody createRegistryProxyRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId,
                            harborId,
                            createRegistryProxyRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * Remove a registry proxy: deletes the CR, the operator's children go with it. What it
         * cached is no longer reachable: its tags leave the admission index, the traceability
         * record stays until the registry is deleted. Editor role.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param upstream the {@code upstream} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID harborId, final String upstream) {
            return delete(organizationId, harborId, upstream, RequestOptions.none());
        }

        /**
         * Remove a registry proxy: deletes the CR, the operator's children go with it. What it
         * cached is no longer reachable: its tags leave the admission index, the traceability
         * record stays until the registry is deleted. Editor role.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param upstream the {@code upstream} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final String upstream,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, harborId, upstream, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The images a proxy cached, most recently synced first, with their upstream reference,
         * digest, sync times and scan state. Member role.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param upstream the {@code upstream} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryProxyImagesResponse>> listImages(
                final UUID organizationId, final UUID harborId, final String upstream) {
            return listImages(organizationId, harborId, upstream, RequestOptions.none());
        }

        /**
         * The images a proxy cached, most recently synced first, with their upstream reference,
         * digest, sync times and scan state. Member role.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param upstream the {@code upstream} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryProxyImagesResponse>> listImages(
                final UUID organizationId,
                final UUID harborId,
                final String upstream,
                final RequestOptions requestOptions) {
            return sync.exchangeListImages(organizationId, harborId, upstream, requestOptions)
                    .sendRawAsync();
        }
    }
}
