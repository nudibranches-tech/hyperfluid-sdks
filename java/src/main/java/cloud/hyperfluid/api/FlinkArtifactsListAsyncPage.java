// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.FlinkArtifactResponse;
import cloud.hyperfluid.models.FlinkArtifactsPage;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link FlinkArtifactsAsync#list}: the {@link FlinkArtifactResponse} items of one
 * response, and the properties of its body, {@link FlinkArtifactsPage}.
 */
public final class FlinkArtifactsListAsyncPage
        extends AsyncPage<FlinkArtifactsListAsyncPage, FlinkArtifactResponse> {
    private final FlinkArtifactsPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public FlinkArtifactsListAsyncPage(
            FlinkArtifactsPage body,
            List<FlinkArtifactResponse> items,
            Supplier<CompletableFuture<FlinkArtifactsListAsyncPage>> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public FlinkArtifactsPage body() {
        return body;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<FlinkArtifactResponse> data() {
        return body.data();
    }

    /**
     * The {@code limit} property.
     *
     * @return the value, never null
     */
    public Long limit() {
        return body.limit();
    }

    /**
     * The {@code page} property.
     *
     * @return the value, never null
     */
    public Long page() {
        return body.page();
    }

    /**
     * The {@code total} property.
     *
     * @return the value, never null
     */
    public Long total() {
        return body.total();
    }

    @Override
    public String toString() {
        return "FlinkArtifactsListAsyncPage{body=" + body + ", hasNextPage=" + hasNextPage() + "}";
    }
}
