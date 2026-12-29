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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * What the platform tag vocabulary requires for one tag.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TagCertificationRequirement {
    @JsonProperty("certifications")
    private List<String> certifications;

    @JsonProperty("tag")
    private String tag;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TagCertificationRequirement() {}

    private TagCertificationRequirement(Builder builder) {
        this.certifications = Utils.copyList(builder.certifications);
        this.tag = builder.tag;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TagCertificationRequirement}.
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
        builder.certifications = Utils.mutableList(certifications);
        builder.tag = tag;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Certifications a site needs to serve a request carrying the tag.
     *
     * @return the value, never null
     */
    public List<String> certifications() {
        return Utils.required(certifications, "certifications");
    }

    /**
     * The {@code tag} property.
     *
     * @return the value, never null
     */
    public String tag() {
        return Utils.required(tag, "tag");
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
        TagCertificationRequirement that = (TagCertificationRequirement) o;
        return Objects.equals(certifications, that.certifications)
                && Objects.equals(tag, that.tag)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(certifications, tag, additionalProperties);
    }

    @Override
    public String toString() {
        return "TagCertificationRequirement{"
                + "certifications="
                + certifications
                + ", tag="
                + tag
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TagCertificationRequirement}. */
    public static final class Builder {
        private List<String> certifications;
        private String tag;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Certifications a site needs to serve a request carrying the tag.
         *
         * @param certifications the value
         * @return this builder
         */
        public Builder certifications(List<String> certifications) {
            this.certifications = Utils.mutableList(certifications);
            return this;
        }

        /**
         * Adds an item to {@code certifications}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCertificationsItem(String item) {
            if (this.certifications == null) {
                this.certifications = new ArrayList<>();
            }
            this.certifications.add(item);
            return this;
        }

        /**
         * The {@code tag} property.
         *
         * @param tag the value
         * @return this builder
         */
        public Builder tag(String tag) {
            this.tag = tag;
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
         * The {@code TagCertificationRequirement}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TagCertificationRequirement build() {
            Utils.checkRequired(certifications, "certifications");
            Utils.checkRequired(tag, "tag");
            return new TagCertificationRequirement(this);
        }
    }

    /**
     * Parse {@code json} as {@code TagCertificationRequirement}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TagCertificationRequirement fromJson(String json) {
        return Utils.parse(json, TagCertificationRequirement.class);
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
