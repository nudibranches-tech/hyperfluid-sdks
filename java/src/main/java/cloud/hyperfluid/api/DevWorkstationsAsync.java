// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateDevWorkstationRequest;
import cloud.hyperfluid.models.DevWorkstationEgressResponse;
import cloud.hyperfluid.models.DevWorkstationResponse;
import cloud.hyperfluid.models.RenameTerminalRequest;
import cloud.hyperfluid.models.UpdateDevWorkstationNetworkRequest;
import cloud.hyperfluid.models.UpdateDevWorkstationRequest;
import cloud.hyperfluid.models.UpdateWorkstationSkillRegistriesRequest;
import cloud.hyperfluid.models.WorkstationSkillRegistriesResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsAsync {
    private final DevWorkstations sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsAsync(DevWorkstations sync) {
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
     * {@code GET /api/dev/workstations}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<List<DevWorkstationResponse>> listDevWorkstations() {
        return listDevWorkstations(RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<DevWorkstationResponse>> listDevWorkstations(
            final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstations(requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations}.
     *
     * @param createDevWorkstationRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationResponse> createDevWorkstation(
            final CreateDevWorkstationRequest createDevWorkstationRequest) {
        return createDevWorkstation(createDevWorkstationRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations}.
     *
     * @param createDevWorkstationRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationResponse> createDevWorkstation(
            final CreateDevWorkstationRequest createDevWorkstationRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateDevWorkstation(createDevWorkstationRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/dev/workstations/{id}}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationResponse> retrieveDevWorkstation(final UUID id) {
        return retrieveDevWorkstation(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationResponse> retrieveDevWorkstation(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDevWorkstation(id, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDevWorkstation(final UUID id) {
        return deleteDevWorkstation(id, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDevWorkstation(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeDeleteDevWorkstation(id, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/dev/workstations/{id}}.
     *
     * @param id the {@code id} path parameter
     * @param updateDevWorkstationRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationResponse> updateDevWorkstation(
            final UUID id, final UpdateDevWorkstationRequest updateDevWorkstationRequest) {
        return updateDevWorkstation(id, updateDevWorkstationRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/dev/workstations/{id}}.
     *
     * @param id the {@code id} path parameter
     * @param updateDevWorkstationRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationResponse> updateDevWorkstation(
            final UUID id,
            final UpdateDevWorkstationRequest updateDevWorkstationRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateDevWorkstation(id, updateDevWorkstationRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/dev/workstations/{id}/egress}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationEgressResponse> retrieveDevWorkstationEgress(
            final UUID id) {
        return retrieveDevWorkstationEgress(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/egress}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationEgressResponse> retrieveDevWorkstationEgress(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDevWorkstationEgress(id, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/dev/workstations/{id}/network}.
     *
     * @param id the {@code id} path parameter
     * @param updateDevWorkstationNetworkRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationEgressResponse> updateDevWorkstationNetwork(
            final UUID id,
            final UpdateDevWorkstationNetworkRequest updateDevWorkstationNetworkRequest) {
        return updateDevWorkstationNetwork(
                id, updateDevWorkstationNetworkRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/dev/workstations/{id}/network}.
     *
     * @param id the {@code id} path parameter
     * @param updateDevWorkstationNetworkRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationEgressResponse> updateDevWorkstationNetwork(
            final UUID id,
            final UpdateDevWorkstationNetworkRequest updateDevWorkstationNetworkRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateDevWorkstationNetwork(
                        id, updateDevWorkstationNetworkRequest, requestOptions)
                .sendAsync();
    }

    /**
     * The skill registries this workstation attaches, read straight off its CR.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationSkillRegistriesResponse> listDevWorkstationSkillRegistries(
            final UUID id) {
        return listDevWorkstationSkillRegistries(id, RequestOptions.none());
    }

    /**
     * The skill registries this workstation attaches, read straight off its CR.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationSkillRegistriesResponse> listDevWorkstationSkillRegistries(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstationSkillRegistries(id, requestOptions).sendAsync();
    }

    /**
     * Replace the workstation's attached skill registries.
     *
     * <p>A replace, not a merge: the request carries the complete list, so an empty one detaches
     * everything. The operator watches the registry CRs and fans a change out onto the workstations
     * referencing them, so this patch is all the console has to do — no pod restart, no ConfigMap
     * written from here.
     *
     * <p>Follows [<code>update_dev_workstation_network</code>]: owner-scoped, validate, patch the
     * CR, read the result back so the response reflects what the cluster now holds.
     *
     * @param id the {@code id} path parameter
     * @param updateWorkstationSkillRegistriesRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationSkillRegistriesResponse>
            updateDevWorkstationSkillRegistries(
                    final UUID id,
                    final UpdateWorkstationSkillRegistriesRequest
                            updateWorkstationSkillRegistriesRequest) {
        return updateDevWorkstationSkillRegistries(
                id, updateWorkstationSkillRegistriesRequest, RequestOptions.none());
    }

    /**
     * Replace the workstation's attached skill registries.
     *
     * <p>A replace, not a merge: the request carries the complete list, so an empty one detaches
     * everything. The operator watches the registry CRs and fans a change out onto the workstations
     * referencing them, so this patch is all the console has to do — no pod restart, no ConfigMap
     * written from here.
     *
     * <p>Follows [<code>update_dev_workstation_network</code>]: owner-scoped, validate, patch the
     * CR, read the result back so the response reflects what the cluster now holds.
     *
     * @param id the {@code id} path parameter
     * @param updateWorkstationSkillRegistriesRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationSkillRegistriesResponse>
            updateDevWorkstationSkillRegistries(
                    final UUID id,
                    final UpdateWorkstationSkillRegistriesRequest
                            updateWorkstationSkillRegistriesRequest,
                    final RequestOptions requestOptions) {
        return sync.exchangeUpdateDevWorkstationSkillRegistries(
                        id, updateWorkstationSkillRegistriesRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/dev/workstations/{id}/terminals}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<String>> listDevWorkstationTerminals(final UUID id) {
        return listDevWorkstationTerminals(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/terminals}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<String>> listDevWorkstationTerminals(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstationTerminals(id, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/terminals/{name}}.
     *
     * @param id the {@code id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDevWorkstationTerminal(final UUID id, final String name) {
        return deleteDevWorkstationTerminal(id, name, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/terminals/{name}}.
     *
     * @param id the {@code id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDevWorkstationTerminal(
            final UUID id, final String name, final RequestOptions requestOptions) {
        return sync.exchangeDeleteDevWorkstationTerminal(id, name, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/dev/workstations/{id}/terminals/{name}}.
     *
     * @param id the {@code id} path parameter
     * @param name the {@code name} path parameter
     * @param renameTerminalRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<List<String>> updateDevWorkstationTerminal(
            final UUID id, final String name, final RenameTerminalRequest renameTerminalRequest) {
        return updateDevWorkstationTerminal(id, name, renameTerminalRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/dev/workstations/{id}/terminals/{name}}.
     *
     * @param id the {@code id} path parameter
     * @param name the {@code name} path parameter
     * @param renameTerminalRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<String>> updateDevWorkstationTerminal(
            final UUID id,
            final String name,
            final RenameTerminalRequest renameTerminalRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateDevWorkstationTerminal(
                        id, name, renameTerminalRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DevWorkstationResponse>>> listDevWorkstations() {
            return listDevWorkstations(RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DevWorkstationResponse>>> listDevWorkstations(
                final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstations(requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations}.
         *
         * @param createDevWorkstationRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationResponse>> createDevWorkstation(
                final CreateDevWorkstationRequest createDevWorkstationRequest) {
            return createDevWorkstation(createDevWorkstationRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations}.
         *
         * @param createDevWorkstationRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationResponse>> createDevWorkstation(
                final CreateDevWorkstationRequest createDevWorkstationRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateDevWorkstation(createDevWorkstationRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/dev/workstations/{id}}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationResponse>> retrieveDevWorkstation(
                final UUID id) {
            return retrieveDevWorkstation(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationResponse>> retrieveDevWorkstation(
                final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDevWorkstation(id, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDevWorkstation(final UUID id) {
            return deleteDevWorkstation(id, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDevWorkstation(
                final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeDeleteDevWorkstation(id, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/dev/workstations/{id}}.
         *
         * @param id the {@code id} path parameter
         * @param updateDevWorkstationRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationResponse>> updateDevWorkstation(
                final UUID id, final UpdateDevWorkstationRequest updateDevWorkstationRequest) {
            return updateDevWorkstation(id, updateDevWorkstationRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/dev/workstations/{id}}.
         *
         * @param id the {@code id} path parameter
         * @param updateDevWorkstationRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationResponse>> updateDevWorkstation(
                final UUID id,
                final UpdateDevWorkstationRequest updateDevWorkstationRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateDevWorkstation(
                            id, updateDevWorkstationRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/egress}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationEgressResponse>>
                retrieveDevWorkstationEgress(final UUID id) {
            return retrieveDevWorkstationEgress(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/egress}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationEgressResponse>>
                retrieveDevWorkstationEgress(final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDevWorkstationEgress(id, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/dev/workstations/{id}/network}.
         *
         * @param id the {@code id} path parameter
         * @param updateDevWorkstationNetworkRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationEgressResponse>>
                updateDevWorkstationNetwork(
                        final UUID id,
                        final UpdateDevWorkstationNetworkRequest
                                updateDevWorkstationNetworkRequest) {
            return updateDevWorkstationNetwork(
                    id, updateDevWorkstationNetworkRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/dev/workstations/{id}/network}.
         *
         * @param id the {@code id} path parameter
         * @param updateDevWorkstationNetworkRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationEgressResponse>>
                updateDevWorkstationNetwork(
                        final UUID id,
                        final UpdateDevWorkstationNetworkRequest updateDevWorkstationNetworkRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeUpdateDevWorkstationNetwork(
                            id, updateDevWorkstationNetworkRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The skill registries this workstation attaches, read straight off its CR.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationSkillRegistriesResponse>>
                listDevWorkstationSkillRegistries(final UUID id) {
            return listDevWorkstationSkillRegistries(id, RequestOptions.none());
        }

        /**
         * The skill registries this workstation attaches, read straight off its CR.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationSkillRegistriesResponse>>
                listDevWorkstationSkillRegistries(
                        final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstationSkillRegistries(id, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Replace the workstation's attached skill registries.
         *
         * <p>A replace, not a merge: the request carries the complete list, so an empty one
         * detaches everything. The operator watches the registry CRs and fans a change out onto the
         * workstations referencing them, so this patch is all the console has to do — no pod
         * restart, no ConfigMap written from here.
         *
         * <p>Follows [<code>update_dev_workstation_network</code>]: owner-scoped, validate, patch
         * the CR, read the result back so the response reflects what the cluster now holds.
         *
         * @param id the {@code id} path parameter
         * @param updateWorkstationSkillRegistriesRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationSkillRegistriesResponse>>
                updateDevWorkstationSkillRegistries(
                        final UUID id,
                        final UpdateWorkstationSkillRegistriesRequest
                                updateWorkstationSkillRegistriesRequest) {
            return updateDevWorkstationSkillRegistries(
                    id, updateWorkstationSkillRegistriesRequest, RequestOptions.none());
        }

        /**
         * Replace the workstation's attached skill registries.
         *
         * <p>A replace, not a merge: the request carries the complete list, so an empty one
         * detaches everything. The operator watches the registry CRs and fans a change out onto the
         * workstations referencing them, so this patch is all the console has to do — no pod
         * restart, no ConfigMap written from here.
         *
         * <p>Follows [<code>update_dev_workstation_network</code>]: owner-scoped, validate, patch
         * the CR, read the result back so the response reflects what the cluster now holds.
         *
         * @param id the {@code id} path parameter
         * @param updateWorkstationSkillRegistriesRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationSkillRegistriesResponse>>
                updateDevWorkstationSkillRegistries(
                        final UUID id,
                        final UpdateWorkstationSkillRegistriesRequest
                                updateWorkstationSkillRegistriesRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeUpdateDevWorkstationSkillRegistries(
                            id, updateWorkstationSkillRegistriesRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/terminals}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<String>>> listDevWorkstationTerminals(
                final UUID id) {
            return listDevWorkstationTerminals(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/terminals}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<String>>> listDevWorkstationTerminals(
                final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstationTerminals(id, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/terminals/{name}}.
         *
         * @param id the {@code id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDevWorkstationTerminal(
                final UUID id, final String name) {
            return deleteDevWorkstationTerminal(id, name, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/terminals/{name}}.
         *
         * @param id the {@code id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDevWorkstationTerminal(
                final UUID id, final String name, final RequestOptions requestOptions) {
            return sync.exchangeDeleteDevWorkstationTerminal(id, name, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH /api/dev/workstations/{id}/terminals/{name}}.
         *
         * @param id the {@code id} path parameter
         * @param name the {@code name} path parameter
         * @param renameTerminalRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<String>>> updateDevWorkstationTerminal(
                final UUID id,
                final String name,
                final RenameTerminalRequest renameTerminalRequest) {
            return updateDevWorkstationTerminal(
                    id, name, renameTerminalRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/dev/workstations/{id}/terminals/{name}}.
         *
         * @param id the {@code id} path parameter
         * @param name the {@code name} path parameter
         * @param renameTerminalRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<String>>> updateDevWorkstationTerminal(
                final UUID id,
                final String name,
                final RenameTerminalRequest renameTerminalRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateDevWorkstationTerminal(
                            id, name, renameTerminalRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
