// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.ListSecurityDecisionsResponse;
import cloud.hyperfluid.models.SecurityDecisionLogResponse;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link AuditLogsSecurityDecisionsAsync#list}: the {@link SecurityDecisionLogResponse}
 * items of one response, and the properties of its body, {@link ListSecurityDecisionsResponse}.
 */
public final class AuditLogsSecurityDecisionsListAsyncPage
        extends AsyncPage<AuditLogsSecurityDecisionsListAsyncPage, SecurityDecisionLogResponse> {
    private final ListSecurityDecisionsResponse body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public AuditLogsSecurityDecisionsListAsyncPage(
            ListSecurityDecisionsResponse body,
            List<SecurityDecisionLogResponse> items,
            Supplier<CompletableFuture<AuditLogsSecurityDecisionsListAsyncPage>> next) {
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
        return "AuditLogsSecurityDecisionsListAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
