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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiUsageSummaryResponse {
    @JsonProperty("current")
    private AiUsageTotals current;

    @JsonProperty("from")
    private OffsetDateTime from;

    @JsonProperty("previous")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiUsageTotals> previous = JsonField.missing();

    @JsonProperty("source")
    private UsageSource source;

    @JsonProperty("to")
    private OffsetDateTime to;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiUsageSummaryResponse() {}

    private AiUsageSummaryResponse(Builder builder) {
        this.current = builder.current;
        this.from = builder.from;
        this.previous = builder.previous;
        this.source = builder.source;
        this.to = builder.to;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiUsageSummaryResponse}.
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
        builder.current = current;
        builder.from = from;
        builder.previous = previous;
        builder.source = source;
        builder.to = to;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code current} property.
     *
     * @return the value, never null
     */
    public AiUsageTotals current() {
        return Utils.required(current, "current");
    }

    /**
     * The {@code from} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime from() {
        return Utils.required(from, "from");
    }

    /**
     * The {@code previous} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiUsageTotals> previous() {
        return previous.asOptional();
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public UsageSource source() {
        return Utils.required(source, "source");
    }

    /**
     * The {@code to} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime to() {
        return Utils.required(to, "to");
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
        AiUsageSummaryResponse that = (AiUsageSummaryResponse) o;
        return Objects.equals(current, that.current)
                && Objects.equals(from, that.from)
                && Objects.equals(previous, that.previous)
                && Objects.equals(source, that.source)
                && Objects.equals(to, that.to)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(current, from, previous, source, to, additionalProperties);
    }

    @Override
    public String toString() {
        return "AiUsageSummaryResponse{"
                + "current="
                + current
                + ", from="
                + from
                + ", previous="
                + previous
                + ", source="
                + source
                + ", to="
                + to
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiUsageSummaryResponse}. */
    public static final class Builder {
        private AiUsageTotals current;
        private OffsetDateTime from;
        private JsonField<AiUsageTotals> previous = JsonField.missing();
        private UsageSource source;
        private OffsetDateTime to;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code current} property.
         *
         * @param current the value
         * @return this builder
         */
        public Builder current(AiUsageTotals current) {
            this.current = current;
            return this;
        }

        /**
         * The {@code from} property.
         *
         * @param from the value
         * @return this builder
         */
        public Builder from(OffsetDateTime from) {
            this.from = from;
            return this;
        }

        /**
         * The {@code previous} property.
         *
         * @param previous the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder previous(AiUsageTotals previous) {
            this.previous = JsonField.ofNullable(previous);
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(UsageSource source) {
            this.source = source;
            return this;
        }

        /**
         * The {@code to} property.
         *
         * @param to the value
         * @return this builder
         */
        public Builder to(OffsetDateTime to) {
            this.to = to;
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
         * The {@code AiUsageSummaryResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiUsageSummaryResponse build() {
            Utils.checkRequired(current, "current");
            Utils.checkRequired(from, "from");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(to, "to");
            return new AiUsageSummaryResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiUsageSummaryResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiUsageSummaryResponse fromJson(String json) {
        return Utils.parse(json, AiUsageSummaryResponse.class);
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
