// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.AccessRequestRegisterItem;
import cloud.hyperfluid.models.AccessRequestRegisterPage;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link AccessRequestsRequestsAsync#listRegister}: the {@link AccessRequestRegisterItem}
 * items of one response, and the properties of its body, {@link AccessRequestRegisterPage}. {@code
 * items}, named like members of the page, are on {@link #body()} only.
 */
public final class AccessRequestsRequestsListRegisterAsyncPage
        extends AsyncPage<AccessRequestsRequestsListRegisterAsyncPage, AccessRequestRegisterItem> {
    private final AccessRequestRegisterPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public AccessRequestsRequestsListRegisterAsyncPage(
            AccessRequestRegisterPage body,
            List<AccessRequestRegisterItem> items,
            Supplier<CompletableFuture<AccessRequestsRequestsListRegisterAsyncPage>> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public AccessRequestRegisterPage body() {
        return body;
    }

    /**
     * Pass it as <code>cursor</code> for the next page; absent on the last.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> nextCursor() {
        return body.nextCursor();
    }

    @Override
    public String toString() {
        return "AccessRequestsRequestsListRegisterAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
