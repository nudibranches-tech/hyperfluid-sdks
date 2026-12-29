// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.EnrollIdentityLoginRequest;
import cloud.hyperfluid.models.IdentityLoginInfo;
import cloud.hyperfluid.models.IssueTemporaryPasswordRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code managed_postgresql_identity_login} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ManagedPostgresqlIdentityLoginAsync {
    private final ManagedPostgresqlIdentityLogin sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ManagedPostgresqlIdentityLoginAsync(ManagedPostgresqlIdentityLogin sync) {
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
     * What the caller needs to sign in to this database with the organization account.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<IdentityLoginInfo> retrieveOrganizationManagedPostgresqlIdentityLogin(
            final UUID organizationId, final UUID instanceId) {
        return retrieveOrganizationManagedPostgresqlIdentityLogin(
                organizationId, instanceId, RequestOptions.none());
    }

    /**
     * What the caller needs to sign in to this database with the organization account.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IdentityLoginInfo> retrieveOrganizationManagedPostgresqlIdentityLogin(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationManagedPostgresqlIdentityLogin(
                        organizationId, instanceId, requestOptions)
                .sendAsync();
    }

    /**
     * Ask for a database role for the caller, named after their account.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param enrollIdentityLoginRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<IdentityLoginInfo>
            updateOrganizationManagedPostgresqlIdentityLoginEnrollment(
                    final UUID organizationId,
                    final UUID instanceId,
                    final EnrollIdentityLoginRequest enrollIdentityLoginRequest) {
        return updateOrganizationManagedPostgresqlIdentityLoginEnrollment(
                organizationId, instanceId, enrollIdentityLoginRequest, RequestOptions.none());
    }

    /**
     * Ask for a database role for the caller, named after their account.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param enrollIdentityLoginRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IdentityLoginInfo>
            updateOrganizationManagedPostgresqlIdentityLoginEnrollment(
                    final UUID organizationId,
                    final UUID instanceId,
                    final EnrollIdentityLoginRequest enrollIdentityLoginRequest,
                    final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationManagedPostgresqlIdentityLoginEnrollment(
                        organizationId, instanceId, enrollIdentityLoginRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Give up the caller's own database role.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationManagedPostgresqlIdentityLoginEnrollment(
            final UUID organizationId, final UUID instanceId) {
        return deleteOrganizationManagedPostgresqlIdentityLoginEnrollment(
                organizationId, instanceId, RequestOptions.none());
    }

    /**
     * Give up the caller's own database role.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationManagedPostgresqlIdentityLoginEnrollment(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationManagedPostgresqlIdentityLoginEnrollment(
                        organizationId, instanceId, requestOptions)
                .sendAsync();
    }

    /**
     * Give the caller a temporary password for this database, in place of the one they had. Enrols
     * them if they were not.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param issueTemporaryPasswordRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<IdentityLoginInfo>
            updateOrganizationManagedPostgresqlIdentityLoginPassword(
                    final UUID organizationId,
                    final UUID instanceId,
                    final IssueTemporaryPasswordRequest issueTemporaryPasswordRequest) {
        return updateOrganizationManagedPostgresqlIdentityLoginPassword(
                organizationId, instanceId, issueTemporaryPasswordRequest, RequestOptions.none());
    }

    /**
     * Give the caller a temporary password for this database, in place of the one they had. Enrols
     * them if they were not.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param issueTemporaryPasswordRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IdentityLoginInfo>
            updateOrganizationManagedPostgresqlIdentityLoginPassword(
                    final UUID organizationId,
                    final UUID instanceId,
                    final IssueTemporaryPasswordRequest issueTemporaryPasswordRequest,
                    final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationManagedPostgresqlIdentityLoginPassword(
                        organizationId, instanceId, issueTemporaryPasswordRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Give up the caller's temporary password before its end.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> revokeManagedPostgresqlTemporaryPassword(
            final UUID organizationId, final UUID instanceId) {
        return revokeManagedPostgresqlTemporaryPassword(
                organizationId,
                instanceId,
                ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions
                        .none(),
                RequestOptions.none());
    }

    /**
     * Give up the caller's temporary password before its end.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Void> revokeManagedPostgresqlTemporaryPassword(
            final UUID organizationId,
            final UUID instanceId,
            final ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions
                    options) {
        return revokeManagedPostgresqlTemporaryPassword(
                organizationId, instanceId, options, RequestOptions.none());
    }

    /**
     * Give up the caller's temporary password before its end.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> revokeManagedPostgresqlTemporaryPassword(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return revokeManagedPostgresqlTemporaryPassword(
                organizationId,
                instanceId,
                ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions
                        .none(),
                requestOptions);
    }

    /**
     * Give up the caller's temporary password before its end.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> revokeManagedPostgresqlTemporaryPassword(
            final UUID organizationId,
            final UUID instanceId,
            final ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions
                    options,
            final RequestOptions requestOptions) {
        return sync.exchangeRevokeManagedPostgresqlTemporaryPassword(
                        organizationId, instanceId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * What the caller needs to sign in to this database with the organization account.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IdentityLoginInfo>>
                retrieveOrganizationManagedPostgresqlIdentityLogin(
                        final UUID organizationId, final UUID instanceId) {
            return retrieveOrganizationManagedPostgresqlIdentityLogin(
                    organizationId, instanceId, RequestOptions.none());
        }

        /**
         * What the caller needs to sign in to this database with the organization account.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IdentityLoginInfo>>
                retrieveOrganizationManagedPostgresqlIdentityLogin(
                        final UUID organizationId,
                        final UUID instanceId,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationManagedPostgresqlIdentityLogin(
                            organizationId, instanceId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Ask for a database role for the caller, named after their account.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param enrollIdentityLoginRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IdentityLoginInfo>>
                updateOrganizationManagedPostgresqlIdentityLoginEnrollment(
                        final UUID organizationId,
                        final UUID instanceId,
                        final EnrollIdentityLoginRequest enrollIdentityLoginRequest) {
            return updateOrganizationManagedPostgresqlIdentityLoginEnrollment(
                    organizationId, instanceId, enrollIdentityLoginRequest, RequestOptions.none());
        }

        /**
         * Ask for a database role for the caller, named after their account.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param enrollIdentityLoginRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IdentityLoginInfo>>
                updateOrganizationManagedPostgresqlIdentityLoginEnrollment(
                        final UUID organizationId,
                        final UUID instanceId,
                        final EnrollIdentityLoginRequest enrollIdentityLoginRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationManagedPostgresqlIdentityLoginEnrollment(
                            organizationId, instanceId, enrollIdentityLoginRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Give up the caller's own database role.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>>
                deleteOrganizationManagedPostgresqlIdentityLoginEnrollment(
                        final UUID organizationId, final UUID instanceId) {
            return deleteOrganizationManagedPostgresqlIdentityLoginEnrollment(
                    organizationId, instanceId, RequestOptions.none());
        }

        /**
         * Give up the caller's own database role.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>>
                deleteOrganizationManagedPostgresqlIdentityLoginEnrollment(
                        final UUID organizationId,
                        final UUID instanceId,
                        final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationManagedPostgresqlIdentityLoginEnrollment(
                            organizationId, instanceId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Give the caller a temporary password for this database, in place of the one they had.
         * Enrols them if they were not.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param issueTemporaryPasswordRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IdentityLoginInfo>>
                updateOrganizationManagedPostgresqlIdentityLoginPassword(
                        final UUID organizationId,
                        final UUID instanceId,
                        final IssueTemporaryPasswordRequest issueTemporaryPasswordRequest) {
            return updateOrganizationManagedPostgresqlIdentityLoginPassword(
                    organizationId,
                    instanceId,
                    issueTemporaryPasswordRequest,
                    RequestOptions.none());
        }

        /**
         * Give the caller a temporary password for this database, in place of the one they had.
         * Enrols them if they were not.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param issueTemporaryPasswordRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IdentityLoginInfo>>
                updateOrganizationManagedPostgresqlIdentityLoginPassword(
                        final UUID organizationId,
                        final UUID instanceId,
                        final IssueTemporaryPasswordRequest issueTemporaryPasswordRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationManagedPostgresqlIdentityLoginPassword(
                            organizationId,
                            instanceId,
                            issueTemporaryPasswordRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * Give up the caller's temporary password before its end.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> revokeManagedPostgresqlTemporaryPassword(
                final UUID organizationId, final UUID instanceId) {
            return revokeManagedPostgresqlTemporaryPassword(
                    organizationId,
                    instanceId,
                    ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions
                            .none(),
                    RequestOptions.none());
        }

        /**
         * Give up the caller's temporary password before its end.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> revokeManagedPostgresqlTemporaryPassword(
                final UUID organizationId,
                final UUID instanceId,
                final ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions
                        options) {
            return revokeManagedPostgresqlTemporaryPassword(
                    organizationId, instanceId, options, RequestOptions.none());
        }

        /**
         * Give up the caller's temporary password before its end.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> revokeManagedPostgresqlTemporaryPassword(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return revokeManagedPostgresqlTemporaryPassword(
                    organizationId,
                    instanceId,
                    ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions
                            .none(),
                    requestOptions);
        }

        /**
         * Give up the caller's temporary password before its end.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> revokeManagedPostgresqlTemporaryPassword(
                final UUID organizationId,
                final UUID instanceId,
                final ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions
                        options,
                final RequestOptions requestOptions) {
            return sync.exchangeRevokeManagedPostgresqlTemporaryPassword(
                            organizationId, instanceId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
