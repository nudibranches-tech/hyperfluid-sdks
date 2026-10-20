// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.Page;
import cloud.hyperfluid.models.AuditLogPageAuditEntry;
import cloud.hyperfluid.models.AuditLogPageAuditEntryDataItem;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * A page of {@link AuditLogs#getAuditLogHandler}: the {@link AuditLogPageAuditEntryDataItem} items
 * of one response, and the properties of its body, {@link AuditLogPageAuditEntry}.
 *
 * <p>Iterating it yields every item from this page on, fetching the next pages as the iteration
 * goes.
 */
public final class AuditLogsGetAuditLogHandlerPage
        extends Page<AuditLogsGetAuditLogHandlerPage, AuditLogPageAuditEntryDataItem> {
    private final AuditLogPageAuditEntry body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public AuditLogsGetAuditLogHandlerPage(
            AuditLogPageAuditEntry body,
            List<AuditLogPageAuditEntryDataItem> items,
            Supplier<AuditLogsGetAuditLogHandlerPage> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public AuditLogPageAuditEntry body() {
        return body;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<AuditLogPageAuditEntryDataItem> data() {
        return body.data();
    }

    /**
     * The {@code has_more} property.
     *
     * @return the value, never null
     */
    public Boolean hasMore() {
        return body.hasMore();
    }

    /**
     * Pass back as <code>cursor</code> for the next page; <code>None</code> on the last page.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> nextCursor() {
        return body.nextCursor();
    }

    /**
     * Earliest instant the read covered: the caller's <code>from</code>, or the default window's
     * start. Rows older than this were not searched.
     *
     * @return the value, never null
     */
    public OffsetDateTime windowStart() {
        return body.windowStart();
    }

    @Override
    public String toString() {
        return "AuditLogsGetAuditLogHandlerPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
