// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateVirtualMachineUserCrdRequestBody;
import cloud.hyperfluid.models.PatchVirtualMachineUserRequestBody;
import cloud.hyperfluid.models.TagOptions;
import cloud.hyperfluid.models.VirtualMachineUserResponse;
import cloud.hyperfluid.models.VirtualMachineUsersPage;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code virtual_machine_users} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class VirtualMachineUsersAsync {
    private final VirtualMachineUsers sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public VirtualMachineUsersAsync(VirtualMachineUsers sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param vmId the {@code vm_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<VirtualMachineUsersListOrganizationVirtualMachineUsersAsyncPage>
            listOrganizationVirtualMachineUsers(final UUID organizationId, final UUID vmId) {
        return listOrganizationVirtualMachineUsers(
                organizationId,
                vmId,
                VirtualMachineUsersListOrganizationVirtualMachineUsersOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param vmId the {@code vm_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<VirtualMachineUsersListOrganizationVirtualMachineUsersAsyncPage>
            listOrganizationVirtualMachineUsers(
                    final UUID organizationId,
                    final UUID vmId,
                    final VirtualMachineUsersListOrganizationVirtualMachineUsersOptions options) {
        return listOrganizationVirtualMachineUsers(
                organizationId, vmId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param vmId the {@code vm_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<VirtualMachineUsersListOrganizationVirtualMachineUsersAsyncPage>
            listOrganizationVirtualMachineUsers(
                    final UUID organizationId,
                    final UUID vmId,
                    final RequestOptions requestOptions) {
        return listOrganizationVirtualMachineUsers(
                organizationId,
                vmId,
                VirtualMachineUsersListOrganizationVirtualMachineUsersOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param vmId the {@code vm_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<VirtualMachineUsersListOrganizationVirtualMachineUsersAsyncPage>
            listOrganizationVirtualMachineUsers(
                    final UUID organizationId,
                    final UUID vmId,
                    final VirtualMachineUsersListOrganizationVirtualMachineUsersOptions options,
                    final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationVirtualMachineUsers(
                        organizationId, vmId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfListOrganizationVirtualMachineUsers(
                                        response, organizationId, vmId, options, requestOptions));
    }

    private VirtualMachineUsersListOrganizationVirtualMachineUsersAsyncPage
            pageOfListOrganizationVirtualMachineUsers(
                    VirtualMachineUsersPage response,
                    final UUID organizationId,
                    final UUID vmId,
                    final VirtualMachineUsersListOrganizationVirtualMachineUsersOptions options,
                    final RequestOptions requestOptions) {
        List<VirtualMachineUserResponse> items =
                VirtualMachineUsers.itemsOfListOrganizationVirtualMachineUsers(response);
        Long next =
                VirtualMachineUsers.nextOfListOrganizationVirtualMachineUsers(
                        response, items, options.page().orElse(0L));
        return new VirtualMachineUsersListOrganizationVirtualMachineUsersAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listOrganizationVirtualMachineUsers(
                                        organizationId,
                                        vmId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param vmId the {@code vm_id} path parameter
     * @param createVirtualMachineUserCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineUserResponse> createCrd(
            final UUID organizationId,
            final UUID vmId,
            final CreateVirtualMachineUserCrdRequestBody createVirtualMachineUserCrdRequestBody) {
        return createCrd(
                organizationId,
                vmId,
                createVirtualMachineUserCrdRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param vmId the {@code vm_id} path parameter
     * @param createVirtualMachineUserCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineUserResponse> createCrd(
            final UUID organizationId,
            final UUID vmId,
            final CreateVirtualMachineUserCrdRequestBody createVirtualMachineUserCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(
                        organizationId,
                        vmId,
                        createVirtualMachineUserCrdRequestBody,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/tags}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param vmId the {@code vm_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<TagOptions> listOrganizationVirtualMachineUsersTags(
            final UUID organizationId, final UUID vmId) {
        return listOrganizationVirtualMachineUsersTags(organizationId, vmId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/tags}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param vmId the {@code vm_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<TagOptions> listOrganizationVirtualMachineUsersTags(
            final UUID organizationId, final UUID vmId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationVirtualMachineUsersTags(
                        organizationId, vmId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param vmId the {@code vm_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineUserResponse> retrieveOrganizationVirtualMachineUser(
            final UUID organizationId, final UUID vmId, final UUID userId) {
        return retrieveOrganizationVirtualMachineUser(
                organizationId, vmId, userId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param vmId the {@code vm_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineUserResponse> retrieveOrganizationVirtualMachineUser(
            final UUID organizationId,
            final UUID vmId,
            final UUID userId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationVirtualMachineUser(
                        organizationId, vmId, userId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param vmId the {@code vm_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param patchVirtualMachineUserRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineUserResponse> updateOrganizationVirtualMachineUser(
            final UUID organizationId,
            final UUID vmId,
            final UUID userId,
            final PatchVirtualMachineUserRequestBody patchVirtualMachineUserRequestBody) {
        return updateOrganizationVirtualMachineUser(
                organizationId,
                vmId,
                userId,
                patchVirtualMachineUserRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param vmId the {@code vm_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param patchVirtualMachineUserRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineUserResponse> updateOrganizationVirtualMachineUser(
            final UUID organizationId,
            final UUID vmId,
            final UUID userId,
            final PatchVirtualMachineUserRequestBody patchVirtualMachineUserRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationVirtualMachineUser(
                        organizationId,
                        vmId,
                        userId,
                        patchVirtualMachineUserRequestBody,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param vmId the {@code vm_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationVirtualMachineUserCrd(
            final UUID organizationId, final UUID vmId, final UUID userId) {
        return deleteOrganizationVirtualMachineUserCrd(
                organizationId, vmId, userId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param vmId the {@code vm_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationVirtualMachineUserCrd(
            final UUID organizationId,
            final UUID vmId,
            final UUID userId,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationVirtualMachineUserCrd(
                        organizationId, vmId, userId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param vmId the {@code vm_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<
                                VirtualMachineUsersListOrganizationVirtualMachineUsersAsyncPage>>
                listOrganizationVirtualMachineUsers(final UUID organizationId, final UUID vmId) {
            return listOrganizationVirtualMachineUsers(
                    organizationId,
                    vmId,
                    VirtualMachineUsersListOrganizationVirtualMachineUsersOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param vmId the {@code vm_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<
                                VirtualMachineUsersListOrganizationVirtualMachineUsersAsyncPage>>
                listOrganizationVirtualMachineUsers(
                        final UUID organizationId,
                        final UUID vmId,
                        final VirtualMachineUsersListOrganizationVirtualMachineUsersOptions
                                options) {
            return listOrganizationVirtualMachineUsers(
                    organizationId, vmId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param vmId the {@code vm_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<
                                VirtualMachineUsersListOrganizationVirtualMachineUsersAsyncPage>>
                listOrganizationVirtualMachineUsers(
                        final UUID organizationId,
                        final UUID vmId,
                        final RequestOptions requestOptions) {
            return listOrganizationVirtualMachineUsers(
                    organizationId,
                    vmId,
                    VirtualMachineUsersListOrganizationVirtualMachineUsersOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param vmId the {@code vm_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<
                                VirtualMachineUsersListOrganizationVirtualMachineUsersAsyncPage>>
                listOrganizationVirtualMachineUsers(
                        final UUID organizationId,
                        final UUID vmId,
                        final VirtualMachineUsersListOrganizationVirtualMachineUsersOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationVirtualMachineUsers(
                            organizationId, vmId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListOrganizationVirtualMachineUsers(
                                                    response.body(),
                                                    organizationId,
                                                    vmId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param vmId the {@code vm_id} path parameter
         * @param createVirtualMachineUserCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineUserResponse>> createCrd(
                final UUID organizationId,
                final UUID vmId,
                final CreateVirtualMachineUserCrdRequestBody
                        createVirtualMachineUserCrdRequestBody) {
            return createCrd(
                    organizationId,
                    vmId,
                    createVirtualMachineUserCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param vmId the {@code vm_id} path parameter
         * @param createVirtualMachineUserCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineUserResponse>> createCrd(
                final UUID organizationId,
                final UUID vmId,
                final CreateVirtualMachineUserCrdRequestBody createVirtualMachineUserCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(
                            organizationId,
                            vmId,
                            createVirtualMachineUserCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/tags}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param vmId the {@code vm_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TagOptions>> listOrganizationVirtualMachineUsersTags(
                final UUID organizationId, final UUID vmId) {
            return listOrganizationVirtualMachineUsersTags(
                    organizationId, vmId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/tags}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param vmId the {@code vm_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TagOptions>> listOrganizationVirtualMachineUsersTags(
                final UUID organizationId, final UUID vmId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationVirtualMachineUsersTags(
                            organizationId, vmId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param vmId the {@code vm_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineUserResponse>>
                retrieveOrganizationVirtualMachineUser(
                        final UUID organizationId, final UUID vmId, final UUID userId) {
            return retrieveOrganizationVirtualMachineUser(
                    organizationId, vmId, userId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param vmId the {@code vm_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineUserResponse>>
                retrieveOrganizationVirtualMachineUser(
                        final UUID organizationId,
                        final UUID vmId,
                        final UUID userId,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationVirtualMachineUser(
                            organizationId, vmId, userId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param vmId the {@code vm_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param patchVirtualMachineUserRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineUserResponse>>
                updateOrganizationVirtualMachineUser(
                        final UUID organizationId,
                        final UUID vmId,
                        final UUID userId,
                        final PatchVirtualMachineUserRequestBody
                                patchVirtualMachineUserRequestBody) {
            return updateOrganizationVirtualMachineUser(
                    organizationId,
                    vmId,
                    userId,
                    patchVirtualMachineUserRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param vmId the {@code vm_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param patchVirtualMachineUserRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineUserResponse>>
                updateOrganizationVirtualMachineUser(
                        final UUID organizationId,
                        final UUID vmId,
                        final UUID userId,
                        final PatchVirtualMachineUserRequestBody patchVirtualMachineUserRequestBody,
                        final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationVirtualMachineUser(
                            organizationId,
                            vmId,
                            userId,
                            patchVirtualMachineUserRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param vmId the {@code vm_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationVirtualMachineUserCrd(
                final UUID organizationId, final UUID vmId, final UUID userId) {
            return deleteOrganizationVirtualMachineUserCrd(
                    organizationId, vmId, userId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param vmId the {@code vm_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationVirtualMachineUserCrd(
                final UUID organizationId,
                final UUID vmId,
                final UUID userId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationVirtualMachineUserCrd(
                            organizationId, vmId, userId, requestOptions)
                    .sendRawAsync();
        }
    }
}
