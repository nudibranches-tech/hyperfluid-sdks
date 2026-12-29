// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.OrgTagsResponse;
import cloud.hyperfluid.models.TagRewriteRequest;
import cloud.hyperfluid.models.TagRewriteResponse;
import cloud.hyperfluid.models.TaggedResource;
import cloud.hyperfluid.models.TaggedResourcesResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code tags} operations, without blocking: each method returns a {@link CompletableFuture}.
 * Obtained from {@code client.async()}.
 */
public final class TagsAsync {
    private final Tags sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public TagsAsync(Tags sync) {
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
     * Every tag of the organization's resources the caller may read, with how many resources of
     * each kind carry it. Rows are those the environment and organization read gates let through,
     * as on the kinds' own list pages; a tag found only on rows outside them is never listed, nor
     * counted.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<OrgTagsResponse> list(final UUID organizationId) {
        return list(organizationId, TagsListOptions.none(), RequestOptions.none());
    }

    /**
     * Every tag of the organization's resources the caller may read, with how many resources of
     * each kind carry it. Rows are those the environment and organization read gates let through,
     * as on the kinds' own list pages; a tag found only on rows outside them is never listed, nor
     * counted.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<OrgTagsResponse> list(
            final UUID organizationId, final TagsListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * Every tag of the organization's resources the caller may read, with how many resources of
     * each kind carry it. Rows are those the environment and organization read gates let through,
     * as on the kinds' own list pages; a tag found only on rows outside them is never listed, nor
     * counted.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrgTagsResponse> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, TagsListOptions.none(), requestOptions);
    }

    /**
     * Every tag of the organization's resources the caller may read, with how many resources of
     * each kind carry it. Rows are those the environment and organization read gates let through,
     * as on the kinds' own list pages; a tag found only on rows outside them is never listed, nor
     * counted.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrgTagsResponse> list(
            final UUID organizationId,
            final TagsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * The resources the caller may read that carry any of <code>tags</code>, across kinds. Each one
     * is also checked at its own authorization path, so a deny on one resource hides it here as it
     * does on its own page.
     *
     * <p>A request examines a bounded number of matches. When it reaches the bound before the page
     * is full, it returns what it found so far with a <code>next_cursor</code>: a short or an empty
     * page with a <code>next_cursor</code> means "keep going", not "nothing matches". Only a <code>
     * null</code> <code>next_cursor</code> is the end.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<TagsListResourcesAsyncPage> listResources(final UUID organizationId) {
        return listResources(
                organizationId, TagsListResourcesOptions.none(), RequestOptions.none());
    }

    /**
     * The resources the caller may read that carry any of <code>tags</code>, across kinds. Each one
     * is also checked at its own authorization path, so a deny on one resource hides it here as it
     * does on its own page.
     *
     * <p>A request examines a bounded number of matches. When it reaches the bound before the page
     * is full, it returns what it found so far with a <code>next_cursor</code>: a short or an empty
     * page with a <code>next_cursor</code> means "keep going", not "nothing matches". Only a <code>
     * null</code> <code>next_cursor</code> is the end.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<TagsListResourcesAsyncPage> listResources(
            final UUID organizationId, final TagsListResourcesOptions options) {
        return listResources(organizationId, options, RequestOptions.none());
    }

    /**
     * The resources the caller may read that carry any of <code>tags</code>, across kinds. Each one
     * is also checked at its own authorization path, so a deny on one resource hides it here as it
     * does on its own page.
     *
     * <p>A request examines a bounded number of matches. When it reaches the bound before the page
     * is full, it returns what it found so far with a <code>next_cursor</code>: a short or an empty
     * page with a <code>next_cursor</code> means "keep going", not "nothing matches". Only a <code>
     * null</code> <code>next_cursor</code> is the end.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<TagsListResourcesAsyncPage> listResources(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listResources(organizationId, TagsListResourcesOptions.none(), requestOptions);
    }

    /**
     * The resources the caller may read that carry any of <code>tags</code>, across kinds. Each one
     * is also checked at its own authorization path, so a deny on one resource hides it here as it
     * does on its own page.
     *
     * <p>A request examines a bounded number of matches. When it reaches the bound before the page
     * is full, it returns what it found so far with a <code>next_cursor</code>: a short or an empty
     * page with a <code>next_cursor</code> means "keep going", not "nothing matches". Only a <code>
     * null</code> <code>next_cursor</code> is the end.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<TagsListResourcesAsyncPage> listResources(
            final UUID organizationId,
            final TagsListResourcesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListResources(organizationId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfListResources(
                                        response, organizationId, options, requestOptions));
    }

    private TagsListResourcesAsyncPage pageOfListResources(
            TaggedResourcesResponse response,
            final UUID organizationId,
            final TagsListResourcesOptions options,
            final RequestOptions requestOptions) {
        List<TaggedResource> items = Tags.itemsOfListResources(response);
        String next = Tags.nextOfListResources(response, items, options.cursor().orElse(null));
        return new TagsListResourcesAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listResources(
                                        organizationId,
                                        options.toBuilder().cursor(next).build(),
                                        requestOptions));
    }

    /**
     * Renames, merges or deletes tags on every resource the caller may edit, in one transaction. No
     * permission of its own: the environment and organization edit gates of each kind pick the
     * candidates, then each row is checked at the path its own edit route resolves, so a deny on
     * one resource holds here too. Rows the caller may read but not edit are left as they are and
     * counted in <code>skipped</code>; rows they cannot read are neither touched nor counted, so a
     * tag can end up split across environments. Platform secrets are never touched. <code>dry_run
     * </code> counts without writing.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param tagRewriteRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<TagRewriteResponse> rewrite(
            final UUID organizationId, final TagRewriteRequest tagRewriteRequest) {
        return rewrite(organizationId, tagRewriteRequest, RequestOptions.none());
    }

    /**
     * Renames, merges or deletes tags on every resource the caller may edit, in one transaction. No
     * permission of its own: the environment and organization edit gates of each kind pick the
     * candidates, then each row is checked at the path its own edit route resolves, so a deny on
     * one resource holds here too. Rows the caller may read but not edit are left as they are and
     * counted in <code>skipped</code>; rows they cannot read are neither touched nor counted, so a
     * tag can end up split across environments. Platform secrets are never touched. <code>dry_run
     * </code> counts without writing.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param tagRewriteRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<TagRewriteResponse> rewrite(
            final UUID organizationId,
            final TagRewriteRequest tagRewriteRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeRewrite(organizationId, tagRewriteRequest, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Every tag of the organization's resources the caller may read, with how many resources of
         * each kind carry it. Rows are those the environment and organization read gates let
         * through, as on the kinds' own list pages; a tag found only on rows outside them is never
         * listed, nor counted.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgTagsResponse>> list(final UUID organizationId) {
            return list(organizationId, TagsListOptions.none(), RequestOptions.none());
        }

        /**
         * Every tag of the organization's resources the caller may read, with how many resources of
         * each kind carry it. Rows are those the environment and organization read gates let
         * through, as on the kinds' own list pages; a tag found only on rows outside them is never
         * listed, nor counted.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgTagsResponse>> list(
                final UUID organizationId, final TagsListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * Every tag of the organization's resources the caller may read, with how many resources of
         * each kind carry it. Rows are those the environment and organization read gates let
         * through, as on the kinds' own list pages; a tag found only on rows outside them is never
         * listed, nor counted.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgTagsResponse>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, TagsListOptions.none(), requestOptions);
        }

        /**
         * Every tag of the organization's resources the caller may read, with how many resources of
         * each kind carry it. Rows are those the environment and organization read gates let
         * through, as on the kinds' own list pages; a tag found only on rows outside them is never
         * listed, nor counted.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgTagsResponse>> list(
                final UUID organizationId,
                final TagsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, options, requestOptions).sendRawAsync();
        }

        /**
         * The resources the caller may read that carry any of <code>tags</code>, across kinds. Each
         * one is also checked at its own authorization path, so a deny on one resource hides it
         * here as it does on its own page.
         *
         * <p>A request examines a bounded number of matches. When it reaches the bound before the
         * page is full, it returns what it found so far with a <code>next_cursor</code>: a short or
         * an empty page with a <code>next_cursor</code> means "keep going", not "nothing matches".
         * Only a <code>null</code> <code>next_cursor</code> is the end.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<TagsListResourcesAsyncPage>> listResources(
                final UUID organizationId) {
            return listResources(
                    organizationId, TagsListResourcesOptions.none(), RequestOptions.none());
        }

        /**
         * The resources the caller may read that carry any of <code>tags</code>, across kinds. Each
         * one is also checked at its own authorization path, so a deny on one resource hides it
         * here as it does on its own page.
         *
         * <p>A request examines a bounded number of matches. When it reaches the bound before the
         * page is full, it returns what it found so far with a <code>next_cursor</code>: a short or
         * an empty page with a <code>next_cursor</code> means "keep going", not "nothing matches".
         * Only a <code>null</code> <code>next_cursor</code> is the end.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<TagsListResourcesAsyncPage>> listResources(
                final UUID organizationId, final TagsListResourcesOptions options) {
            return listResources(organizationId, options, RequestOptions.none());
        }

        /**
         * The resources the caller may read that carry any of <code>tags</code>, across kinds. Each
         * one is also checked at its own authorization path, so a deny on one resource hides it
         * here as it does on its own page.
         *
         * <p>A request examines a bounded number of matches. When it reaches the bound before the
         * page is full, it returns what it found so far with a <code>next_cursor</code>: a short or
         * an empty page with a <code>next_cursor</code> means "keep going", not "nothing matches".
         * Only a <code>null</code> <code>next_cursor</code> is the end.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<TagsListResourcesAsyncPage>> listResources(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listResources(organizationId, TagsListResourcesOptions.none(), requestOptions);
        }

        /**
         * The resources the caller may read that carry any of <code>tags</code>, across kinds. Each
         * one is also checked at its own authorization path, so a deny on one resource hides it
         * here as it does on its own page.
         *
         * <p>A request examines a bounded number of matches. When it reaches the bound before the
         * page is full, it returns what it found so far with a <code>next_cursor</code>: a short or
         * an empty page with a <code>next_cursor</code> means "keep going", not "nothing matches".
         * Only a <code>null</code> <code>next_cursor</code> is the end.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<TagsListResourcesAsyncPage>> listResources(
                final UUID organizationId,
                final TagsListResourcesOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListResources(organizationId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListResources(
                                                    response.body(),
                                                    organizationId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * Renames, merges or deletes tags on every resource the caller may edit, in one
         * transaction. No permission of its own: the environment and organization edit gates of
         * each kind pick the candidates, then each row is checked at the path its own edit route
         * resolves, so a deny on one resource holds here too. Rows the caller may read but not edit
         * are left as they are and counted in <code>skipped</code>; rows they cannot read are
         * neither touched nor counted, so a tag can end up split across environments. Platform
         * secrets are never touched. <code>dry_run</code> counts without writing.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param tagRewriteRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TagRewriteResponse>> rewrite(
                final UUID organizationId, final TagRewriteRequest tagRewriteRequest) {
            return rewrite(organizationId, tagRewriteRequest, RequestOptions.none());
        }

        /**
         * Renames, merges or deletes tags on every resource the caller may edit, in one
         * transaction. No permission of its own: the environment and organization edit gates of
         * each kind pick the candidates, then each row is checked at the path its own edit route
         * resolves, so a deny on one resource holds here too. Rows the caller may read but not edit
         * are left as they are and counted in <code>skipped</code>; rows they cannot read are
         * neither touched nor counted, so a tag can end up split across environments. Platform
         * secrets are never touched. <code>dry_run</code> counts without writing.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param tagRewriteRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TagRewriteResponse>> rewrite(
                final UUID organizationId,
                final TagRewriteRequest tagRewriteRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeRewrite(organizationId, tagRewriteRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
