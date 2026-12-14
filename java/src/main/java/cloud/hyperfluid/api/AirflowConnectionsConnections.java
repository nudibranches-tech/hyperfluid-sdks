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
 * The {@code airflow_connections.connections} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class AirflowConnectionsConnections {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AirflowConnectionsConnections(HyperfluidHttpClient client) {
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
    public List<AirflowConnectionResponse> list(final UUID organizationId, final UUID instanceId) {
        return list(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AirflowConnectionResponse> list(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, instanceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<AirflowConnectionResponse>> exchangeList(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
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
    public AirflowConnectionResponse create(
            final UUID organizationId,
            final UUID instanceId,
            final CreateAirflowConnectionRequest createAirflowConnectionRequest) {
        return create(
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
    public AirflowConnectionResponse create(
            final UUID organizationId,
            final UUID instanceId,
            final CreateAirflowConnectionRequest createAirflowConnectionRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(
                        organizationId, instanceId, createAirflowConnectionRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AirflowConnectionResponse> exchangeCreate(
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
    public AirflowConnectionResponse retrieve(
            final UUID organizationId, final UUID instanceId, final String connectionName) {
        return retrieve(organizationId, instanceId, connectionName, RequestOptions.none());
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
    public AirflowConnectionResponse retrieve(
            final UUID organizationId,
            final UUID instanceId,
            final String connectionName,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, instanceId, connectionName, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AirflowConnectionResponse> exchangeRetrieve(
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
    public void delete(
            final UUID organizationId, final UUID instanceId, final String connectionName) {
        delete(organizationId, instanceId, connectionName, RequestOptions.none());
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
    public void delete(
            final UUID organizationId,
            final UUID instanceId,
            final String connectionName,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, instanceId, connectionName, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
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
    public void update(
            final UUID organizationId,
            final UUID instanceId,
            final String connectionName,
            final PatchAirflowConnectionRequest patchAirflowConnectionRequest) {
        update(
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
    public void update(
            final UUID organizationId,
            final UUID instanceId,
            final String connectionName,
            final PatchAirflowConnectionRequest patchAirflowConnectionRequest,
            final RequestOptions requestOptions) {
        exchangeUpdate(
                        organizationId,
                        instanceId,
                        connectionName,
                        patchAirflowConnectionRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdate(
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
    public AirflowConnectionS3Session createAirflowS3Session(
            final UUID organizationId, final UUID instanceId, final String connectionName) {
        return createAirflowS3Session(
                organizationId, instanceId, connectionName, RequestOptions.none());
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
    public AirflowConnectionS3Session createAirflowS3Session(
            final UUID organizationId,
            final UUID instanceId,
            final String connectionName,
            final RequestOptions requestOptions) {
        return exchangeCreateAirflowS3Session(
                        organizationId, instanceId, connectionName, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AirflowConnectionS3Session> exchangeCreateAirflowS3Session(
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
        public ApiResponse<List<AirflowConnectionResponse>> list(
                final UUID organizationId, final UUID instanceId) {
            return list(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AirflowConnectionResponse>> list(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return AirflowConnectionsConnections.this
                    .exchangeList(organizationId, instanceId, requestOptions)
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
        public ApiResponse<AirflowConnectionResponse> create(
                final UUID organizationId,
                final UUID instanceId,
                final CreateAirflowConnectionRequest createAirflowConnectionRequest) {
            return create(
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
        public ApiResponse<AirflowConnectionResponse> create(
                final UUID organizationId,
                final UUID instanceId,
                final CreateAirflowConnectionRequest createAirflowConnectionRequest,
                final RequestOptions requestOptions) {
            return AirflowConnectionsConnections.this
                    .exchangeCreate(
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
        public ApiResponse<AirflowConnectionResponse> retrieve(
                final UUID organizationId, final UUID instanceId, final String connectionName) {
            return retrieve(organizationId, instanceId, connectionName, RequestOptions.none());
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
        public ApiResponse<AirflowConnectionResponse> retrieve(
                final UUID organizationId,
                final UUID instanceId,
                final String connectionName,
                final RequestOptions requestOptions) {
            return AirflowConnectionsConnections.this
                    .exchangeRetrieve(organizationId, instanceId, connectionName, requestOptions)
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
        public ApiResponse<Void> delete(
                final UUID organizationId, final UUID instanceId, final String connectionName) {
            return delete(organizationId, instanceId, connectionName, RequestOptions.none());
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
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID instanceId,
                final String connectionName,
                final RequestOptions requestOptions) {
            return AirflowConnectionsConnections.this
                    .exchangeDelete(organizationId, instanceId, connectionName, requestOptions)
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
        public ApiResponse<Void> update(
                final UUID organizationId,
                final UUID instanceId,
                final String connectionName,
                final PatchAirflowConnectionRequest patchAirflowConnectionRequest) {
            return update(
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
        public ApiResponse<Void> update(
                final UUID organizationId,
                final UUID instanceId,
                final String connectionName,
                final PatchAirflowConnectionRequest patchAirflowConnectionRequest,
                final RequestOptions requestOptions) {
            return AirflowConnectionsConnections.this
                    .exchangeUpdate(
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
        public ApiResponse<AirflowConnectionS3Session> createAirflowS3Session(
                final UUID organizationId, final UUID instanceId, final String connectionName) {
            return createAirflowS3Session(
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
        public ApiResponse<AirflowConnectionS3Session> createAirflowS3Session(
                final UUID organizationId,
                final UUID instanceId,
                final String connectionName,
                final RequestOptions requestOptions) {
            return AirflowConnectionsConnections.this
                    .exchangeCreateAirflowS3Session(
                            organizationId, instanceId, connectionName, requestOptions)
                    .sendRaw();
        }
    }
}
