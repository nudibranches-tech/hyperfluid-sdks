// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.internal.HyperfluidHttpClient;

/**
 * The {@code kafka_schemas.schemas} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class KafkaSchemasSchemas {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final KafkaSchemasSchemasSubjects subjects;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public KafkaSchemasSchemas(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.subjects = new KafkaSchemasSchemasSubjects(client);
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
    public KafkaSchemasSchemasSubjects subjects() {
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
        public KafkaSchemasSchemasSubjects.WithRawResponse subjects() {
            return KafkaSchemasSchemas.this.subjects.withRawResponse();
        }
    }
}
