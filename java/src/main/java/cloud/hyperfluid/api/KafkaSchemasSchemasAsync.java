// this file is @generated
package cloud.hyperfluid.api;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code kafka_schemas.schemas} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class KafkaSchemasSchemasAsync {
    private final KafkaSchemasSchemas sync;
    private final WithRawResponse withRawResponse;

    private final KafkaSchemasSchemasSubjectsAsync subjects;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public KafkaSchemasSchemasAsync(KafkaSchemasSchemas sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.subjects = new KafkaSchemasSchemasSubjectsAsync(sync.subjects());
    }

    /**
     * The same operations, returning the status and headers along with the body.
     *
     * @return the operations
     */
    public WithRawResponse withRawResponse() {
        return withRawResponse;
    }

    /**
     * The {@code subjects} operations.
     *
     * @return the operations
     */
    public KafkaSchemasSchemasSubjectsAsync subjects() {
        return subjects;
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code subjects} operations.
         *
         * @return the operations
         */
        public KafkaSchemasSchemasSubjectsAsync.WithRawResponse subjects() {
            return KafkaSchemasSchemasAsync.this.subjects.withRawResponse();
        }
    }
}
