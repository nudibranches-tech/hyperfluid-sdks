// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.IcebergOptimizeRun;
import cloud.hyperfluid.models.IcebergOptimizeRunsPage;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link IcebergOptimizeAsync#listDataContainerOptimizeHistory}: the {@link
 * IcebergOptimizeRun} items of one response, and the properties of its body, {@link
 * IcebergOptimizeRunsPage}.
 */
public final class IcebergOptimizeListDataContainerOptimizeHistoryAsyncPage
        extends AsyncPage<
                IcebergOptimizeListDataContainerOptimizeHistoryAsyncPage, IcebergOptimizeRun> {
    private final IcebergOptimizeRunsPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public IcebergOptimizeListDataContainerOptimizeHistoryAsyncPage(
            IcebergOptimizeRunsPage body,
            List<IcebergOptimizeRun> items,
            Supplier<CompletableFuture<IcebergOptimizeListDataContainerOptimizeHistoryAsyncPage>>
                    next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public IcebergOptimizeRunsPage body() {
        return body;
    }

    /**
     * Newest first. Each run comes without its heavy fields (<code>error_details</code>, <code>
     * log_output</code> and <code>table_results</code> are <code>null</code>); the run's own route
     * returns them.
     *
     * @return the value, never null
     */
    public List<IcebergOptimizeRun> data() {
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
     * Every run of this catalog, ignoring <code>page</code>/<code>limit</code>.
     *
     * @return the value, never null
     */
    public Long total() {
        return body.total();
    }

    @Override
    public String toString() {
        return "IcebergOptimizeListDataContainerOptimizeHistoryAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
