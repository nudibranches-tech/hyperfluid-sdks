// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.FlinkHfSavepointResponse;
import cloud.hyperfluid.models.FlinkHfSavepointsPage;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link FlinkSavepointsAsync#listFlinkDeploymentSavepoints}: the {@link
 * FlinkHfSavepointResponse} items of one response, and the properties of its body, {@link
 * FlinkHfSavepointsPage}.
 */
public final class FlinkSavepointsListFlinkDeploymentSavepointsAsyncPage
        extends AsyncPage<
                FlinkSavepointsListFlinkDeploymentSavepointsAsyncPage, FlinkHfSavepointResponse> {
    private final FlinkHfSavepointsPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public FlinkSavepointsListFlinkDeploymentSavepointsAsyncPage(
            FlinkHfSavepointsPage body,
            List<FlinkHfSavepointResponse> items,
            Supplier<CompletableFuture<FlinkSavepointsListFlinkDeploymentSavepointsAsyncPage>>
                    next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public FlinkHfSavepointsPage body() {
        return body;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<FlinkHfSavepointResponse> data() {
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
        return "FlinkSavepointsListFlinkDeploymentSavepointsAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
