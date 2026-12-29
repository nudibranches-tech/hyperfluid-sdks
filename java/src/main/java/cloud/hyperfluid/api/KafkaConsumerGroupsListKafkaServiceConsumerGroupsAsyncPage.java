// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.KafkaConsumerGroupSummary;
import cloud.hyperfluid.models.KafkaConsumerGroupsPage;
import cloud.hyperfluid.models.KafkaGroupsReachability;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link KafkaConsumerGroupsAsync#listKafkaServiceConsumerGroups}: the {@link
 * KafkaConsumerGroupSummary} items of one response, and the properties of its body, {@link
 * KafkaConsumerGroupsPage}.
 */
public final class KafkaConsumerGroupsListKafkaServiceConsumerGroupsAsyncPage
        extends AsyncPage<
                KafkaConsumerGroupsListKafkaServiceConsumerGroupsAsyncPage,
                KafkaConsumerGroupSummary> {
    private final KafkaConsumerGroupsPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public KafkaConsumerGroupsListKafkaServiceConsumerGroupsAsyncPage(
            KafkaConsumerGroupsPage body,
            List<KafkaConsumerGroupSummary> items,
            Supplier<CompletableFuture<KafkaConsumerGroupsListKafkaServiceConsumerGroupsAsyncPage>>
                    next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public KafkaConsumerGroupsPage body() {
        return body;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<KafkaConsumerGroupSummary> data() {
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
     * The {@code reachability} property.
     *
     * @return the value, never null
     */
    public KafkaGroupsReachability reachability() {
        return body.reachability();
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
        return "KafkaConsumerGroupsListKafkaServiceConsumerGroupsAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
