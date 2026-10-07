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
public final class AtlasAssistantSource {
    @JsonProperty("document_id")
    private String documentId;

    @JsonProperty("excerpt")
    private String excerpt;

    @JsonProperty("section_id")
    private String sectionId;

    @JsonProperty("title")
    private String title;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AtlasAssistantSource() {}

    private AtlasAssistantSource(Builder builder) {
        this.documentId = builder.documentId;
        this.excerpt = builder.excerpt;
        this.sectionId = builder.sectionId;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AtlasAssistantSource}.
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
        builder.documentId = documentId;
        builder.excerpt = excerpt;
        builder.sectionId = sectionId;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code document_id} property.
     *
     * @return the value, never null
     */
    public String documentId() {
        return Utils.required(documentId, "document_id");
    }

    /**
     * The {@code excerpt} property.
     *
     * @return the value, never null
     */
    public String excerpt() {
        return Utils.required(excerpt, "excerpt");
    }

    /**
     * The {@code section_id} property.
     *
     * @return the value, never null
     */
    public String sectionId() {
        return Utils.required(sectionId, "section_id");
    }

    /**
     * The {@code title} property.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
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
        AtlasAssistantSource that = (AtlasAssistantSource) o;
        return Objects.equals(documentId, that.documentId)
                && Objects.equals(excerpt, that.excerpt)
                && Objects.equals(sectionId, that.sectionId)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(documentId, excerpt, sectionId, title, additionalProperties);
    }

    @Override
    public String toString() {
        return "AtlasAssistantSource{"
                + "documentId="
                + documentId
                + ", excerpt="
                + excerpt
                + ", sectionId="
                + sectionId
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AtlasAssistantSource}. */
    public static final class Builder {
        private String documentId;
        private String excerpt;
        private String sectionId;
        private String title;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code document_id} property.
         *
         * @param documentId the value
         * @return this builder
         */
        public Builder documentId(String documentId) {
            this.documentId = documentId;
            return this;
        }

        /**
         * The {@code excerpt} property.
         *
         * @param excerpt the value
         * @return this builder
         */
        public Builder excerpt(String excerpt) {
            this.excerpt = excerpt;
            return this;
        }

        /**
         * The {@code section_id} property.
         *
         * @param sectionId the value
         * @return this builder
         */
        public Builder sectionId(String sectionId) {
            this.sectionId = sectionId;
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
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
         * The {@code AtlasAssistantSource}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AtlasAssistantSource build() {
            Utils.checkRequired(documentId, "document_id");
            Utils.checkRequired(excerpt, "excerpt");
            Utils.checkRequired(sectionId, "section_id");
            Utils.checkRequired(title, "title");
            return new AtlasAssistantSource(this);
        }
    }

    /**
     * Parse {@code json} as {@code AtlasAssistantSource}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AtlasAssistantSource fromJson(String json) {
        return Utils.parse(json, AtlasAssistantSource.class);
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
