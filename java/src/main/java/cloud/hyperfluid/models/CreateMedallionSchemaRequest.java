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
public final class CreateMedallionSchemaRequest {
    @JsonProperty("cdc_enabled")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> cdcEnabled = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("tier")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> tier = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateMedallionSchemaRequest() {}

    private CreateMedallionSchemaRequest(Builder builder) {
        this.cdcEnabled = builder.cdcEnabled;
        this.description = builder.description;
        this.name = builder.name;
        this.tier = builder.tier;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateMedallionSchemaRequest}.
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
        builder.cdcEnabled = cdcEnabled;
        builder.description = description;
        builder.name = name;
        builder.tier = tier;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code cdc_enabled} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> cdcEnabled() {
        return cdcEnabled.asOptional();
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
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
     * The {@code tier} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> tier() {
        return tier.asOptional();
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
        CreateMedallionSchemaRequest that = (CreateMedallionSchemaRequest) o;
        return Objects.equals(cdcEnabled, that.cdcEnabled)
                && Objects.equals(description, that.description)
                && Objects.equals(name, that.name)
                && Objects.equals(tier, that.tier)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cdcEnabled, description, name, tier, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateMedallionSchemaRequest{"
                + "cdcEnabled="
                + cdcEnabled
                + ", description="
                + description
                + ", name="
                + name
                + ", tier="
                + tier
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateMedallionSchemaRequest}. */
    public static final class Builder {
        private JsonField<Boolean> cdcEnabled = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private String name;
        private JsonField<String> tier = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code cdc_enabled} property.
         *
         * @param cdcEnabled the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cdcEnabled(Boolean cdcEnabled) {
            this.cdcEnabled = JsonField.ofNullable(cdcEnabled);
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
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
         * The {@code tier} property.
         *
         * @param tier the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tier(String tier) {
            this.tier = JsonField.ofNullable(tier);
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
         * The {@code CreateMedallionSchemaRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateMedallionSchemaRequest build() {
            Utils.checkRequired(name, "name");
            return new CreateMedallionSchemaRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateMedallionSchemaRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateMedallionSchemaRequest fromJson(String json) {
        return Utils.parse(json, CreateMedallionSchemaRequest.class);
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
