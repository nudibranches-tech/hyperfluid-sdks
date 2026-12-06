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
 * One write approving would make.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PlannedWrite {
    @JsonProperty("current_ends_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> currentEndsAt = JsonField.missing();

    @JsonProperty("effect")
    private PlannedEffect effect;

    @JsonProperty("ends_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> endsAt = JsonField.missing();

    @JsonProperty("principal")
    private PrincipalRef principal;

    @JsonProperty("scope_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> scopePath = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PlannedWrite() {}

    private PlannedWrite(Builder builder) {
        this.currentEndsAt = builder.currentEndsAt;
        this.effect = builder.effect;
        this.endsAt = builder.endsAt;
        this.principal = builder.principal;
        this.scopePath = builder.scopePath;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PlannedWrite}.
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
        builder.currentEndsAt = currentEndsAt;
        builder.effect = effect;
        builder.endsAt = endsAt;
        builder.principal = principal;
        builder.scopePath = scopePath;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The end of what the slot holds today.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> currentEndsAt() {
        return currentEndsAt.asOptional();
    }

    /**
     * The {@code effect} property.
     *
     * @return the value, never null
     */
    public PlannedEffect effect() {
        return Utils.required(effect, "effect");
    }

    /**
     * When the access would end if approved now; <code>None</code> has no end.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> endsAt() {
        return endsAt.asOptional();
    }

    /**
     * The {@code principal} property.
     *
     * @return the value, never null
     */
    public PrincipalRef principal() {
        return Utils.required(principal, "principal");
    }

    /**
     * <code>None</code> is organization-wide.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> scopePath() {
        return scopePath.asOptional();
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
        PlannedWrite that = (PlannedWrite) o;
        return Objects.equals(currentEndsAt, that.currentEndsAt)
                && Objects.equals(effect, that.effect)
                && Objects.equals(endsAt, that.endsAt)
                && Objects.equals(principal, that.principal)
                && Objects.equals(scopePath, that.scopePath)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                currentEndsAt, effect, endsAt, principal, scopePath, additionalProperties);
    }

    @Override
    public String toString() {
        return "PlannedWrite{"
                + "currentEndsAt="
                + currentEndsAt
                + ", effect="
                + effect
                + ", endsAt="
                + endsAt
                + ", principal="
                + principal
                + ", scopePath="
                + scopePath
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PlannedWrite}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> currentEndsAt = JsonField.missing();
        private PlannedEffect effect;
        private JsonField<OffsetDateTime> endsAt = JsonField.missing();
        private PrincipalRef principal;
        private JsonField<String> scopePath = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The end of what the slot holds today.
         *
         * @param currentEndsAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder currentEndsAt(OffsetDateTime currentEndsAt) {
            this.currentEndsAt = JsonField.ofNullable(currentEndsAt);
            return this;
        }

        /**
         * The {@code effect} property.
         *
         * @param effect the value
         * @return this builder
         */
        public Builder effect(PlannedEffect effect) {
            this.effect = effect;
            return this;
        }

        /**
         * When the access would end if approved now; <code>None</code> has no end.
         *
         * @param endsAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endsAt(OffsetDateTime endsAt) {
            this.endsAt = JsonField.ofNullable(endsAt);
            return this;
        }

        /**
         * The {@code principal} property.
         *
         * @param principal the value
         * @return this builder
         */
        public Builder principal(PrincipalRef principal) {
            this.principal = principal;
            return this;
        }

        /**
         * <code>None</code> is organization-wide.
         *
         * @param scopePath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scopePath(String scopePath) {
            this.scopePath = JsonField.ofNullable(scopePath);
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
         * The {@code PlannedWrite}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PlannedWrite build() {
            Utils.checkRequired(effect, "effect");
            Utils.checkRequired(principal, "principal");
            return new PlannedWrite(this);
        }
    }

    /**
     * Parse {@code json} as {@code PlannedWrite}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PlannedWrite fromJson(String json) {
        return Utils.parse(json, PlannedWrite.class);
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
