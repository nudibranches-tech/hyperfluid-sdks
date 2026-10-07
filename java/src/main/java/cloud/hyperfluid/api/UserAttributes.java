// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AddUserAttributeRequest;
import cloud.hyperfluid.models.ListUserAttributesResponse;
import cloud.hyperfluid.models.OrgUserAttributesResponse;
import cloud.hyperfluid.models.SetUserAttributesRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code user_attributes} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class UserAttributes {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public UserAttributes(HyperfluidHttpClient client) {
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
     * List all user attributes for an organization.
     *
     * <p>Returns all users and their attributes for the specified organization. This is useful for
     * administrative views showing all user access configurations. Only organization viewers and
     * above can access this endpoint.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public OrgUserAttributesResponse list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * List all user attributes for an organization.
     *
     * <p>Returns all users and their attributes for the specified organization. This is useful for
     * administrative views showing all user access configurations. Only organization viewers and
     * above can access this endpoint.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrgUserAttributesResponse list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrgUserAttributesResponse> exchangeList(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("user-attributes")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(OrgUserAttributesResponse.class);
    }

    /**
     * List all attributes for a user in an organization.
     *
     * <p>Returns all RLS attributes assigned to the user in the specified organization. Attributes
     * are in <code>namespace::value</code> format (e.g., <code>region::occitanie</code>).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @return the response body
     */
    public ListUserAttributesResponse listOrganizationUserAttributes(
            final UUID organizationId, final UUID userId) {
        return listOrganizationUserAttributes(organizationId, userId, RequestOptions.none());
    }

    /**
     * List all attributes for a user in an organization.
     *
     * <p>Returns all RLS attributes assigned to the user in the specified organization. Attributes
     * are in <code>namespace::value</code> format (e.g., <code>region::occitanie</code>).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ListUserAttributesResponse listOrganizationUserAttributes(
            final UUID organizationId, final UUID userId, final RequestOptions requestOptions) {
        return exchangeListOrganizationUserAttributes(organizationId, userId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ListUserAttributesResponse>
            exchangeListOrganizationUserAttributes(
                    final UUID organizationId,
                    final UUID userId,
                    final RequestOptions requestOptions) {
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
                        .addPathSegments("attributes")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(ListUserAttributesResponse.class);
    }

    /**
     * Set all attributes for a user (replaces existing).
     *
     * <p>Replaces all existing attributes for the user with the provided list. All attributes must
     * be in valid <code>namespace::value</code> format. Only organization owners can perform this
     * operation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param setUserAttributesRequest the request body
     */
    public void updateOrganizationUserAttributes(
            final UUID organizationId,
            final UUID userId,
            final SetUserAttributesRequest setUserAttributesRequest) {
        updateOrganizationUserAttributes(
                organizationId, userId, setUserAttributesRequest, RequestOptions.none());
    }

    /**
     * Set all attributes for a user (replaces existing).
     *
     * <p>Replaces all existing attributes for the user with the provided list. All attributes must
     * be in valid <code>namespace::value</code> format. Only organization owners can perform this
     * operation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param setUserAttributesRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateOrganizationUserAttributes(
            final UUID organizationId,
            final UUID userId,
            final SetUserAttributesRequest setUserAttributesRequest,
            final RequestOptions requestOptions) {
        exchangeUpdateOrganizationUserAttributes(
                        organizationId, userId, setUserAttributesRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateOrganizationUserAttributes(
            final UUID organizationId,
            final UUID userId,
            final SetUserAttributesRequest setUserAttributesRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(userId, "user_id");
        Objects.requireNonNull(setUserAttributesRequest, "body");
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
                        .addPathSegments("attributes")
                        .build();
        return client.call("PUT", url)
                .json(setUserAttributesRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Add a single attribute to a user.
     *
     * <p>Adds a new attribute to the user's existing attributes. The attribute must be in valid
     * <code>namespace::value</code> format. If the attribute already exists, this is a no-op. Only
     * organization owners can perform this operation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param addUserAttributeRequest the request body
     */
    public void createOrganizationUserAttribute(
            final UUID organizationId,
            final UUID userId,
            final AddUserAttributeRequest addUserAttributeRequest) {
        createOrganizationUserAttribute(
                organizationId, userId, addUserAttributeRequest, RequestOptions.none());
    }

    /**
     * Add a single attribute to a user.
     *
     * <p>Adds a new attribute to the user's existing attributes. The attribute must be in valid
     * <code>namespace::value</code> format. If the attribute already exists, this is a no-op. Only
     * organization owners can perform this operation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param addUserAttributeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void createOrganizationUserAttribute(
            final UUID organizationId,
            final UUID userId,
            final AddUserAttributeRequest addUserAttributeRequest,
            final RequestOptions requestOptions) {
        exchangeCreateOrganizationUserAttribute(
                        organizationId, userId, addUserAttributeRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCreateOrganizationUserAttribute(
            final UUID organizationId,
            final UUID userId,
            final AddUserAttributeRequest addUserAttributeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(userId, "user_id");
        Objects.requireNonNull(addUserAttributeRequest, "body");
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
                        .addPathSegments("attributes")
                        .build();
        return client.call("POST", url)
                .json(addUserAttributeRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Remove a single attribute from a user.
     *
     * <p>Removes the specified attribute from the user. The attribute path parameter must be
     * URL-encoded (e.g., <code>region%3A%3Aoccitanie</code>). Only organization owners can perform
     * this operation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param attribute the {@code attribute} path parameter
     */
    public void deleteOrganizationUserAttribute(
            final UUID organizationId, final UUID userId, final String attribute) {
        deleteOrganizationUserAttribute(organizationId, userId, attribute, RequestOptions.none());
    }

    /**
     * Remove a single attribute from a user.
     *
     * <p>Removes the specified attribute from the user. The attribute path parameter must be
     * URL-encoded (e.g., <code>region%3A%3Aoccitanie</code>). Only organization owners can perform
     * this operation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param attribute the {@code attribute} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationUserAttribute(
            final UUID organizationId,
            final UUID userId,
            final String attribute,
            final RequestOptions requestOptions) {
        exchangeDeleteOrganizationUserAttribute(organizationId, userId, attribute, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationUserAttribute(
            final UUID organizationId,
            final UUID userId,
            final String attribute,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(userId, "user_id");
        Objects.requireNonNull(attribute, "attribute");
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
                        .addPathSegments("attributes")
                        .addPathSegment(Utils.pathSegment("attribute", attribute))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List all user attributes for an organization.
         *
         * <p>Returns all users and their attributes for the specified organization. This is useful
         * for administrative views showing all user access configurations. Only organization
         * viewers and above can access this endpoint.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OrgUserAttributesResponse> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * List all user attributes for an organization.
         *
         * <p>Returns all users and their attributes for the specified organization. This is useful
         * for administrative views showing all user access configurations. Only organization
         * viewers and above can access this endpoint.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrgUserAttributesResponse> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return UserAttributes.this.exchangeList(organizationId, requestOptions).sendRaw();
        }

        /**
         * List all attributes for a user in an organization.
         *
         * <p>Returns all RLS attributes assigned to the user in the specified organization.
         * Attributes are in <code>namespace::value</code> format (e.g., <code>region::occitanie
         * </code>).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ListUserAttributesResponse> listOrganizationUserAttributes(
                final UUID organizationId, final UUID userId) {
            return listOrganizationUserAttributes(organizationId, userId, RequestOptions.none());
        }

        /**
         * List all attributes for a user in an organization.
         *
         * <p>Returns all RLS attributes assigned to the user in the specified organization.
         * Attributes are in <code>namespace::value</code> format (e.g., <code>region::occitanie
         * </code>).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ListUserAttributesResponse> listOrganizationUserAttributes(
                final UUID organizationId, final UUID userId, final RequestOptions requestOptions) {
            return UserAttributes.this
                    .exchangeListOrganizationUserAttributes(organizationId, userId, requestOptions)
                    .sendRaw();
        }

        /**
         * Set all attributes for a user (replaces existing).
         *
         * <p>Replaces all existing attributes for the user with the provided list. All attributes
         * must be in valid <code>namespace::value</code> format. Only organization owners can
         * perform this operation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param setUserAttributesRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationUserAttributes(
                final UUID organizationId,
                final UUID userId,
                final SetUserAttributesRequest setUserAttributesRequest) {
            return updateOrganizationUserAttributes(
                    organizationId, userId, setUserAttributesRequest, RequestOptions.none());
        }

        /**
         * Set all attributes for a user (replaces existing).
         *
         * <p>Replaces all existing attributes for the user with the provided list. All attributes
         * must be in valid <code>namespace::value</code> format. Only organization owners can
         * perform this operation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param setUserAttributesRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationUserAttributes(
                final UUID organizationId,
                final UUID userId,
                final SetUserAttributesRequest setUserAttributesRequest,
                final RequestOptions requestOptions) {
            return UserAttributes.this
                    .exchangeUpdateOrganizationUserAttributes(
                            organizationId, userId, setUserAttributesRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Add a single attribute to a user.
         *
         * <p>Adds a new attribute to the user's existing attributes. The attribute must be in valid
         * <code>namespace::value</code> format. If the attribute already exists, this is a no-op.
         * Only organization owners can perform this operation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param addUserAttributeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> createOrganizationUserAttribute(
                final UUID organizationId,
                final UUID userId,
                final AddUserAttributeRequest addUserAttributeRequest) {
            return createOrganizationUserAttribute(
                    organizationId, userId, addUserAttributeRequest, RequestOptions.none());
        }

        /**
         * Add a single attribute to a user.
         *
         * <p>Adds a new attribute to the user's existing attributes. The attribute must be in valid
         * <code>namespace::value</code> format. If the attribute already exists, this is a no-op.
         * Only organization owners can perform this operation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param addUserAttributeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> createOrganizationUserAttribute(
                final UUID organizationId,
                final UUID userId,
                final AddUserAttributeRequest addUserAttributeRequest,
                final RequestOptions requestOptions) {
            return UserAttributes.this
                    .exchangeCreateOrganizationUserAttribute(
                            organizationId, userId, addUserAttributeRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Remove a single attribute from a user.
         *
         * <p>Removes the specified attribute from the user. The attribute path parameter must be
         * URL-encoded (e.g., <code>region%3A%3Aoccitanie</code>). Only organization owners can
         * perform this operation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param attribute the {@code attribute} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationUserAttribute(
                final UUID organizationId, final UUID userId, final String attribute) {
            return deleteOrganizationUserAttribute(
                    organizationId, userId, attribute, RequestOptions.none());
        }

        /**
         * Remove a single attribute from a user.
         *
         * <p>Removes the specified attribute from the user. The attribute path parameter must be
         * URL-encoded (e.g., <code>region%3A%3Aoccitanie</code>). Only organization owners can
         * perform this operation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param attribute the {@code attribute} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationUserAttribute(
                final UUID organizationId,
                final UUID userId,
                final String attribute,
                final RequestOptions requestOptions) {
            return UserAttributes.this
                    .exchangeDeleteOrganizationUserAttribute(
                            organizationId, userId, attribute, requestOptions)
                    .sendRaw();
        }
    }
}
