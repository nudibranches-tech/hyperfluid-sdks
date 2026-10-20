// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.PipelineResponseData;
import cloud.hyperfluid.models.PipelinesPage;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link PipelinesAsync#list}: the {@link PipelineResponseData} items of one response,
 * and the properties of its body, {@link PipelinesPage}.
 */
public final class PipelinesListAsyncPage
        extends AsyncPage<PipelinesListAsyncPage, PipelineResponseData> {
    private final PipelinesPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public PipelinesListAsyncPage(
            PipelinesPage body,
            List<PipelineResponseData> items,
            Supplier<CompletableFuture<PipelinesListAsyncPage>> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public PipelinesPage body() {
        return body;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<PipelineResponseData> data() {
        return body.data();
    }

    /**
     * Page size actually served.
     *
     * @return the value, never null
     */
    public Long limit() {
        return body.limit();
    }

    /**
     * Zero-based page index actually served.
     *
     * @return the value, never null
     */
    public Long page() {
        return body.page();
    }

    /**
     * Total rows matching the filters, ignoring <code>page</code>/<code>limit</code> — for the
     * caller to compute page count.
     *
     * @return the value, never null
     */
    public Long total() {
        return body.total();
    }

    @Override
    public String toString() {
        return "PipelinesListAsyncPage{body=" + body + ", hasNextPage=" + hasNextPage() + "}";
    }
}
