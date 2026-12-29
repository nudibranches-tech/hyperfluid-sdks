// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.RegistryResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code registries} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RegistriesAsync {
    private final Registries sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RegistriesAsync(Registries sync) {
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
     * List the harbor's registries (zero or one in v1 — one-per-harbor).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<RegistryResponse>> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * List the harbor's registries (zero or one in v1 — one-per-harbor).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<RegistryResponse>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * Create the environment's registry. An environment has one: when it already exists, it is
     * returned.
     *
     * <p>Waits until the registry is recorded. On a timeout nothing is kept.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RegistryResponse> createCrd(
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
     * @return the response body, once received
     */
    public CompletableFuture<RegistryResponse> createCrd(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * Delete the environment's registry. Its images stay in object storage.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(final UUID organizationId, final UUID harborId) {
        return deleteCrd(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Delete the environment's registry. Its images stay in object storage.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteCrd(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * Get the harbor's single registry.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RegistryResponse> retrieve(
            final UUID organizationId, final UUID harborId) {
        return retrieve(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Get the harbor's single registry.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RegistryResponse> retrieve(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List the harbor's registries (zero or one in v1 — one-per-harbor).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RegistryResponse>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * List the harbor's registries (zero or one in v1 — one-per-harbor).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RegistryResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * Create the environment's registry. An environment has one: when it already exists, it is
         * returned.
         *
         * <p>Waits until the registry is recorded. On a timeout nothing is kept.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryResponse>> createCrd(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * Delete the environment's registry. Its images stay in object storage.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId, final UUID harborId) {
            return deleteCrd(organizationId, harborId, RequestOptions.none());
        }

        /**
         * Delete the environment's registry. Its images stay in object storage.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteCrd(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * Get the harbor's single registry.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryResponse>> retrieve(
                final UUID organizationId, final UUID harborId) {
            return retrieve(organizationId, harborId, RequestOptions.none());
        }

        /**
         * Get the harbor's single registry.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryResponse>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, requestOptions).sendRawAsync();
        }
    }
}
