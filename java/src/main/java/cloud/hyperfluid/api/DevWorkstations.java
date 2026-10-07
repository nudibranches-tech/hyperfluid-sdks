// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateDevWorkstationRequest;
import cloud.hyperfluid.models.DevWorkstationEgressResponse;
import cloud.hyperfluid.models.DevWorkstationResponse;
import cloud.hyperfluid.models.RenameTerminalRequest;
import cloud.hyperfluid.models.UpdateDevWorkstationNetworkRequest;
import cloud.hyperfluid.models.UpdateDevWorkstationRequest;
import cloud.hyperfluid.models.UpdateWorkstationSkillRegistriesRequest;
import cloud.hyperfluid.models.WorkstationSkillRegistriesResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class DevWorkstations {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstations(HyperfluidHttpClient client) {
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
     * {@code GET /api/dev/workstations}.
     *
     * @return the response body
     */
    public List<DevWorkstationResponse> listDevWorkstations() {
        return listDevWorkstations(RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<DevWorkstationResponse> listDevWorkstations(final RequestOptions requestOptions) {
        return exchangeListDevWorkstations(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<DevWorkstationResponse>> exchangeListDevWorkstations(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/dev/workstations").build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<DevWorkstationResponse>>() {});
    }

    /**
     * {@code POST /api/dev/workstations}.
     *
     * @param createDevWorkstationRequest the request body
     * @return the response body
     */
    public DevWorkstationResponse createDevWorkstation(
            final CreateDevWorkstationRequest createDevWorkstationRequest) {
        return createDevWorkstation(createDevWorkstationRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations}.
     *
     * @param createDevWorkstationRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DevWorkstationResponse createDevWorkstation(
            final CreateDevWorkstationRequest createDevWorkstationRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateDevWorkstation(createDevWorkstationRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DevWorkstationResponse> exchangeCreateDevWorkstation(
            final CreateDevWorkstationRequest createDevWorkstationRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(createDevWorkstationRequest, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/dev/workstations").build();
        return client.call("POST", url)
                .json(createDevWorkstationRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "500")
                .options(requestOptions)
                .returning(DevWorkstationResponse.class);
    }

    /**
     * {@code GET /api/dev/workstations/{id}}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public DevWorkstationResponse retrieveDevWorkstation(final UUID id) {
        return retrieveDevWorkstation(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DevWorkstationResponse retrieveDevWorkstation(
            final UUID id, final RequestOptions requestOptions) {
        return exchangeRetrieveDevWorkstation(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DevWorkstationResponse> exchangeRetrieveDevWorkstation(
            final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(DevWorkstationResponse.class);
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}}.
     *
     * @param id the {@code id} path parameter
     */
    public void deleteDevWorkstation(final UUID id) {
        deleteDevWorkstation(id, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteDevWorkstation(final UUID id, final RequestOptions requestOptions) {
        exchangeDeleteDevWorkstation(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteDevWorkstation(
            final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/dev/workstations/{id}}.
     *
     * @param id the {@code id} path parameter
     * @param updateDevWorkstationRequest the request body
     * @return the response body
     */
    public DevWorkstationResponse updateDevWorkstation(
            final UUID id, final UpdateDevWorkstationRequest updateDevWorkstationRequest) {
        return updateDevWorkstation(id, updateDevWorkstationRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/dev/workstations/{id}}.
     *
     * @param id the {@code id} path parameter
     * @param updateDevWorkstationRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DevWorkstationResponse updateDevWorkstation(
            final UUID id,
            final UpdateDevWorkstationRequest updateDevWorkstationRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateDevWorkstation(id, updateDevWorkstationRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DevWorkstationResponse> exchangeUpdateDevWorkstation(
            final UUID id,
            final UpdateDevWorkstationRequest updateDevWorkstationRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(updateDevWorkstationRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(updateDevWorkstationRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(DevWorkstationResponse.class);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/egress}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public DevWorkstationEgressResponse retrieveDevWorkstationEgress(final UUID id) {
        return retrieveDevWorkstationEgress(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/egress}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DevWorkstationEgressResponse retrieveDevWorkstationEgress(
            final UUID id, final RequestOptions requestOptions) {
        return exchangeRetrieveDevWorkstationEgress(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DevWorkstationEgressResponse>
            exchangeRetrieveDevWorkstationEgress(
                    final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("egress")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(DevWorkstationEgressResponse.class);
    }

    /**
     * {@code PATCH /api/dev/workstations/{id}/network}.
     *
     * @param id the {@code id} path parameter
     * @param updateDevWorkstationNetworkRequest the request body
     * @return the response body
     */
    public DevWorkstationEgressResponse updateDevWorkstationNetwork(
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
     * @return the response body
     */
    public DevWorkstationEgressResponse updateDevWorkstationNetwork(
            final UUID id,
            final UpdateDevWorkstationNetworkRequest updateDevWorkstationNetworkRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateDevWorkstationNetwork(
                        id, updateDevWorkstationNetworkRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<DevWorkstationEgressResponse> exchangeUpdateDevWorkstationNetwork(
            final UUID id,
            final UpdateDevWorkstationNetworkRequest updateDevWorkstationNetworkRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(updateDevWorkstationNetworkRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("network")
                        .build();
        return client.call("PATCH", url)
                .json(updateDevWorkstationNetworkRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(DevWorkstationEgressResponse.class);
    }

    /**
     * The skill registries this workstation attaches, read straight off its CR.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public WorkstationSkillRegistriesResponse listDevWorkstationSkillRegistries(final UUID id) {
        return listDevWorkstationSkillRegistries(id, RequestOptions.none());
    }

    /**
     * The skill registries this workstation attaches, read straight off its CR.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public WorkstationSkillRegistriesResponse listDevWorkstationSkillRegistries(
            final UUID id, final RequestOptions requestOptions) {
        return exchangeListDevWorkstationSkillRegistries(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<WorkstationSkillRegistriesResponse>
            exchangeListDevWorkstationSkillRegistries(
                    final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("skill-registries")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(WorkstationSkillRegistriesResponse.class);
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
     * @return the response body
     */
    public WorkstationSkillRegistriesResponse updateDevWorkstationSkillRegistries(
            final UUID id,
            final UpdateWorkstationSkillRegistriesRequest updateWorkstationSkillRegistriesRequest) {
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
     * @return the response body
     */
    public WorkstationSkillRegistriesResponse updateDevWorkstationSkillRegistries(
            final UUID id,
            final UpdateWorkstationSkillRegistriesRequest updateWorkstationSkillRegistriesRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateDevWorkstationSkillRegistries(
                        id, updateWorkstationSkillRegistriesRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<WorkstationSkillRegistriesResponse>
            exchangeUpdateDevWorkstationSkillRegistries(
                    final UUID id,
                    final UpdateWorkstationSkillRegistriesRequest
                            updateWorkstationSkillRegistriesRequest,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(updateWorkstationSkillRegistriesRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("skill-registries")
                        .build();
        return client.call("PATCH", url)
                .json(updateWorkstationSkillRegistriesRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(WorkstationSkillRegistriesResponse.class);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/terminals}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public List<String> listDevWorkstationTerminals(final UUID id) {
        return listDevWorkstationTerminals(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/terminals}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<String> listDevWorkstationTerminals(
            final UUID id, final RequestOptions requestOptions) {
        return exchangeListDevWorkstationTerminals(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<String>> exchangeListDevWorkstationTerminals(
            final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("terminals")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<String>>() {});
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/terminals/{name}}.
     *
     * @param id the {@code id} path parameter
     * @param name the {@code name} path parameter
     */
    public void deleteDevWorkstationTerminal(final UUID id, final String name) {
        deleteDevWorkstationTerminal(id, name, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/terminals/{name}}.
     *
     * @param id the {@code id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteDevWorkstationTerminal(
            final UUID id, final String name, final RequestOptions requestOptions) {
        exchangeDeleteDevWorkstationTerminal(id, name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteDevWorkstationTerminal(
            final UUID id, final String name, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(name, "name");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("terminals")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/dev/workstations/{id}/terminals/{name}}.
     *
     * @param id the {@code id} path parameter
     * @param name the {@code name} path parameter
     * @param renameTerminalRequest the request body
     * @return the response body
     */
    public List<String> updateDevWorkstationTerminal(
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
     * @return the response body
     */
    public List<String> updateDevWorkstationTerminal(
            final UUID id,
            final String name,
            final RenameTerminalRequest renameTerminalRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateDevWorkstationTerminal(id, name, renameTerminalRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<String>> exchangeUpdateDevWorkstationTerminal(
            final UUID id,
            final String name,
            final RenameTerminalRequest renameTerminalRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(renameTerminalRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("terminals")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("PATCH", url)
                .json(renameTerminalRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(new TypeReference<List<String>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<List<DevWorkstationResponse>> listDevWorkstations() {
            return listDevWorkstations(RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<DevWorkstationResponse>> listDevWorkstations(
                final RequestOptions requestOptions) {
            return DevWorkstations.this.exchangeListDevWorkstations(requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations}.
         *
         * @param createDevWorkstationRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationResponse> createDevWorkstation(
                final CreateDevWorkstationRequest createDevWorkstationRequest) {
            return createDevWorkstation(createDevWorkstationRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations}.
         *
         * @param createDevWorkstationRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationResponse> createDevWorkstation(
                final CreateDevWorkstationRequest createDevWorkstationRequest,
                final RequestOptions requestOptions) {
            return DevWorkstations.this
                    .exchangeCreateDevWorkstation(createDevWorkstationRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/workstations/{id}}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationResponse> retrieveDevWorkstation(final UUID id) {
            return retrieveDevWorkstation(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationResponse> retrieveDevWorkstation(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstations.this
                    .exchangeRetrieveDevWorkstation(id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDevWorkstation(final UUID id) {
            return deleteDevWorkstation(id, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDevWorkstation(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstations.this.exchangeDeleteDevWorkstation(id, requestOptions).sendRaw();
        }

        /**
         * {@code PATCH /api/dev/workstations/{id}}.
         *
         * @param id the {@code id} path parameter
         * @param updateDevWorkstationRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationResponse> updateDevWorkstation(
                final UUID id, final UpdateDevWorkstationRequest updateDevWorkstationRequest) {
            return updateDevWorkstation(id, updateDevWorkstationRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/dev/workstations/{id}}.
         *
         * @param id the {@code id} path parameter
         * @param updateDevWorkstationRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationResponse> updateDevWorkstation(
                final UUID id,
                final UpdateDevWorkstationRequest updateDevWorkstationRequest,
                final RequestOptions requestOptions) {
            return DevWorkstations.this
                    .exchangeUpdateDevWorkstation(id, updateDevWorkstationRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/egress}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationEgressResponse> retrieveDevWorkstationEgress(
                final UUID id) {
            return retrieveDevWorkstationEgress(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/egress}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationEgressResponse> retrieveDevWorkstationEgress(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstations.this
                    .exchangeRetrieveDevWorkstationEgress(id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/dev/workstations/{id}/network}.
         *
         * @param id the {@code id} path parameter
         * @param updateDevWorkstationNetworkRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationEgressResponse> updateDevWorkstationNetwork(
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
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationEgressResponse> updateDevWorkstationNetwork(
                final UUID id,
                final UpdateDevWorkstationNetworkRequest updateDevWorkstationNetworkRequest,
                final RequestOptions requestOptions) {
            return DevWorkstations.this
                    .exchangeUpdateDevWorkstationNetwork(
                            id, updateDevWorkstationNetworkRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * The skill registries this workstation attaches, read straight off its CR.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationSkillRegistriesResponse> listDevWorkstationSkillRegistries(
                final UUID id) {
            return listDevWorkstationSkillRegistries(id, RequestOptions.none());
        }

        /**
         * The skill registries this workstation attaches, read straight off its CR.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationSkillRegistriesResponse> listDevWorkstationSkillRegistries(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstations.this
                    .exchangeListDevWorkstationSkillRegistries(id, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationSkillRegistriesResponse> updateDevWorkstationSkillRegistries(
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
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationSkillRegistriesResponse> updateDevWorkstationSkillRegistries(
                final UUID id,
                final UpdateWorkstationSkillRegistriesRequest
                        updateWorkstationSkillRegistriesRequest,
                final RequestOptions requestOptions) {
            return DevWorkstations.this
                    .exchangeUpdateDevWorkstationSkillRegistries(
                            id, updateWorkstationSkillRegistriesRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/terminals}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<String>> listDevWorkstationTerminals(final UUID id) {
            return listDevWorkstationTerminals(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/terminals}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<String>> listDevWorkstationTerminals(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstations.this
                    .exchangeListDevWorkstationTerminals(id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/terminals/{name}}.
         *
         * @param id the {@code id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDevWorkstationTerminal(final UUID id, final String name) {
            return deleteDevWorkstationTerminal(id, name, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/terminals/{name}}.
         *
         * @param id the {@code id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDevWorkstationTerminal(
                final UUID id, final String name, final RequestOptions requestOptions) {
            return DevWorkstations.this
                    .exchangeDeleteDevWorkstationTerminal(id, name, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/dev/workstations/{id}/terminals/{name}}.
         *
         * @param id the {@code id} path parameter
         * @param name the {@code name} path parameter
         * @param renameTerminalRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<List<String>> updateDevWorkstationTerminal(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<String>> updateDevWorkstationTerminal(
                final UUID id,
                final String name,
                final RenameTerminalRequest renameTerminalRequest,
                final RequestOptions requestOptions) {
            return DevWorkstations.this
                    .exchangeUpdateDevWorkstationTerminal(
                            id, name, renameTerminalRequest, requestOptions)
                    .sendRaw();
        }
    }
}
