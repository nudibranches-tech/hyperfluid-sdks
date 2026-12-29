// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.KafkaBrokerReachability;
import cloud.hyperfluid.models.KafkaLiveTopic;
import cloud.hyperfluid.models.KafkaLiveTopicsPage;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link KafkaTopicsLiveTopicsAsync#list}: the {@link KafkaLiveTopic} items of one
 * response, and the properties of its body, {@link KafkaLiveTopicsPage}.
 */
public final class KafkaTopicsLiveTopicsListAsyncPage
        extends AsyncPage<KafkaTopicsLiveTopicsListAsyncPage, KafkaLiveTopic> {
    private final KafkaLiveTopicsPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public KafkaTopicsLiveTopicsListAsyncPage(
            KafkaLiveTopicsPage body,
            List<KafkaLiveTopic> items,
            Supplier<CompletableFuture<KafkaTopicsLiveTopicsListAsyncPage>> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public KafkaLiveTopicsPage body() {
        return body;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<KafkaLiveTopic> data() {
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
    public KafkaBrokerReachability reachability() {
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
        return "KafkaTopicsLiveTopicsListAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
