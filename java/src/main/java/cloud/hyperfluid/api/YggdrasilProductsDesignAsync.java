// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DesignUpgrade;
import cloud.hyperfluid.models.DesignUpgradeRequest;
import cloud.hyperfluid.models.DesignView;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.products.design} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilProductsDesignAsync {
    private final YggdrasilProductsDesign sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilProductsDesignAsync(YggdrasilProductsDesign sync) {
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
     * The Screens of a product at a release or a Spec version: each state with its renders from the
     * Build of that commit, its test and its findings; the components seen; the design system and
     * the template; the checks. Renders are linked, never generated on read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<DesignView> retrieve(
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
     * @return the response body, once received
     */
    public CompletableFuture<DesignView> retrieve(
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
     * @return the response body, once received
     */
    public CompletableFuture<DesignView> retrieve(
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
     * @return the response body, once received
     */
    public CompletableFuture<DesignView> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsDesignRetrieveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, productId, options, requestOptions)
                .sendAsync();
    }

    /**
     * "Preview upgrade": a draft chore Change with one Task that upgrades the design system (or the
     * template) to the version the platform offers, run by the Builder.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param designUpgradeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<DesignUpgrade> upgrade(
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
     * @return the response body, once received
     */
    public CompletableFuture<DesignUpgrade> upgrade(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final DesignUpgradeRequest designUpgradeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpgrade(
                        organizationId, harborId, productId, designUpgradeRequest, requestOptions)
                .sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DesignView>> retrieve(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DesignView>> retrieve(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DesignView>> retrieve(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DesignView>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final YggdrasilProductsDesignRetrieveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(
                            organizationId, harborId, productId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * "Preview upgrade": a draft chore Change with one Task that upgrades the design system (or
         * the template) to the version the platform offers, run by the Builder.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param designUpgradeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DesignUpgrade>> upgrade(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DesignUpgrade>> upgrade(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final DesignUpgradeRequest designUpgradeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpgrade(
                            organizationId,
                            harborId,
                            productId,
                            designUpgradeRequest,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
