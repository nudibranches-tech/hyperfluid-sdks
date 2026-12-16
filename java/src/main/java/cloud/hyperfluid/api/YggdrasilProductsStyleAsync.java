// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ApplyStyle;
import cloud.hyperfluid.models.ProductStyle;
import cloud.hyperfluid.models.StyleApplied;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.products.style} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilProductsStyleAsync {
    private final YggdrasilProductsStyle sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilProductsStyleAsync(YggdrasilProductsStyle sync) {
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
     * Where a product stands against the catalog Style: the version on its <code>main</code> (byte
     * for byte), whether <code>theme.css</code> was edited by hand, the newest version, its design
     * system and the open Apply Change.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ProductStyle> retrieve(
            final UUID organizationId, final UUID harborId, final UUID productId) {
        return retrieve(organizationId, harborId, productId, RequestOptions.none());
    }

    /**
     * Where a product stands against the catalog Style: the version on its <code>main</code> (byte
     * for byte), whether <code>theme.css</code> was edited by hand, the newest version, its design
     * system and the open Apply Change.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ProductStyle> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, productId, requestOptions)
                .sendAsync();
    }

    /**
     * Apply a published version of the catalog Style to a product: one Change that writes <code>
     * web/app/static/ui/theme.css</code> (and moves a product on Yggdrasil UI 1.0 to 1.1), with its
     * Build queued. A person only, with no model needed. 201 for a new Change, 200 for the open one
     * of that version.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param applyStyle the request body
     * @return the response body, once received
     */
    public CompletableFuture<StyleApplied> apply(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final ApplyStyle applyStyle) {
        return apply(organizationId, harborId, productId, applyStyle, RequestOptions.none());
    }

    /**
     * Apply a published version of the catalog Style to a product: one Change that writes <code>
     * web/app/static/ui/theme.css</code> (and moves a product on Yggdrasil UI 1.0 to 1.1), with its
     * Build queued. A person only, with no model needed. 201 for a new Change, 200 for the open one
     * of that version.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param applyStyle the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<StyleApplied> apply(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final ApplyStyle applyStyle,
            final RequestOptions requestOptions) {
        return sync.exchangeApply(organizationId, harborId, productId, applyStyle, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Where a product stands against the catalog Style: the version on its <code>main</code>
         * (byte for byte), whether <code>theme.css</code> was edited by hand, the newest version,
         * its design system and the open Apply Change.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductStyle>> retrieve(
                final UUID organizationId, final UUID harborId, final UUID productId) {
            return retrieve(organizationId, harborId, productId, RequestOptions.none());
        }

        /**
         * Where a product stands against the catalog Style: the version on its <code>main</code>
         * (byte for byte), whether <code>theme.css</code> was edited by hand, the newest version,
         * its design system and the open Apply Change.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductStyle>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, productId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Apply a published version of the catalog Style to a product: one Change that writes
         * <code>web/app/static/ui/theme.css</code> (and moves a product on Yggdrasil UI 1.0 to
         * 1.1), with its Build queued. A person only, with no model needed. 201 for a new Change,
         * 200 for the open one of that version.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param applyStyle the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<StyleApplied>> apply(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final ApplyStyle applyStyle) {
            return apply(organizationId, harborId, productId, applyStyle, RequestOptions.none());
        }

        /**
         * Apply a published version of the catalog Style to a product: one Change that writes
         * <code>web/app/static/ui/theme.css</code> (and moves a product on Yggdrasil UI 1.0 to
         * 1.1), with its Build queued. A person only, with no model needed. 201 for a new Change,
         * 200 for the open one of that version.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param applyStyle the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<StyleApplied>> apply(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final ApplyStyle applyStyle,
                final RequestOptions requestOptions) {
            return sync.exchangeApply(
                            organizationId, harborId, productId, applyStyle, requestOptions)
                    .sendRawAsync();
        }
    }
}
