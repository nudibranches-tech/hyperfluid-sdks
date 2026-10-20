// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.ImageSourceSyncsPage;
import cloud.hyperfluid.models.SourceSyncEvent;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link ContainerAppsGitSourceContainerAppsImageSourceAsync#listSyncs}: the {@link
 * SourceSyncEvent} items of one response, and the properties of its body, {@link
 * ImageSourceSyncsPage}. {@code items}, named like members of the page, are on {@link #body()}
 * only.
 */
public final class ContainerAppsGitSourceContainerAppsImageSourceListSyncsAsyncPage
        extends AsyncPage<
                ContainerAppsGitSourceContainerAppsImageSourceListSyncsAsyncPage, SourceSyncEvent> {
    private final ImageSourceSyncsPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public ContainerAppsGitSourceContainerAppsImageSourceListSyncsAsyncPage(
            ImageSourceSyncsPage body,
            List<SourceSyncEvent> items,
            Supplier<
                            CompletableFuture<
                                    ContainerAppsGitSourceContainerAppsImageSourceListSyncsAsyncPage>>
                    next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public ImageSourceSyncsPage body() {
        return body;
    }

    /**
     * Pass back as <code>cursor</code> for the next page; absent on the last one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> nextCursor() {
        return body.nextCursor();
    }

    @Override
    public String toString() {
        return "ContainerAppsGitSourceContainerAppsImageSourceListSyncsAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
