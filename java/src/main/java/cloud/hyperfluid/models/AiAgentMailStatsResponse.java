// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Mail activity counters as reported by the agent runtime. In-memory on the pod: they reset on
 * restart (persistent activity is a later milestone).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentMailStatsResponse {
    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("errors")
    private Long errors;

    @JsonProperty("ignored_senders")
    private Long ignoredSenders;

    @JsonProperty("last_reply_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastReplyAt = JsonField.missing();

    @JsonProperty("received")
    private Long received;

    @JsonProperty("replied")
    private Long replied;

    @JsonProperty("undelivered")
    private Long undelivered;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentMailStatsResponse() {}

    private AiAgentMailStatsResponse(Builder builder) {
        this.enabled = builder.enabled;
        this.errors = builder.errors;
        this.ignoredSenders = builder.ignoredSenders;
        this.lastReplyAt = builder.lastReplyAt;
        this.received = builder.received;
        this.replied = builder.replied;
        this.undelivered = builder.undelivered;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentMailStatsResponse}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.enabled = enabled;
        builder.errors = errors;
        builder.ignoredSenders = ignoredSenders;
        builder.lastReplyAt = lastReplyAt;
        builder.received = received;
        builder.replied = replied;
        builder.undelivered = undelivered;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether the runtime has the mail interface configured.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * Messages that could not be handled: an error reply, or a reply given up on after its send
     * failed repeatedly. NOT incremented while a reply is still being retried — see <code>
     * undelivered</code> for that.
     *
     * @return the value, never null
     */
    public Long errors() {
        return Utils.required(errors, "errors");
    }

    /**
     * Messages dropped by the sender allowlist.
     *
     * @return the value, never null
     */
    public Long ignoredSenders() {
        return Utils.required(ignoredSenders, "ignored_senders");
    }

    /**
     * RFC3339 timestamp of the last successful reply.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastReplyAt() {
        return lastReplyAt.asOptional();
    }

    /**
     * Messages fetched and processed, whatever the outcome.
     *
     * @return the value, never null
     */
    public Long received() {
        return Utils.required(received, "received");
    }

    /**
     * Answers emailed back.
     *
     * @return the value, never null
     */
    public Long replied() {
        return Utils.required(replied, "replied");
    }

    /**
     * Replies generated but not yet delivered, waiting on a send that keeps failing. A gauge, not a
     * counter: it returns to zero when they go out or are given up on (at which point <code>errors
     * </code> counts one). <code>serde(default)</code> so a console talking to an agent from before
     * this field existed — mid-rollout — reads zero instead of failing the whole response.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> undelivered() {
        return Optional.ofNullable(undelivered);
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AiAgentMailStatsResponse that = (AiAgentMailStatsResponse) o;
        return Objects.equals(enabled, that.enabled)
                && Objects.equals(errors, that.errors)
                && Objects.equals(ignoredSenders, that.ignoredSenders)
                && Objects.equals(lastReplyAt, that.lastReplyAt)
                && Objects.equals(received, that.received)
                && Objects.equals(replied, that.replied)
                && Objects.equals(undelivered, that.undelivered)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                enabled,
                errors,
                ignoredSenders,
                lastReplyAt,
                received,
                replied,
                undelivered,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentMailStatsResponse{"
                + "enabled="
                + enabled
                + ", errors="
                + errors
                + ", ignoredSenders="
                + ignoredSenders
                + ", lastReplyAt="
                + lastReplyAt
                + ", received="
                + received
                + ", replied="
                + replied
                + ", undelivered="
                + undelivered
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentMailStatsResponse}. */
    public static final class Builder {
        private Boolean enabled;
        private Long errors;
        private Long ignoredSenders;
        private JsonField<String> lastReplyAt = JsonField.missing();
        private Long received;
        private Long replied;
        private Long undelivered;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether the runtime has the mail interface configured.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * Messages that could not be handled: an error reply, or a reply given up on after its send
         * failed repeatedly. NOT incremented while a reply is still being retried — see <code>
         * undelivered</code> for that.
         *
         * @param errors the value
         * @return this builder
         */
        public Builder errors(Long errors) {
            this.errors = errors;
            return this;
        }

        /**
         * Messages dropped by the sender allowlist.
         *
         * @param ignoredSenders the value
         * @return this builder
         */
        public Builder ignoredSenders(Long ignoredSenders) {
            this.ignoredSenders = ignoredSenders;
            return this;
        }

        /**
         * RFC3339 timestamp of the last successful reply.
         *
         * @param lastReplyAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastReplyAt(String lastReplyAt) {
            this.lastReplyAt = JsonField.ofNullable(lastReplyAt);
            return this;
        }

        /**
         * Messages fetched and processed, whatever the outcome.
         *
         * @param received the value
         * @return this builder
         */
        public Builder received(Long received) {
            this.received = received;
            return this;
        }

        /**
         * Answers emailed back.
         *
         * @param replied the value
         * @return this builder
         */
        public Builder replied(Long replied) {
            this.replied = replied;
            return this;
        }

        /**
         * Replies generated but not yet delivered, waiting on a send that keeps failing. A gauge,
         * not a counter: it returns to zero when they go out or are given up on (at which point
         * <code>errors</code> counts one). <code>serde(default)</code> so a console talking to an
         * agent from before this field existed — mid-rollout — reads zero instead of failing the
         * whole response.
         *
         * @param undelivered the value
         * @return this builder
         */
        public Builder undelivered(Long undelivered) {
            this.undelivered = undelivered;
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code AiAgentMailStatsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentMailStatsResponse build() {
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(errors, "errors");
            Utils.checkRequired(ignoredSenders, "ignored_senders");
            Utils.checkRequired(received, "received");
            Utils.checkRequired(replied, "replied");
            return new AiAgentMailStatsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentMailStatsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentMailStatsResponse fromJson(String json) {
        return Utils.parse(json, AiAgentMailStatsResponse.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
