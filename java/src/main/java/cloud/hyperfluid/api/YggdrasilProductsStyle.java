// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ApplyStyle;
import cloud.hyperfluid.models.ProductStyle;
import cloud.hyperfluid.models.StyleApplied;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil.products.style} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class YggdrasilProductsStyle {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public YggdrasilProductsStyle(HyperfluidHttpClient client) {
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
     * Where a product stands against the catalog Style: the version on its <code>main</code> (byte
     * for byte), whether <code>theme.css</code> was edited by hand, the newest version, its design
     * system and the open Apply Change.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body
     */
    public ProductStyle retrieve(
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
     * @return the response body
     */
    public ProductStyle retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, productId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ProductStyle> exchangeRetrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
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
                        .addPathSegments("yggdrasil/products")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "product_id",
                                        Utils.encodePathParam(
                                                "product_id", productId, "simple", false)))
                        .addPathSegments("style")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(ProductStyle.class);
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
     * @return the response body
     */
    public StyleApplied apply(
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
     * @return the response body
     */
    public StyleApplied apply(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final ApplyStyle applyStyle,
            final RequestOptions requestOptions) {
        return exchangeApply(organizationId, harborId, productId, applyStyle, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<StyleApplied> exchangeApply(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final ApplyStyle applyStyle,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
        Objects.requireNonNull(applyStyle, "body");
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
                        .addPathSegments("yggdrasil/products")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "product_id",
                                        Utils.encodePathParam(
                                                "product_id", productId, "simple", false)))
                        .addPathSegments("style/apply")
                        .build();
        return client.call("POST", url)
                .json(applyStyle)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(StyleApplied.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<ProductStyle> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<ProductStyle> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return YggdrasilProductsStyle.this
                    .exchangeRetrieve(organizationId, harborId, productId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<StyleApplied> apply(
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
         * @return the status, headers and body
         */
        public ApiResponse<StyleApplied> apply(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final ApplyStyle applyStyle,
                final RequestOptions requestOptions) {
            return YggdrasilProductsStyle.this
                    .exchangeApply(organizationId, harborId, productId, applyStyle, requestOptions)
                    .sendRaw();
        }
    }
}
