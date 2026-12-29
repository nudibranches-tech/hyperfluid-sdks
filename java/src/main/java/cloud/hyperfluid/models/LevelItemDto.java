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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LevelItemDto {
    @JsonProperty("accepted_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> acceptedAt = JsonField.missing();

    @JsonProperty("accepted_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> acceptedBy = JsonField.missing();

    @JsonProperty("applied")
    private Boolean applied;

    @JsonProperty("destination")
    private String destination;

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> expiresAt = JsonField.missing();

    @JsonProperty("reference")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reference = JsonField.missing();

    @JsonProperty("rule")
    private EgressRuleDto rule;

    @JsonProperty("source")
    private EgressLevelSourceDto source;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LevelItemDto() {}

    private LevelItemDto(Builder builder) {
        this.acceptedAt = builder.acceptedAt;
        this.acceptedBy = builder.acceptedBy;
        this.applied = builder.applied;
        this.destination = builder.destination;
        this.expiresAt = builder.expiresAt;
        this.reference = builder.reference;
        this.rule = builder.rule;
        this.source = builder.source;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LevelItemDto}.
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
        builder.acceptedAt = acceptedAt;
        builder.acceptedBy = acceptedBy;
        builder.applied = applied;
        builder.destination = destination;
        builder.expiresAt = expiresAt;
        builder.reference = reference;
        builder.rule = rule;
        builder.source = source;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code accepted_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> acceptedAt() {
        return acceptedAt.asOptional();
    }

    /**
     * Who wrote the organization's entry (an acceptance), when recorded.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> acceptedBy() {
        return acceptedBy.asOptional();
    }

    /**
     * The {@code applied} property.
     *
     * @return the value, never null
     */
    public Boolean applied() {
        return Utils.required(applied, "applied");
    }

    /**
     * The {@code destination} property.
     *
     * @return the value, never null
     */
    public String destination() {
        return Utils.required(destination, "destination");
    }

    /**
     * The {@code expires_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> expiresAt() {
        return expiresAt.asOptional();
    }

    /**
     * The platform rule the item comes from (<code>platform</code>, <code>platform_rule_reference
     * </code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reference() {
        return reference.asOptional();
    }

    /**
     * The {@code rule} property.
     *
     * @return the value, never null
     */
    public EgressRuleDto rule() {
        return Utils.required(rule, "rule");
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public EgressLevelSourceDto source() {
        return Utils.required(source, "source");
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
        LevelItemDto that = (LevelItemDto) o;
        return Objects.equals(acceptedAt, that.acceptedAt)
                && Objects.equals(acceptedBy, that.acceptedBy)
                && Objects.equals(applied, that.applied)
                && Objects.equals(destination, that.destination)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(reference, that.reference)
                && Objects.equals(rule, that.rule)
                && Objects.equals(source, that.source)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                acceptedAt,
                acceptedBy,
                applied,
                destination,
                expiresAt,
                reference,
                rule,
                source,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "LevelItemDto{"
                + "acceptedAt="
                + acceptedAt
                + ", acceptedBy="
                + acceptedBy
                + ", applied="
                + applied
                + ", destination="
                + destination
                + ", expiresAt="
                + expiresAt
                + ", reference="
                + reference
                + ", rule="
                + rule
                + ", source="
                + source
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LevelItemDto}. */
    public static final class Builder {
        private JsonField<String> acceptedAt = JsonField.missing();
        private JsonField<String> acceptedBy = JsonField.missing();
        private Boolean applied;
        private String destination;
        private JsonField<String> expiresAt = JsonField.missing();
        private JsonField<String> reference = JsonField.missing();
        private EgressRuleDto rule;
        private EgressLevelSourceDto source;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code accepted_at} property.
         *
         * @param acceptedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder acceptedAt(String acceptedAt) {
            this.acceptedAt = JsonField.ofNullable(acceptedAt);
            return this;
        }

        /**
         * Who wrote the organization's entry (an acceptance), when recorded.
         *
         * @param acceptedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder acceptedBy(String acceptedBy) {
            this.acceptedBy = JsonField.ofNullable(acceptedBy);
            return this;
        }

        /**
         * The {@code applied} property.
         *
         * @param applied the value
         * @return this builder
         */
        public Builder applied(Boolean applied) {
            this.applied = applied;
            return this;
        }

        /**
         * The {@code destination} property.
         *
         * @param destination the value
         * @return this builder
         */
        public Builder destination(String destination) {
            this.destination = destination;
            return this;
        }

        /**
         * The {@code expires_at} property.
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(String expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
            return this;
        }

        /**
         * The platform rule the item comes from (<code>platform</code>, <code>
         * platform_rule_reference</code>).
         *
         * @param reference the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reference(String reference) {
            this.reference = JsonField.ofNullable(reference);
            return this;
        }

        /**
         * The {@code rule} property.
         *
         * @param rule the value
         * @return this builder
         */
        public Builder rule(EgressRuleDto rule) {
            this.rule = rule;
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(EgressLevelSourceDto source) {
            this.source = source;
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
         * The {@code LevelItemDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LevelItemDto build() {
            Utils.checkRequired(applied, "applied");
            Utils.checkRequired(destination, "destination");
            Utils.checkRequired(rule, "rule");
            Utils.checkRequired(source, "source");
            return new LevelItemDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code LevelItemDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LevelItemDto fromJson(String json) {
        return Utils.parse(json, LevelItemDto.class);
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
