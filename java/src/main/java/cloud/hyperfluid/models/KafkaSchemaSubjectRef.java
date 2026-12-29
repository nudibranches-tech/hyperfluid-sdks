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

/**
 * A subject with the facts the list shows: its latest version, language and compatibility.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KafkaSchemaSubjectRef {
    @JsonProperty("compatibility")
    private KafkaSchemaCompatibilityLevel compatibility;

    @JsonProperty("latest_version")
    private Integer latestVersion;

    @JsonProperty("schema_type")
    private KafkaSchemaType schemaType;

    @JsonProperty("subject")
    private String subject;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaSchemaSubjectRef() {}

    private KafkaSchemaSubjectRef(Builder builder) {
        this.compatibility = builder.compatibility;
        this.latestVersion = builder.latestVersion;
        this.schemaType = builder.schemaType;
        this.subject = builder.subject;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaSchemaSubjectRef}.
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
        builder.compatibility = compatibility;
        builder.latestVersion = latestVersion;
        builder.schemaType = schemaType;
        builder.subject = subject;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code compatibility} property.
     *
     * @return the value, never null
     */
    public KafkaSchemaCompatibilityLevel compatibility() {
        return Utils.required(compatibility, "compatibility");
    }

    /**
     * The {@code latest_version} property.
     *
     * @return the value, never null
     */
    public Integer latestVersion() {
        return Utils.required(latestVersion, "latest_version");
    }

    /**
     * The {@code schema_type} property.
     *
     * @return the value, never null
     */
    public KafkaSchemaType schemaType() {
        return Utils.required(schemaType, "schema_type");
    }

    /**
     * The {@code subject} property.
     *
     * @return the value, never null
     */
    public String subject() {
        return Utils.required(subject, "subject");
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
        KafkaSchemaSubjectRef that = (KafkaSchemaSubjectRef) o;
        return Objects.equals(compatibility, that.compatibility)
                && Objects.equals(latestVersion, that.latestVersion)
                && Objects.equals(schemaType, that.schemaType)
                && Objects.equals(subject, that.subject)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                compatibility, latestVersion, schemaType, subject, additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaSchemaSubjectRef{"
                + "compatibility="
                + compatibility
                + ", latestVersion="
                + latestVersion
                + ", schemaType="
                + schemaType
                + ", subject="
                + subject
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaSchemaSubjectRef}. */
    public static final class Builder {
        private KafkaSchemaCompatibilityLevel compatibility;
        private Integer latestVersion;
        private KafkaSchemaType schemaType;
        private String subject;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code compatibility} property.
         *
         * @param compatibility the value
         * @return this builder
         */
        public Builder compatibility(KafkaSchemaCompatibilityLevel compatibility) {
            this.compatibility = compatibility;
            return this;
        }

        /**
         * The {@code latest_version} property.
         *
         * @param latestVersion the value
         * @return this builder
         */
        public Builder latestVersion(Integer latestVersion) {
            this.latestVersion = latestVersion;
            return this;
        }

        /**
         * The {@code schema_type} property.
         *
         * @param schemaType the value
         * @return this builder
         */
        public Builder schemaType(KafkaSchemaType schemaType) {
            this.schemaType = schemaType;
            return this;
        }

        /**
         * The {@code subject} property.
         *
         * @param subject the value
         * @return this builder
         */
        public Builder subject(String subject) {
            this.subject = subject;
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
         * The {@code KafkaSchemaSubjectRef}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaSchemaSubjectRef build() {
            Utils.checkRequired(compatibility, "compatibility");
            Utils.checkRequired(latestVersion, "latest_version");
            Utils.checkRequired(schemaType, "schema_type");
            Utils.checkRequired(subject, "subject");
            return new KafkaSchemaSubjectRef(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaSchemaSubjectRef}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaSchemaSubjectRef fromJson(String json) {
        return Utils.parse(json, KafkaSchemaSubjectRef.class);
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
