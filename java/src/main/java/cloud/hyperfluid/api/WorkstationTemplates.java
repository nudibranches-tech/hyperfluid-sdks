// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateWorkstationTemplateRequest;
import cloud.hyperfluid.models.UpdateWorkstationTemplateRequest;
import cloud.hyperfluid.models.VettedBaseResponse;
import cloud.hyperfluid.models.WorkstationTemplateResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code workstation_templates} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class WorkstationTemplates {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public WorkstationTemplates(HyperfluidHttpClient client) {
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
     * List all workstation templates the authenticated user is entitled to see: platform templates
     * (visible to all) + org-scoped templates in any of the user's orgs + user-scoped templates
     * owned by the user.
     *
     * @return the response body
     */
    public List<WorkstationTemplateResponse> list() {
        return list(RequestOptions.none());
    }

    /**
     * List all workstation templates the authenticated user is entitled to see: platform templates
     * (visible to all) + org-scoped templates in any of the user's orgs + user-scoped templates
     * owned by the user.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<WorkstationTemplateResponse> list(final RequestOptions requestOptions) {
        return exchangeList(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<WorkstationTemplateResponse>> exchangeList(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/workstation-templates").build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<WorkstationTemplateResponse>>() {});
    }

    /**
     * Create a new org- or user-scoped workstation template. Platform-scoped templates are managed
     * via the Helm chart.
     *
     * @param createWorkstationTemplateRequest the request body
     * @return the response body
     */
    public WorkstationTemplateResponse create(
            final CreateWorkstationTemplateRequest createWorkstationTemplateRequest) {
        return create(createWorkstationTemplateRequest, RequestOptions.none());
    }

    /**
     * Create a new org- or user-scoped workstation template. Platform-scoped templates are managed
     * via the Helm chart.
     *
     * @param createWorkstationTemplateRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public WorkstationTemplateResponse create(
            final CreateWorkstationTemplateRequest createWorkstationTemplateRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(createWorkstationTemplateRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<WorkstationTemplateResponse> exchangeCreate(
            final CreateWorkstationTemplateRequest createWorkstationTemplateRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(createWorkstationTemplateRequest, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/workstation-templates").build();
        return client.call("POST", url)
                .json(createWorkstationTemplateRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "500")
                .options(requestOptions)
                .returning(WorkstationTemplateResponse.class);
    }

    /**
     * List the base images the template authoring form may offer: the images allowed by the <code>
     * DEV_WORKSTATION_VETTED_BASE_IMAGES</code> environment variable plus the platform default,
     * minus the ones <code>DEV_WORKSTATION_RETIRED_BASE_IMAGES</code> retired. A retired base stays
     * vetted — a template already on it keeps working and stays editable — it is just no longer
     * offered for a new one.
     *
     * @return the response body
     */
    public List<VettedBaseResponse> listVettedBases() {
        return listVettedBases(RequestOptions.none());
    }

    /**
     * List the base images the template authoring form may offer: the images allowed by the <code>
     * DEV_WORKSTATION_VETTED_BASE_IMAGES</code> environment variable plus the platform default,
     * minus the ones <code>DEV_WORKSTATION_RETIRED_BASE_IMAGES</code> retired. A retired base stays
     * vetted — a template already on it keeps working and stays editable — it is just no longer
     * offered for a new one.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<VettedBaseResponse> listVettedBases(final RequestOptions requestOptions) {
        return exchangeListVettedBases(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<VettedBaseResponse>> exchangeListVettedBases(
            final RequestOptions requestOptions) {
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/workstation-templates/vetted-bases")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<VettedBaseResponse>>() {});
    }

    /**
     * Get a single workstation template by its CRD name.
     *
     * @param name the {@code name} path parameter
     * @return the response body
     */
    public WorkstationTemplateResponse retrieve(final String name) {
        return retrieve(name, RequestOptions.none());
    }

    /**
     * Get a single workstation template by its CRD name.
     *
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public WorkstationTemplateResponse retrieve(
            final String name, final RequestOptions requestOptions) {
        return exchangeRetrieve(name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<WorkstationTemplateResponse> exchangeRetrieve(
            final String name, final RequestOptions requestOptions) {
        Objects.requireNonNull(name, "name");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/workstation-templates")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(WorkstationTemplateResponse.class);
    }

    /**
     * Update an existing workstation template. Only the owning org/user may edit; platform
     * templates are immutable via the API.
     *
     * @param name the {@code name} path parameter
     * @param updateWorkstationTemplateRequest the request body
     * @return the response body
     */
    public WorkstationTemplateResponse update(
            final String name,
            final UpdateWorkstationTemplateRequest updateWorkstationTemplateRequest) {
        return update(name, updateWorkstationTemplateRequest, RequestOptions.none());
    }

    /**
     * Update an existing workstation template. Only the owning org/user may edit; platform
     * templates are immutable via the API.
     *
     * @param name the {@code name} path parameter
     * @param updateWorkstationTemplateRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public WorkstationTemplateResponse update(
            final String name,
            final UpdateWorkstationTemplateRequest updateWorkstationTemplateRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(name, updateWorkstationTemplateRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<WorkstationTemplateResponse> exchangeUpdate(
            final String name,
            final UpdateWorkstationTemplateRequest updateWorkstationTemplateRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(updateWorkstationTemplateRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/workstation-templates")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("PUT", url)
                .json(updateWorkstationTemplateRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(WorkstationTemplateResponse.class);
    }

    /**
     * Delete a workstation template. Only the owning org/user may delete.
     *
     * @param name the {@code name} path parameter
     */
    public void delete(final String name) {
        delete(name, RequestOptions.none());
    }

    /**
     * Delete a workstation template. Only the owning org/user may delete.
     *
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(final String name, final RequestOptions requestOptions) {
        exchangeDelete(name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final String name, final RequestOptions requestOptions) {
        Objects.requireNonNull(name, "name");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/workstation-templates")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List all workstation templates the authenticated user is entitled to see: platform
         * templates (visible to all) + org-scoped templates in any of the user's orgs + user-scoped
         * templates owned by the user.
         *
         * @return the status, headers and body
         */
        public ApiResponse<List<WorkstationTemplateResponse>> list() {
            return list(RequestOptions.none());
        }

        /**
         * List all workstation templates the authenticated user is entitled to see: platform
         * templates (visible to all) + org-scoped templates in any of the user's orgs + user-scoped
         * templates owned by the user.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<WorkstationTemplateResponse>> list(
                final RequestOptions requestOptions) {
            return WorkstationTemplates.this.exchangeList(requestOptions).sendRaw();
        }

        /**
         * Create a new org- or user-scoped workstation template. Platform-scoped templates are
         * managed via the Helm chart.
         *
         * @param createWorkstationTemplateRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationTemplateResponse> create(
                final CreateWorkstationTemplateRequest createWorkstationTemplateRequest) {
            return create(createWorkstationTemplateRequest, RequestOptions.none());
        }

        /**
         * Create a new org- or user-scoped workstation template. Platform-scoped templates are
         * managed via the Helm chart.
         *
         * @param createWorkstationTemplateRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationTemplateResponse> create(
                final CreateWorkstationTemplateRequest createWorkstationTemplateRequest,
                final RequestOptions requestOptions) {
            return WorkstationTemplates.this
                    .exchangeCreate(createWorkstationTemplateRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * List the base images the template authoring form may offer: the images allowed by the
         * <code>DEV_WORKSTATION_VETTED_BASE_IMAGES</code> environment variable plus the platform
         * default, minus the ones <code>DEV_WORKSTATION_RETIRED_BASE_IMAGES</code> retired. A
         * retired base stays vetted — a template already on it keeps working and stays editable —
         * it is just no longer offered for a new one.
         *
         * @return the status, headers and body
         */
        public ApiResponse<List<VettedBaseResponse>> listVettedBases() {
            return listVettedBases(RequestOptions.none());
        }

        /**
         * List the base images the template authoring form may offer: the images allowed by the
         * <code>DEV_WORKSTATION_VETTED_BASE_IMAGES</code> environment variable plus the platform
         * default, minus the ones <code>DEV_WORKSTATION_RETIRED_BASE_IMAGES</code> retired. A
         * retired base stays vetted — a template already on it keeps working and stays editable —
         * it is just no longer offered for a new one.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<VettedBaseResponse>> listVettedBases(
                final RequestOptions requestOptions) {
            return WorkstationTemplates.this.exchangeListVettedBases(requestOptions).sendRaw();
        }

        /**
         * Get a single workstation template by its CRD name.
         *
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationTemplateResponse> retrieve(final String name) {
            return retrieve(name, RequestOptions.none());
        }

        /**
         * Get a single workstation template by its CRD name.
         *
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationTemplateResponse> retrieve(
                final String name, final RequestOptions requestOptions) {
            return WorkstationTemplates.this.exchangeRetrieve(name, requestOptions).sendRaw();
        }

        /**
         * Update an existing workstation template. Only the owning org/user may edit; platform
         * templates are immutable via the API.
         *
         * @param name the {@code name} path parameter
         * @param updateWorkstationTemplateRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationTemplateResponse> update(
                final String name,
                final UpdateWorkstationTemplateRequest updateWorkstationTemplateRequest) {
            return update(name, updateWorkstationTemplateRequest, RequestOptions.none());
        }

        /**
         * Update an existing workstation template. Only the owning org/user may edit; platform
         * templates are immutable via the API.
         *
         * @param name the {@code name} path parameter
         * @param updateWorkstationTemplateRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationTemplateResponse> update(
                final String name,
                final UpdateWorkstationTemplateRequest updateWorkstationTemplateRequest,
                final RequestOptions requestOptions) {
            return WorkstationTemplates.this
                    .exchangeUpdate(name, updateWorkstationTemplateRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Delete a workstation template. Only the owning org/user may delete.
         *
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final String name) {
            return delete(name, RequestOptions.none());
        }

        /**
         * Delete a workstation template. Only the owning org/user may delete.
         *
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final String name, final RequestOptions requestOptions) {
            return WorkstationTemplates.this.exchangeDelete(name, requestOptions).sendRaw();
        }
    }
}
