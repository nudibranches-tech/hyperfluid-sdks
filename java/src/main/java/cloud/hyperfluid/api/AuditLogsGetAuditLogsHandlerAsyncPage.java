// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.AuditLogPageListAuditLogItem;
import cloud.hyperfluid.models.AuditLogPageListAuditLogItemDataItem;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link AuditLogsAsync#getAuditLogsHandler}: the {@link
 * AuditLogPageListAuditLogItemDataItem} items of one response, and the properties of its body,
 * {@link AuditLogPageListAuditLogItem}.
 */
public final class AuditLogsGetAuditLogsHandlerAsyncPage
        extends AsyncPage<
                AuditLogsGetAuditLogsHandlerAsyncPage, AuditLogPageListAuditLogItemDataItem> {
    private final AuditLogPageListAuditLogItem body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public AuditLogsGetAuditLogsHandlerAsyncPage(
            AuditLogPageListAuditLogItem body,
            List<AuditLogPageListAuditLogItemDataItem> items,
            Supplier<CompletableFuture<AuditLogsGetAuditLogsHandlerAsyncPage>> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public AuditLogPageListAuditLogItem body() {
        return body;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<AuditLogPageListAuditLogItemDataItem> data() {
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
        return "AuditLogsGetAuditLogsHandlerAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
