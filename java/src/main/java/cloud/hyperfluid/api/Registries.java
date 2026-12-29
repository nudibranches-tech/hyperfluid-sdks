// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.RegistryResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code registries} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Registries {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Registries(HyperfluidHttpClient client) {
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
     * List the harbor's registries (zero or one in v1 — one-per-harbor).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<RegistryResponse> list(final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * List the harbor's registries (zero or one in v1 — one-per-harbor).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<RegistryResponse> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<RegistryResponse>> exchangeList(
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
                        .addPathSegments("registries")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<RegistryResponse>>() {});
    }

    /**
     * Create the environment's registry. An environment has one: when it already exists, it is
     * returned.
     *
     * <p>Waits until the registry is recorded. On a timeout nothing is kept.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public RegistryResponse createCrd(final UUID organizationId, final UUID harborId) {
        return createCrd(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Create the environment's registry. An environment has one: when it already exists, it is
     * returned.
     *
     * <p>Waits until the registry is recorded. On a timeout nothing is kept.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RegistryResponse createCrd(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeCreateCrd(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RegistryResponse> exchangeCreateCrd(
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
                        .addPathSegments("registries/crd")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(RegistryResponse.class);
    }

    /**
     * Delete the environment's registry. Its images stay in object storage.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     */
    public void deleteCrd(final UUID organizationId, final UUID harborId) {
        deleteCrd(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Delete the environment's registry. Its images stay in object storage.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteCrd(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        exchangeDeleteCrd(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteCrd(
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
                        .addPathSegments("registries/crd")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Get the harbor's single registry.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public RegistryResponse retrieve(final UUID organizationId, final UUID harborId) {
        return retrieve(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Get the harbor's single registry.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RegistryResponse retrieve(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RegistryResponse> exchangeRetrieve(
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
                        .addPathSegments("registry")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(RegistryResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List the harbor's registries (zero or one in v1 — one-per-harbor).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<RegistryResponse>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * List the harbor's registries (zero or one in v1 — one-per-harbor).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<RegistryResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return Registries.this.exchangeList(organizationId, harborId, requestOptions).sendRaw();
        }

        /**
         * Create the environment's registry. An environment has one: when it already exists, it is
         * returned.
         *
         * <p>Waits until the registry is recorded. On a timeout nothing is kept.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RegistryResponse> createCrd(
                final UUID organizationId, final UUID harborId) {
            return createCrd(organizationId, harborId, RequestOptions.none());
        }

        /**
         * Create the environment's registry. An environment has one: when it already exists, it is
         * returned.
         *
         * <p>Waits until the registry is recorded. On a timeout nothing is kept.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RegistryResponse> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return Registries.this
                    .exchangeCreateCrd(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * Delete the environment's registry. Its images stay in object storage.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(final UUID organizationId, final UUID harborId) {
            return deleteCrd(organizationId, harborId, RequestOptions.none());
        }

        /**
         * Delete the environment's registry. Its images stay in object storage.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return Registries.this
                    .exchangeDeleteCrd(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * Get the harbor's single registry.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RegistryResponse> retrieve(
                final UUID organizationId, final UUID harborId) {
            return retrieve(organizationId, harborId, RequestOptions.none());
        }

        /**
         * Get the harbor's single registry.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RegistryResponse> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return Registries.this
                    .exchangeRetrieve(organizationId, harborId, requestOptions)
                    .sendRaw();
        }
    }
}
