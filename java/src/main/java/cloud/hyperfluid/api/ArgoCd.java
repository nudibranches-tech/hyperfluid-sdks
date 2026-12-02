// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ContainerAppArgocdResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code argo_cd} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class ArgoCd {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final ArgoCdApplications applications;

    private final ArgoCdConnection connection;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ArgoCd(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.applications = new ArgoCdApplications(client);

        this.connection = new ArgoCdConnection(client);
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
     * The {@code applications} operations.
     *
     * @return the operations
     */
    public ArgoCdApplications applications() {
        return applications;
    }

    /**
     * The {@code connection} operations.
     *
     * @return the operations
     */
    public ArgoCdConnection connection() {
        return connection;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/argocd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body
     */
    public ContainerAppArgocdResponse retrieve(final UUID organizationId, final UUID appId) {
        return retrieve(organizationId, appId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/argocd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ContainerAppArgocdResponse retrieve(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, appId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ContainerAppArgocdResponse> exchangeRetrieve(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(appId, "app_id");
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
                        .addPathSegments("container-apps")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "app_id",
                                        Utils.encodePathParam("app_id", appId, "simple", false)))
                        .addPathSegments("argocd")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "429", "500")
                .options(requestOptions)
                .returning(ContainerAppArgocdResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code applications} operations.
         *
         * @return the operations
         */
        public ArgoCdApplications.WithRawResponse applications() {
            return ArgoCd.this.applications.withRawResponse();
        }

        /**
         * The {@code connection} operations.
         *
         * @return the operations
         */
        public ArgoCdConnection.WithRawResponse connection() {
            return ArgoCd.this.connection.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/argocd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ContainerAppArgocdResponse> retrieve(
                final UUID organizationId, final UUID appId) {
            return retrieve(organizationId, appId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/argocd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ContainerAppArgocdResponse> retrieve(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return ArgoCd.this.exchangeRetrieve(organizationId, appId, requestOptions).sendRaw();
        }
    }
}
