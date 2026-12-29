// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.EnrollIdentityLoginRequest;
import cloud.hyperfluid.models.IdentityLoginInfo;
import cloud.hyperfluid.models.IssueTemporaryPasswordRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code managed_postgresql_identity_login} operations, blocking. {@link #withRawResponse()}
 * has the same methods returning the status and headers along with the body.
 */
public final class ManagedPostgresqlIdentityLogin {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ManagedPostgresqlIdentityLogin(HyperfluidHttpClient client) {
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
     * What the caller needs to sign in to this database with the organization account.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body
     */
    public IdentityLoginInfo retrieveOrganizationManagedPostgresqlIdentityLogin(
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
     * @return the response body
     */
    public IdentityLoginInfo retrieveOrganizationManagedPostgresqlIdentityLogin(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationManagedPostgresqlIdentityLogin(
                        organizationId, instanceId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<IdentityLoginInfo>
            exchangeRetrieveOrganizationManagedPostgresqlIdentityLogin(
                    final UUID organizationId,
                    final UUID instanceId,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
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
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("identity-login")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500", "503")
                .options(requestOptions)
                .returning(IdentityLoginInfo.class);
    }

    /**
     * Ask for a database role for the caller, named after their account.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param enrollIdentityLoginRequest the request body
     * @return the response body
     */
    public IdentityLoginInfo updateOrganizationManagedPostgresqlIdentityLoginEnrollment(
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
     * @return the response body
     */
    public IdentityLoginInfo updateOrganizationManagedPostgresqlIdentityLoginEnrollment(
            final UUID organizationId,
            final UUID instanceId,
            final EnrollIdentityLoginRequest enrollIdentityLoginRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateOrganizationManagedPostgresqlIdentityLoginEnrollment(
                        organizationId, instanceId, enrollIdentityLoginRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<IdentityLoginInfo>
            exchangeUpdateOrganizationManagedPostgresqlIdentityLoginEnrollment(
                    final UUID organizationId,
                    final UUID instanceId,
                    final EnrollIdentityLoginRequest enrollIdentityLoginRequest,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        Objects.requireNonNull(enrollIdentityLoginRequest, "body");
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
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("identity-login/enrollment")
                        .build();
        return client.call("PUT", url)
                .json(enrollIdentityLoginRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(IdentityLoginInfo.class);
    }

    /**
     * Give up the caller's own database role.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     */
    public void deleteOrganizationManagedPostgresqlIdentityLoginEnrollment(
            final UUID organizationId, final UUID instanceId) {
        deleteOrganizationManagedPostgresqlIdentityLoginEnrollment(
                organizationId, instanceId, RequestOptions.none());
    }

    /**
     * Give up the caller's own database role.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationManagedPostgresqlIdentityLoginEnrollment(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        exchangeDeleteOrganizationManagedPostgresqlIdentityLoginEnrollment(
                        organizationId, instanceId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void>
            exchangeDeleteOrganizationManagedPostgresqlIdentityLoginEnrollment(
                    final UUID organizationId,
                    final UUID instanceId,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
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
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("identity-login/enrollment")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Give the caller a temporary password for this database, in place of the one they had. Enrols
     * them if they were not.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param issueTemporaryPasswordRequest the request body
     * @return the response body
     */
    public IdentityLoginInfo updateOrganizationManagedPostgresqlIdentityLoginPassword(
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
     * @return the response body
     */
    public IdentityLoginInfo updateOrganizationManagedPostgresqlIdentityLoginPassword(
            final UUID organizationId,
            final UUID instanceId,
            final IssueTemporaryPasswordRequest issueTemporaryPasswordRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateOrganizationManagedPostgresqlIdentityLoginPassword(
                        organizationId, instanceId, issueTemporaryPasswordRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<IdentityLoginInfo>
            exchangeUpdateOrganizationManagedPostgresqlIdentityLoginPassword(
                    final UUID organizationId,
                    final UUID instanceId,
                    final IssueTemporaryPasswordRequest issueTemporaryPasswordRequest,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        Objects.requireNonNull(issueTemporaryPasswordRequest, "body");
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
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("identity-login/password")
                        .build();
        return client.call("PUT", url)
                .json(issueTemporaryPasswordRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(IdentityLoginInfo.class);
    }

    /**
     * Give up the caller's temporary password before its end.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     */
    public void revokeManagedPostgresqlTemporaryPassword(
            final UUID organizationId, final UUID instanceId) {
        revokeManagedPostgresqlTemporaryPassword(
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
     */
    public void revokeManagedPostgresqlTemporaryPassword(
            final UUID organizationId,
            final UUID instanceId,
            final ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions
                    options) {
        revokeManagedPostgresqlTemporaryPassword(
                organizationId, instanceId, options, RequestOptions.none());
    }

    /**
     * Give up the caller's temporary password before its end.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void revokeManagedPostgresqlTemporaryPassword(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        revokeManagedPostgresqlTemporaryPassword(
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
     */
    public void revokeManagedPostgresqlTemporaryPassword(
            final UUID organizationId,
            final UUID instanceId,
            final ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions
                    options,
            final RequestOptions requestOptions) {
        exchangeRevokeManagedPostgresqlTemporaryPassword(
                        organizationId, instanceId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeRevokeManagedPostgresqlTemporaryPassword(
            final UUID organizationId,
            final UUID instanceId,
            final ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions
                    options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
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
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("identity-login/password");
        UUID value1 = options.passwordId().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("password_id", Utils.serializeQueryParam(value1));
        }
        return client.call("DELETE", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * What the caller needs to sign in to this database with the organization account.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<IdentityLoginInfo> retrieveOrganizationManagedPostgresqlIdentityLogin(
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
         * @return the status, headers and body
         */
        public ApiResponse<IdentityLoginInfo> retrieveOrganizationManagedPostgresqlIdentityLogin(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return ManagedPostgresqlIdentityLogin.this
                    .exchangeRetrieveOrganizationManagedPostgresqlIdentityLogin(
                            organizationId, instanceId, requestOptions)
                    .sendRaw();
        }

        /**
         * Ask for a database role for the caller, named after their account.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param enrollIdentityLoginRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<IdentityLoginInfo>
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
         * @return the status, headers and body
         */
        public ApiResponse<IdentityLoginInfo>
                updateOrganizationManagedPostgresqlIdentityLoginEnrollment(
                        final UUID organizationId,
                        final UUID instanceId,
                        final EnrollIdentityLoginRequest enrollIdentityLoginRequest,
                        final RequestOptions requestOptions) {
            return ManagedPostgresqlIdentityLogin.this
                    .exchangeUpdateOrganizationManagedPostgresqlIdentityLoginEnrollment(
                            organizationId, instanceId, enrollIdentityLoginRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Give up the caller's own database role.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationManagedPostgresqlIdentityLoginEnrollment(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationManagedPostgresqlIdentityLoginEnrollment(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return ManagedPostgresqlIdentityLogin.this
                    .exchangeDeleteOrganizationManagedPostgresqlIdentityLoginEnrollment(
                            organizationId, instanceId, requestOptions)
                    .sendRaw();
        }

        /**
         * Give the caller a temporary password for this database, in place of the one they had.
         * Enrols them if they were not.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param issueTemporaryPasswordRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<IdentityLoginInfo>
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
         * @return the status, headers and body
         */
        public ApiResponse<IdentityLoginInfo>
                updateOrganizationManagedPostgresqlIdentityLoginPassword(
                        final UUID organizationId,
                        final UUID instanceId,
                        final IssueTemporaryPasswordRequest issueTemporaryPasswordRequest,
                        final RequestOptions requestOptions) {
            return ManagedPostgresqlIdentityLogin.this
                    .exchangeUpdateOrganizationManagedPostgresqlIdentityLoginPassword(
                            organizationId,
                            instanceId,
                            issueTemporaryPasswordRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * Give up the caller's temporary password before its end.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> revokeManagedPostgresqlTemporaryPassword(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> revokeManagedPostgresqlTemporaryPassword(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> revokeManagedPostgresqlTemporaryPassword(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> revokeManagedPostgresqlTemporaryPassword(
                final UUID organizationId,
                final UUID instanceId,
                final ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions
                        options,
                final RequestOptions requestOptions) {
            return ManagedPostgresqlIdentityLogin.this
                    .exchangeRevokeManagedPostgresqlTemporaryPassword(
                            organizationId, instanceId, options, requestOptions)
                    .sendRaw();
        }
    }
}
