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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A message: the prompt, or the Builder's words (markdown).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TranscriptPartMessageVariant {
    @JsonProperty("at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> at = JsonField.missing();

    @JsonProperty("ended_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> endedAt = JsonField.missing();

    @JsonProperty("kind")
    private String kind = "message";

    @JsonProperty("role")
    private TranscriptRole role;

    @JsonProperty("subagent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> subagent = JsonField.missing();

    @JsonProperty("text")
    private String text;

    @JsonProperty("truncated")
    private Boolean truncated;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TranscriptPartMessageVariant() {}

    private TranscriptPartMessageVariant(Builder builder) {
        this.at = builder.at;
        this.endedAt = builder.endedAt;
        this.kind = builder.kind;
        this.role = builder.role;
        this.subagent = builder.subagent;
        this.text = builder.text;
        this.truncated = builder.truncated;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TranscriptPartMessageVariant}.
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
        builder.at = at;
        builder.endedAt = endedAt;
        builder.kind = kind;
        builder.role = role;
        builder.subagent = subagent;
        builder.text = text;
        builder.truncated = truncated;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * When the part began.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> at() {
        return at.asOptional();
    }

    /**
     * When it ended, when the Builder's session says.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> endedAt() {
        return endedAt.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code role} property.
     *
     * @return the value, never null
     */
    public TranscriptRole role() {
        return Utils.required(role, "role");
    }

    /**
     * The subagent session (a <code>task</code> the Builder started) the part belongs to; absent
     * for the Builder's own session. Its tokens and time are the run's.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> subagent() {
        return subagent.asOptional();
    }

    /**
     * The {@code text} property.
     *
     * @return the value, never null
     */
    public String text() {
        return Utils.required(text, "text");
    }

    /**
     * The {@code truncated} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> truncated() {
        return Optional.ofNullable(truncated);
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
        TranscriptPartMessageVariant that = (TranscriptPartMessageVariant) o;
        return Objects.equals(at, that.at)
                && Objects.equals(endedAt, that.endedAt)
                && Objects.equals(kind, that.kind)
                && Objects.equals(role, that.role)
                && Objects.equals(subagent, that.subagent)
                && Objects.equals(text, that.text)
                && Objects.equals(truncated, that.truncated)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                at, endedAt, kind, role, subagent, text, truncated, additionalProperties);
    }

    @Override
    public String toString() {
        return "TranscriptPartMessageVariant{"
                + "at="
                + at
                + ", endedAt="
                + endedAt
                + ", kind="
                + kind
                + ", role="
                + role
                + ", subagent="
                + subagent
                + ", text="
                + text
                + ", truncated="
                + truncated
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TranscriptPartMessageVariant}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> at = JsonField.missing();
        private JsonField<OffsetDateTime> endedAt = JsonField.missing();
        private String kind = "message";
        private TranscriptRole role;
        private JsonField<String> subagent = JsonField.missing();
        private String text;
        private Boolean truncated;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * When the part began.
         *
         * @param at the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder at(OffsetDateTime at) {
            this.at = JsonField.ofNullable(at);
            return this;
        }

        /**
         * When it ended, when the Builder's session says.
         *
         * @param endedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endedAt(OffsetDateTime endedAt) {
            this.endedAt = JsonField.ofNullable(endedAt);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code role} property.
         *
         * @param role the value
         * @return this builder
         */
        public Builder role(TranscriptRole role) {
            this.role = role;
            return this;
        }

        /**
         * The subagent session (a <code>task</code> the Builder started) the part belongs to;
         * absent for the Builder's own session. Its tokens and time are the run's.
         *
         * @param subagent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder subagent(String subagent) {
            this.subagent = JsonField.ofNullable(subagent);
            return this;
        }

        /**
         * The {@code text} property.
         *
         * @param text the value
         * @return this builder
         */
        public Builder text(String text) {
            this.text = text;
            return this;
        }

        /**
         * The {@code truncated} property.
         *
         * @param truncated the value
         * @return this builder
         */
        public Builder truncated(Boolean truncated) {
            this.truncated = truncated;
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
         * The {@code TranscriptPartMessageVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TranscriptPartMessageVariant build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(role, "role");
            Utils.checkRequired(text, "text");
            return new TranscriptPartMessageVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code TranscriptPartMessageVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TranscriptPartMessageVariant fromJson(String json) {
        return Utils.parse(json, TranscriptPartMessageVariant.class);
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
