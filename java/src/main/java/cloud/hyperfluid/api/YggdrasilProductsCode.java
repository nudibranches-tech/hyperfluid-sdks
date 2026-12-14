// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CodeCompare;
import cloud.hyperfluid.models.CodeFile;
import cloud.hyperfluid.models.CodeTree;
import cloud.hyperfluid.models.FileDiff;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil.products.code} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class YggdrasilProductsCode {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public YggdrasilProductsCode(HyperfluidHttpClient client) {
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
     * The commits of <code>head</code> that <code>base</code> lacks and the files they change in
     * the product's directory; without <code>base</code>, one commit against its parent.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param head the {@code head} required parameter
     * @return the response body
     */
    public CodeCompare retrieveCompare(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final String head) {
        return retrieveCompare(
                organizationId,
                harborId,
                productId,
                head,
                YggdrasilProductsCodeRetrieveCompareOptions.none(),
                RequestOptions.none());
    }

    /**
     * The commits of <code>head</code> that <code>base</code> lacks and the files they change in
     * the product's directory; without <code>base</code>, one commit against its parent.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param head the {@code head} required parameter
     * @param options the optional parameters
     * @return the response body
     */
    public CodeCompare retrieveCompare(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final String head,
            final YggdrasilProductsCodeRetrieveCompareOptions options) {
        return retrieveCompare(
                organizationId, harborId, productId, head, options, RequestOptions.none());
    }

    /**
     * The commits of <code>head</code> that <code>base</code> lacks and the files they change in
     * the product's directory; without <code>base</code>, one commit against its parent.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param head the {@code head} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CodeCompare retrieveCompare(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final String head,
            final RequestOptions requestOptions) {
        return retrieveCompare(
                organizationId,
                harborId,
                productId,
                head,
                YggdrasilProductsCodeRetrieveCompareOptions.none(),
                requestOptions);
    }

    /**
     * The commits of <code>head</code> that <code>base</code> lacks and the files they change in
     * the product's directory; without <code>base</code>, one commit against its parent.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param head the {@code head} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CodeCompare retrieveCompare(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final String head,
            final YggdrasilProductsCodeRetrieveCompareOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveCompare(
                        organizationId, harborId, productId, head, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CodeCompare> exchangeRetrieveCompare(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final String head,
            final YggdrasilProductsCodeRetrieveCompareOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
        Objects.requireNonNull(head, "head");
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
                        .addPathSegments("code/compare");
        String value1 = options.base().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("base", value1);
        }
        url.addQueryParameter("head", head);
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "502")
                .options(requestOptions)
                .returning(CodeCompare.class);
    }

    /**
     * One file of the product from <code>base</code> to <code>head</code>, line by line, in hunks
     * with their context.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param head the {@code head} required parameter
     * @param path the {@code path} required parameter
     * @return the response body
     */
    public FileDiff retrieveDiff(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final String head,
            final String path) {
        return retrieveDiff(
                organizationId,
                harborId,
                productId,
                head,
                path,
                YggdrasilProductsCodeRetrieveDiffOptions.none(),
                RequestOptions.none());
    }

    /**
     * One file of the product from <code>base</code> to <code>head</code>, line by line, in hunks
     * with their context.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param head the {@code head} required parameter
     * @param path the {@code path} required parameter
     * @param options the optional parameters
     * @return the response body
     */
    public FileDiff retrieveDiff(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final String head,
            final String path,
            final YggdrasilProductsCodeRetrieveDiffOptions options) {
        return retrieveDiff(
                organizationId, harborId, productId, head, path, options, RequestOptions.none());
    }

    /**
     * One file of the product from <code>base</code> to <code>head</code>, line by line, in hunks
     * with their context.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param head the {@code head} required parameter
     * @param path the {@code path} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FileDiff retrieveDiff(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final String head,
            final String path,
            final RequestOptions requestOptions) {
        return retrieveDiff(
                organizationId,
                harborId,
                productId,
                head,
                path,
                YggdrasilProductsCodeRetrieveDiffOptions.none(),
                requestOptions);
    }

    /**
     * One file of the product from <code>base</code> to <code>head</code>, line by line, in hunks
     * with their context.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param head the {@code head} required parameter
     * @param path the {@code path} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FileDiff retrieveDiff(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final String head,
            final String path,
            final YggdrasilProductsCodeRetrieveDiffOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveDiff(
                        organizationId, harborId, productId, head, path, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<FileDiff> exchangeRetrieveDiff(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final String head,
            final String path,
            final YggdrasilProductsCodeRetrieveDiffOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
        Objects.requireNonNull(head, "head");
        Objects.requireNonNull(path, "path");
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
                        .addPathSegments("code/diff");
        String value1 = options.base().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("base", value1);
        }
        url.addQueryParameter("head", head);
        url.addQueryParameter("path", path);
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "502")
                .options(requestOptions)
                .returning(FileDiff.class);
    }

    /**
     * One file of the product at a branch or a commit, with its text when it is text the console
     * shows.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param path the {@code path} required parameter
     * @return the response body
     */
    public CodeFile retrieveFile(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final String path) {
        return retrieveFile(
                organizationId,
                harborId,
                productId,
                path,
                YggdrasilProductsCodeRetrieveFileOptions.none(),
                RequestOptions.none());
    }

    /**
     * One file of the product at a branch or a commit, with its text when it is text the console
     * shows.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param path the {@code path} required parameter
     * @param options the optional parameters
     * @return the response body
     */
    public CodeFile retrieveFile(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final String path,
            final YggdrasilProductsCodeRetrieveFileOptions options) {
        return retrieveFile(
                organizationId, harborId, productId, path, options, RequestOptions.none());
    }

    /**
     * One file of the product at a branch or a commit, with its text when it is text the console
     * shows.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param path the {@code path} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CodeFile retrieveFile(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final String path,
            final RequestOptions requestOptions) {
        return retrieveFile(
                organizationId,
                harborId,
                productId,
                path,
                YggdrasilProductsCodeRetrieveFileOptions.none(),
                requestOptions);
    }

    /**
     * One file of the product at a branch or a commit, with its text when it is text the console
     * shows.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param path the {@code path} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CodeFile retrieveFile(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final String path,
            final YggdrasilProductsCodeRetrieveFileOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveFile(
                        organizationId, harborId, productId, path, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CodeFile> exchangeRetrieveFile(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final String path,
            final YggdrasilProductsCodeRetrieveFileOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
        Objects.requireNonNull(path, "path");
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
                        .addPathSegments("code/file");
        String value1 = options.ref().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("ref", value1);
        }
        url.addQueryParameter("path", path);
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "502")
                .options(requestOptions)
                .returning(CodeFile.class);
    }

    /**
     * The files of the product's directory at a branch or a commit, with their sizes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body
     */
    public CodeTree retrieveTree(
            final UUID organizationId, final UUID harborId, final UUID productId) {
        return retrieveTree(
                organizationId,
                harborId,
                productId,
                YggdrasilProductsCodeRetrieveTreeOptions.none(),
                RequestOptions.none());
    }

    /**
     * The files of the product's directory at a branch or a commit, with their sizes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public CodeTree retrieveTree(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsCodeRetrieveTreeOptions options) {
        return retrieveTree(organizationId, harborId, productId, options, RequestOptions.none());
    }

    /**
     * The files of the product's directory at a branch or a commit, with their sizes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CodeTree retrieveTree(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return retrieveTree(
                organizationId,
                harborId,
                productId,
                YggdrasilProductsCodeRetrieveTreeOptions.none(),
                requestOptions);
    }

    /**
     * The files of the product's directory at a branch or a commit, with their sizes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CodeTree retrieveTree(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsCodeRetrieveTreeOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveTree(organizationId, harborId, productId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CodeTree> exchangeRetrieveTree(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsCodeRetrieveTreeOptions options,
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
                        .addPathSegments("code/tree");
        String value1 = options.ref().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("ref", value1);
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "502")
                .options(requestOptions)
                .returning(CodeTree.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The commits of <code>head</code> that <code>base</code> lacks and the files they change
         * in the product's directory; without <code>base</code>, one commit against its parent.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param head the {@code head} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<CodeCompare> retrieveCompare(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final String head) {
            return retrieveCompare(
                    organizationId,
                    harborId,
                    productId,
                    head,
                    YggdrasilProductsCodeRetrieveCompareOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The commits of <code>head</code> that <code>base</code> lacks and the files they change
         * in the product's directory; without <code>base</code>, one commit against its parent.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param head the {@code head} required parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CodeCompare> retrieveCompare(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final String head,
                final YggdrasilProductsCodeRetrieveCompareOptions options) {
            return retrieveCompare(
                    organizationId, harborId, productId, head, options, RequestOptions.none());
        }

        /**
         * The commits of <code>head</code> that <code>base</code> lacks and the files they change
         * in the product's directory; without <code>base</code>, one commit against its parent.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param head the {@code head} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CodeCompare> retrieveCompare(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final String head,
                final RequestOptions requestOptions) {
            return retrieveCompare(
                    organizationId,
                    harborId,
                    productId,
                    head,
                    YggdrasilProductsCodeRetrieveCompareOptions.none(),
                    requestOptions);
        }

        /**
         * The commits of <code>head</code> that <code>base</code> lacks and the files they change
         * in the product's directory; without <code>base</code>, one commit against its parent.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param head the {@code head} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CodeCompare> retrieveCompare(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final String head,
                final YggdrasilProductsCodeRetrieveCompareOptions options,
                final RequestOptions requestOptions) {
            return YggdrasilProductsCode.this
                    .exchangeRetrieveCompare(
                            organizationId, harborId, productId, head, options, requestOptions)
                    .sendRaw();
        }

        /**
         * One file of the product from <code>base</code> to <code>head</code>, line by line, in
         * hunks with their context.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param head the {@code head} required parameter
         * @param path the {@code path} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<FileDiff> retrieveDiff(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final String head,
                final String path) {
            return retrieveDiff(
                    organizationId,
                    harborId,
                    productId,
                    head,
                    path,
                    YggdrasilProductsCodeRetrieveDiffOptions.none(),
                    RequestOptions.none());
        }

        /**
         * One file of the product from <code>base</code> to <code>head</code>, line by line, in
         * hunks with their context.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param head the {@code head} required parameter
         * @param path the {@code path} required parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<FileDiff> retrieveDiff(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final String head,
                final String path,
                final YggdrasilProductsCodeRetrieveDiffOptions options) {
            return retrieveDiff(
                    organizationId,
                    harborId,
                    productId,
                    head,
                    path,
                    options,
                    RequestOptions.none());
        }

        /**
         * One file of the product from <code>base</code> to <code>head</code>, line by line, in
         * hunks with their context.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param head the {@code head} required parameter
         * @param path the {@code path} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FileDiff> retrieveDiff(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final String head,
                final String path,
                final RequestOptions requestOptions) {
            return retrieveDiff(
                    organizationId,
                    harborId,
                    productId,
                    head,
                    path,
                    YggdrasilProductsCodeRetrieveDiffOptions.none(),
                    requestOptions);
        }

        /**
         * One file of the product from <code>base</code> to <code>head</code>, line by line, in
         * hunks with their context.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param head the {@code head} required parameter
         * @param path the {@code path} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FileDiff> retrieveDiff(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final String head,
                final String path,
                final YggdrasilProductsCodeRetrieveDiffOptions options,
                final RequestOptions requestOptions) {
            return YggdrasilProductsCode.this
                    .exchangeRetrieveDiff(
                            organizationId,
                            harborId,
                            productId,
                            head,
                            path,
                            options,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * One file of the product at a branch or a commit, with its text when it is text the
         * console shows.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param path the {@code path} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<CodeFile> retrieveFile(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final String path) {
            return retrieveFile(
                    organizationId,
                    harborId,
                    productId,
                    path,
                    YggdrasilProductsCodeRetrieveFileOptions.none(),
                    RequestOptions.none());
        }

        /**
         * One file of the product at a branch or a commit, with its text when it is text the
         * console shows.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param path the {@code path} required parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CodeFile> retrieveFile(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final String path,
                final YggdrasilProductsCodeRetrieveFileOptions options) {
            return retrieveFile(
                    organizationId, harborId, productId, path, options, RequestOptions.none());
        }

        /**
         * One file of the product at a branch or a commit, with its text when it is text the
         * console shows.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param path the {@code path} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CodeFile> retrieveFile(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final String path,
                final RequestOptions requestOptions) {
            return retrieveFile(
                    organizationId,
                    harborId,
                    productId,
                    path,
                    YggdrasilProductsCodeRetrieveFileOptions.none(),
                    requestOptions);
        }

        /**
         * One file of the product at a branch or a commit, with its text when it is text the
         * console shows.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param path the {@code path} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CodeFile> retrieveFile(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final String path,
                final YggdrasilProductsCodeRetrieveFileOptions options,
                final RequestOptions requestOptions) {
            return YggdrasilProductsCode.this
                    .exchangeRetrieveFile(
                            organizationId, harborId, productId, path, options, requestOptions)
                    .sendRaw();
        }

        /**
         * The files of the product's directory at a branch or a commit, with their sizes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CodeTree> retrieveTree(
                final UUID organizationId, final UUID harborId, final UUID productId) {
            return retrieveTree(
                    organizationId,
                    harborId,
                    productId,
                    YggdrasilProductsCodeRetrieveTreeOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The files of the product's directory at a branch or a commit, with their sizes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CodeTree> retrieveTree(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final YggdrasilProductsCodeRetrieveTreeOptions options) {
            return retrieveTree(
                    organizationId, harborId, productId, options, RequestOptions.none());
        }

        /**
         * The files of the product's directory at a branch or a commit, with their sizes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CodeTree> retrieveTree(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return retrieveTree(
                    organizationId,
                    harborId,
                    productId,
                    YggdrasilProductsCodeRetrieveTreeOptions.none(),
                    requestOptions);
        }

        /**
         * The files of the product's directory at a branch or a commit, with their sizes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CodeTree> retrieveTree(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final YggdrasilProductsCodeRetrieveTreeOptions options,
                final RequestOptions requestOptions) {
            return YggdrasilProductsCode.this
                    .exchangeRetrieveTree(
                            organizationId, harborId, productId, options, requestOptions)
                    .sendRaw();
        }
    }
}
