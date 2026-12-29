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

/**
 * Audit payload for a rename, merge or delete of a tag across the organization. No resource is
 * named: the counts are those the caller's own scope let through.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TagsRewriteLog {
    @JsonProperty("action")
    private String action;

    @JsonProperty("from")
    private List<String> from;

    @JsonProperty("skipped")
    private List<TagsRewriteKindCount> skipped;

    @JsonProperty("to")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> to = JsonField.missing();

    @JsonProperty("updated")
    private List<TagsRewriteKindCount> updated;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TagsRewriteLog() {}

    private TagsRewriteLog(Builder builder) {
        this.action = builder.action;
        this.from = Utils.copyList(builder.from);
        this.skipped = Utils.copyList(builder.skipped);
        this.to = builder.to;
        this.updated = Utils.copyList(builder.updated);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TagsRewriteLog}.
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
        builder.action = action;
        builder.from = Utils.mutableList(from);
        builder.skipped = Utils.mutableList(skipped);
        builder.to = to;
        builder.updated = Utils.mutableList(updated);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>rename</code>, <code>merge</code> or <code>delete</code>.
     *
     * @return the value, never null
     */
    public String action() {
        return Utils.required(action, "action");
    }

    /**
     * The tags removed.
     *
     * @return the value, never null
     */
    public List<String> from() {
        return Utils.required(from, "from");
    }

    /**
     * Resources the caller may read but not edit, left as they were, per kind.
     *
     * @return the value, never null
     */
    public List<TagsRewriteKindCount> skipped() {
        return Utils.required(skipped, "skipped");
    }

    /**
     * The tag put in their place; absent for a delete.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> to() {
        return to.asOptional();
    }

    /**
     * Resources changed, per kind.
     *
     * @return the value, never null
     */
    public List<TagsRewriteKindCount> updated() {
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
        TagsRewriteLog that = (TagsRewriteLog) o;
        return Objects.equals(action, that.action)
                && Objects.equals(from, that.from)
                && Objects.equals(skipped, that.skipped)
                && Objects.equals(to, that.to)
                && Objects.equals(updated, that.updated)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(action, from, skipped, to, updated, additionalProperties);
    }

    @Override
    public String toString() {
        return "TagsRewriteLog{"
                + "action="
                + action
                + ", from="
                + from
                + ", skipped="
                + skipped
                + ", to="
                + to
                + ", updated="
                + updated
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TagsRewriteLog}. */
    public static final class Builder {
        private String action;
        private List<String> from;
        private List<TagsRewriteKindCount> skipped;
        private JsonField<String> to = JsonField.missing();
        private List<TagsRewriteKindCount> updated;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>rename</code>, <code>merge</code> or <code>delete</code>.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(String action) {
            this.action = action;
            return this;
        }

        /**
         * The tags removed.
         *
         * @param from the value
         * @return this builder
         */
        public Builder from(List<String> from) {
            this.from = Utils.mutableList(from);
            return this;
        }

        /**
         * Adds an item to {@code from}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFromItem(String item) {
            if (this.from == null) {
                this.from = new ArrayList<>();
            }
            this.from.add(item);
            return this;
        }

        /**
         * Resources the caller may read but not edit, left as they were, per kind.
         *
         * @param skipped the value
         * @return this builder
         */
        public Builder skipped(List<TagsRewriteKindCount> skipped) {
            this.skipped = Utils.mutableList(skipped);
            return this;
        }

        /**
         * Adds an item to {@code skipped}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSkippedItem(TagsRewriteKindCount item) {
            if (this.skipped == null) {
                this.skipped = new ArrayList<>();
            }
            this.skipped.add(item);
            return this;
        }

        /**
         * The tag put in their place; absent for a delete.
         *
         * @param to the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder to(String to) {
            this.to = JsonField.ofNullable(to);
            return this;
        }

        /**
         * Resources changed, per kind.
         *
         * @param updated the value
         * @return this builder
         */
        public Builder updated(List<TagsRewriteKindCount> updated) {
            this.updated = Utils.mutableList(updated);
            return this;
        }

        /**
         * Adds an item to {@code updated}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addUpdatedItem(TagsRewriteKindCount item) {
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
         * The {@code TagsRewriteLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TagsRewriteLog build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(from, "from");
            Utils.checkRequired(skipped, "skipped");
            Utils.checkRequired(updated, "updated");
            return new TagsRewriteLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code TagsRewriteLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TagsRewriteLog fromJson(String json) {
        return Utils.parse(json, TagsRewriteLog.class);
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
