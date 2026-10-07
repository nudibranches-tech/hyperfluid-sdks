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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ResourceOrigin {
    @JsonProperty("deletion_protected")
    private Boolean deletionProtected;

    @JsonProperty("source_type")
    private String sourceType;

    @JsonProperty("value")
    private String value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ResourceOrigin() {}

    private ResourceOrigin(Builder builder) {
        this.deletionProtected = builder.deletionProtected;
        this.sourceType = builder.sourceType;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ResourceOrigin}.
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
        builder.deletionProtected = deletionProtected;
        builder.sourceType = sourceType;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code deletion_protected} property.
     *
     * @return the value, never null
     */
    public Boolean deletionProtected() {
        return Utils.required(deletionProtected, "deletion_protected");
    }

    /**
     * Extensible controller type: app_template, system, airflow, dagster, etc.
     *
     * @return the value, never null
     */
    public String sourceType() {
        return Utils.required(sourceType, "source_type");
    }

    /**
     * Installation name or system component identifier, not a display name.
     *
     * @return the value, never null
     */
    public String value() {
        return Utils.required(value, "value");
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
        ResourceOrigin that = (ResourceOrigin) o;
        return Objects.equals(deletionProtected, that.deletionProtected)
                && Objects.equals(sourceType, that.sourceType)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(deletionProtected, sourceType, value, additionalProperties);
    }

    @Override
    public String toString() {
        return "ResourceOrigin{"
                + "deletionProtected="
                + deletionProtected
                + ", sourceType="
                + sourceType
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ResourceOrigin}. */
    public static final class Builder {
        private Boolean deletionProtected;
        private String sourceType;
        private String value;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code deletion_protected} property.
         *
         * @param deletionProtected the value
         * @return this builder
         */
        public Builder deletionProtected(Boolean deletionProtected) {
            this.deletionProtected = deletionProtected;
            return this;
        }

        /**
         * Extensible controller type: app_template, system, airflow, dagster, etc.
         *
         * @param sourceType the value
         * @return this builder
         */
        public Builder sourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }

        /**
         * Installation name or system component identifier, not a display name.
         *
         * @param value the value
         * @return this builder
         */
        public Builder value(String value) {
            this.value = value;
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
         * The {@code ResourceOrigin}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ResourceOrigin build() {
            Utils.checkRequired(deletionProtected, "deletion_protected");
            Utils.checkRequired(sourceType, "source_type");
            Utils.checkRequired(value, "value");
            return new ResourceOrigin(this);
        }
    }

    /**
     * Parse {@code json} as {@code ResourceOrigin}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ResourceOrigin fromJson(String json) {
        return Utils.parse(json, ResourceOrigin.class);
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
