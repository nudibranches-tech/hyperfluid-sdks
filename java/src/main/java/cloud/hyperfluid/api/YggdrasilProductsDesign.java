// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.DesignUpgrade;
import cloud.hyperfluid.models.DesignUpgradeRequest;
import cloud.hyperfluid.models.DesignView;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil.products.design} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class YggdrasilProductsDesign {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public YggdrasilProductsDesign(HyperfluidHttpClient client) {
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
     * The Screens of a product at a release or a Spec version: each state with its renders from the
     * Build of that commit, its test and its findings; the components seen; the design system and
     * the template; the checks. Renders are linked, never generated on read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body
     */
    public DesignView retrieve(
            final UUID organizationId, final UUID harborId, final UUID productId) {
        return retrieve(
                organizationId,
                harborId,
                productId,
                YggdrasilProductsDesignRetrieveOptions.none(),
                RequestOptions.none());
    }

    /**
     * The Screens of a product at a release or a Spec version: each state with its renders from the
     * Build of that commit, its test and its findings; the components seen; the design system and
     * the template; the checks. Renders are linked, never generated on read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public DesignView retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsDesignRetrieveOptions options) {
        return retrieve(organizationId, harborId, productId, options, RequestOptions.none());
    }

    /**
     * The Screens of a product at a release or a Spec version: each state with its renders from the
     * Build of that commit, its test and its findings; the components seen; the design system and
     * the template; the checks. Renders are linked, never generated on read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DesignView retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return retrieve(
                organizationId,
                harborId,
                productId,
                YggdrasilProductsDesignRetrieveOptions.none(),
                requestOptions);
    }

    /**
     * The Screens of a product at a release or a Spec version: each state with its renders from the
     * Build of that commit, its test and its findings; the components seen; the design system and
     * the template; the checks. Renders are linked, never generated on read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DesignView retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsDesignRetrieveOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, productId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<DesignView> exchangeRetrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsDesignRetrieveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("design");
        Integer value1 = options.version().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("version", Utils.serializeQueryParam(value1));
        }
        UUID value2 = options.release().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("release", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "502")
                .options(requestOptions)
                .returning(DesignView.class);
    }

    /**
     * "Preview upgrade": a draft chore Change with one Task that upgrades the design system (or the
     * template) to the version the platform offers, run by the Builder.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param designUpgradeRequest the request body
     * @return the response body
     */
    public DesignUpgrade upgrade(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final DesignUpgradeRequest designUpgradeRequest) {
        return upgrade(
                organizationId, harborId, productId, designUpgradeRequest, RequestOptions.none());
    }

    /**
     * "Preview upgrade": a draft chore Change with one Task that upgrades the design system (or the
     * template) to the version the platform offers, run by the Builder.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param designUpgradeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DesignUpgrade upgrade(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final DesignUpgradeRequest designUpgradeRequest,
            final RequestOptions requestOptions) {
        return exchangeUpgrade(
                        organizationId, harborId, productId, designUpgradeRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<DesignUpgrade> exchangeUpgrade(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final DesignUpgradeRequest designUpgradeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
        Objects.requireNonNull(designUpgradeRequest, "body");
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
                        .addPathSegments("design/upgrade")
                        .build();
        return client.call("POST", url)
                .json(designUpgradeRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "503")
                .options(requestOptions)
                .returning(DesignUpgrade.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The Screens of a product at a release or a Spec version: each state with its renders from
         * the Build of that commit, its test and its findings; the components seen; the design
         * system and the template; the checks. Renders are linked, never generated on read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<DesignView> retrieve(
                final UUID organizationId, final UUID harborId, final UUID productId) {
            return retrieve(
                    organizationId,
                    harborId,
                    productId,
                    YggdrasilProductsDesignRetrieveOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The Screens of a product at a release or a Spec version: each state with its renders from
         * the Build of that commit, its test and its findings; the components seen; the design
         * system and the template; the checks. Renders are linked, never generated on read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<DesignView> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final YggdrasilProductsDesignRetrieveOptions options) {
            return retrieve(organizationId, harborId, productId, options, RequestOptions.none());
        }

        /**
         * The Screens of a product at a release or a Spec version: each state with its renders from
         * the Build of that commit, its test and its findings; the components seen; the design
         * system and the template; the checks. Renders are linked, never generated on read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DesignView> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return retrieve(
                    organizationId,
                    harborId,
                    productId,
                    YggdrasilProductsDesignRetrieveOptions.none(),
                    requestOptions);
        }

        /**
         * The Screens of a product at a release or a Spec version: each state with its renders from
         * the Build of that commit, its test and its findings; the components seen; the design
         * system and the template; the checks. Renders are linked, never generated on read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DesignView> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final YggdrasilProductsDesignRetrieveOptions options,
                final RequestOptions requestOptions) {
            return YggdrasilProductsDesign.this
                    .exchangeRetrieve(organizationId, harborId, productId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * "Preview upgrade": a draft chore Change with one Task that upgrades the design system (or
         * the template) to the version the platform offers, run by the Builder.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param designUpgradeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<DesignUpgrade> upgrade(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final DesignUpgradeRequest designUpgradeRequest) {
            return upgrade(
                    organizationId,
                    harborId,
                    productId,
                    designUpgradeRequest,
                    RequestOptions.none());
        }

        /**
         * "Preview upgrade": a draft chore Change with one Task that upgrades the design system (or
         * the template) to the version the platform offers, run by the Builder.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param designUpgradeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DesignUpgrade> upgrade(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final DesignUpgradeRequest designUpgradeRequest,
                final RequestOptions requestOptions) {
            return YggdrasilProductsDesign.this
                    .exchangeUpgrade(
                            organizationId,
                            harborId,
                            productId,
                            designUpgradeRequest,
                            requestOptions)
                    .sendRaw();
        }
    }
}
