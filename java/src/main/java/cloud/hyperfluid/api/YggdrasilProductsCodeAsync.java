// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CodeCompare;
import cloud.hyperfluid.models.CodeFile;
import cloud.hyperfluid.models.CodeTree;
import cloud.hyperfluid.models.FileDiff;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.products.code} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilProductsCodeAsync {
    private final YggdrasilProductsCode sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilProductsCodeAsync(YggdrasilProductsCode sync) {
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
     * The commits of <code>head</code> that <code>base</code> lacks and the files they change in
     * the product's directory; without <code>base</code>, one commit against its parent.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param head the {@code head} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<CodeCompare> retrieveCompare(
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
     * @return the response body, once received
     */
    public CompletableFuture<CodeCompare> retrieveCompare(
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
     * @return the response body, once received
     */
    public CompletableFuture<CodeCompare> retrieveCompare(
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
     * @return the response body, once received
     */
    public CompletableFuture<CodeCompare> retrieveCompare(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final String head,
            final YggdrasilProductsCodeRetrieveCompareOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveCompare(
                        organizationId, harborId, productId, head, options, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<FileDiff> retrieveDiff(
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
     * @return the response body, once received
     */
    public CompletableFuture<FileDiff> retrieveDiff(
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
     * @return the response body, once received
     */
    public CompletableFuture<FileDiff> retrieveDiff(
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
     * @return the response body, once received
     */
    public CompletableFuture<FileDiff> retrieveDiff(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final String head,
            final String path,
            final YggdrasilProductsCodeRetrieveDiffOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDiff(
                        organizationId, harborId, productId, head, path, options, requestOptions)
                .sendAsync();
    }

    /**
     * One file of the product at a branch or a commit, with its text when it is text the console
     * shows.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param path the {@code path} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<CodeFile> retrieveFile(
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
     * @return the response body, once received
     */
    public CompletableFuture<CodeFile> retrieveFile(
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
     * @return the response body, once received
     */
    public CompletableFuture<CodeFile> retrieveFile(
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
     * @return the response body, once received
     */
    public CompletableFuture<CodeFile> retrieveFile(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final String path,
            final YggdrasilProductsCodeRetrieveFileOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveFile(
                        organizationId, harborId, productId, path, options, requestOptions)
                .sendAsync();
    }

    /**
     * The files of the product's directory at a branch or a commit, with their sizes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CodeTree> retrieveTree(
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
     * @return the response body, once received
     */
    public CompletableFuture<CodeTree> retrieveTree(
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
     * @return the response body, once received
     */
    public CompletableFuture<CodeTree> retrieveTree(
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
     * @return the response body, once received
     */
    public CompletableFuture<CodeTree> retrieveTree(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsCodeRetrieveTreeOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveTree(
                        organizationId, harborId, productId, options, requestOptions)
                .sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeCompare>> retrieveCompare(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeCompare>> retrieveCompare(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeCompare>> retrieveCompare(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeCompare>> retrieveCompare(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final String head,
                final YggdrasilProductsCodeRetrieveCompareOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveCompare(
                            organizationId, harborId, productId, head, options, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FileDiff>> retrieveDiff(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FileDiff>> retrieveDiff(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FileDiff>> retrieveDiff(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FileDiff>> retrieveDiff(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final String head,
                final String path,
                final YggdrasilProductsCodeRetrieveDiffOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDiff(
                            organizationId,
                            harborId,
                            productId,
                            head,
                            path,
                            options,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * One file of the product at a branch or a commit, with its text when it is text the
         * console shows.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param path the {@code path} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeFile>> retrieveFile(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeFile>> retrieveFile(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeFile>> retrieveFile(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeFile>> retrieveFile(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final String path,
                final YggdrasilProductsCodeRetrieveFileOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveFile(
                            organizationId, harborId, productId, path, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The files of the product's directory at a branch or a commit, with their sizes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeTree>> retrieveTree(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeTree>> retrieveTree(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeTree>> retrieveTree(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeTree>> retrieveTree(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final YggdrasilProductsCodeRetrieveTreeOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveTree(
                            organizationId, harborId, productId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
