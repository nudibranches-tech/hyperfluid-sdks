// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateHarborCrdRequestBody;
import cloud.hyperfluid.models.Harbor;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code harbors.crd} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class HarborsCrd {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public HarborsCrd(HyperfluidHttpClient client) {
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
     * {@code POST /api/v1/organizations/{organization_id}/harbors/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createHarborCrdRequestBody the request body
     * @return the response body
     */
    public Harbor create(
            final UUID organizationId,
            final CreateHarborCrdRequestBody createHarborCrdRequestBody) {
        return create(organizationId, createHarborCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createHarborCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Harbor create(
            final UUID organizationId,
            final CreateHarborCrdRequestBody createHarborCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, createHarborCrdRequestBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Harbor> exchangeCreate(
            final UUID organizationId,
            final CreateHarborCrdRequestBody createHarborCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createHarborCrdRequestBody, "body");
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
                        .addPathSegments("harbors/crd")
                        .build();
        return client.call("POST", url)
                .json(createHarborCrdRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409", "500")
                .options(requestOptions)
                .returning(Harbor.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborSlug the {@code harbor_slug} path parameter
     */
    public void delete(final UUID organizationId, final String harborSlug) {
        delete(organizationId, harborSlug, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborSlug the {@code harbor_slug} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final String harborSlug,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, harborSlug, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final String harborSlug,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborSlug, "harbor_slug");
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
                        .addPathSegments("harbors/crd")
                        .addPathSegment(Utils.pathSegment("harbor_slug", harborSlug))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createHarborCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Harbor> create(
                final UUID organizationId,
                final CreateHarborCrdRequestBody createHarborCrdRequestBody) {
            return create(organizationId, createHarborCrdRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createHarborCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Harbor> create(
                final UUID organizationId,
                final CreateHarborCrdRequestBody createHarborCrdRequestBody,
                final RequestOptions requestOptions) {
            return HarborsCrd.this
                    .exchangeCreate(organizationId, createHarborCrdRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborSlug the {@code harbor_slug} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID organizationId, final String harborSlug) {
            return delete(organizationId, harborSlug, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborSlug the {@code harbor_slug} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final String harborSlug,
                final RequestOptions requestOptions) {
            return HarborsCrd.this
                    .exchangeDelete(organizationId, harborSlug, requestOptions)
                    .sendRaw();
        }
    }
}
