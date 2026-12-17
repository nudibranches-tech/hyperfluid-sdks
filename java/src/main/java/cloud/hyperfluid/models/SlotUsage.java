// This file is @generated
package cloud.hyperfluid.models;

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

/**
 * Counted and consumed tokens of one scope target in one 2h slot.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SlotUsage {
    @JsonProperty("consumed_tokens")
    private Long consumedTokens;

    @JsonProperty("counted_tokens")
    private Long countedTokens;

    @JsonProperty("scope")
    private String scope;

    @JsonProperty("scope_key")
    private String scopeKey;

    @JsonProperty("slot_start")
    private OffsetDateTime slotStart;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SlotUsage() {}

    private SlotUsage(Builder builder) {
        this.consumedTokens = builder.consumedTokens;
        this.countedTokens = builder.countedTokens;
        this.scope = builder.scope;
        this.scopeKey = builder.scopeKey;
        this.slotStart = builder.slotStart;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SlotUsage}.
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
        builder.consumedTokens = consumedTokens;
        builder.countedTokens = countedTokens;
        builder.scope = scope;
        builder.scopeKey = scopeKey;
        builder.slotStart = slotStart;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code consumed_tokens} property.
     *
     * @return the value, never null
     */
    public Long consumedTokens() {
        return Utils.required(consumedTokens, "consumed_tokens");
    }

    /**
     * The {@code counted_tokens} property.
     *
     * @return the value, never null
     */
    public Long countedTokens() {
        return Utils.required(countedTokens, "counted_tokens");
    }

    /**
     * The {@code scope} property.
     *
     * @return the value, never null
     */
    public String scope() {
        return Utils.required(scope, "scope");
    }

    /**
     * <code>''</code> for the organization, the environment's id or <code>unassigned</code>, the
     * model, <code>&lt;environment id or unassigned&gt;/&lt;model&gt;</code>, the key's id, or the
     * principal's id.
     *
     * @return the value, never null
     */
    public String scopeKey() {
        return Utils.required(scopeKey, "scope_key");
    }

    /**
     * The {@code slot_start} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime slotStart() {
        return Utils.required(slotStart, "slot_start");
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
        SlotUsage that = (SlotUsage) o;
        return Objects.equals(consumedTokens, that.consumedTokens)
                && Objects.equals(countedTokens, that.countedTokens)
                && Objects.equals(scope, that.scope)
                && Objects.equals(scopeKey, that.scopeKey)
                && Objects.equals(slotStart, that.slotStart)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                consumedTokens, countedTokens, scope, scopeKey, slotStart, additionalProperties);
    }

    @Override
    public String toString() {
        return "SlotUsage{"
                + "consumedTokens="
                + consumedTokens
                + ", countedTokens="
                + countedTokens
                + ", scope="
                + scope
                + ", scopeKey="
                + scopeKey
                + ", slotStart="
                + slotStart
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SlotUsage}. */
    public static final class Builder {
        private Long consumedTokens;
        private Long countedTokens;
        private String scope;
        private String scopeKey;
        private OffsetDateTime slotStart;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code consumed_tokens} property.
         *
         * @param consumedTokens the value
         * @return this builder
         */
        public Builder consumedTokens(Long consumedTokens) {
            this.consumedTokens = consumedTokens;
            return this;
        }

        /**
         * The {@code counted_tokens} property.
         *
         * @param countedTokens the value
         * @return this builder
         */
        public Builder countedTokens(Long countedTokens) {
            this.countedTokens = countedTokens;
            return this;
        }

        /**
         * The {@code scope} property.
         *
         * @param scope the value
         * @return this builder
         */
        public Builder scope(String scope) {
            this.scope = scope;
            return this;
        }

        /**
         * <code>''</code> for the organization, the environment's id or <code>unassigned</code>,
         * the model, <code>&lt;environment id or unassigned&gt;/&lt;model&gt;</code>, the key's id,
         * or the principal's id.
         *
         * @param scopeKey the value
         * @return this builder
         */
        public Builder scopeKey(String scopeKey) {
            this.scopeKey = scopeKey;
            return this;
        }

        /**
         * The {@code slot_start} property.
         *
         * @param slotStart the value
         * @return this builder
         */
        public Builder slotStart(OffsetDateTime slotStart) {
            this.slotStart = slotStart;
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
         * The {@code SlotUsage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SlotUsage build() {
            Utils.checkRequired(consumedTokens, "consumed_tokens");
            Utils.checkRequired(countedTokens, "counted_tokens");
            Utils.checkRequired(scope, "scope");
            Utils.checkRequired(scopeKey, "scope_key");
            Utils.checkRequired(slotStart, "slot_start");
            return new SlotUsage(this);
        }
    }

    /**
     * Parse {@code json} as {@code SlotUsage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SlotUsage fromJson(String json) {
        return Utils.parse(json, SlotUsage.class);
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
