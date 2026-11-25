// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateRegistryProjectRequestBody;
import cloud.hyperfluid.models.RegistryProjectResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code registry_projects} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class RegistryProjects {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public RegistryProjects(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<RegistryProjectResponse> listOrganizationHarborRegistryProjects(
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
     * @return the response body
     */
    public List<RegistryProjectResponse> listOrganizationHarborRegistryProjects(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeListOrganizationHarborRegistryProjects(
                        organizationId, harborId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<RegistryProjectResponse>>
            exchangeListOrganizationHarborRegistryProjects(
                    final UUID organizationId,
                    final UUID harborId,
                    final RequestOptions requestOptions) {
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
                        .addPathSegments("registry/projects")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<RegistryProjectResponse>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createRegistryProjectRequestBody the request body
     * @return the response body
     */
    public RegistryProjectResponse createOrganizationHarborRegistryProject(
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
     * @return the response body
     */
    public RegistryProjectResponse createOrganizationHarborRegistryProject(
            final UUID organizationId,
            final UUID harborId,
            final CreateRegistryProjectRequestBody createRegistryProjectRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateOrganizationHarborRegistryProject(
                        organizationId, harborId, createRegistryProjectRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<RegistryProjectResponse>
            exchangeCreateOrganizationHarborRegistryProject(
                    final UUID organizationId,
                    final UUID harborId,
                    final CreateRegistryProjectRequestBody createRegistryProjectRequestBody,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createRegistryProjectRequestBody, "body");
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
                        .addPathSegments("registry/projects")
                        .build();
        return client.call("POST", url)
                .json(createRegistryProjectRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(RegistryProjectResponse.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @return the response body
     */
    public RegistryProjectResponse retrieveOrganizationHarborRegistryProject(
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
     * @return the response body
     */
    public RegistryProjectResponse retrieveOrganizationHarborRegistryProject(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationHarborRegistryProject(
                        organizationId, harborId, projectId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<RegistryProjectResponse>
            exchangeRetrieveOrganizationHarborRegistryProject(
                    final UUID organizationId,
                    final UUID harborId,
                    final UUID projectId,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(projectId, "project_id");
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
                        .addPathSegments("registry/projects")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "project_id",
                                        Utils.encodePathParam(
                                                "project_id", projectId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(RegistryProjectResponse.class);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     */
    public void deleteOrganizationHarborRegistryProject(
            final UUID organizationId, final UUID harborId, final UUID projectId) {
        deleteOrganizationHarborRegistryProject(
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
     */
    public void deleteOrganizationHarborRegistryProject(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final RequestOptions requestOptions) {
        exchangeDeleteOrganizationHarborRegistryProject(
                        organizationId, harborId, projectId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationHarborRegistryProject(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(projectId, "project_id");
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
                        .addPathSegments("registry/projects")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "project_id",
                                        Utils.encodePathParam(
                                                "project_id", projectId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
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
         * @return the status, headers and body
         */
        public ApiResponse<List<RegistryProjectResponse>> listOrganizationHarborRegistryProjects(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<RegistryProjectResponse>> listOrganizationHarborRegistryProjects(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return RegistryProjects.this
                    .exchangeListOrganizationHarborRegistryProjects(
                            organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createRegistryProjectRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<RegistryProjectResponse> createOrganizationHarborRegistryProject(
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
         * @return the status, headers and body
         */
        public ApiResponse<RegistryProjectResponse> createOrganizationHarborRegistryProject(
                final UUID organizationId,
                final UUID harborId,
                final CreateRegistryProjectRequestBody createRegistryProjectRequestBody,
                final RequestOptions requestOptions) {
            return RegistryProjects.this
                    .exchangeCreateOrganizationHarborRegistryProject(
                            organizationId,
                            harborId,
                            createRegistryProjectRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RegistryProjectResponse> retrieveOrganizationHarborRegistryProject(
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
         * @return the status, headers and body
         */
        public ApiResponse<RegistryProjectResponse> retrieveOrganizationHarborRegistryProject(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final RequestOptions requestOptions) {
            return RegistryProjects.this
                    .exchangeRetrieveOrganizationHarborRegistryProject(
                            organizationId, harborId, projectId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationHarborRegistryProject(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationHarborRegistryProject(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final RequestOptions requestOptions) {
            return RegistryProjects.this
                    .exchangeDeleteOrganizationHarborRegistryProject(
                            organizationId, harborId, projectId, requestOptions)
                    .sendRaw();
        }
    }
}
