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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class TaggedResourcesResponse {
    @JsonProperty("items")
    private List<TaggedResource> items;

    @JsonProperty("next_cursor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> nextCursor = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TaggedResourcesResponse() {}

    private TaggedResourcesResponse(Builder builder) {
        this.items = Utils.copyList(builder.items);
        this.nextCursor = builder.nextCursor;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TaggedResourcesResponse}.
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
        builder.items = Utils.mutableList(items);
        builder.nextCursor = nextCursor;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The resources, ordered by kind, then id. Fewer than <code>per_page</code>, or none, does not
     * mean the end: <code>next_cursor</code> does.
     *
     * @return the value, never null
     */
    public List<TaggedResource> items() {
        return Utils.required(items, "items");
    }

    /**
     * Pass it back as <code>cursor</code>, with the same tags and kinds, for what follows. <code>
     * null</code> when nothing does. When present, keep going, even after an empty page: only a
     * part of the matches was examined.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> nextCursor() {
        return nextCursor.asOptional();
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
        TaggedResourcesResponse that = (TaggedResourcesResponse) o;
        return Objects.equals(items, that.items)
                && Objects.equals(nextCursor, that.nextCursor)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(items, nextCursor, additionalProperties);
    }

    @Override
    public String toString() {
        return "TaggedResourcesResponse{"
                + "items="
                + items
                + ", nextCursor="
                + nextCursor
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TaggedResourcesResponse}. */
    public static final class Builder {
        private List<TaggedResource> items;
        private JsonField<String> nextCursor = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The resources, ordered by kind, then id. Fewer than <code>per_page</code>, or none, does
         * not mean the end: <code>next_cursor</code> does.
         *
         * @param items the value
         * @return this builder
         */
        public Builder items(List<TaggedResource> items) {
            this.items = Utils.mutableList(items);
            return this;
        }

        /**
         * Adds an item to {@code items}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addItemsItem(TaggedResource item) {
            if (this.items == null) {
                this.items = new ArrayList<>();
            }
            this.items.add(item);
            return this;
        }

        /**
         * Pass it back as <code>cursor</code>, with the same tags and kinds, for what follows.
         * <code>null</code> when nothing does. When present, keep going, even after an empty page:
         * only a part of the matches was examined.
         *
         * @param nextCursor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder nextCursor(String nextCursor) {
            this.nextCursor = JsonField.ofNullable(nextCursor);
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
         * The {@code TaggedResourcesResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TaggedResourcesResponse build() {
            Utils.checkRequired(items, "items");
            return new TaggedResourcesResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code TaggedResourcesResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TaggedResourcesResponse fromJson(String json) {
        return Utils.parse(json, TaggedResourcesResponse.class);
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
