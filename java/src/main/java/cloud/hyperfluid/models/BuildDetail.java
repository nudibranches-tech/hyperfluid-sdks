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
 * A Build as the Code tab and the test drawer show it: its tests bound to the Spec items they
 * prove, and what of its log the console keeps.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BuildDetail {
    @JsonProperty("build")
    private BuildView build_;

    @JsonProperty("issues")
    private List<String> issues;

    @JsonProperty("items")
    private List<TestedItem> items;

    @JsonProperty("log_lines")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> logLines = JsonField.missing();

    @JsonProperty("log_sections")
    private List<LogSection> logSections;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BuildDetail() {}

    private BuildDetail(Builder builder) {
        this.build_ = builder.build_;
        this.issues = Utils.copyList(builder.issues);
        this.items = Utils.copyList(builder.items);
        this.logLines = builder.logLines;
        this.logSections = Utils.copyList(builder.logSections);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BuildDetail}.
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
        builder.build_ = build_;
        builder.issues = Utils.mutableList(issues);
        builder.items = Utils.mutableList(items);
        builder.logLines = logLines;
        builder.logSections = Utils.mutableList(logSections);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code build} property.
     *
     * @return the value, never null
     */
    public BuildView build_() {
        return Utils.required(build_, "build");
    }

    /**
     * What went wrong reading the Spec at the built commit (the tests then stay unbound).
     *
     * @return the value, never null
     */
    public List<String> issues() {
        return Utils.required(issues, "issues");
    }

    /**
     * The items the tests' names bind to.
     *
     * @return the value, never null
     */
    public List<TestedItem> items() {
        return Utils.required(items, "items");
    }

    /**
     * How many lines the kept log has; <code>None</code> when the console kept none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> logLines() {
        return logLines.asOptional();
    }

    /**
     * The kept log's sections; empty when the console kept no log of this Build.
     *
     * @return the value, never null
     */
    public List<LogSection> logSections() {
        return Utils.required(logSections, "log_sections");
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
        BuildDetail that = (BuildDetail) o;
        return Objects.equals(build_, that.build_)
                && Objects.equals(issues, that.issues)
                && Objects.equals(items, that.items)
                && Objects.equals(logLines, that.logLines)
                && Objects.equals(logSections, that.logSections)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(build_, issues, items, logLines, logSections, additionalProperties);
    }

    @Override
    public String toString() {
        return "BuildDetail{"
                + "build_="
                + build_
                + ", issues="
                + issues
                + ", items="
                + items
                + ", logLines="
                + logLines
                + ", logSections="
                + logSections
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BuildDetail}. */
    public static final class Builder {
        private BuildView build_;
        private List<String> issues;
        private List<TestedItem> items;
        private JsonField<Integer> logLines = JsonField.missing();
        private List<LogSection> logSections;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code build} property.
         *
         * @param build_ the value
         * @return this builder
         */
        public Builder build_(BuildView build_) {
            this.build_ = build_;
            return this;
        }

        /**
         * What went wrong reading the Spec at the built commit (the tests then stay unbound).
         *
         * @param issues the value
         * @return this builder
         */
        public Builder issues(List<String> issues) {
            this.issues = Utils.mutableList(issues);
            return this;
        }

        /**
         * Adds an item to {@code issues}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addIssuesItem(String item) {
            if (this.issues == null) {
                this.issues = new ArrayList<>();
            }
            this.issues.add(item);
            return this;
        }

        /**
         * The items the tests' names bind to.
         *
         * @param items the value
         * @return this builder
         */
        public Builder items(List<TestedItem> items) {
            this.items = Utils.mutableList(items);
            return this;
        }

        /**
         * Adds an item to {@code items}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addItemsItem(TestedItem item) {
            if (this.items == null) {
                this.items = new ArrayList<>();
            }
            this.items.add(item);
            return this;
        }

        /**
         * How many lines the kept log has; <code>None</code> when the console kept none.
         *
         * @param logLines the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder logLines(Integer logLines) {
            this.logLines = JsonField.ofNullable(logLines);
            return this;
        }

        /**
         * The kept log's sections; empty when the console kept no log of this Build.
         *
         * @param logSections the value
         * @return this builder
         */
        public Builder logSections(List<LogSection> logSections) {
            this.logSections = Utils.mutableList(logSections);
            return this;
        }

        /**
         * Adds an item to {@code log_sections}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLogSectionsItem(LogSection item) {
            if (this.logSections == null) {
                this.logSections = new ArrayList<>();
            }
            this.logSections.add(item);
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
         * The {@code BuildDetail}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BuildDetail build() {
            Utils.checkRequired(build_, "build");
            Utils.checkRequired(issues, "issues");
            Utils.checkRequired(items, "items");
            Utils.checkRequired(logSections, "log_sections");
            return new BuildDetail(this);
        }
    }

    /**
     * Parse {@code json} as {@code BuildDetail}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BuildDetail fromJson(String json) {
        return Utils.parse(json, BuildDetail.class);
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
