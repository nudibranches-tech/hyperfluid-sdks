// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.CreditLedgerLine;
import cloud.hyperfluid.models.CreditLedgerResponse;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link LlmCreditsAsync#retrieveOrganizationSapienceCreditsLedger}: the {@link
 * CreditLedgerLine} items of one response, and the properties of its body, {@link
 * CreditLedgerResponse}.
 */
public final class LlmCreditsRetrieveOrganizationSapienceCreditsLedgerAsyncPage
        extends AsyncPage<
                LlmCreditsRetrieveOrganizationSapienceCreditsLedgerAsyncPage, CreditLedgerLine> {
    private final CreditLedgerResponse body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public LlmCreditsRetrieveOrganizationSapienceCreditsLedgerAsyncPage(
            CreditLedgerResponse body,
            List<CreditLedgerLine> items,
            Supplier<
                            CompletableFuture<
                                    LlmCreditsRetrieveOrganizationSapienceCreditsLedgerAsyncPage>>
                    next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public CreditLedgerResponse body() {
        return body;
    }

    /**
     * The {@code lines} property.
     *
     * @return the value, never null
     */
    public List<CreditLedgerLine> lines() {
        return body.lines();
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
        return "LlmCreditsRetrieveOrganizationSapienceCreditsLedgerAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
