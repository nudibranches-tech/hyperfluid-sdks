// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.Page;
import cloud.hyperfluid.models.KafkaHfServiceResponse;
import cloud.hyperfluid.models.KafkaHfServicesPage;

import java.util.List;
import java.util.function.Supplier;

/**
 * A page of {@link KafkaServices#list}: the {@link KafkaHfServiceResponse} items of one response,
 * and the properties of its body, {@link KafkaHfServicesPage}.
 *
 * <p>Iterating it yields every item from this page on, fetching the next pages as the iteration
 * goes.
 */
public final class KafkaServicesListPage
        extends Page<KafkaServicesListPage, KafkaHfServiceResponse> {
    private final KafkaHfServicesPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public KafkaServicesListPage(
            KafkaHfServicesPage body,
            List<KafkaHfServiceResponse> items,
            Supplier<KafkaServicesListPage> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public KafkaHfServicesPage body() {
        return body;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<KafkaHfServiceResponse> data() {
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
     * Clusters matching the search across every page.
     *
     * @return the value, never null
     */
    public Long total() {
        return body.total();
    }

    @Override
    public String toString() {
        return "KafkaServicesListPage{body=" + body + ", hasNextPage=" + hasNextPage() + "}";
    }
}
