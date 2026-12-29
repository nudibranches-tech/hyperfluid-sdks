// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.Page;
import cloud.hyperfluid.models.KafkaHfReplicationResponse;
import cloud.hyperfluid.models.KafkaHfReplicationsPage;

import java.util.List;
import java.util.function.Supplier;

/**
 * A page of {@link KafkaReplication#list}: the {@link KafkaHfReplicationResponse} items of one
 * response, and the properties of its body, {@link KafkaHfReplicationsPage}.
 *
 * <p>Iterating it yields every item from this page on, fetching the next pages as the iteration
 * goes.
 */
public final class KafkaReplicationListPage
        extends Page<KafkaReplicationListPage, KafkaHfReplicationResponse> {
    private final KafkaHfReplicationsPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public KafkaReplicationListPage(
            KafkaHfReplicationsPage body,
            List<KafkaHfReplicationResponse> items,
            Supplier<KafkaReplicationListPage> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public KafkaHfReplicationsPage body() {
        return body;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<KafkaHfReplicationResponse> data() {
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
     * Replications matching the search, across every page.
     *
     * @return the value, never null
     */
    public Long total() {
        return body.total();
    }

    @Override
    public String toString() {
        return "KafkaReplicationListPage{body=" + body + ", hasNextPage=" + hasNextPage() + "}";
    }
}
