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
 * Result of persisting an [<code>OntologyProposal</code>] — counts only, not the created rows
 * themselves (the caller re-lists if it needs them). An existing <code>api_name</code> (object type
 * or link type) is skipped rather than failing the whole batch, so re-applying a proposal after
 * editing it is safe.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AppliedProposal {
    @JsonProperty("link_types_created")
    private Long linkTypesCreated;

    @JsonProperty("link_types_skipped")
    private Long linkTypesSkipped;

    @JsonProperty("object_types_created")
    private Long objectTypesCreated;

    @JsonProperty("object_types_skipped")
    private Long objectTypesSkipped;

    @JsonProperty("properties_created")
    private Long propertiesCreated;

    @JsonProperty("properties_skipped")
    private Long propertiesSkipped;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AppliedProposal() {}

    private AppliedProposal(Builder builder) {
        this.linkTypesCreated = builder.linkTypesCreated;
        this.linkTypesSkipped = builder.linkTypesSkipped;
        this.objectTypesCreated = builder.objectTypesCreated;
        this.objectTypesSkipped = builder.objectTypesSkipped;
        this.propertiesCreated = builder.propertiesCreated;
        this.propertiesSkipped = builder.propertiesSkipped;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AppliedProposal}.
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
        builder.linkTypesCreated = linkTypesCreated;
        builder.linkTypesSkipped = linkTypesSkipped;
        builder.objectTypesCreated = objectTypesCreated;
        builder.objectTypesSkipped = objectTypesSkipped;
        builder.propertiesCreated = propertiesCreated;
        builder.propertiesSkipped = propertiesSkipped;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code link_types_created} property.
     *
     * @return the value, never null
     */
    public Long linkTypesCreated() {
        return Utils.required(linkTypesCreated, "link_types_created");
    }

    /**
     * The {@code link_types_skipped} property.
     *
     * @return the value, never null
     */
    public Long linkTypesSkipped() {
        return Utils.required(linkTypesSkipped, "link_types_skipped");
    }

    /**
     * The {@code object_types_created} property.
     *
     * @return the value, never null
     */
    public Long objectTypesCreated() {
        return Utils.required(objectTypesCreated, "object_types_created");
    }

    /**
     * The {@code object_types_skipped} property.
     *
     * @return the value, never null
     */
    public Long objectTypesSkipped() {
        return Utils.required(objectTypesSkipped, "object_types_skipped");
    }

    /**
     * The {@code properties_created} property.
     *
     * @return the value, never null
     */
    public Long propertiesCreated() {
        return Utils.required(propertiesCreated, "properties_created");
    }

    /**
     * Properties dropped by the apply-side sanitation (invalid <code>api_name</code>, or belonging
     * to a dropped object type).
     *
     * @return the value, never null
     */
    public Long propertiesSkipped() {
        return Utils.required(propertiesSkipped, "properties_skipped");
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
        AppliedProposal that = (AppliedProposal) o;
        return Objects.equals(linkTypesCreated, that.linkTypesCreated)
                && Objects.equals(linkTypesSkipped, that.linkTypesSkipped)
                && Objects.equals(objectTypesCreated, that.objectTypesCreated)
                && Objects.equals(objectTypesSkipped, that.objectTypesSkipped)
                && Objects.equals(propertiesCreated, that.propertiesCreated)
                && Objects.equals(propertiesSkipped, that.propertiesSkipped)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                linkTypesCreated,
                linkTypesSkipped,
                objectTypesCreated,
                objectTypesSkipped,
                propertiesCreated,
                propertiesSkipped,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AppliedProposal{"
                + "linkTypesCreated="
                + linkTypesCreated
                + ", linkTypesSkipped="
                + linkTypesSkipped
                + ", objectTypesCreated="
                + objectTypesCreated
                + ", objectTypesSkipped="
                + objectTypesSkipped
                + ", propertiesCreated="
                + propertiesCreated
                + ", propertiesSkipped="
                + propertiesSkipped
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AppliedProposal}. */
    public static final class Builder {
        private Long linkTypesCreated;
        private Long linkTypesSkipped;
        private Long objectTypesCreated;
        private Long objectTypesSkipped;
        private Long propertiesCreated;
        private Long propertiesSkipped;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code link_types_created} property.
         *
         * @param linkTypesCreated the value
         * @return this builder
         */
        public Builder linkTypesCreated(Long linkTypesCreated) {
            this.linkTypesCreated = linkTypesCreated;
            return this;
        }

        /**
         * The {@code link_types_skipped} property.
         *
         * @param linkTypesSkipped the value
         * @return this builder
         */
        public Builder linkTypesSkipped(Long linkTypesSkipped) {
            this.linkTypesSkipped = linkTypesSkipped;
            return this;
        }

        /**
         * The {@code object_types_created} property.
         *
         * @param objectTypesCreated the value
         * @return this builder
         */
        public Builder objectTypesCreated(Long objectTypesCreated) {
            this.objectTypesCreated = objectTypesCreated;
            return this;
        }

        /**
         * The {@code object_types_skipped} property.
         *
         * @param objectTypesSkipped the value
         * @return this builder
         */
        public Builder objectTypesSkipped(Long objectTypesSkipped) {
            this.objectTypesSkipped = objectTypesSkipped;
            return this;
        }

        /**
         * The {@code properties_created} property.
         *
         * @param propertiesCreated the value
         * @return this builder
         */
        public Builder propertiesCreated(Long propertiesCreated) {
            this.propertiesCreated = propertiesCreated;
            return this;
        }

        /**
         * Properties dropped by the apply-side sanitation (invalid <code>api_name</code>, or
         * belonging to a dropped object type).
         *
         * @param propertiesSkipped the value
         * @return this builder
         */
        public Builder propertiesSkipped(Long propertiesSkipped) {
            this.propertiesSkipped = propertiesSkipped;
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
         * The {@code AppliedProposal}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AppliedProposal build() {
            Utils.checkRequired(linkTypesCreated, "link_types_created");
            Utils.checkRequired(linkTypesSkipped, "link_types_skipped");
            Utils.checkRequired(objectTypesCreated, "object_types_created");
            Utils.checkRequired(objectTypesSkipped, "object_types_skipped");
            Utils.checkRequired(propertiesCreated, "properties_created");
            Utils.checkRequired(propertiesSkipped, "properties_skipped");
            return new AppliedProposal(this);
        }
    }

    /**
     * Parse {@code json} as {@code AppliedProposal}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AppliedProposal fromJson(String json) {
        return Utils.parse(json, AppliedProposal.class);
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
