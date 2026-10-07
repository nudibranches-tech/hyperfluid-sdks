// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AirflowConnectionResponse;
import cloud.hyperfluid.models.AirflowConnectionS3Session;
import cloud.hyperfluid.models.CreateAirflowConnectionRequest;
import cloud.hyperfluid.models.PatchAirflowConnectionRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code airflow_connections} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class AirflowConnections {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AirflowConnections(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body
     */
    public List<AirflowConnectionResponse> listOrganizationAirflowConnections(
            final UUID organizationId, final UUID instanceId) {
        return listOrganizationAirflowConnections(
                organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AirflowConnectionResponse> listOrganizationAirflowConnections(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return exchangeListOrganizationAirflowConnections(
                        organizationId, instanceId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<AirflowConnectionResponse>>
            exchangeListOrganizationAirflowConnections(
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
                        .addPathSegments("airflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("connections")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<AirflowConnectionResponse>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param createAirflowConnectionRequest the request body
     * @return the response body
     */
    public AirflowConnectionResponse createOrganizationAirflowConnection(
            final UUID organizationId,
            final UUID instanceId,
            final CreateAirflowConnectionRequest createAirflowConnectionRequest) {
        return createOrganizationAirflowConnection(
                organizationId, instanceId, createAirflowConnectionRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param createAirflowConnectionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AirflowConnectionResponse createOrganizationAirflowConnection(
            final UUID organizationId,
            final UUID instanceId,
            final CreateAirflowConnectionRequest createAirflowConnectionRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateOrganizationAirflowConnection(
                        organizationId, instanceId, createAirflowConnectionRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AirflowConnectionResponse>
            exchangeCreateOrganizationAirflowConnection(
                    final UUID organizationId,
                    final UUID instanceId,
                    final CreateAirflowConnectionRequest createAirflowConnectionRequest,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        Objects.requireNonNull(createAirflowConnectionRequest, "body");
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
                        .addPathSegments("airflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("connections")
                        .build();
        return client.call("POST", url)
                .json(createAirflowConnectionRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(AirflowConnectionResponse.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param connectionName the {@code connection_name} path parameter
     * @return the response body
     */
    public AirflowConnectionResponse retrieveOrganizationAirflowConnection(
            final UUID organizationId, final UUID instanceId, final String connectionName) {
        return retrieveOrganizationAirflowConnection(
                organizationId, instanceId, connectionName, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param connectionName the {@code connection_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AirflowConnectionResponse retrieveOrganizationAirflowConnection(
            final UUID organizationId,
            final UUID instanceId,
            final String connectionName,
            final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationAirflowConnection(
                        organizationId, instanceId, connectionName, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AirflowConnectionResponse>
            exchangeRetrieveOrganizationAirflowConnection(
                    final UUID organizationId,
                    final UUID instanceId,
                    final String connectionName,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        Objects.requireNonNull(connectionName, "connection_name");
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
                        .addPathSegments("airflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("connections")
                        .addPathSegment(Utils.pathSegment("connection_name", connectionName))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(AirflowConnectionResponse.class);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param connectionName the {@code connection_name} path parameter
     */
    public void deleteOrganizationAirflowConnection(
            final UUID organizationId, final UUID instanceId, final String connectionName) {
        deleteOrganizationAirflowConnection(
                organizationId, instanceId, connectionName, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param connectionName the {@code connection_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationAirflowConnection(
            final UUID organizationId,
            final UUID instanceId,
            final String connectionName,
            final RequestOptions requestOptions) {
        exchangeDeleteOrganizationAirflowConnection(
                        organizationId, instanceId, connectionName, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationAirflowConnection(
            final UUID organizationId,
            final UUID instanceId,
            final String connectionName,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        Objects.requireNonNull(connectionName, "connection_name");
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
                        .addPathSegments("airflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("connections")
                        .addPathSegment(Utils.pathSegment("connection_name", connectionName))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param connectionName the {@code connection_name} path parameter
     * @param patchAirflowConnectionRequest the request body
     */
    public void updateOrganizationAirflowConnection(
            final UUID organizationId,
            final UUID instanceId,
            final String connectionName,
            final PatchAirflowConnectionRequest patchAirflowConnectionRequest) {
        updateOrganizationAirflowConnection(
                organizationId,
                instanceId,
                connectionName,
                patchAirflowConnectionRequest,
                RequestOptions.none());
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param connectionName the {@code connection_name} path parameter
     * @param patchAirflowConnectionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateOrganizationAirflowConnection(
            final UUID organizationId,
            final UUID instanceId,
            final String connectionName,
            final PatchAirflowConnectionRequest patchAirflowConnectionRequest,
            final RequestOptions requestOptions) {
        exchangeUpdateOrganizationAirflowConnection(
                        organizationId,
                        instanceId,
                        connectionName,
                        patchAirflowConnectionRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateOrganizationAirflowConnection(
            final UUID organizationId,
            final UUID instanceId,
            final String connectionName,
            final PatchAirflowConnectionRequest patchAirflowConnectionRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        Objects.requireNonNull(connectionName, "connection_name");
        Objects.requireNonNull(patchAirflowConnectionRequest, "body");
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
                        .addPathSegments("airflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("connections")
                        .addPathSegment(Utils.pathSegment("connection_name", connectionName))
                        .build();
        return client.call("PATCH", url)
                .json(patchAirflowConnectionRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * The environment identity asking is not the identity the session is minted for, and that
     * separation is the whole design.
     *
     * <p>A task pod authenticates as the environment's data-plane service account — the one
     * ADR-0020 §3 makes every DAG act as, whose credentials already sit in the reserved <code>
     * hyperfluid_default</code> row. That proves *which environment* is asking. What it gets is a
     * session for the **connection's own** scoped identity, so the access level stays a property of
     * the declaration (D2) and two connections on one environment still differ.
     *
     * <p>Three checks, none of them redundant:
     *
     * <p>1. the caller is a service account, and it is *this* environment's (<code>
     * Airflow.status.dataPlaneIdentity</code>, published by the operator so the derivation lives in
     * one binary); 2. the declaration is bound to this environment — <code>scoped_connection</code>
     * compares the CR's <code>airflowRef.uid</code>, so a same-named replacement does not inherit
     * it; 3. the principal the declaration names is a platform identity owned by that very
     * declaration. Without this, a forged <code>status.objectStorePrincipal</code> would be a
     * request to mint a session for any subject at all; with it, a forged value names an account
     * whose managed owner is not this connection and the mint never happens.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param connectionName the {@code connection_name} path parameter
     * @return the response body
     */
    public AirflowConnectionS3Session createS3Session(
            final UUID organizationId, final UUID instanceId, final String connectionName) {
        return createS3Session(organizationId, instanceId, connectionName, RequestOptions.none());
    }

    /**
     * The environment identity asking is not the identity the session is minted for, and that
     * separation is the whole design.
     *
     * <p>A task pod authenticates as the environment's data-plane service account — the one
     * ADR-0020 §3 makes every DAG act as, whose credentials already sit in the reserved <code>
     * hyperfluid_default</code> row. That proves *which environment* is asking. What it gets is a
     * session for the **connection's own** scoped identity, so the access level stays a property of
     * the declaration (D2) and two connections on one environment still differ.
     *
     * <p>Three checks, none of them redundant:
     *
     * <p>1. the caller is a service account, and it is *this* environment's (<code>
     * Airflow.status.dataPlaneIdentity</code>, published by the operator so the derivation lives in
     * one binary); 2. the declaration is bound to this environment — <code>scoped_connection</code>
     * compares the CR's <code>airflowRef.uid</code>, so a same-named replacement does not inherit
     * it; 3. the principal the declaration names is a platform identity owned by that very
     * declaration. Without this, a forged <code>status.objectStorePrincipal</code> would be a
     * request to mint a session for any subject at all; with it, a forged value names an account
     * whose managed owner is not this connection and the mint never happens.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param connectionName the {@code connection_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AirflowConnectionS3Session createS3Session(
            final UUID organizationId,
            final UUID instanceId,
            final String connectionName,
            final RequestOptions requestOptions) {
        return exchangeCreateS3Session(organizationId, instanceId, connectionName, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AirflowConnectionS3Session> exchangeCreateS3Session(
            final UUID organizationId,
            final UUID instanceId,
            final String connectionName,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        Objects.requireNonNull(connectionName, "connection_name");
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
                        .addPathSegments("airflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("connections")
                        .addPathSegment(Utils.pathSegment("connection_name", connectionName))
                        .addPathSegments("s3-session")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(AirflowConnectionS3Session.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<AirflowConnectionResponse>> listOrganizationAirflowConnections(
                final UUID organizationId, final UUID instanceId) {
            return listOrganizationAirflowConnections(
                    organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AirflowConnectionResponse>> listOrganizationAirflowConnections(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return AirflowConnections.this
                    .exchangeListOrganizationAirflowConnections(
                            organizationId, instanceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param createAirflowConnectionRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<AirflowConnectionResponse> createOrganizationAirflowConnection(
                final UUID organizationId,
                final UUID instanceId,
                final CreateAirflowConnectionRequest createAirflowConnectionRequest) {
            return createOrganizationAirflowConnection(
                    organizationId,
                    instanceId,
                    createAirflowConnectionRequest,
                    RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param createAirflowConnectionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AirflowConnectionResponse> createOrganizationAirflowConnection(
                final UUID organizationId,
                final UUID instanceId,
                final CreateAirflowConnectionRequest createAirflowConnectionRequest,
                final RequestOptions requestOptions) {
            return AirflowConnections.this
                    .exchangeCreateOrganizationAirflowConnection(
                            organizationId,
                            instanceId,
                            createAirflowConnectionRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param connectionName the {@code connection_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AirflowConnectionResponse> retrieveOrganizationAirflowConnection(
                final UUID organizationId, final UUID instanceId, final String connectionName) {
            return retrieveOrganizationAirflowConnection(
                    organizationId, instanceId, connectionName, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param connectionName the {@code connection_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AirflowConnectionResponse> retrieveOrganizationAirflowConnection(
                final UUID organizationId,
                final UUID instanceId,
                final String connectionName,
                final RequestOptions requestOptions) {
            return AirflowConnections.this
                    .exchangeRetrieveOrganizationAirflowConnection(
                            organizationId, instanceId, connectionName, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param connectionName the {@code connection_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationAirflowConnection(
                final UUID organizationId, final UUID instanceId, final String connectionName) {
            return deleteOrganizationAirflowConnection(
                    organizationId, instanceId, connectionName, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param connectionName the {@code connection_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationAirflowConnection(
                final UUID organizationId,
                final UUID instanceId,
                final String connectionName,
                final RequestOptions requestOptions) {
            return AirflowConnections.this
                    .exchangeDeleteOrganizationAirflowConnection(
                            organizationId, instanceId, connectionName, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param connectionName the {@code connection_name} path parameter
         * @param patchAirflowConnectionRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationAirflowConnection(
                final UUID organizationId,
                final UUID instanceId,
                final String connectionName,
                final PatchAirflowConnectionRequest patchAirflowConnectionRequest) {
            return updateOrganizationAirflowConnection(
                    organizationId,
                    instanceId,
                    connectionName,
                    patchAirflowConnectionRequest,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param connectionName the {@code connection_name} path parameter
         * @param patchAirflowConnectionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationAirflowConnection(
                final UUID organizationId,
                final UUID instanceId,
                final String connectionName,
                final PatchAirflowConnectionRequest patchAirflowConnectionRequest,
                final RequestOptions requestOptions) {
            return AirflowConnections.this
                    .exchangeUpdateOrganizationAirflowConnection(
                            organizationId,
                            instanceId,
                            connectionName,
                            patchAirflowConnectionRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * The environment identity asking is not the identity the session is minted for, and that
         * separation is the whole design.
         *
         * <p>A task pod authenticates as the environment's data-plane service account — the one
         * ADR-0020 §3 makes every DAG act as, whose credentials already sit in the reserved <code>
         * hyperfluid_default</code> row. That proves *which environment* is asking. What it gets is
         * a session for the **connection's own** scoped identity, so the access level stays a
         * property of the declaration (D2) and two connections on one environment still differ.
         *
         * <p>Three checks, none of them redundant:
         *
         * <p>1. the caller is a service account, and it is *this* environment's (<code>
         * Airflow.status.dataPlaneIdentity</code>, published by the operator so the derivation
         * lives in one binary); 2. the declaration is bound to this environment — <code>
         * scoped_connection</code> compares the CR's <code>airflowRef.uid</code>, so a same-named
         * replacement does not inherit it; 3. the principal the declaration names is a platform
         * identity owned by that very declaration. Without this, a forged <code>
         * status.objectStorePrincipal</code> would be a request to mint a session for any subject
         * at all; with it, a forged value names an account whose managed owner is not this
         * connection and the mint never happens.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param connectionName the {@code connection_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AirflowConnectionS3Session> createS3Session(
                final UUID organizationId, final UUID instanceId, final String connectionName) {
            return createS3Session(
                    organizationId, instanceId, connectionName, RequestOptions.none());
        }

        /**
         * The environment identity asking is not the identity the session is minted for, and that
         * separation is the whole design.
         *
         * <p>A task pod authenticates as the environment's data-plane service account — the one
         * ADR-0020 §3 makes every DAG act as, whose credentials already sit in the reserved <code>
         * hyperfluid_default</code> row. That proves *which environment* is asking. What it gets is
         * a session for the **connection's own** scoped identity, so the access level stays a
         * property of the declaration (D2) and two connections on one environment still differ.
         *
         * <p>Three checks, none of them redundant:
         *
         * <p>1. the caller is a service account, and it is *this* environment's (<code>
         * Airflow.status.dataPlaneIdentity</code>, published by the operator so the derivation
         * lives in one binary); 2. the declaration is bound to this environment — <code>
         * scoped_connection</code> compares the CR's <code>airflowRef.uid</code>, so a same-named
         * replacement does not inherit it; 3. the principal the declaration names is a platform
         * identity owned by that very declaration. Without this, a forged <code>
         * status.objectStorePrincipal</code> would be a request to mint a session for any subject
         * at all; with it, a forged value names an account whose managed owner is not this
         * connection and the mint never happens.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param connectionName the {@code connection_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AirflowConnectionS3Session> createS3Session(
                final UUID organizationId,
                final UUID instanceId,
                final String connectionName,
                final RequestOptions requestOptions) {
            return AirflowConnections.this
                    .exchangeCreateS3Session(
                            organizationId, instanceId, connectionName, requestOptions)
                    .sendRaw();
        }
    }
}
