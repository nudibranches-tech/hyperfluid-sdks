// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AirflowConnectionResponse;
import cloud.hyperfluid.models.AirflowConnectionS3Session;
import cloud.hyperfluid.models.CreateAirflowConnectionRequest;
import cloud.hyperfluid.models.PatchAirflowConnectionRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code airflow_connections} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AirflowConnectionsAsync {
    private final AirflowConnections sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AirflowConnectionsAsync(AirflowConnections sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<AirflowConnectionResponse>> listOrganizationAirflowConnections(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<AirflowConnectionResponse>> listOrganizationAirflowConnections(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationAirflowConnections(
                        organizationId, instanceId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param createAirflowConnectionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<AirflowConnectionResponse> createOrganizationAirflowConnection(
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
     * @return the response body, once received
     */
    public CompletableFuture<AirflowConnectionResponse> createOrganizationAirflowConnection(
            final UUID organizationId,
            final UUID instanceId,
            final CreateAirflowConnectionRequest createAirflowConnectionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateOrganizationAirflowConnection(
                        organizationId, instanceId, createAirflowConnectionRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param connectionName the {@code connection_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AirflowConnectionResponse> retrieveOrganizationAirflowConnection(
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
     * @return the response body, once received
     */
    public CompletableFuture<AirflowConnectionResponse> retrieveOrganizationAirflowConnection(
            final UUID organizationId,
            final UUID instanceId,
            final String connectionName,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationAirflowConnection(
                        organizationId, instanceId, connectionName, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param connectionName the {@code connection_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationAirflowConnection(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationAirflowConnection(
            final UUID organizationId,
            final UUID instanceId,
            final String connectionName,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationAirflowConnection(
                        organizationId, instanceId, connectionName, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param connectionName the {@code connection_name} path parameter
     * @param patchAirflowConnectionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationAirflowConnection(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationAirflowConnection(
            final UUID organizationId,
            final UUID instanceId,
            final String connectionName,
            final PatchAirflowConnectionRequest patchAirflowConnectionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationAirflowConnection(
                        organizationId,
                        instanceId,
                        connectionName,
                        patchAirflowConnectionRequest,
                        requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<AirflowConnectionS3Session> createS3Session(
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
     * @return the response body, once received
     */
    public CompletableFuture<AirflowConnectionS3Session> createS3Session(
            final UUID organizationId,
            final UUID instanceId,
            final String connectionName,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateS3Session(
                        organizationId, instanceId, connectionName, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AirflowConnectionResponse>>>
                listOrganizationAirflowConnections(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AirflowConnectionResponse>>>
                listOrganizationAirflowConnections(
                        final UUID organizationId,
                        final UUID instanceId,
                        final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationAirflowConnections(
                            organizationId, instanceId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param createAirflowConnectionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AirflowConnectionResponse>>
                createOrganizationAirflowConnection(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AirflowConnectionResponse>>
                createOrganizationAirflowConnection(
                        final UUID organizationId,
                        final UUID instanceId,
                        final CreateAirflowConnectionRequest createAirflowConnectionRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeCreateOrganizationAirflowConnection(
                            organizationId,
                            instanceId,
                            createAirflowConnectionRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param connectionName the {@code connection_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AirflowConnectionResponse>>
                retrieveOrganizationAirflowConnection(
                        final UUID organizationId,
                        final UUID instanceId,
                        final String connectionName) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AirflowConnectionResponse>>
                retrieveOrganizationAirflowConnection(
                        final UUID organizationId,
                        final UUID instanceId,
                        final String connectionName,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationAirflowConnection(
                            organizationId, instanceId, connectionName, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param connectionName the {@code connection_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationAirflowConnection(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationAirflowConnection(
                final UUID organizationId,
                final UUID instanceId,
                final String connectionName,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationAirflowConnection(
                            organizationId, instanceId, connectionName, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param connectionName the {@code connection_name} path parameter
         * @param patchAirflowConnectionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOrganizationAirflowConnection(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOrganizationAirflowConnection(
                final UUID organizationId,
                final UUID instanceId,
                final String connectionName,
                final PatchAirflowConnectionRequest patchAirflowConnectionRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationAirflowConnection(
                            organizationId,
                            instanceId,
                            connectionName,
                            patchAirflowConnectionRequest,
                            requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AirflowConnectionS3Session>> createS3Session(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AirflowConnectionS3Session>> createS3Session(
                final UUID organizationId,
                final UUID instanceId,
                final String connectionName,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateS3Session(
                            organizationId, instanceId, connectionName, requestOptions)
                    .sendRawAsync();
        }
    }
}
