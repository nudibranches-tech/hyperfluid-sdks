// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.Page;
import cloud.hyperfluid.models.ListSecurityDecisionsResponse;
import cloud.hyperfluid.models.SecurityDecisionLogResponse;

import java.util.List;
import java.util.function.Supplier;

/**
 * A page of {@link AuditLogsSecurityDecisions#list}: the {@link SecurityDecisionLogResponse} items
 * of one response, and the properties of its body, {@link ListSecurityDecisionsResponse}.
 *
 * <p>Iterating it yields every item from this page on, fetching the next pages as the iteration
 * goes.
 */
public final class AuditLogsSecurityDecisionsListPage
        extends Page<AuditLogsSecurityDecisionsListPage, SecurityDecisionLogResponse> {
    private final ListSecurityDecisionsResponse body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public AuditLogsSecurityDecisionsListPage(
            ListSecurityDecisionsResponse body,
            List<SecurityDecisionLogResponse> items,
            Supplier<AuditLogsSecurityDecisionsListPage> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public ListSecurityDecisionsResponse body() {
        return body;
    }

    /**
     * The {@code logs} property.
     *
     * @return the value, never null
     */
    public List<SecurityDecisionLogResponse> logs() {
        return body.logs();
    }

    @Override
    public String toString() {
        return "AuditLogsSecurityDecisionsListPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
