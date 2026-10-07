// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateRegistryProjectRequestBody;
import cloud.hyperfluid.models.RegistryProjectResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code registry_projects} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RegistryProjectsAsync {
    private final RegistryProjects sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RegistryProjectsAsync(RegistryProjects sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<RegistryProjectResponse>> listOrganizationHarborRegistryProjects(
            final UUID organizationId, final UUID harborId) {
        return listOrganizationHarborRegistryProjects(
                organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<RegistryProjectResponse>> listOrganizationHarborRegistryProjects(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationHarborRegistryProjects(
                        organizationId, harborId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createRegistryProjectRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<RegistryProjectResponse> createOrganizationHarborRegistryProject(
            final UUID organizationId,
            final UUID harborId,
            final CreateRegistryProjectRequestBody createRegistryProjectRequestBody) {
        return createOrganizationHarborRegistryProject(
                organizationId, harborId, createRegistryProjectRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createRegistryProjectRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RegistryProjectResponse> createOrganizationHarborRegistryProject(
            final UUID organizationId,
            final UUID harborId,
            final CreateRegistryProjectRequestBody createRegistryProjectRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateOrganizationHarborRegistryProject(
                        organizationId, harborId, createRegistryProjectRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RegistryProjectResponse> retrieveOrganizationHarborRegistryProject(
            final UUID organizationId, final UUID harborId, final UUID projectId) {
        return retrieveOrganizationHarborRegistryProject(
                organizationId, harborId, projectId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RegistryProjectResponse> retrieveOrganizationHarborRegistryProject(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationHarborRegistryProject(
                        organizationId, harborId, projectId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationHarborRegistryProject(
            final UUID organizationId, final UUID harborId, final UUID projectId) {
        return deleteOrganizationHarborRegistryProject(
                organizationId, harborId, projectId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationHarborRegistryProject(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationHarborRegistryProject(
                        organizationId, harborId, projectId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RegistryProjectResponse>>>
                listOrganizationHarborRegistryProjects(
                        final UUID organizationId, final UUID harborId) {
            return listOrganizationHarborRegistryProjects(
                    organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RegistryProjectResponse>>>
                listOrganizationHarborRegistryProjects(
                        final UUID organizationId,
                        final UUID harborId,
                        final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationHarborRegistryProjects(
                            organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createRegistryProjectRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryProjectResponse>>
                createOrganizationHarborRegistryProject(
                        final UUID organizationId,
                        final UUID harborId,
                        final CreateRegistryProjectRequestBody createRegistryProjectRequestBody) {
            return createOrganizationHarborRegistryProject(
                    organizationId,
                    harborId,
                    createRegistryProjectRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createRegistryProjectRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryProjectResponse>>
                createOrganizationHarborRegistryProject(
                        final UUID organizationId,
                        final UUID harborId,
                        final CreateRegistryProjectRequestBody createRegistryProjectRequestBody,
                        final RequestOptions requestOptions) {
            return sync.exchangeCreateOrganizationHarborRegistryProject(
                            organizationId,
                            harborId,
                            createRegistryProjectRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryProjectResponse>>
                retrieveOrganizationHarborRegistryProject(
                        final UUID organizationId, final UUID harborId, final UUID projectId) {
            return retrieveOrganizationHarborRegistryProject(
                    organizationId, harborId, projectId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryProjectResponse>>
                retrieveOrganizationHarborRegistryProject(
                        final UUID organizationId,
                        final UUID harborId,
                        final UUID projectId,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationHarborRegistryProject(
                            organizationId, harborId, projectId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationHarborRegistryProject(
                final UUID organizationId, final UUID harborId, final UUID projectId) {
            return deleteOrganizationHarborRegistryProject(
                    organizationId, harborId, projectId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationHarborRegistryProject(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationHarborRegistryProject(
                            organizationId, harborId, projectId, requestOptions)
                    .sendRawAsync();
        }
    }
}
