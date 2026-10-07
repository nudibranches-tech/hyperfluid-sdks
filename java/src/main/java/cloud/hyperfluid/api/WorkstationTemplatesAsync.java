// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateWorkstationTemplateRequest;
import cloud.hyperfluid.models.UpdateWorkstationTemplateRequest;
import cloud.hyperfluid.models.VettedBaseResponse;
import cloud.hyperfluid.models.WorkstationTemplateResponse;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code workstation_templates} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class WorkstationTemplatesAsync {
    private final WorkstationTemplates sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public WorkstationTemplatesAsync(WorkstationTemplates sync) {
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
     * List all workstation templates the authenticated user is entitled to see: platform templates
     * (visible to all) + org-scoped templates in any of the user's orgs + user-scoped templates
     * owned by the user.
     *
     * @return the response body, once received
     */
    public CompletableFuture<List<WorkstationTemplateResponse>> list() {
        return list(RequestOptions.none());
    }

    /**
     * List all workstation templates the authenticated user is entitled to see: platform templates
     * (visible to all) + org-scoped templates in any of the user's orgs + user-scoped templates
     * owned by the user.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<WorkstationTemplateResponse>> list(
            final RequestOptions requestOptions) {
        return sync.exchangeList(requestOptions).sendAsync();
    }

    /**
     * Create a new org- or user-scoped workstation template. Platform-scoped templates are managed
     * via the Helm chart.
     *
     * @param createWorkstationTemplateRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationTemplateResponse> create(
            final CreateWorkstationTemplateRequest createWorkstationTemplateRequest) {
        return create(createWorkstationTemplateRequest, RequestOptions.none());
    }

    /**
     * Create a new org- or user-scoped workstation template. Platform-scoped templates are managed
     * via the Helm chart.
     *
     * @param createWorkstationTemplateRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationTemplateResponse> create(
            final CreateWorkstationTemplateRequest createWorkstationTemplateRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createWorkstationTemplateRequest, requestOptions).sendAsync();
    }

    /**
     * List the base images the template authoring form may offer: the images allowed by the <code>
     * DEV_WORKSTATION_VETTED_BASE_IMAGES</code> environment variable plus the platform default,
     * minus the ones <code>DEV_WORKSTATION_RETIRED_BASE_IMAGES</code> retired. A retired base stays
     * vetted — a template already on it keeps working and stays editable — it is just no longer
     * offered for a new one.
     *
     * @return the response body, once received
     */
    public CompletableFuture<List<VettedBaseResponse>> listVettedBases() {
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
     * @return the response body, once received
     */
    public CompletableFuture<List<VettedBaseResponse>> listVettedBases(
            final RequestOptions requestOptions) {
        return sync.exchangeListVettedBases(requestOptions).sendAsync();
    }

    /**
     * Get a single workstation template by its CRD name.
     *
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationTemplateResponse> retrieve(final String name) {
        return retrieve(name, RequestOptions.none());
    }

    /**
     * Get a single workstation template by its CRD name.
     *
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationTemplateResponse> retrieve(
            final String name, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(name, requestOptions).sendAsync();
    }

    /**
     * Update an existing workstation template. Only the owning org/user may edit; platform
     * templates are immutable via the API.
     *
     * @param name the {@code name} path parameter
     * @param updateWorkstationTemplateRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationTemplateResponse> update(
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
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationTemplateResponse> update(
            final String name,
            final UpdateWorkstationTemplateRequest updateWorkstationTemplateRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(name, updateWorkstationTemplateRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Delete a workstation template. Only the owning org/user may delete.
     *
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final String name) {
        return delete(name, RequestOptions.none());
    }

    /**
     * Delete a workstation template. Only the owning org/user may delete.
     *
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final String name, final RequestOptions requestOptions) {
        return sync.exchangeDelete(name, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List all workstation templates the authenticated user is entitled to see: platform
         * templates (visible to all) + org-scoped templates in any of the user's orgs + user-scoped
         * templates owned by the user.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<WorkstationTemplateResponse>>> list() {
            return list(RequestOptions.none());
        }

        /**
         * List all workstation templates the authenticated user is entitled to see: platform
         * templates (visible to all) + org-scoped templates in any of the user's orgs + user-scoped
         * templates owned by the user.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<WorkstationTemplateResponse>>> list(
                final RequestOptions requestOptions) {
            return sync.exchangeList(requestOptions).sendRawAsync();
        }

        /**
         * Create a new org- or user-scoped workstation template. Platform-scoped templates are
         * managed via the Helm chart.
         *
         * @param createWorkstationTemplateRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationTemplateResponse>> create(
                final CreateWorkstationTemplateRequest createWorkstationTemplateRequest) {
            return create(createWorkstationTemplateRequest, RequestOptions.none());
        }

        /**
         * Create a new org- or user-scoped workstation template. Platform-scoped templates are
         * managed via the Helm chart.
         *
         * @param createWorkstationTemplateRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationTemplateResponse>> create(
                final CreateWorkstationTemplateRequest createWorkstationTemplateRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createWorkstationTemplateRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * List the base images the template authoring form may offer: the images allowed by the
         * <code>DEV_WORKSTATION_VETTED_BASE_IMAGES</code> environment variable plus the platform
         * default, minus the ones <code>DEV_WORKSTATION_RETIRED_BASE_IMAGES</code> retired. A
         * retired base stays vetted — a template already on it keeps working and stays editable —
         * it is just no longer offered for a new one.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<VettedBaseResponse>>> listVettedBases() {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<VettedBaseResponse>>> listVettedBases(
                final RequestOptions requestOptions) {
            return sync.exchangeListVettedBases(requestOptions).sendRawAsync();
        }

        /**
         * Get a single workstation template by its CRD name.
         *
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationTemplateResponse>> retrieve(
                final String name) {
            return retrieve(name, RequestOptions.none());
        }

        /**
         * Get a single workstation template by its CRD name.
         *
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationTemplateResponse>> retrieve(
                final String name, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(name, requestOptions).sendRawAsync();
        }

        /**
         * Update an existing workstation template. Only the owning org/user may edit; platform
         * templates are immutable via the API.
         *
         * @param name the {@code name} path parameter
         * @param updateWorkstationTemplateRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationTemplateResponse>> update(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationTemplateResponse>> update(
                final String name,
                final UpdateWorkstationTemplateRequest updateWorkstationTemplateRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(name, updateWorkstationTemplateRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Delete a workstation template. Only the owning org/user may delete.
         *
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(final String name) {
            return delete(name, RequestOptions.none());
        }

        /**
         * Delete a workstation template. Only the owning org/user may delete.
         *
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final String name, final RequestOptions requestOptions) {
            return sync.exchangeDelete(name, requestOptions).sendRawAsync();
        }
    }
}
