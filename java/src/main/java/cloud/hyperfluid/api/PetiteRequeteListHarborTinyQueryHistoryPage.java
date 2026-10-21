// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.Page;
import cloud.hyperfluid.models.QueryHistoryEntry;
import cloud.hyperfluid.models.QueryHistoryPage;

import java.util.List;
import java.util.function.Supplier;

/**
 * A page of {@link PetiteRequete#listHarborTinyQueryHistory}: the {@link QueryHistoryEntry} items
 * of one response, and the properties of its body, {@link QueryHistoryPage}.
 *
 * <p>Iterating it yields every item from this page on, fetching the next pages as the iteration
 * goes.
 */
public final class PetiteRequeteListHarborTinyQueryHistoryPage
        extends Page<PetiteRequeteListHarborTinyQueryHistoryPage, QueryHistoryEntry> {
    private final QueryHistoryPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public PetiteRequeteListHarborTinyQueryHistoryPage(
            QueryHistoryPage body,
            List<QueryHistoryEntry> items,
            Supplier<PetiteRequeteListHarborTinyQueryHistoryPage> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public QueryHistoryPage body() {
        return body;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<QueryHistoryEntry> data() {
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
        return "PetiteRequeteListHarborTinyQueryHistoryPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
