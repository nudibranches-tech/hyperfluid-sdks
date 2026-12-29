// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateVirtualMachineUserCrdRequestBody;
import cloud.hyperfluid.models.PatchVirtualMachineUserRequestBody;
import cloud.hyperfluid.models.SortDir;
import cloud.hyperfluid.models.TagOptions;
import cloud.hyperfluid.models.VirtualMachineUserResponse;
import cloud.hyperfluid.models.VirtualMachineUserSort;
import cloud.hyperfluid.models.VirtualMachineUsersPage;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code virtual_machine_users} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class VirtualMachineUsers {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public VirtualMachineUsers(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param vmId the {@code vm_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public VirtualMachineUsersListOrganizationVirtualMachineUsersPage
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public VirtualMachineUsersListOrganizationVirtualMachineUsersPage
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public VirtualMachineUsersListOrganizationVirtualMachineUsersPage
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public VirtualMachineUsersListOrganizationVirtualMachineUsersPage
            listOrganizationVirtualMachineUsers(
                    final UUID organizationId,
                    final UUID vmId,
                    final VirtualMachineUsersListOrganizationVirtualMachineUsersOptions options,
                    final RequestOptions requestOptions) {
        return pageOfListOrganizationVirtualMachineUsers(
                exchangeListOrganizationVirtualMachineUsers(
                                organizationId, vmId, options, requestOptions)
                        .send(),
                organizationId,
                vmId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<VirtualMachineUsersPage>
            exchangeListOrganizationVirtualMachineUsers(
                    final UUID organizationId,
                    final UUID vmId,
                    final VirtualMachineUsersListOrganizationVirtualMachineUsersOptions options,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(vmId, "vm_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("virtual-machines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "vm_id",
                                        Utils.encodePathParam("vm_id", vmId, "simple", false)))
                        .addPathSegments("users");
        Long value1 = options.page().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("page", Utils.serializeQueryParam(value1));
        }
        Long value2 = options.limit().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value2));
        }
        String value3 = options.search().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("search", value3);
        }
        VirtualMachineUserSort value4 = options.sort().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("sort", Utils.serializeQueryParam(value4));
        }
        SortDir value5 = options.dir().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("dir", Utils.serializeQueryParam(value5));
        }
        List<String> value6 = options.tags().orElse(null);
        if (value6 != null) {
            Utils.addExplodedQueryParameter(url, "tags", value6);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(VirtualMachineUsersPage.class);
    }

    private VirtualMachineUsersListOrganizationVirtualMachineUsersPage
            pageOfListOrganizationVirtualMachineUsers(
                    VirtualMachineUsersPage response,
                    final UUID organizationId,
                    final UUID vmId,
                    final VirtualMachineUsersListOrganizationVirtualMachineUsersOptions options,
                    final RequestOptions requestOptions) {
        List<VirtualMachineUserResponse> items =
                itemsOfListOrganizationVirtualMachineUsers(response);
        Long next =
                nextOfListOrganizationVirtualMachineUsers(
                        response, items, options.page().orElse(0L));
        return new VirtualMachineUsersListOrganizationVirtualMachineUsersPage(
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

    static List<VirtualMachineUserResponse> itemsOfListOrganizationVirtualMachineUsers(
            VirtualMachineUsersPage response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfListOrganizationVirtualMachineUsers(
            VirtualMachineUsersPage response,
            List<VirtualMachineUserResponse> items,
            Long current) {
        if (items.isEmpty()) {
            return null;
        }
        return current + 1;
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param vmId the {@code vm_id} path parameter
     * @param createVirtualMachineUserCrdRequestBody the request body
     * @return the response body
     */
    public VirtualMachineUserResponse createCrd(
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
     * @return the response body
     */
    public VirtualMachineUserResponse createCrd(
            final UUID organizationId,
            final UUID vmId,
            final CreateVirtualMachineUserCrdRequestBody createVirtualMachineUserCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateCrd(
                        organizationId,
                        vmId,
                        createVirtualMachineUserCrdRequestBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<VirtualMachineUserResponse> exchangeCreateCrd(
            final UUID organizationId,
            final UUID vmId,
            final CreateVirtualMachineUserCrdRequestBody createVirtualMachineUserCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(vmId, "vm_id");
        Objects.requireNonNull(createVirtualMachineUserCrdRequestBody, "body");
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
                        .addPathSegments("virtual-machines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "vm_id",
                                        Utils.encodePathParam("vm_id", vmId, "simple", false)))
                        .addPathSegments("users/crd")
                        .build();
        return client.call("POST", url)
                .json(createVirtualMachineUserCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422",
                        "500")
                .options(requestOptions)
                .returning(VirtualMachineUserResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/tags}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param vmId the {@code vm_id} path parameter
     * @return the response body
     */
    public TagOptions listOrganizationVirtualMachineUsersTags(
            final UUID organizationId, final UUID vmId) {
        return listOrganizationVirtualMachineUsersTags(organizationId, vmId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/tags}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param vmId the {@code vm_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public TagOptions listOrganizationVirtualMachineUsersTags(
            final UUID organizationId, final UUID vmId, final RequestOptions requestOptions) {
        return exchangeListOrganizationVirtualMachineUsersTags(organizationId, vmId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<TagOptions> exchangeListOrganizationVirtualMachineUsersTags(
            final UUID organizationId, final UUID vmId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(vmId, "vm_id");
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
                        .addPathSegments("virtual-machines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "vm_id",
                                        Utils.encodePathParam("vm_id", vmId, "simple", false)))
                        .addPathSegments("users/tags")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(TagOptions.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param vmId the {@code vm_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @return the response body
     */
    public VirtualMachineUserResponse retrieveOrganizationVirtualMachineUser(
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
     * @return the response body
     */
    public VirtualMachineUserResponse retrieveOrganizationVirtualMachineUser(
            final UUID organizationId,
            final UUID vmId,
            final UUID userId,
            final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationVirtualMachineUser(
                        organizationId, vmId, userId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<VirtualMachineUserResponse>
            exchangeRetrieveOrganizationVirtualMachineUser(
                    final UUID organizationId,
                    final UUID vmId,
                    final UUID userId,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(vmId, "vm_id");
        Objects.requireNonNull(userId, "user_id");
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
                        .addPathSegments("virtual-machines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "vm_id",
                                        Utils.encodePathParam("vm_id", vmId, "simple", false)))
                        .addPathSegments("users")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "user_id",
                                        Utils.encodePathParam("user_id", userId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(VirtualMachineUserResponse.class);
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param vmId the {@code vm_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param patchVirtualMachineUserRequestBody the request body
     * @return the response body
     */
    public VirtualMachineUserResponse updateOrganizationVirtualMachineUser(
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
     * @return the response body
     */
    public VirtualMachineUserResponse updateOrganizationVirtualMachineUser(
            final UUID organizationId,
            final UUID vmId,
            final UUID userId,
            final PatchVirtualMachineUserRequestBody patchVirtualMachineUserRequestBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateOrganizationVirtualMachineUser(
                        organizationId,
                        vmId,
                        userId,
                        patchVirtualMachineUserRequestBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<VirtualMachineUserResponse>
            exchangeUpdateOrganizationVirtualMachineUser(
                    final UUID organizationId,
                    final UUID vmId,
                    final UUID userId,
                    final PatchVirtualMachineUserRequestBody patchVirtualMachineUserRequestBody,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(vmId, "vm_id");
        Objects.requireNonNull(userId, "user_id");
        Objects.requireNonNull(patchVirtualMachineUserRequestBody, "body");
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
                        .addPathSegments("virtual-machines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "vm_id",
                                        Utils.encodePathParam("vm_id", vmId, "simple", false)))
                        .addPathSegments("users")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "user_id",
                                        Utils.encodePathParam("user_id", userId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(patchVirtualMachineUserRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(VirtualMachineUserResponse.class);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param vmId the {@code vm_id} path parameter
     * @param userId the {@code user_id} path parameter
     */
    public void deleteOrganizationVirtualMachineUserCrd(
            final UUID organizationId, final UUID vmId, final UUID userId) {
        deleteOrganizationVirtualMachineUserCrd(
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
     */
    public void deleteOrganizationVirtualMachineUserCrd(
            final UUID organizationId,
            final UUID vmId,
            final UUID userId,
            final RequestOptions requestOptions) {
        exchangeDeleteOrganizationVirtualMachineUserCrd(
                        organizationId, vmId, userId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationVirtualMachineUserCrd(
            final UUID organizationId,
            final UUID vmId,
            final UUID userId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(vmId, "vm_id");
        Objects.requireNonNull(userId, "user_id");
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
                        .addPathSegments("virtual-machines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "vm_id",
                                        Utils.encodePathParam("vm_id", vmId, "simple", false)))
                        .addPathSegments("users")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "user_id",
                                        Utils.encodePathParam("user_id", userId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "422", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param vmId the {@code vm_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<VirtualMachineUsersListOrganizationVirtualMachineUsersPage>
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
         * @return the status, headers and page
         */
        public ApiResponse<VirtualMachineUsersListOrganizationVirtualMachineUsersPage>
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
         * @return the status, headers and page
         */
        public ApiResponse<VirtualMachineUsersListOrganizationVirtualMachineUsersPage>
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
         * @return the status, headers and page
         */
        public ApiResponse<VirtualMachineUsersListOrganizationVirtualMachineUsersPage>
                listOrganizationVirtualMachineUsers(
                        final UUID organizationId,
                        final UUID vmId,
                        final VirtualMachineUsersListOrganizationVirtualMachineUsersOptions options,
                        final RequestOptions requestOptions) {
            ApiResponse<VirtualMachineUsersPage> response =
                    exchangeListOrganizationVirtualMachineUsers(
                                    organizationId, vmId, options, requestOptions)
                            .sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListOrganizationVirtualMachineUsers(
                            response.body(), organizationId, vmId, options, requestOptions));
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param vmId the {@code vm_id} path parameter
         * @param createVirtualMachineUserCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineUserResponse> createCrd(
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
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineUserResponse> createCrd(
                final UUID organizationId,
                final UUID vmId,
                final CreateVirtualMachineUserCrdRequestBody createVirtualMachineUserCrdRequestBody,
                final RequestOptions requestOptions) {
            return VirtualMachineUsers.this
                    .exchangeCreateCrd(
                            organizationId,
                            vmId,
                            createVirtualMachineUserCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/tags}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param vmId the {@code vm_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<TagOptions> listOrganizationVirtualMachineUsersTags(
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
         * @return the status, headers and body
         */
        public ApiResponse<TagOptions> listOrganizationVirtualMachineUsersTags(
                final UUID organizationId, final UUID vmId, final RequestOptions requestOptions) {
            return VirtualMachineUsers.this
                    .exchangeListOrganizationVirtualMachineUsersTags(
                            organizationId, vmId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param vmId the {@code vm_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineUserResponse> retrieveOrganizationVirtualMachineUser(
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
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineUserResponse> retrieveOrganizationVirtualMachineUser(
                final UUID organizationId,
                final UUID vmId,
                final UUID userId,
                final RequestOptions requestOptions) {
            return VirtualMachineUsers.this
                    .exchangeRetrieveOrganizationVirtualMachineUser(
                            organizationId, vmId, userId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param vmId the {@code vm_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param patchVirtualMachineUserRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineUserResponse> updateOrganizationVirtualMachineUser(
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
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineUserResponse> updateOrganizationVirtualMachineUser(
                final UUID organizationId,
                final UUID vmId,
                final UUID userId,
                final PatchVirtualMachineUserRequestBody patchVirtualMachineUserRequestBody,
                final RequestOptions requestOptions) {
            return VirtualMachineUsers.this
                    .exchangeUpdateOrganizationVirtualMachineUser(
                            organizationId,
                            vmId,
                            userId,
                            patchVirtualMachineUserRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param vmId the {@code vm_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationVirtualMachineUserCrd(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationVirtualMachineUserCrd(
                final UUID organizationId,
                final UUID vmId,
                final UUID userId,
                final RequestOptions requestOptions) {
            return VirtualMachineUsers.this
                    .exchangeDeleteOrganizationVirtualMachineUserCrd(
                            organizationId, vmId, userId, requestOptions)
                    .sendRaw();
        }
    }
}
