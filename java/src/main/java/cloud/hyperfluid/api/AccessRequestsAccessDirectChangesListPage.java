// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.Page;
import cloud.hyperfluid.models.DirectAccessChangePage;
import cloud.hyperfluid.models.DirectAccessChangeResponse;

import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * A page of {@link AccessRequestsAccessDirectChanges#list}: the {@link DirectAccessChangeResponse}
 * items of one response, and the properties of its body, {@link DirectAccessChangePage}.
 *
 * <p>Iterating it yields every item from this page on, fetching the next pages as the iteration
 * goes.
 */
public final class AccessRequestsAccessDirectChangesListPage
        extends Page<AccessRequestsAccessDirectChangesListPage, DirectAccessChangeResponse> {
    private final DirectAccessChangePage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public AccessRequestsAccessDirectChangesListPage(
            DirectAccessChangePage body,
            List<DirectAccessChangeResponse> items,
            Supplier<AccessRequestsAccessDirectChangesListPage> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public DirectAccessChangePage body() {
        return body;
    }

    /**
     * The {@code changes} property.
     *
     * @return the value, never null
     */
    public List<DirectAccessChangeResponse> changes() {
        return body.changes();
    }

    /**
     * The {@code next_cursor} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> nextCursor() {
        return body.nextCursor();
    }

    /**
     * Changes nobody acknowledged yet, over every page.
     *
     * @return the value, never null
     */
    public Integer unacknowledged() {
        return body.unacknowledged();
    }

    @Override
    public String toString() {
        return "AccessRequestsAccessDirectChangesListPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
