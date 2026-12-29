// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.KafkaHfClientResponse;
import cloud.hyperfluid.models.KafkaHfClientsPage;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link KafkaClientsAsync#listKafkaServiceClients}: the {@link KafkaHfClientResponse}
 * items of one response, and the properties of its body, {@link KafkaHfClientsPage}.
 */
public final class KafkaClientsListKafkaServiceClientsAsyncPage
        extends AsyncPage<KafkaClientsListKafkaServiceClientsAsyncPage, KafkaHfClientResponse> {
    private final KafkaHfClientsPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public KafkaClientsListKafkaServiceClientsAsyncPage(
            KafkaHfClientsPage body,
            List<KafkaHfClientResponse> items,
            Supplier<CompletableFuture<KafkaClientsListKafkaServiceClientsAsyncPage>> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public KafkaHfClientsPage body() {
        return body;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<KafkaHfClientResponse> data() {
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
     * Clients matching the search, across every page.
     *
     * @return the value, never null
     */
    public Long total() {
        return body.total();
    }

    @Override
    public String toString() {
        return "KafkaClientsListKafkaServiceClientsAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
