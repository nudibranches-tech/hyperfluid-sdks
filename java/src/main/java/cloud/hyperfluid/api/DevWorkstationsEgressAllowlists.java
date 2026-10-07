// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateOrUpdateEgressAllowlistRequest;
import cloud.hyperfluid.models.EgressAllowlistResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_egress_allowlists} operations, blocking. {@link #withRawResponse()}
 * has the same methods returning the status and headers along with the body.
 */
public final class DevWorkstationsEgressAllowlists {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsEgressAllowlists(HyperfluidHttpClient client) {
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
     * List every <code>EgressAllowlist</code> in a harbor's workstation namespace.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<EgressAllowlistResponse> listDevHarborEgressAllowlists(final UUID harborId) {
        return listDevHarborEgressAllowlists(harborId, RequestOptions.none());
    }

    /**
     * List every <code>EgressAllowlist</code> in a harbor's workstation namespace.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<EgressAllowlistResponse> listDevHarborEgressAllowlists(
            final UUID harborId, final RequestOptions requestOptions) {
        return exchangeListDevHarborEgressAllowlists(harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<EgressAllowlistResponse>>
            exchangeListDevHarborEgressAllowlists(
                    final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("egress-allowlists")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<EgressAllowlistResponse>>() {});
    }

    /**
     * Create a new <code>EgressAllowlist</code> in a harbor's workstation namespace.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param createOrUpdateEgressAllowlistRequest the request body
     * @return the response body
     */
    public EgressAllowlistResponse createDevHarborEgressAllowlist(
            final UUID harborId,
            final CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest) {
        return createDevHarborEgressAllowlist(
                harborId, createOrUpdateEgressAllowlistRequest, RequestOptions.none());
    }

    /**
     * Create a new <code>EgressAllowlist</code> in a harbor's workstation namespace.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param createOrUpdateEgressAllowlistRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EgressAllowlistResponse createDevHarborEgressAllowlist(
            final UUID harborId,
            final CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateDevHarborEgressAllowlist(
                        harborId, createOrUpdateEgressAllowlistRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<EgressAllowlistResponse> exchangeCreateDevHarborEgressAllowlist(
            final UUID harborId,
            final CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createOrUpdateEgressAllowlistRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("egress-allowlists")
                        .build();
        return client.call("POST", url)
                .json(createOrUpdateEgressAllowlistRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409", "500")
                .options(requestOptions)
                .returning(EgressAllowlistResponse.class);
    }

    /**
     * Get a single <code>EgressAllowlist</code> by name.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body
     */
    public EgressAllowlistResponse retrieveDevHarborEgressAllowlist(
            final UUID harborId, final String name) {
        return retrieveDevHarborEgressAllowlist(harborId, name, RequestOptions.none());
    }

    /**
     * Get a single <code>EgressAllowlist</code> by name.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EgressAllowlistResponse retrieveDevHarborEgressAllowlist(
            final UUID harborId, final String name, final RequestOptions requestOptions) {
        return exchangeRetrieveDevHarborEgressAllowlist(harborId, name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<EgressAllowlistResponse> exchangeRetrieveDevHarborEgressAllowlist(
            final UUID harborId, final String name, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(name, "name");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("egress-allowlists")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(EgressAllowlistResponse.class);
    }

    /**
     * Replace an existing <code>EgressAllowlist</code>'s <code>display_name</code>/<code>
     * description</code>/<code>fqdns</code>. The name (<code>{name}</code> path segment) is
     * immutable.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param createOrUpdateEgressAllowlistRequest the request body
     * @return the response body
     */
    public EgressAllowlistResponse updateDevHarborEgressAllowlist(
            final UUID harborId,
            final String name,
            final CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest) {
        return updateDevHarborEgressAllowlist(
                harborId, name, createOrUpdateEgressAllowlistRequest, RequestOptions.none());
    }

    /**
     * Replace an existing <code>EgressAllowlist</code>'s <code>display_name</code>/<code>
     * description</code>/<code>fqdns</code>. The name (<code>{name}</code> path segment) is
     * immutable.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param createOrUpdateEgressAllowlistRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EgressAllowlistResponse updateDevHarborEgressAllowlist(
            final UUID harborId,
            final String name,
            final CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateDevHarborEgressAllowlist(
                        harborId, name, createOrUpdateEgressAllowlistRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<EgressAllowlistResponse> exchangeUpdateDevHarborEgressAllowlist(
            final UUID harborId,
            final String name,
            final CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(createOrUpdateEgressAllowlistRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("egress-allowlists")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("PUT", url)
                .json(createOrUpdateEgressAllowlistRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(EgressAllowlistResponse.class);
    }

    /**
     * Delete an <code>EgressAllowlist</code> by name. Not idempotent: 404 if it does not exist
     * (unlike most CRD deletes in this module) so a caller removing a workstation's reference can
     * distinguish "already gone" from a typo.
     *
     * <p>Refuses (409) when a <code>DevWorkstation</code> or <code>ForgejoRunner</code> still
     * references this name: deleting it out from under them used to be silent — the CR kept the
     * dangling name, the operator narrowed the egress policy without telling anyone, and PATCHing
     * the workload to fix it hit the very existence check this delete should have applied. The 409
     * body's <code>fields</code> names every still-referencing resource as <code>
     * "workstation:&lt;name&gt;"</code> / <code>"runner:&lt;name&gt;"</code>.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     */
    public void deleteDevHarborEgressAllowlist(final UUID harborId, final String name) {
        deleteDevHarborEgressAllowlist(harborId, name, RequestOptions.none());
    }

    /**
     * Delete an <code>EgressAllowlist</code> by name. Not idempotent: 404 if it does not exist
     * (unlike most CRD deletes in this module) so a caller removing a workstation's reference can
     * distinguish "already gone" from a typo.
     *
     * <p>Refuses (409) when a <code>DevWorkstation</code> or <code>ForgejoRunner</code> still
     * references this name: deleting it out from under them used to be silent — the CR kept the
     * dangling name, the operator narrowed the egress policy without telling anyone, and PATCHing
     * the workload to fix it hit the very existence check this delete should have applied. The 409
     * body's <code>fields</code> names every still-referencing resource as <code>
     * "workstation:&lt;name&gt;"</code> / <code>"runner:&lt;name&gt;"</code>.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteDevHarborEgressAllowlist(
            final UUID harborId, final String name, final RequestOptions requestOptions) {
        exchangeDeleteDevHarborEgressAllowlist(harborId, name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteDevHarborEgressAllowlist(
            final UUID harborId, final String name, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(name, "name");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("egress-allowlists")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List every <code>EgressAllowlist</code> in a harbor's workstation namespace.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<EgressAllowlistResponse>> listDevHarborEgressAllowlists(
                final UUID harborId) {
            return listDevHarborEgressAllowlists(harborId, RequestOptions.none());
        }

        /**
         * List every <code>EgressAllowlist</code> in a harbor's workstation namespace.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<EgressAllowlistResponse>> listDevHarborEgressAllowlists(
                final UUID harborId, final RequestOptions requestOptions) {
            return DevWorkstationsEgressAllowlists.this
                    .exchangeListDevHarborEgressAllowlists(harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * Create a new <code>EgressAllowlist</code> in a harbor's workstation namespace.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param createOrUpdateEgressAllowlistRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<EgressAllowlistResponse> createDevHarborEgressAllowlist(
                final UUID harborId,
                final CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest) {
            return createDevHarborEgressAllowlist(
                    harborId, createOrUpdateEgressAllowlistRequest, RequestOptions.none());
        }

        /**
         * Create a new <code>EgressAllowlist</code> in a harbor's workstation namespace.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param createOrUpdateEgressAllowlistRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EgressAllowlistResponse> createDevHarborEgressAllowlist(
                final UUID harborId,
                final CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsEgressAllowlists.this
                    .exchangeCreateDevHarborEgressAllowlist(
                            harborId, createOrUpdateEgressAllowlistRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a single <code>EgressAllowlist</code> by name.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<EgressAllowlistResponse> retrieveDevHarborEgressAllowlist(
                final UUID harborId, final String name) {
            return retrieveDevHarborEgressAllowlist(harborId, name, RequestOptions.none());
        }

        /**
         * Get a single <code>EgressAllowlist</code> by name.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EgressAllowlistResponse> retrieveDevHarborEgressAllowlist(
                final UUID harborId, final String name, final RequestOptions requestOptions) {
            return DevWorkstationsEgressAllowlists.this
                    .exchangeRetrieveDevHarborEgressAllowlist(harborId, name, requestOptions)
                    .sendRaw();
        }

        /**
         * Replace an existing <code>EgressAllowlist</code>'s <code>display_name</code>/<code>
         * description</code>/<code>fqdns</code>. The name (<code>{name}</code> path segment) is
         * immutable.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param createOrUpdateEgressAllowlistRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<EgressAllowlistResponse> updateDevHarborEgressAllowlist(
                final UUID harborId,
                final String name,
                final CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest) {
            return updateDevHarborEgressAllowlist(
                    harborId, name, createOrUpdateEgressAllowlistRequest, RequestOptions.none());
        }

        /**
         * Replace an existing <code>EgressAllowlist</code>'s <code>display_name</code>/<code>
         * description</code>/<code>fqdns</code>. The name (<code>{name}</code> path segment) is
         * immutable.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param createOrUpdateEgressAllowlistRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EgressAllowlistResponse> updateDevHarborEgressAllowlist(
                final UUID harborId,
                final String name,
                final CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsEgressAllowlists.this
                    .exchangeUpdateDevHarborEgressAllowlist(
                            harborId, name, createOrUpdateEgressAllowlistRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Delete an <code>EgressAllowlist</code> by name. Not idempotent: 404 if it does not exist
         * (unlike most CRD deletes in this module) so a caller removing a workstation's reference
         * can distinguish "already gone" from a typo.
         *
         * <p>Refuses (409) when a <code>DevWorkstation</code> or <code>ForgejoRunner</code> still
         * references this name: deleting it out from under them used to be silent — the CR kept the
         * dangling name, the operator narrowed the egress policy without telling anyone, and
         * PATCHing the workload to fix it hit the very existence check this delete should have
         * applied. The 409 body's <code>fields</code> names every still-referencing resource as
         * <code>"workstation:&lt;name&gt;"</code> / <code>"runner:&lt;name&gt;"</code>.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDevHarborEgressAllowlist(
                final UUID harborId, final String name) {
            return deleteDevHarborEgressAllowlist(harborId, name, RequestOptions.none());
        }

        /**
         * Delete an <code>EgressAllowlist</code> by name. Not idempotent: 404 if it does not exist
         * (unlike most CRD deletes in this module) so a caller removing a workstation's reference
         * can distinguish "already gone" from a typo.
         *
         * <p>Refuses (409) when a <code>DevWorkstation</code> or <code>ForgejoRunner</code> still
         * references this name: deleting it out from under them used to be silent — the CR kept the
         * dangling name, the operator narrowed the egress policy without telling anyone, and
         * PATCHing the workload to fix it hit the very existence check this delete should have
         * applied. The 409 body's <code>fields</code> names every still-referencing resource as
         * <code>"workstation:&lt;name&gt;"</code> / <code>"runner:&lt;name&gt;"</code>.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDevHarborEgressAllowlist(
                final UUID harborId, final String name, final RequestOptions requestOptions) {
            return DevWorkstationsEgressAllowlists.this
                    .exchangeDeleteDevHarborEgressAllowlist(harborId, name, requestOptions)
                    .sendRaw();
        }
    }
}
