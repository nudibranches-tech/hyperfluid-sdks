// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.Page;
import cloud.hyperfluid.models.KafkaMessage;
import cloud.hyperfluid.models.KafkaMessagesPage;

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

/**
 * A page of {@link KafkaMessages#listKafkaServiceLiveTopicMessages}: the {@link KafkaMessage} items
 * of one response, and the properties of its body, {@link KafkaMessagesPage}.
 *
 * <p>Iterating it yields every item from this page on, fetching the next pages as the iteration
 * goes.
 */
public final class KafkaMessagesListKafkaServiceLiveTopicMessagesPage
        extends Page<KafkaMessagesListKafkaServiceLiveTopicMessagesPage, KafkaMessage> {
    private final KafkaMessagesPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public KafkaMessagesListKafkaServiceLiveTopicMessagesPage(
            KafkaMessagesPage body,
            List<KafkaMessage> items,
            Supplier<KafkaMessagesListKafkaServiceLiveTopicMessagesPage> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public KafkaMessagesPage body() {
        return body;
    }

    /**
     * The {@code messages} property.
     *
     * @return the value, never null
     */
    public List<KafkaMessage> messages() {
        return body.messages();
    }

    /**
     * Per partition read: where the next read starts.
     *
     * @return the value, never null
     */
    public Map<String, Long> nextOffsets() {
        return body.nextOffsets();
    }

    /**
     * A cap or the 10 s read timeout stopped the read before the partitions were exhausted.
     *
     * @return the value, never null
     */
    public Boolean truncated() {
        return body.truncated();
    }

    @Override
    public String toString() {
        return "KafkaMessagesListKafkaServiceLiveTopicMessagesPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
