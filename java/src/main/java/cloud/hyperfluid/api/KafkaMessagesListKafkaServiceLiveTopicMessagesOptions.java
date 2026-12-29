// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.KafkaDecodeMode;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listKafkaServiceLiveTopicMessages}, immutable: build them with
 * {@link #builder()}.
 */
public final class KafkaMessagesListKafkaServiceLiveTopicMessagesOptions {
    private final Integer partition;
    private final Long offset;
    private final Long timestampMs;
    private final Integer limit;
    private final Integer maxBytes;
    private final KafkaDecodeMode decode;

    private KafkaMessagesListKafkaServiceLiveTopicMessagesOptions(Builder builder) {
        this.partition = builder.partition;
        this.offset = builder.offset;
        this.timestampMs = builder.timestampMs;
        this.limit = builder.limit;
        this.maxBytes = builder.maxBytes;
        this.decode = builder.decode;
    }

    /**
     * A builder of parameters.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * No parameters.
     *
     * @return empty parameters
     */
    public static KafkaMessagesListKafkaServiceLiveTopicMessagesOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.partition = partition;
        builder.offset = offset;
        builder.timestampMs = timestampMs;
        builder.limit = limit;
        builder.maxBytes = maxBytes;
        builder.decode = decode;
        return builder;
    }

    /**
     * One partition; absent reads every partition.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> partition() {
        return Optional.ofNullable(partition);
    }

    /**
     * With <code>from=offset</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> offset() {
        return Optional.ofNullable(offset);
    }

    /**
     * With <code>from=timestamp</code>, in milliseconds since the Unix epoch.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> timestampMs() {
        return Optional.ofNullable(timestampMs);
    }

    /**
     * Most messages returned: 50 by default, at most 500.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * Most bytes returned: 1 MiB by default, at most 4 MiB.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> maxBytes() {
        return Optional.ofNullable(maxBytes);
    }

    /**
     * Defaults to <code>auto</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<KafkaDecodeMode> decode() {
        return Optional.ofNullable(decode);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        KafkaMessagesListKafkaServiceLiveTopicMessagesOptions that =
                (KafkaMessagesListKafkaServiceLiveTopicMessagesOptions) o;
        return Objects.equals(partition, that.partition)
                && Objects.equals(offset, that.offset)
                && Objects.equals(timestampMs, that.timestampMs)
                && Objects.equals(limit, that.limit)
                && Objects.equals(maxBytes, that.maxBytes)
                && Objects.equals(decode, that.decode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(partition, offset, timestampMs, limit, maxBytes, decode);
    }

    @Override
    public String toString() {
        return "KafkaMessagesListKafkaServiceLiveTopicMessagesOptions{"
                + "partition="
                + partition
                + ", offset="
                + offset
                + ", timestampMs="
                + timestampMs
                + ", limit="
                + limit
                + ", maxBytes="
                + maxBytes
                + ", decode="
                + decode
                + "}";
    }

    /** Builds {@link KafkaMessagesListKafkaServiceLiveTopicMessagesOptions}. */
    public static final class Builder {
        private Integer partition;
        private Long offset;
        private Long timestampMs;
        private Integer limit;
        private Integer maxBytes;
        private KafkaDecodeMode decode;

        private Builder() {}

        /**
         * One partition; absent reads every partition.
         *
         * @param partition the value, null to leave it out
         * @return this builder
         */
        public Builder partition(Integer partition) {
            this.partition = partition;
            return this;
        }

        /**
         * With <code>from=offset</code>.
         *
         * @param offset the value, null to leave it out
         * @return this builder
         */
        public Builder offset(Long offset) {
            this.offset = offset;
            return this;
        }

        /**
         * With <code>from=timestamp</code>, in milliseconds since the Unix epoch.
         *
         * @param timestampMs the value, null to leave it out
         * @return this builder
         */
        public Builder timestampMs(Long timestampMs) {
            this.timestampMs = timestampMs;
            return this;
        }

        /**
         * Most messages returned: 50 by default, at most 500.
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /**
         * Most bytes returned: 1 MiB by default, at most 4 MiB.
         *
         * @param maxBytes the value, null to leave it out
         * @return this builder
         */
        public Builder maxBytes(Integer maxBytes) {
            this.maxBytes = maxBytes;
            return this;
        }

        /**
         * Defaults to <code>auto</code>.
         *
         * @param decode the value, null to leave it out
         * @return this builder
         */
        public Builder decode(KafkaDecodeMode decode) {
            this.decode = decode;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public KafkaMessagesListKafkaServiceLiveTopicMessagesOptions build() {
            return new KafkaMessagesListKafkaServiceLiveTopicMessagesOptions(this);
        }
    }
}
