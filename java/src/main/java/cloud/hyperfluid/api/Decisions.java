// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.SystemOneRequest;
import cloud.hyperfluid.models.SystemOneResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code decisions} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Decisions {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Decisions(HyperfluidHttpClient client) {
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
     * Ask an organization's own decision <code>ModelServing</code> one or more closed questions
     * about a state.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param systemOneRequest the request body
     * @return the response body
     */
    public SystemOneResponse decideModelServing(
            final UUID organizationId, final String name, final SystemOneRequest systemOneRequest) {
        return decideModelServing(organizationId, name, systemOneRequest, RequestOptions.none());
    }

    /**
     * Ask an organization's own decision <code>ModelServing</code> one or more closed questions
     * about a state.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param systemOneRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SystemOneResponse decideModelServing(
            final UUID organizationId,
            final String name,
            final SystemOneRequest systemOneRequest,
            final RequestOptions requestOptions) {
        return exchangeDecideModelServing(organizationId, name, systemOneRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SystemOneResponse> exchangeDecideModelServing(
            final UUID organizationId,
            final String name,
            final SystemOneRequest systemOneRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(systemOneRequest, "body");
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
                        .addPathSegments("model-servings")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .addPathSegments("decisions")
                        .build();
        return client.call("POST", url)
                .json(systemOneRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "402",
                        "403",
                        "404",
                        "429",
                        "502",
                        "503",
                        "504")
                .options(requestOptions)
                .returning(SystemOneResponse.class);
    }

    /**
     * Ask a platform shared decision model (e.g. <code>decide-s</code>) one or more closed
     * questions about a state. Metered and, when priced, debited per decision to the calling
     * organization by the gateway (§7).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param systemOneRequest the request body
     * @return the response body
     */
    public SystemOneResponse decideSharedModel(
            final UUID organizationId, final String name, final SystemOneRequest systemOneRequest) {
        return decideSharedModel(organizationId, name, systemOneRequest, RequestOptions.none());
    }

    /**
     * Ask a platform shared decision model (e.g. <code>decide-s</code>) one or more closed
     * questions about a state. Metered and, when priced, debited per decision to the calling
     * organization by the gateway (§7).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param systemOneRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SystemOneResponse decideSharedModel(
            final UUID organizationId,
            final String name,
            final SystemOneRequest systemOneRequest,
            final RequestOptions requestOptions) {
        return exchangeDecideSharedModel(organizationId, name, systemOneRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SystemOneResponse> exchangeDecideSharedModel(
            final UUID organizationId,
            final String name,
            final SystemOneRequest systemOneRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(systemOneRequest, "body");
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
                        .addPathSegments("shared-models")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .addPathSegments("decisions")
                        .build();
        return client.call("POST", url)
                .json(systemOneRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "402",
                        "403",
                        "404",
                        "429",
                        "502",
                        "503",
                        "504")
                .options(requestOptions)
                .returning(SystemOneResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Ask an organization's own decision <code>ModelServing</code> one or more closed questions
         * about a state.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param systemOneRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SystemOneResponse> decideModelServing(
                final UUID organizationId,
                final String name,
                final SystemOneRequest systemOneRequest) {
            return decideModelServing(
                    organizationId, name, systemOneRequest, RequestOptions.none());
        }

        /**
         * Ask an organization's own decision <code>ModelServing</code> one or more closed questions
         * about a state.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param systemOneRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SystemOneResponse> decideModelServing(
                final UUID organizationId,
                final String name,
                final SystemOneRequest systemOneRequest,
                final RequestOptions requestOptions) {
            return Decisions.this
                    .exchangeDecideModelServing(
                            organizationId, name, systemOneRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Ask a platform shared decision model (e.g. <code>decide-s</code>) one or more closed
         * questions about a state. Metered and, when priced, debited per decision to the calling
         * organization by the gateway (§7).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param systemOneRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SystemOneResponse> decideSharedModel(
                final UUID organizationId,
                final String name,
                final SystemOneRequest systemOneRequest) {
            return decideSharedModel(organizationId, name, systemOneRequest, RequestOptions.none());
        }

        /**
         * Ask a platform shared decision model (e.g. <code>decide-s</code>) one or more closed
         * questions about a state. Metered and, when priced, debited per decision to the calling
         * organization by the gateway (§7).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param systemOneRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SystemOneResponse> decideSharedModel(
                final UUID organizationId,
                final String name,
                final SystemOneRequest systemOneRequest,
                final RequestOptions requestOptions) {
            return Decisions.this
                    .exchangeDecideSharedModel(
                            organizationId, name, systemOneRequest, requestOptions)
                    .sendRaw();
        }
    }
}
