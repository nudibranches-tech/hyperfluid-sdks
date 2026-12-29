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
public final class McpCertificationView {
    @JsonProperty("evidence_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> evidenceRef = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("state")
    private McpCertificationState state;

    @JsonProperty("valid_until")
    private String validUntil;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private McpCertificationView() {}

    private McpCertificationView(Builder builder) {
        this.evidenceRef = builder.evidenceRef;
        this.name = builder.name;
        this.state = builder.state;
        this.validUntil = builder.validUntil;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code McpCertificationView}.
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
        builder.evidenceRef = evidenceRef;
        builder.name = name;
        builder.state = state;
        builder.validUntil = validUntil;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Shown to the platform only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> evidenceRef() {
        return evidenceRef.asOptional();
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public McpCertificationState state() {
        return Utils.required(state, "state");
    }

    /**
     * The {@code valid_until} property.
     *
     * @return the value, never null
     */
    public String validUntil() {
        return Utils.required(validUntil, "valid_until");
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
        McpCertificationView that = (McpCertificationView) o;
        return Objects.equals(evidenceRef, that.evidenceRef)
                && Objects.equals(name, that.name)
                && Objects.equals(state, that.state)
                && Objects.equals(validUntil, that.validUntil)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(evidenceRef, name, state, validUntil, additionalProperties);
    }

    @Override
    public String toString() {
        return "McpCertificationView{"
                + "evidenceRef="
                + evidenceRef
                + ", name="
                + name
                + ", state="
                + state
                + ", validUntil="
                + validUntil
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link McpCertificationView}. */
    public static final class Builder {
        private JsonField<String> evidenceRef = JsonField.missing();
        private String name;
        private McpCertificationState state;
        private String validUntil;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Shown to the platform only.
         *
         * @param evidenceRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder evidenceRef(String evidenceRef) {
            this.evidenceRef = JsonField.ofNullable(evidenceRef);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(McpCertificationState state) {
            this.state = state;
            return this;
        }

        /**
         * The {@code valid_until} property.
         *
         * @param validUntil the value
         * @return this builder
         */
        public Builder validUntil(String validUntil) {
            this.validUntil = validUntil;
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
         * The {@code McpCertificationView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public McpCertificationView build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(state, "state");
            Utils.checkRequired(validUntil, "valid_until");
            return new McpCertificationView(this);
        }
    }

    /**
     * Parse {@code json} as {@code McpCertificationView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static McpCertificationView fromJson(String json) {
        return Utils.parse(json, McpCertificationView.class);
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
