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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OrgTagsResponse {
    @JsonProperty("tags")
    private List<OrgTag> tags;

    @JsonProperty("truncated")
    private Boolean truncated;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OrgTagsResponse() {}

    private OrgTagsResponse(Builder builder) {
        this.tags = Utils.copyList(builder.tags);
        this.truncated = builder.truncated;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OrgTagsResponse}.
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
        builder.tags = Utils.mutableList(tags);
        builder.truncated = truncated;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Most used first, then by tag.
     *
     * @return the value, never null
     */
    public List<OrgTag> tags() {
        return Utils.required(tags, "tags");
    }

    /**
     * Whether more tags matched than <code>limit</code> returned.
     *
     * @return the value, never null
     */
    public Boolean truncated() {
        return Utils.required(truncated, "truncated");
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
        OrgTagsResponse that = (OrgTagsResponse) o;
        return Objects.equals(tags, that.tags)
                && Objects.equals(truncated, that.truncated)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tags, truncated, additionalProperties);
    }

    @Override
    public String toString() {
        return "OrgTagsResponse{"
                + "tags="
                + tags
                + ", truncated="
                + truncated
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OrgTagsResponse}. */
    public static final class Builder {
        private List<OrgTag> tags;
        private Boolean truncated;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Most used first, then by tag.
         *
         * @param tags the value
         * @return this builder
         */
        public Builder tags(List<OrgTag> tags) {
            this.tags = Utils.mutableList(tags);
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(OrgTag item) {
            if (this.tags == null) {
                this.tags = new ArrayList<>();
            }
            this.tags.add(item);
            return this;
        }

        /**
         * Whether more tags matched than <code>limit</code> returned.
         *
         * @param truncated the value
         * @return this builder
         */
        public Builder truncated(Boolean truncated) {
            this.truncated = truncated;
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
         * The {@code OrgTagsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OrgTagsResponse build() {
            Utils.checkRequired(tags, "tags");
            Utils.checkRequired(truncated, "truncated");
            return new OrgTagsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code OrgTagsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OrgTagsResponse fromJson(String json) {
        return Utils.parse(json, OrgTagsResponse.class);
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
