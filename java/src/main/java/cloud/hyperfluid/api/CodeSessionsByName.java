// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code code.sessions.by_name} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class CodeSessionsByName {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CodeSessionsByName(HyperfluidHttpClient client) {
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
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/by-name/{name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     */
    public void delete(final UUID organizationId, final UUID harborId, final String name) {
        delete(organizationId, harborId, name, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/by-name/{name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, harborId, name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(name, "name");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("code/sessions/by-name")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/by-name/{name}/retry}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     */
    public void retry(final UUID organizationId, final UUID harborId, final String name) {
        retry(organizationId, harborId, name, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/by-name/{name}/retry}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void retry(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        exchangeRetry(organizationId, harborId, name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeRetry(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(name, "name");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("code/sessions/by-name")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .addPathSegments("retry")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/by-name/{name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId, final UUID harborId, final String name) {
            return delete(organizationId, harborId, name, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/by-name/{name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return CodeSessionsByName.this
                    .exchangeDelete(organizationId, harborId, name, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/by-name/{name}/retry}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> retry(
                final UUID organizationId, final UUID harborId, final String name) {
            return retry(organizationId, harborId, name, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/by-name/{name}/retry}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> retry(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return CodeSessionsByName.this
                    .exchangeRetry(organizationId, harborId, name, requestOptions)
                    .sendRaw();
        }
    }
}
