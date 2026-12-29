// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.TaggedResource;
import cloud.hyperfluid.models.TaggedResourcesResponse;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link TagsAsync#listResources}: the {@link TaggedResource} items of one response, and
 * the properties of its body, {@link TaggedResourcesResponse}. {@code items}, named like members of
 * the page, are on {@link #body()} only.
 */
public final class TagsListResourcesAsyncPage
        extends AsyncPage<TagsListResourcesAsyncPage, TaggedResource> {
    private final TaggedResourcesResponse body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public TagsListResourcesAsyncPage(
            TaggedResourcesResponse body,
            List<TaggedResource> items,
            Supplier<CompletableFuture<TagsListResourcesAsyncPage>> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public TaggedResourcesResponse body() {
        return body;
    }

    /**
     * Pass it back as <code>cursor</code>, with the same tags and kinds, for what follows. <code>
     * null</code> when nothing does. When present, keep going, even after an empty page: only a
     * part of the matches was examined.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> nextCursor() {
        return body.nextCursor();
    }

    @Override
    public String toString() {
        return "TagsListResourcesAsyncPage{body=" + body + ", hasNextPage=" + hasNextPage() + "}";
    }
}
