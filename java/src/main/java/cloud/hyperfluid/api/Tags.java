// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.OrgTagsResponse;
import cloud.hyperfluid.models.TagRewriteRequest;
import cloud.hyperfluid.models.TagRewriteResponse;
import cloud.hyperfluid.models.TaggedKind;
import cloud.hyperfluid.models.TaggedResource;
import cloud.hyperfluid.models.TaggedResourcesResponse;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code tags} operations, blocking. {@link #withRawResponse()} has the same methods returning
 * the status and headers along with the body.
 */
public final class Tags {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Tags(HyperfluidHttpClient client) {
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
     * Every tag of the organization's resources the caller may read, with how many resources of
     * each kind carry it. Rows are those the environment and organization read gates let through,
     * as on the kinds' own list pages; a tag found only on rows outside them is never listed, nor
     * counted.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public OrgTagsResponse list(final UUID organizationId) {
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
     * @return the response body
     */
    public OrgTagsResponse list(final UUID organizationId, final TagsListOptions options) {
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
     * @return the response body
     */
    public OrgTagsResponse list(final UUID organizationId, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public OrgTagsResponse list(
            final UUID organizationId,
            final TagsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrgTagsResponse> exchangeList(
            final UUID organizationId,
            final TagsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("tags");
        String value1 = options.q().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("q", value1);
        }
        Long value2 = options.limit().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value2));
        }
        List<TaggedKind> value3 = options.kind().orElse(null);
        if (value3 != null) {
            Utils.addExplodedQueryParameter(url, "kind", value3);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "500", "503")
                .options(requestOptions)
                .returning(OrgTagsResponse.class);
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public TagsListResourcesPage listResources(final UUID organizationId) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public TagsListResourcesPage listResources(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public TagsListResourcesPage listResources(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public TagsListResourcesPage listResources(
            final UUID organizationId,
            final TagsListResourcesOptions options,
            final RequestOptions requestOptions) {
        return pageOfListResources(
                exchangeListResources(organizationId, options, requestOptions).send(),
                organizationId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<TaggedResourcesResponse> exchangeListResources(
            final UUID organizationId,
            final TagsListResourcesOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("tags/resources");
        String value1 = options.cursor().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("cursor", value1);
        }
        Long value2 = options.perPage().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("per_page", Utils.serializeQueryParam(value2));
        }
        List<String> value3 = options.tags().orElse(null);
        if (value3 != null) {
            Utils.addExplodedQueryParameter(url, "tags", value3);
        }
        List<TaggedKind> value4 = options.kind().orElse(null);
        if (value4 != null) {
            Utils.addExplodedQueryParameter(url, "kind", value4);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "500", "503")
                .options(requestOptions)
                .returning(TaggedResourcesResponse.class);
    }

    private TagsListResourcesPage pageOfListResources(
            TaggedResourcesResponse response,
            final UUID organizationId,
            final TagsListResourcesOptions options,
            final RequestOptions requestOptions) {
        List<TaggedResource> items = itemsOfListResources(response);
        String next = nextOfListResources(response, items, options.cursor().orElse(null));
        return new TagsListResourcesPage(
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

    static List<TaggedResource> itemsOfListResources(TaggedResourcesResponse response) {
        return Utils.optional(response.items()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfListResources(
            TaggedResourcesResponse response, List<TaggedResource> items, String current) {
        if (items.isEmpty()) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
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
     * @return the response body
     */
    public TagRewriteResponse rewrite(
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
     * @return the response body
     */
    public TagRewriteResponse rewrite(
            final UUID organizationId,
            final TagRewriteRequest tagRewriteRequest,
            final RequestOptions requestOptions) {
        return exchangeRewrite(organizationId, tagRewriteRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<TagRewriteResponse> exchangeRewrite(
            final UUID organizationId,
            final TagRewriteRequest tagRewriteRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(tagRewriteRequest, "body");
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
                        .addPathSegments("tags/rewrite")
                        .build();
        return client.call("POST", url)
                .json(tagRewriteRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "409",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(TagRewriteResponse.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<OrgTagsResponse> list(final UUID organizationId) {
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
         * @return the status, headers and body
         */
        public ApiResponse<OrgTagsResponse> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<OrgTagsResponse> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<OrgTagsResponse> list(
                final UUID organizationId,
                final TagsListOptions options,
                final RequestOptions requestOptions) {
            return Tags.this.exchangeList(organizationId, options, requestOptions).sendRaw();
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
         * @return the status, headers and page
         */
        public ApiResponse<TagsListResourcesPage> listResources(final UUID organizationId) {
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
         * @return the status, headers and page
         */
        public ApiResponse<TagsListResourcesPage> listResources(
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
         * @return the status, headers and page
         */
        public ApiResponse<TagsListResourcesPage> listResources(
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
         * @return the status, headers and page
         */
        public ApiResponse<TagsListResourcesPage> listResources(
                final UUID organizationId,
                final TagsListResourcesOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<TaggedResourcesResponse> response =
                    exchangeListResources(organizationId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListResources(response.body(), organizationId, options, requestOptions));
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
         * @return the status, headers and body
         */
        public ApiResponse<TagRewriteResponse> rewrite(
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
         * @return the status, headers and body
         */
        public ApiResponse<TagRewriteResponse> rewrite(
                final UUID organizationId,
                final TagRewriteRequest tagRewriteRequest,
                final RequestOptions requestOptions) {
            return Tags.this
                    .exchangeRewrite(organizationId, tagRewriteRequest, requestOptions)
                    .sendRaw();
        }
    }
}
