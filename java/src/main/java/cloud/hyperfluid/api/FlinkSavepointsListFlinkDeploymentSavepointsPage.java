// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.Page;
import cloud.hyperfluid.models.FlinkHfSavepointResponse;
import cloud.hyperfluid.models.FlinkHfSavepointsPage;

import java.util.List;
import java.util.function.Supplier;

/**
 * A page of {@link FlinkSavepoints#listFlinkDeploymentSavepoints}: the {@link
 * FlinkHfSavepointResponse} items of one response, and the properties of its body, {@link
 * FlinkHfSavepointsPage}.
 *
 * <p>Iterating it yields every item from this page on, fetching the next pages as the iteration
 * goes.
 */
public final class FlinkSavepointsListFlinkDeploymentSavepointsPage
        extends Page<FlinkSavepointsListFlinkDeploymentSavepointsPage, FlinkHfSavepointResponse> {
    private final FlinkHfSavepointsPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public FlinkSavepointsListFlinkDeploymentSavepointsPage(
            FlinkHfSavepointsPage body,
            List<FlinkHfSavepointResponse> items,
            Supplier<FlinkSavepointsListFlinkDeploymentSavepointsPage> next) {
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
        return "FlinkSavepointsListFlinkDeploymentSavepointsPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
