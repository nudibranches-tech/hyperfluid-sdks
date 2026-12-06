// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.AccessInventoryPage;
import cloud.hyperfluid.models.AccessLine;
import cloud.hyperfluid.models.InventoryCounts;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link AccessRequestsAccessAsync#listInventory}: the {@link AccessLine} items of one
 * response, and the properties of its body, {@link AccessInventoryPage}.
 */
public final class AccessRequestsAccessListInventoryAsyncPage
        extends AsyncPage<AccessRequestsAccessListInventoryAsyncPage, AccessLine> {
    private final AccessInventoryPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public AccessRequestsAccessListInventoryAsyncPage(
            AccessInventoryPage body,
            List<AccessLine> items,
            Supplier<CompletableFuture<AccessRequestsAccessListInventoryAsyncPage>> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public AccessInventoryPage body() {
        return body;
    }

    /**
     * The {@code counts} property.
     *
     * @return the value, never null
     */
    public InventoryCounts counts() {
        return body.counts();
    }

    /**
     * The {@code lines} property.
     *
     * @return the value, never null
     */
    public List<AccessLine> lines() {
        return body.lines();
    }

    /**
     * Pass it back as <code>cursor</code> for the next page; absent on the last.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> nextCursor() {
        return body.nextCursor();
    }

    /**
     * Distinct people among those lines.
     *
     * @return the value, never null
     */
    public Integer people() {
        return body.people();
    }

    /**
     * Distinct service accounts among those lines.
     *
     * @return the value, never null
     */
    public Integer serviceAccounts() {
        return body.serviceAccounts();
    }

    /**
     * Lines that answer the filter, over every page.
     *
     * @return the value, never null
     */
    public Integer total() {
        return body.total();
    }

    @Override
    public String toString() {
        return "AccessRequestsAccessListInventoryAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
