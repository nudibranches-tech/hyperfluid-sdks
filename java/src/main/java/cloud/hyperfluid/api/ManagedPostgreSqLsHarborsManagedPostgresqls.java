// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateManagedPostgresqlCrdRequestBody;
import cloud.hyperfluid.models.ManagedPostgresqlResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code managed_postgre_sq_ls.harbors.managed_postgresqls} operations, blocking. {@link
 * #withRawResponse()} has the same methods returning the status and headers along with the body.
 */
public final class ManagedPostgreSqLsHarborsManagedPostgresqls {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ManagedPostgreSqLsHarborsManagedPostgresqls(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<ManagedPostgresqlResponse> list(final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ManagedPostgresqlResponse> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ManagedPostgresqlResponse>> exchangeList(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("managed-postgresqls")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<ManagedPostgresqlResponse>>() {});
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createManagedPostgresqlCrdRequestBody the request body
     * @return the response body
     */
    public ManagedPostgresqlResponse createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody) {
        return createCrd(
                organizationId,
                harborId,
                createManagedPostgresqlCrdRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createManagedPostgresqlCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ManagedPostgresqlResponse createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateCrd(
                        organizationId,
                        harborId,
                        createManagedPostgresqlCrdRequestBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ManagedPostgresqlResponse> exchangeCreateCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createManagedPostgresqlCrdRequestBody, "body");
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
                        .addPathSegments("managed-postgresqls/crd")
                        .build();
        return client.call("POST", url)
                .json(createManagedPostgresqlCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422",
                        "500")
                .options(requestOptions)
                .returning(ManagedPostgresqlResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ManagedPostgresqlResponse>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ManagedPostgresqlResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return ManagedPostgreSqLsHarborsManagedPostgresqls.this
                    .exchangeList(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createManagedPostgresqlCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlResponse> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody) {
            return createCrd(
                    organizationId,
                    harborId,
                    createManagedPostgresqlCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createManagedPostgresqlCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlResponse> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody,
                final RequestOptions requestOptions) {
            return ManagedPostgreSqLsHarborsManagedPostgresqls.this
                    .exchangeCreateCrd(
                            organizationId,
                            harborId,
                            createManagedPostgresqlCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }
    }
}
