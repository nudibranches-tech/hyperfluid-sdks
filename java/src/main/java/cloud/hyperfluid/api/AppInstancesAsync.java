// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AppInstanceResponse;
import cloud.hyperfluid.models.CreateAppInstanceCrdRequestBody;
import cloud.hyperfluid.models.PatchAppInstanceRequestBody;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code app_instances} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AppInstancesAsync {
    private final AppInstances sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AppInstancesAsync(AppInstances sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<AppInstanceResponse>> list(
            final UUID organizationId, final UUID harborId) {
        return list(
                organizationId, harborId, AppInstancesListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<AppInstanceResponse>> list(
            final UUID organizationId, final UUID harborId, final AppInstancesListOptions options) {
        return list(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<AppInstanceResponse>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return list(organizationId, harborId, AppInstancesListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<AppInstanceResponse>> list(
            final UUID organizationId,
            final UUID harborId,
            final AppInstancesListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createAppInstanceCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<AppInstanceResponse> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateAppInstanceCrdRequestBody createAppInstanceCrdRequestBody) {
        return createCrd(
                organizationId, harborId, createAppInstanceCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createAppInstanceCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AppInstanceResponse> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateAppInstanceCrdRequestBody createAppInstanceCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(
                        organizationId, harborId, createAppInstanceCrdRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param slug the {@code slug} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AppInstanceResponse> retrieve(
            final UUID organizationId, final UUID harborId, final String slug) {
        return retrieve(organizationId, harborId, slug, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param slug the {@code slug} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AppInstanceResponse> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final String slug,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, slug, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param slug the {@code slug} path parameter
     * @param patchAppInstanceRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<AppInstanceResponse> update(
            final UUID organizationId,
            final UUID harborId,
            final String slug,
            final PatchAppInstanceRequestBody patchAppInstanceRequestBody) {
        return update(
                organizationId, harborId, slug, patchAppInstanceRequestBody, RequestOptions.none());
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param slug the {@code slug} path parameter
     * @param patchAppInstanceRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AppInstanceResponse> update(
            final UUID organizationId,
            final UUID harborId,
            final String slug,
            final PatchAppInstanceRequestBody patchAppInstanceRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, harborId, slug, patchAppInstanceRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param slug the {@code slug} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(
            final UUID organizationId, final UUID harborId, final String slug) {
        return deleteCrd(organizationId, harborId, slug, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param slug the {@code slug} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(
            final UUID organizationId,
            final UUID harborId,
            final String slug,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteCrd(organizationId, harborId, slug, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AppInstanceResponse>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(
                    organizationId,
                    harborId,
                    AppInstancesListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AppInstanceResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final AppInstancesListOptions options) {
            return list(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AppInstanceResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return list(organizationId, harborId, AppInstancesListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AppInstanceResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final AppInstancesListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createAppInstanceCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AppInstanceResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateAppInstanceCrdRequestBody createAppInstanceCrdRequestBody) {
            return createCrd(
                    organizationId,
                    harborId,
                    createAppInstanceCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createAppInstanceCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AppInstanceResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateAppInstanceCrdRequestBody createAppInstanceCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(
                            organizationId,
                            harborId,
                            createAppInstanceCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param slug the {@code slug} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AppInstanceResponse>> retrieve(
                final UUID organizationId, final UUID harborId, final String slug) {
            return retrieve(organizationId, harborId, slug, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param slug the {@code slug} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AppInstanceResponse>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final String slug,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, slug, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param slug the {@code slug} path parameter
         * @param patchAppInstanceRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AppInstanceResponse>> update(
                final UUID organizationId,
                final UUID harborId,
                final String slug,
                final PatchAppInstanceRequestBody patchAppInstanceRequestBody) {
            return update(
                    organizationId,
                    harborId,
                    slug,
                    patchAppInstanceRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param slug the {@code slug} path parameter
         * @param patchAppInstanceRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AppInstanceResponse>> update(
                final UUID organizationId,
                final UUID harborId,
                final String slug,
                final PatchAppInstanceRequestBody patchAppInstanceRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId,
                            harborId,
                            slug,
                            patchAppInstanceRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param slug the {@code slug} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId, final UUID harborId, final String slug) {
            return deleteCrd(organizationId, harborId, slug, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param slug the {@code slug} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId,
                final UUID harborId,
                final String slug,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteCrd(organizationId, harborId, slug, requestOptions)
                    .sendRawAsync();
        }
    }
}
