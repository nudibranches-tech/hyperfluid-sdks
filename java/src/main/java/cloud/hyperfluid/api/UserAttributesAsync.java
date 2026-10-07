// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AddUserAttributeRequest;
import cloud.hyperfluid.models.ListUserAttributesResponse;
import cloud.hyperfluid.models.OrgUserAttributesResponse;
import cloud.hyperfluid.models.SetUserAttributesRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code user_attributes} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class UserAttributesAsync {
    private final UserAttributes sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public UserAttributesAsync(UserAttributes sync) {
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
     * List all user attributes for an organization.
     *
     * <p>Returns all users and their attributes for the specified organization. This is useful for
     * administrative views showing all user access configurations. Only organization viewers and
     * above can access this endpoint.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<OrgUserAttributesResponse> list(final UUID organizationId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<OrgUserAttributesResponse> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * List all attributes for a user in an organization.
     *
     * <p>Returns all RLS attributes assigned to the user in the specified organization. Attributes
     * are in <code>namespace::value</code> format (e.g., <code>region::occitanie</code>).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ListUserAttributesResponse> listOrganizationUserAttributes(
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
     * @return the response body, once received
     */
    public CompletableFuture<ListUserAttributesResponse> listOrganizationUserAttributes(
            final UUID organizationId, final UUID userId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationUserAttributes(organizationId, userId, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationUserAttributes(
            final UUID organizationId,
            final UUID userId,
            final SetUserAttributesRequest setUserAttributesRequest) {
        return updateOrganizationUserAttributes(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationUserAttributes(
            final UUID organizationId,
            final UUID userId,
            final SetUserAttributesRequest setUserAttributesRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationUserAttributes(
                        organizationId, userId, setUserAttributesRequest, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> createOrganizationUserAttribute(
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
     * <code>namespace::value</code> format. If the attribute already exists, this is a no-op. Only
     * organization owners can perform this operation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param addUserAttributeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> createOrganizationUserAttribute(
            final UUID organizationId,
            final UUID userId,
            final AddUserAttributeRequest addUserAttributeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateOrganizationUserAttribute(
                        organizationId, userId, addUserAttributeRequest, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationUserAttribute(
            final UUID organizationId, final UUID userId, final String attribute) {
        return deleteOrganizationUserAttribute(
                organizationId, userId, attribute, RequestOptions.none());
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationUserAttribute(
            final UUID organizationId,
            final UUID userId,
            final String attribute,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationUserAttribute(
                        organizationId, userId, attribute, requestOptions)
                .sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgUserAttributesResponse>> list(
                final UUID organizationId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgUserAttributesResponse>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListUserAttributesResponse>>
                listOrganizationUserAttributes(final UUID organizationId, final UUID userId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListUserAttributesResponse>>
                listOrganizationUserAttributes(
                        final UUID organizationId,
                        final UUID userId,
                        final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationUserAttributes(
                            organizationId, userId, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOrganizationUserAttributes(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOrganizationUserAttributes(
                final UUID organizationId,
                final UUID userId,
                final SetUserAttributesRequest setUserAttributesRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationUserAttributes(
                            organizationId, userId, setUserAttributesRequest, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> createOrganizationUserAttribute(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> createOrganizationUserAttribute(
                final UUID organizationId,
                final UUID userId,
                final AddUserAttributeRequest addUserAttributeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateOrganizationUserAttribute(
                            organizationId, userId, addUserAttributeRequest, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationUserAttribute(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationUserAttribute(
                final UUID organizationId,
                final UUID userId,
                final String attribute,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationUserAttribute(
                            organizationId, userId, attribute, requestOptions)
                    .sendRawAsync();
        }
    }
}
