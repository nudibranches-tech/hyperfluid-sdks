// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateReleaseRequest;
import cloud.hyperfluid.models.ReleaseSummary;
import cloud.hyperfluid.models.ReleaseView;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.products.releases} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilProductsReleasesAsync {
    private final YggdrasilProductsReleases sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilProductsReleasesAsync(YggdrasilProductsReleases sync) {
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
     * The releases of a product, the newest first, each with its stage.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ReleaseSummary>> list(
            final UUID organizationId, final UUID harborId, final UUID productId) {
        return list(organizationId, harborId, productId, RequestOptions.none());
    }

    /**
     * The releases of a product, the newest first, each with its stage.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ReleaseSummary>> list(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, productId, requestOptions).sendAsync();
    }

    /**
     * Cut a release of <code>main</code> up to a commit of it (default: its head): every applied
     * Change not yet released, the Build of that commit (reused when one stands for it), its notes
     * drafted from the Spec deltas. It supersedes a release not yet in Production, and lists the
     * commits no Change carried. The job finishes it once its Build is green and tags the commit
     * <code>&lt;slug&gt;/r&lt;N&gt;</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param createReleaseRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ReleaseView> create(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final CreateReleaseRequest createReleaseRequest) {
        return create(
                organizationId, harborId, productId, createReleaseRequest, RequestOptions.none());
    }

    /**
     * Cut a release of <code>main</code> up to a commit of it (default: its head): every applied
     * Change not yet released, the Build of that commit (reused when one stands for it), its notes
     * drafted from the Spec deltas. It supersedes a release not yet in Production, and lists the
     * commits no Change carried. The job finishes it once its Build is green and tags the commit
     * <code>&lt;slug&gt;/r&lt;N&gt;</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param createReleaseRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ReleaseView> create(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final CreateReleaseRequest createReleaseRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, harborId, productId, createReleaseRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The releases of a product, the newest first, each with its stage.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ReleaseSummary>>> list(
                final UUID organizationId, final UUID harborId, final UUID productId) {
            return list(organizationId, harborId, productId, RequestOptions.none());
        }

        /**
         * The releases of a product, the newest first, each with its stage.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ReleaseSummary>>> list(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, productId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Cut a release of <code>main</code> up to a commit of it (default: its head): every
         * applied Change not yet released, the Build of that commit (reused when one stands for
         * it), its notes drafted from the Spec deltas. It supersedes a release not yet in
         * Production, and lists the commits no Change carried. The job finishes it once its Build
         * is green and tags the commit <code>&lt;slug&gt;/r&lt;N&gt;</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param createReleaseRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ReleaseView>> create(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final CreateReleaseRequest createReleaseRequest) {
            return create(
                    organizationId,
                    harborId,
                    productId,
                    createReleaseRequest,
                    RequestOptions.none());
        }

        /**
         * Cut a release of <code>main</code> up to a commit of it (default: its head): every
         * applied Change not yet released, the Build of that commit (reused when one stands for
         * it), its notes drafted from the Spec deltas. It supersedes a release not yet in
         * Production, and lists the commits no Change carried. The job finishes it once its Build
         * is green and tags the commit <code>&lt;slug&gt;/r&lt;N&gt;</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param createReleaseRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ReleaseView>> create(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final CreateReleaseRequest createReleaseRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId,
                            harborId,
                            productId,
                            createReleaseRequest,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
