// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.McpServerCall;
import cloud.hyperfluid.models.McpServerCallsView;
import cloud.hyperfluid.models.McpUsageFreshness;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link ToolServersServersAsync#listCalls}: the {@link McpServerCall} items of one
 * response, and the properties of its body, {@link McpServerCallsView}.
 */
public final class ToolServersServersListCallsAsyncPage
        extends AsyncPage<ToolServersServersListCallsAsyncPage, McpServerCall> {
    private final McpServerCallsView body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public ToolServersServersListCallsAsyncPage(
            McpServerCallsView body,
            List<McpServerCall> items,
            Supplier<CompletableFuture<ToolServersServersListCallsAsyncPage>> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public McpServerCallsView body() {
        return body;
    }

    /**
     * The {@code calls} property.
     *
     * @return the value, never null
     */
    public List<McpServerCall> calls() {
        return body.calls();
    }

    /**
     * Calls made after may be missing.
     *
     * @return the value, never null
     */
    public OffsetDateTime completeThrough() {
        return body.completeThrough();
    }

    /**
     * The {@code freshness} property.
     *
     * @return the value, never null
     */
    public McpUsageFreshness freshness() {
        return body.freshness();
    }

    /**
     * Give it as <code>cursor</code> for the next page. Absent on the last one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> nextCursor() {
        return body.nextCursor();
    }

    /**
     * Calls made before are not listed.
     *
     * @return the value, never null
     */
    public OffsetDateTime since() {
        return body.since();
    }

    @Override
    public String toString() {
        return "ToolServersServersListCallsAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
