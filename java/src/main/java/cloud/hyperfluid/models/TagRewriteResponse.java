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
public final class TagRewriteResponse {
    @JsonProperty("dry_run")
    private Boolean dryRun;

    @JsonProperty("skipped")
    private List<TaggedKindCount> skipped;

    @JsonProperty("updated")
    private List<TaggedKindCount> updated;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TagRewriteResponse() {}

    private TagRewriteResponse(Builder builder) {
        this.dryRun = builder.dryRun;
        this.skipped = Utils.copyList(builder.skipped);
        this.updated = Utils.copyList(builder.updated);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TagRewriteResponse}.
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
        builder.dryRun = dryRun;
        builder.skipped = Utils.mutableList(skipped);
        builder.updated = Utils.mutableList(updated);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code dry_run} property.
     *
     * @return the value, never null
     */
    public Boolean dryRun() {
        return Utils.required(dryRun, "dry_run");
    }

    /**
     * Resources carrying a tag the caller may read but not edit, left as they are, per kind.
     * Resources the caller cannot read are never counted.
     *
     * @return the value, never null
     */
    public List<TaggedKindCount> skipped() {
        return Utils.required(skipped, "skipped");
    }

    /**
     * Resources changed (or, for a dry run, that would change), per kind.
     *
     * @return the value, never null
     */
    public List<TaggedKindCount> updated() {
        return Utils.required(updated, "updated");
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
        TagRewriteResponse that = (TagRewriteResponse) o;
        return Objects.equals(dryRun, that.dryRun)
                && Objects.equals(skipped, that.skipped)
                && Objects.equals(updated, that.updated)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dryRun, skipped, updated, additionalProperties);
    }

    @Override
    public String toString() {
        return "TagRewriteResponse{"
                + "dryRun="
                + dryRun
                + ", skipped="
                + skipped
                + ", updated="
                + updated
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TagRewriteResponse}. */
    public static final class Builder {
        private Boolean dryRun;
        private List<TaggedKindCount> skipped;
        private List<TaggedKindCount> updated;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code dry_run} property.
         *
         * @param dryRun the value
         * @return this builder
         */
        public Builder dryRun(Boolean dryRun) {
            this.dryRun = dryRun;
            return this;
        }

        /**
         * Resources carrying a tag the caller may read but not edit, left as they are, per kind.
         * Resources the caller cannot read are never counted.
         *
         * @param skipped the value
         * @return this builder
         */
        public Builder skipped(List<TaggedKindCount> skipped) {
            this.skipped = Utils.mutableList(skipped);
            return this;
        }

        /**
         * Adds an item to {@code skipped}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSkippedItem(TaggedKindCount item) {
            if (this.skipped == null) {
                this.skipped = new ArrayList<>();
            }
            this.skipped.add(item);
            return this;
        }

        /**
         * Resources changed (or, for a dry run, that would change), per kind.
         *
         * @param updated the value
         * @return this builder
         */
        public Builder updated(List<TaggedKindCount> updated) {
            this.updated = Utils.mutableList(updated);
            return this;
        }

        /**
         * Adds an item to {@code updated}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addUpdatedItem(TaggedKindCount item) {
            if (this.updated == null) {
                this.updated = new ArrayList<>();
            }
            this.updated.add(item);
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
         * The {@code TagRewriteResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TagRewriteResponse build() {
            Utils.checkRequired(dryRun, "dry_run");
            Utils.checkRequired(skipped, "skipped");
            Utils.checkRequired(updated, "updated");
            return new TagRewriteResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code TagRewriteResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TagRewriteResponse fromJson(String json) {
        return Utils.parse(json, TagRewriteResponse.class);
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
