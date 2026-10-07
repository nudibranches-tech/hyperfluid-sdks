// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AddUser;
import cloud.hyperfluid.models.CreateUser;
import cloud.hyperfluid.models.User;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code handlers} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Handlers {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Handlers(HyperfluidHttpClient client) {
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
     * {@code DELETE /api/v1/data-containers/{data_container_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     */
    public void deleteDataContainer(final UUID dataContainerId) {
        deleteDataContainer(dataContainerId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/data-containers/{data_container_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteDataContainer(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        exchangeDeleteDataContainer(dataContainerId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteDataContainer(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-containers")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_container_id",
                                        Utils.encodePathParam(
                                                "data_container_id",
                                                dataContainerId,
                                                "simple",
                                                false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param addUser the request body
     * @return the response body
     */
    public User createOrganizationUser(final UUID organizationId, final AddUser addUser) {
        return createOrganizationUser(organizationId, addUser, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param addUser the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public User createOrganizationUser(
            final UUID organizationId, final AddUser addUser, final RequestOptions requestOptions) {
        return exchangeCreateOrganizationUser(organizationId, addUser, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<User> exchangeCreateOrganizationUser(
            final UUID organizationId, final AddUser addUser, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(addUser, "body");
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
                        .addPathSegments("users")
                        .build();
        return client.call("POST", url)
                .json(addUser)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "500")
                .options(requestOptions)
                .returning(User.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/users/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     */
    public void deleteOrganizationUser(final UUID organizationId, final UUID userId) {
        deleteOrganizationUser(organizationId, userId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/users/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationUser(
            final UUID organizationId, final UUID userId, final RequestOptions requestOptions) {
        exchangeDeleteOrganizationUser(organizationId, userId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationUser(
            final UUID organizationId, final UUID userId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("users")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "user_id",
                                        Utils.encodePathParam("user_id", userId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/v1/users}.
     *
     * @param createUser the request body
     * @return the response body
     */
    public User createUser(final CreateUser createUser) {
        return createUser(createUser, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/users}.
     *
     * @param createUser the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public User createUser(final CreateUser createUser, final RequestOptions requestOptions) {
        return exchangeCreateUser(createUser, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<User> exchangeCreateUser(
            final CreateUser createUser, final RequestOptions requestOptions) {
        Objects.requireNonNull(createUser, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/users").build();
        return client.call("POST", url)
                .json(createUser)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(User.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code DELETE /api/v1/data-containers/{data_container_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDataContainer(final UUID dataContainerId) {
            return deleteDataContainer(dataContainerId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/data-containers/{data_container_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDataContainer(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return Handlers.this
                    .exchangeDeleteDataContainer(dataContainerId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param addUser the request body
         * @return the status, headers and body
         */
        public ApiResponse<User> createOrganizationUser(
                final UUID organizationId, final AddUser addUser) {
            return createOrganizationUser(organizationId, addUser, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param addUser the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<User> createOrganizationUser(
                final UUID organizationId,
                final AddUser addUser,
                final RequestOptions requestOptions) {
            return Handlers.this
                    .exchangeCreateOrganizationUser(organizationId, addUser, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/users/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationUser(
                final UUID organizationId, final UUID userId) {
            return deleteOrganizationUser(organizationId, userId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/users/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationUser(
                final UUID organizationId, final UUID userId, final RequestOptions requestOptions) {
            return Handlers.this
                    .exchangeDeleteOrganizationUser(organizationId, userId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/users}.
         *
         * @param createUser the request body
         * @return the status, headers and body
         */
        public ApiResponse<User> createUser(final CreateUser createUser) {
            return createUser(createUser, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/users}.
         *
         * @param createUser the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<User> createUser(
                final CreateUser createUser, final RequestOptions requestOptions) {
            return Handlers.this.exchangeCreateUser(createUser, requestOptions).sendRaw();
        }
    }
}
