// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.PagePoolUser;
import cloud.hyperfluid.models.PoolUser;
import cloud.hyperfluid.models.UserInvite;
import cloud.hyperfluid.models.UserUpdate;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code user_pools.users} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class UserPoolsUsers {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public UserPoolsUsers(HyperfluidHttpClient client) {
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
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @return the response body
     */
    public PagePoolUser list(
            final UUID organizationId, final UUID harborId, final String poolName) {
        return list(
                organizationId,
                harborId,
                poolName,
                UserPoolsUsersListOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public PagePoolUser list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final UserPoolsUsersListOptions options) {
        return list(organizationId, harborId, poolName, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PagePoolUser list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final RequestOptions requestOptions) {
        return list(
                organizationId,
                harborId,
                poolName,
                UserPoolsUsersListOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PagePoolUser list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final UserPoolsUsersListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, poolName, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PagePoolUser> exchangeList(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final UserPoolsUsersListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("users");
        String value1 = options.search().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("search", value1);
        }
        Integer value2 = options.first().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("first", Utils.serializeQueryParam(value2));
        }
        Integer value3 = options.max().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("max", Utils.serializeQueryParam(value3));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(PagePoolUser.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param userInvite the request body
     * @return the response body
     */
    public PoolUser create(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final UserInvite userInvite) {
        return create(organizationId, harborId, poolName, userInvite, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param userInvite the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PoolUser create(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final UserInvite userInvite,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, harborId, poolName, userInvite, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<PoolUser> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final UserInvite userInvite,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(userInvite, "body");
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
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("users")
                        .build();
        return client.call("POST", url)
                .json(userInvite)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409", "429")
                .options(requestOptions)
                .returning(PoolUser.class);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param userId the {@code user_id} path parameter
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String userId) {
        delete(organizationId, harborId, poolName, userId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param userId the {@code user_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String userId,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, harborId, poolName, userId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String userId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("users")
                        .addPathSegment(Utils.pathSegment("user_id", userId))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param userId the {@code user_id} path parameter
     * @param userUpdate the request body
     * @return the response body
     */
    public PoolUser update(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String userId,
            final UserUpdate userUpdate) {
        return update(
                organizationId, harborId, poolName, userId, userUpdate, RequestOptions.none());
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param userId the {@code user_id} path parameter
     * @param userUpdate the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PoolUser update(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String userId,
            final UserUpdate userUpdate,
            final RequestOptions requestOptions) {
        return exchangeUpdate(
                        organizationId, harborId, poolName, userId, userUpdate, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<PoolUser> exchangeUpdate(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String userId,
            final UserUpdate userUpdate,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(userId, "user_id");
        Objects.requireNonNull(userUpdate, "body");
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
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("users")
                        .addPathSegment(Utils.pathSegment("user_id", userId))
                        .build();
        return client.call("PATCH", url)
                .json(userUpdate)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(PoolUser.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}/password-reset}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param userId the {@code user_id} path parameter
     */
    public void passwordReset(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String userId) {
        passwordReset(organizationId, harborId, poolName, userId, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}/password-reset}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param userId the {@code user_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void passwordReset(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String userId,
            final RequestOptions requestOptions) {
        exchangePasswordReset(organizationId, harborId, poolName, userId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangePasswordReset(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String userId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("users")
                        .addPathSegment(Utils.pathSegment("user_id", userId))
                        .addPathSegments("password-reset")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PagePoolUser> list(
                final UUID organizationId, final UUID harborId, final String poolName) {
            return list(
                    organizationId,
                    harborId,
                    poolName,
                    UserPoolsUsersListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<PagePoolUser> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final UserPoolsUsersListOptions options) {
            return list(organizationId, harborId, poolName, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PagePoolUser> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final RequestOptions requestOptions) {
            return list(
                    organizationId,
                    harborId,
                    poolName,
                    UserPoolsUsersListOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PagePoolUser> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final UserPoolsUsersListOptions options,
                final RequestOptions requestOptions) {
            return UserPoolsUsers.this
                    .exchangeList(organizationId, harborId, poolName, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param userInvite the request body
         * @return the status, headers and body
         */
        public ApiResponse<PoolUser> create(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final UserInvite userInvite) {
            return create(organizationId, harborId, poolName, userInvite, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param userInvite the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PoolUser> create(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final UserInvite userInvite,
                final RequestOptions requestOptions) {
            return UserPoolsUsers.this
                    .exchangeCreate(organizationId, harborId, poolName, userInvite, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String userId) {
            return delete(organizationId, harborId, poolName, userId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param userId the {@code user_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String userId,
                final RequestOptions requestOptions) {
            return UserPoolsUsers.this
                    .exchangeDelete(organizationId, harborId, poolName, userId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param userId the {@code user_id} path parameter
         * @param userUpdate the request body
         * @return the status, headers and body
         */
        public ApiResponse<PoolUser> update(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String userId,
                final UserUpdate userUpdate) {
            return update(
                    organizationId, harborId, poolName, userId, userUpdate, RequestOptions.none());
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param userId the {@code user_id} path parameter
         * @param userUpdate the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PoolUser> update(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String userId,
                final UserUpdate userUpdate,
                final RequestOptions requestOptions) {
            return UserPoolsUsers.this
                    .exchangeUpdate(
                            organizationId, harborId, poolName, userId, userUpdate, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}/password-reset}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> passwordReset(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String userId) {
            return passwordReset(organizationId, harborId, poolName, userId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}/password-reset}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param userId the {@code user_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> passwordReset(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String userId,
                final RequestOptions requestOptions) {
            return UserPoolsUsers.this
                    .exchangePasswordReset(
                            organizationId, harborId, poolName, userId, requestOptions)
                    .sendRaw();
        }
    }
}
