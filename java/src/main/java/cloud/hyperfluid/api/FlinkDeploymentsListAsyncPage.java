// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.FlinkHfDeploymentResponse;
import cloud.hyperfluid.models.FlinkHfDeploymentsPage;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link FlinkDeploymentsAsync#list}: the {@link FlinkHfDeploymentResponse} items of one
 * response, and the properties of its body, {@link FlinkHfDeploymentsPage}.
 */
public final class FlinkDeploymentsListAsyncPage
        extends AsyncPage<FlinkDeploymentsListAsyncPage, FlinkHfDeploymentResponse> {
    private final FlinkHfDeploymentsPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public FlinkDeploymentsListAsyncPage(
            FlinkHfDeploymentsPage body,
            List<FlinkHfDeploymentResponse> items,
            Supplier<CompletableFuture<FlinkDeploymentsListAsyncPage>> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public FlinkHfDeploymentsPage body() {
        return body;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<FlinkHfDeploymentResponse> data() {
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
        return "FlinkDeploymentsListAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
