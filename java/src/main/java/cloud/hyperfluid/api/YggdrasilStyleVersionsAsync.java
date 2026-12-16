// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.StyleVersion;
import cloud.hyperfluid.models.StyleVersionSummary;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.style.versions} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilStyleVersionsAsync {
    private final YggdrasilStyleVersions sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilStyleVersionsAsync(YggdrasilStyleVersions sync) {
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
     * The published versions, newest first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<StyleVersionSummary>> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The published versions, newest first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<StyleVersionSummary>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * One published version, with its values and its contrast report.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param version the {@code version} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<StyleVersion> retrieve(
            final UUID organizationId, final UUID harborId, final Integer version) {
        return retrieve(organizationId, harborId, version, RequestOptions.none());
    }

    /**
     * One published version, with its values and its contrast report.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param version the {@code version} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<StyleVersion> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final Integer version,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, version, requestOptions).sendAsync();
    }

    /**
     * Delete a version nobody needs. A catalog admin only; never the latest version, nor one that
     * was applied to a product.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param version the {@code version} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID harborId, final Integer version) {
        return delete(organizationId, harborId, version, RequestOptions.none());
    }

    /**
     * Delete a version nobody needs. A catalog admin only; never the latest version, nor one that
     * was applied to a product.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param version the {@code version} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final Integer version,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, harborId, version, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The published versions, newest first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<StyleVersionSummary>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * The published versions, newest first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<StyleVersionSummary>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * One published version, with its values and its contrast report.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param version the {@code version} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<StyleVersion>> retrieve(
                final UUID organizationId, final UUID harborId, final Integer version) {
            return retrieve(organizationId, harborId, version, RequestOptions.none());
        }

        /**
         * One published version, with its values and its contrast report.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param version the {@code version} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<StyleVersion>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final Integer version,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, version, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Delete a version nobody needs. A catalog admin only; never the latest version, nor one
         * that was applied to a product.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param version the {@code version} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID harborId, final Integer version) {
            return delete(organizationId, harborId, version, RequestOptions.none());
        }

        /**
         * Delete a version nobody needs. A catalog admin only; never the latest version, nor one
         * that was applied to a product.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param version the {@code version} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final Integer version,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, harborId, version, requestOptions)
                    .sendRawAsync();
        }
    }
}
