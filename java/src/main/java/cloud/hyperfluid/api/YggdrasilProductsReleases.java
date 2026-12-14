// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateReleaseRequest;
import cloud.hyperfluid.models.ReleaseSummary;
import cloud.hyperfluid.models.ReleaseView;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil.products.releases} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class YggdrasilProductsReleases {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public YggdrasilProductsReleases(HyperfluidHttpClient client) {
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
     * The releases of a product, the newest first, each with its stage.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body
     */
    public List<ReleaseSummary> list(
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
     * @return the response body
     */
    public List<ReleaseSummary> list(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, productId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ReleaseSummary>> exchangeList(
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
                        .addPathSegments("releases")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<ReleaseSummary>>() {});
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
     * @return the response body
     */
    public ReleaseView create(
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
     * @return the response body
     */
    public ReleaseView create(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final CreateReleaseRequest createReleaseRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(
                        organizationId, harborId, productId, createReleaseRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ReleaseView> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final CreateReleaseRequest createReleaseRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
        Objects.requireNonNull(createReleaseRequest, "body");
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
                        .addPathSegments("releases")
                        .build();
        return client.call("POST", url)
                .json(createReleaseRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "502")
                .options(requestOptions)
                .returning(ReleaseView.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<List<ReleaseSummary>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<ReleaseSummary>> list(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return YggdrasilProductsReleases.this
                    .exchangeList(organizationId, harborId, productId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ReleaseView> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<ReleaseView> create(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final CreateReleaseRequest createReleaseRequest,
                final RequestOptions requestOptions) {
            return YggdrasilProductsReleases.this
                    .exchangeCreate(
                            organizationId,
                            harborId,
                            productId,
                            createReleaseRequest,
                            requestOptions)
                    .sendRaw();
        }
    }
}
