// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.Page;
import cloud.hyperfluid.models.KafkaHfClientResponse;
import cloud.hyperfluid.models.KafkaHfClientsPage;

import java.util.List;
import java.util.function.Supplier;

/**
 * A page of {@link KafkaClients#listKafkaServiceClients}: the {@link KafkaHfClientResponse} items
 * of one response, and the properties of its body, {@link KafkaHfClientsPage}.
 *
 * <p>Iterating it yields every item from this page on, fetching the next pages as the iteration
 * goes.
 */
public final class KafkaClientsListKafkaServiceClientsPage
        extends Page<KafkaClientsListKafkaServiceClientsPage, KafkaHfClientResponse> {
    private final KafkaHfClientsPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public KafkaClientsListKafkaServiceClientsPage(
            KafkaHfClientsPage body,
            List<KafkaHfClientResponse> items,
            Supplier<KafkaClientsListKafkaServiceClientsPage> next) {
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
        return "KafkaClientsListKafkaServiceClientsPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
