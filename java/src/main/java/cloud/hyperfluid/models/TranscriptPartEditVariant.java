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
 * A file the Builder edited, with its unified diff.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TranscriptPartEditVariant {
    @JsonProperty("at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> at = JsonField.missing();

    @JsonProperty("diff")
    private String diff;

    @JsonProperty("ended_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> endedAt = JsonField.missing();

    @JsonProperty("kind")
    private String kind = "edit";

    @JsonProperty("path")
    private String path;

    @JsonProperty("subagent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> subagent = JsonField.missing();

    @JsonProperty("truncated")
    private Boolean truncated;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TranscriptPartEditVariant() {}

    private TranscriptPartEditVariant(Builder builder) {
        this.at = builder.at;
        this.diff = builder.diff;
        this.endedAt = builder.endedAt;
        this.kind = builder.kind;
        this.path = builder.path;
        this.subagent = builder.subagent;
        this.truncated = builder.truncated;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TranscriptPartEditVariant}.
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
        builder.diff = diff;
        builder.endedAt = endedAt;
        builder.kind = kind;
        builder.path = path;
        builder.subagent = subagent;
        builder.truncated = truncated;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> at() {
        return at.asOptional();
    }

    /**
     * The {@code diff} property.
     *
     * @return the value, never null
     */
    public String diff() {
        return Utils.required(diff, "diff");
    }

    /**
     * The {@code ended_at} property.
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
     * The {@code path} property.
     *
     * @return the value, never null
     */
    public String path() {
        return Utils.required(path, "path");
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
        TranscriptPartEditVariant that = (TranscriptPartEditVariant) o;
        return Objects.equals(at, that.at)
                && Objects.equals(diff, that.diff)
                && Objects.equals(endedAt, that.endedAt)
                && Objects.equals(kind, that.kind)
                && Objects.equals(path, that.path)
                && Objects.equals(subagent, that.subagent)
                && Objects.equals(truncated, that.truncated)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                at, diff, endedAt, kind, path, subagent, truncated, additionalProperties);
    }

    @Override
    public String toString() {
        return "TranscriptPartEditVariant{"
                + "at="
                + at
                + ", diff="
                + diff
                + ", endedAt="
                + endedAt
                + ", kind="
                + kind
                + ", path="
                + path
                + ", subagent="
                + subagent
                + ", truncated="
                + truncated
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TranscriptPartEditVariant}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> at = JsonField.missing();
        private String diff;
        private JsonField<OffsetDateTime> endedAt = JsonField.missing();
        private String kind = "edit";
        private String path;
        private JsonField<String> subagent = JsonField.missing();
        private Boolean truncated;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code at} property.
         *
         * @param at the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder at(OffsetDateTime at) {
            this.at = JsonField.ofNullable(at);
            return this;
        }

        /**
         * The {@code diff} property.
         *
         * @param diff the value
         * @return this builder
         */
        public Builder diff(String diff) {
            this.diff = diff;
            return this;
        }

        /**
         * The {@code ended_at} property.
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
         * The {@code path} property.
         *
         * @param path the value
         * @return this builder
         */
        public Builder path(String path) {
            this.path = path;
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
         * The {@code TranscriptPartEditVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TranscriptPartEditVariant build() {
            Utils.checkRequired(diff, "diff");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(path, "path");
            return new TranscriptPartEditVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code TranscriptPartEditVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TranscriptPartEditVariant fromJson(String json) {
        return Utils.parse(json, TranscriptPartEditVariant.class);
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
