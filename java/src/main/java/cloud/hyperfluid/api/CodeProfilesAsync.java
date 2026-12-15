// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CodeProfileResponse;
import cloud.hyperfluid.models.UpsertCodeProfileRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code code.profiles} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CodeProfilesAsync {
    private final CodeProfiles sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CodeProfilesAsync(CodeProfiles sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeProfileResponse>> list(
            final UUID organizationId, final UUID harborId) {
        return list(
                organizationId, harborId, CodeProfilesListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeProfileResponse>> list(
            final UUID organizationId, final UUID harborId, final CodeProfilesListOptions options) {
        return list(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeProfileResponse>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return list(organizationId, harborId, CodeProfilesListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeProfileResponse>> list(
            final UUID organizationId,
            final UUID harborId,
            final CodeProfilesListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param upsertCodeProfileRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<CodeProfileResponse> create(
            final UUID organizationId,
            final UUID harborId,
            final UpsertCodeProfileRequest upsertCodeProfileRequest) {
        return create(organizationId, harborId, upsertCodeProfileRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param upsertCodeProfileRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CodeProfileResponse> create(
            final UUID organizationId,
            final UUID harborId,
            final UpsertCodeProfileRequest upsertCodeProfileRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, harborId, upsertCodeProfileRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CodeProfileResponse> retrieve(
            final UUID organizationId, final UUID harborId, final String name) {
        return retrieve(organizationId, harborId, name, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CodeProfileResponse> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, name, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param upsertCodeProfileRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<CodeProfileResponse> update(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final UpsertCodeProfileRequest upsertCodeProfileRequest) {
        return update(
                organizationId, harborId, name, upsertCodeProfileRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param upsertCodeProfileRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CodeProfileResponse> update(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final UpsertCodeProfileRequest upsertCodeProfileRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, harborId, name, upsertCodeProfileRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}}.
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
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}}.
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
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeProfileResponse>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(
                    organizationId,
                    harborId,
                    CodeProfilesListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeProfileResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final CodeProfilesListOptions options) {
            return list(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeProfileResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return list(organizationId, harborId, CodeProfilesListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeProfileResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final CodeProfilesListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param upsertCodeProfileRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeProfileResponse>> create(
                final UUID organizationId,
                final UUID harborId,
                final UpsertCodeProfileRequest upsertCodeProfileRequest) {
            return create(
                    organizationId, harborId, upsertCodeProfileRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param upsertCodeProfileRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeProfileResponse>> create(
                final UUID organizationId,
                final UUID harborId,
                final UpsertCodeProfileRequest upsertCodeProfileRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, harborId, upsertCodeProfileRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeProfileResponse>> retrieve(
                final UUID organizationId, final UUID harborId, final String name) {
            return retrieve(organizationId, harborId, name, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeProfileResponse>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, name, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param upsertCodeProfileRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeProfileResponse>> update(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final UpsertCodeProfileRequest upsertCodeProfileRequest) {
            return update(
                    organizationId,
                    harborId,
                    name,
                    upsertCodeProfileRequest,
                    RequestOptions.none());
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param upsertCodeProfileRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeProfileResponse>> update(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final UpsertCodeProfileRequest upsertCodeProfileRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId,
                            harborId,
                            name,
                            upsertCodeProfileRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}}.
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
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}}.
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
