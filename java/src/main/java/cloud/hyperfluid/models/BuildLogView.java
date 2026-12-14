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
import java.util.UUID;

/**
 * A slice of a Build's kept log, by line.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BuildLogView {
    @JsonProperty("build_id")
    private UUID buildId;

    @JsonProperty("from")
    private Integer from;

    @JsonProperty("lines")
    private List<String> lines;

    @JsonProperty("sections")
    private List<LogSection> sections;

    @JsonProperty("to")
    private Integer to;

    @JsonProperty("total")
    private Integer total;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BuildLogView() {}

    private BuildLogView(Builder builder) {
        this.buildId = builder.buildId;
        this.from = builder.from;
        this.lines = Utils.copyList(builder.lines);
        this.sections = Utils.copyList(builder.sections);
        this.to = builder.to;
        this.total = builder.total;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BuildLogView}.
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
        builder.buildId = buildId;
        builder.from = from;
        builder.lines = Utils.mutableList(lines);
        builder.sections = Utils.mutableList(sections);
        builder.to = to;
        builder.total = total;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code build_id} property.
     *
     * @return the value, never null
     */
    public UUID buildId() {
        return Utils.required(buildId, "build_id");
    }

    /**
     * The first line given (from 1).
     *
     * @return the value, never null
     */
    public Integer from() {
        return Utils.required(from, "from");
    }

    /**
     * The {@code lines} property.
     *
     * @return the value, never null
     */
    public List<String> lines() {
        return Utils.required(lines, "lines");
    }

    /**
     * The {@code sections} property.
     *
     * @return the value, never null
     */
    public List<LogSection> sections() {
        return Utils.required(sections, "sections");
    }

    /**
     * The last line given; <code>from - 1</code> when none is.
     *
     * @return the value, never null
     */
    public Integer to() {
        return Utils.required(to, "to");
    }

    /**
     * How many lines the log has.
     *
     * @return the value, never null
     */
    public Integer total() {
        return Utils.required(total, "total");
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
        BuildLogView that = (BuildLogView) o;
        return Objects.equals(buildId, that.buildId)
                && Objects.equals(from, that.from)
                && Objects.equals(lines, that.lines)
                && Objects.equals(sections, that.sections)
                && Objects.equals(to, that.to)
                && Objects.equals(total, that.total)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(buildId, from, lines, sections, to, total, additionalProperties);
    }

    @Override
    public String toString() {
        return "BuildLogView{"
                + "buildId="
                + buildId
                + ", from="
                + from
                + ", lines="
                + lines
                + ", sections="
                + sections
                + ", to="
                + to
                + ", total="
                + total
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BuildLogView}. */
    public static final class Builder {
        private UUID buildId;
        private Integer from;
        private List<String> lines;
        private List<LogSection> sections;
        private Integer to;
        private Integer total;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code build_id} property.
         *
         * @param buildId the value
         * @return this builder
         */
        public Builder buildId(UUID buildId) {
            this.buildId = buildId;
            return this;
        }

        /**
         * The first line given (from 1).
         *
         * @param from the value
         * @return this builder
         */
        public Builder from(Integer from) {
            this.from = from;
            return this;
        }

        /**
         * The {@code lines} property.
         *
         * @param lines the value
         * @return this builder
         */
        public Builder lines(List<String> lines) {
            this.lines = Utils.mutableList(lines);
            return this;
        }

        /**
         * Adds an item to {@code lines}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLinesItem(String item) {
            if (this.lines == null) {
                this.lines = new ArrayList<>();
            }
            this.lines.add(item);
            return this;
        }

        /**
         * The {@code sections} property.
         *
         * @param sections the value
         * @return this builder
         */
        public Builder sections(List<LogSection> sections) {
            this.sections = Utils.mutableList(sections);
            return this;
        }

        /**
         * Adds an item to {@code sections}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSectionsItem(LogSection item) {
            if (this.sections == null) {
                this.sections = new ArrayList<>();
            }
            this.sections.add(item);
            return this;
        }

        /**
         * The last line given; <code>from - 1</code> when none is.
         *
         * @param to the value
         * @return this builder
         */
        public Builder to(Integer to) {
            this.to = to;
            return this;
        }

        /**
         * How many lines the log has.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Integer total) {
            this.total = total;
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
         * The {@code BuildLogView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BuildLogView build() {
            Utils.checkRequired(buildId, "build_id");
            Utils.checkRequired(from, "from");
            Utils.checkRequired(lines, "lines");
            Utils.checkRequired(sections, "sections");
            Utils.checkRequired(to, "to");
            Utils.checkRequired(total, "total");
            return new BuildLogView(this);
        }
    }

    /**
     * Parse {@code json} as {@code BuildLogView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BuildLogView fromJson(String json) {
        return Utils.parse(json, BuildLogView.class);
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
