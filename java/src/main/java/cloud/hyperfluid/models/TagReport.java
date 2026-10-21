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
 * How a tag pattern read the repository's tags.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TagReport {
    @JsonProperty("ignored")
    private List<String> ignored;

    @JsonProperty("ignored_count")
    private Long ignoredCount;

    @JsonProperty("matching")
    private List<MatchingTag> matching;

    @JsonProperty("matching_count")
    private Long matchingCount;

    @JsonProperty("selected")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> selected = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TagReport() {}

    private TagReport(Builder builder) {
        this.ignored = Utils.copyList(builder.ignored);
        this.ignoredCount = builder.ignoredCount;
        this.matching = Utils.copyList(builder.matching);
        this.matchingCount = builder.matchingCount;
        this.selected = builder.selected;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TagReport}.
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
        builder.ignored = Utils.mutableList(ignored);
        builder.ignoredCount = ignoredCount;
        builder.matching = Utils.mutableList(matching);
        builder.matchingCount = matchingCount;
        builder.selected = selected;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Tags the pattern does not read (at most 50).
     *
     * @return the value, never null
     */
    public List<String> ignored() {
        return Utils.required(ignored, "ignored");
    }

    /**
     * The {@code ignored_count} property.
     *
     * @return the value, never null
     */
    public Long ignoredCount() {
        return Utils.required(ignoredCount, "ignored_count");
    }

    /**
     * Matching tags, highest version first (at most 50).
     *
     * @return the value, never null
     */
    public List<MatchingTag> matching() {
        return Utils.required(matching, "matching");
    }

    /**
     * The {@code matching_count} property.
     *
     * @return the value, never null
     */
    public Long matchingCount() {
        return Utils.required(matchingCount, "matching_count");
    }

    /**
     * The tag that would be deployed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> selected() {
        return selected.asOptional();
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
        TagReport that = (TagReport) o;
        return Objects.equals(ignored, that.ignored)
                && Objects.equals(ignoredCount, that.ignoredCount)
                && Objects.equals(matching, that.matching)
                && Objects.equals(matchingCount, that.matchingCount)
                && Objects.equals(selected, that.selected)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                ignored, ignoredCount, matching, matchingCount, selected, additionalProperties);
    }

    @Override
    public String toString() {
        return "TagReport{"
                + "ignored="
                + ignored
                + ", ignoredCount="
                + ignoredCount
                + ", matching="
                + matching
                + ", matchingCount="
                + matchingCount
                + ", selected="
                + selected
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TagReport}. */
    public static final class Builder {
        private List<String> ignored;
        private Long ignoredCount;
        private List<MatchingTag> matching;
        private Long matchingCount;
        private JsonField<String> selected = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Tags the pattern does not read (at most 50).
         *
         * @param ignored the value
         * @return this builder
         */
        public Builder ignored(List<String> ignored) {
            this.ignored = Utils.mutableList(ignored);
            return this;
        }

        /**
         * Adds an item to {@code ignored}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addIgnoredItem(String item) {
            if (this.ignored == null) {
                this.ignored = new ArrayList<>();
            }
            this.ignored.add(item);
            return this;
        }

        /**
         * The {@code ignored_count} property.
         *
         * @param ignoredCount the value
         * @return this builder
         */
        public Builder ignoredCount(Long ignoredCount) {
            this.ignoredCount = ignoredCount;
            return this;
        }

        /**
         * Matching tags, highest version first (at most 50).
         *
         * @param matching the value
         * @return this builder
         */
        public Builder matching(List<MatchingTag> matching) {
            this.matching = Utils.mutableList(matching);
            return this;
        }

        /**
         * Adds an item to {@code matching}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMatchingItem(MatchingTag item) {
            if (this.matching == null) {
                this.matching = new ArrayList<>();
            }
            this.matching.add(item);
            return this;
        }

        /**
         * The {@code matching_count} property.
         *
         * @param matchingCount the value
         * @return this builder
         */
        public Builder matchingCount(Long matchingCount) {
            this.matchingCount = matchingCount;
            return this;
        }

        /**
         * The tag that would be deployed.
         *
         * @param selected the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder selected(String selected) {
            this.selected = JsonField.ofNullable(selected);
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
         * The {@code TagReport}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TagReport build() {
            Utils.checkRequired(ignored, "ignored");
            Utils.checkRequired(ignoredCount, "ignored_count");
            Utils.checkRequired(matching, "matching");
            Utils.checkRequired(matchingCount, "matching_count");
            return new TagReport(this);
        }
    }

    /**
     * Parse {@code json} as {@code TagReport}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TagReport fromJson(String json) {
        return Utils.parse(json, TagReport.class);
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
