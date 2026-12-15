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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * The origin chip of a proposal: "yggdrasil.yaml l.4", "migrations/…_batches.sql l.3", "Template
 * Internal web app (Python) 1", "A-2 role 'QC lead'", "Crawled /batches · Build b-…", "AI ·
 * app/routes.py l.12–40".
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DescribeOrigin {
    @JsonProperty("build_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> buildId = JsonField.missing();

    @JsonProperty("detail")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> detail = JsonField.missing();

    @JsonProperty("item")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> item = JsonField.missing();

    @JsonProperty("line")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> line = JsonField.missing();

    @JsonProperty("line_end")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> lineEnd = JsonField.missing();

    @JsonProperty("path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> path = JsonField.missing();

    @JsonProperty("source")
    private OriginSource source;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DescribeOrigin() {}

    private DescribeOrigin(Builder builder) {
        this.buildId = builder.buildId;
        this.detail = builder.detail;
        this.item = builder.item;
        this.line = builder.line;
        this.lineEnd = builder.lineEnd;
        this.path = builder.path;
        this.source = builder.source;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DescribeOrigin}.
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
        builder.detail = detail;
        builder.item = item;
        builder.line = line;
        builder.lineEnd = lineEnd;
        builder.path = path;
        builder.source = source;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The Build a crawled page was rendered from.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> buildId() {
        return buildId.asOptional();
    }

    /**
     * What the source says: the role's words, the crawled page, the template's name.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> detail() {
        return detail.asOptional();
    }

    /**
     * The item it was read from (<code>a2</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> item() {
        return item.asOptional();
    }

    /**
     * The first line (1-based).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> line() {
        return line.asOptional();
    }

    /**
     * The last line, when it spans several.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> lineEnd() {
        return lineEnd.asOptional();
    }

    /**
     * The file (from the repository root), or the template's id.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> path() {
        return path.asOptional();
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public OriginSource source() {
        return Utils.required(source, "source");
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
        DescribeOrigin that = (DescribeOrigin) o;
        return Objects.equals(buildId, that.buildId)
                && Objects.equals(detail, that.detail)
                && Objects.equals(item, that.item)
                && Objects.equals(line, that.line)
                && Objects.equals(lineEnd, that.lineEnd)
                && Objects.equals(path, that.path)
                && Objects.equals(source, that.source)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                buildId, detail, item, line, lineEnd, path, source, additionalProperties);
    }

    @Override
    public String toString() {
        return "DescribeOrigin{"
                + "buildId="
                + buildId
                + ", detail="
                + detail
                + ", item="
                + item
                + ", line="
                + line
                + ", lineEnd="
                + lineEnd
                + ", path="
                + path
                + ", source="
                + source
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DescribeOrigin}. */
    public static final class Builder {
        private JsonField<UUID> buildId = JsonField.missing();
        private JsonField<String> detail = JsonField.missing();
        private JsonField<String> item = JsonField.missing();
        private JsonField<Integer> line = JsonField.missing();
        private JsonField<Integer> lineEnd = JsonField.missing();
        private JsonField<String> path = JsonField.missing();
        private OriginSource source;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The Build a crawled page was rendered from.
         *
         * @param buildId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder buildId(UUID buildId) {
            this.buildId = JsonField.ofNullable(buildId);
            return this;
        }

        /**
         * What the source says: the role's words, the crawled page, the template's name.
         *
         * @param detail the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder detail(String detail) {
            this.detail = JsonField.ofNullable(detail);
            return this;
        }

        /**
         * The item it was read from (<code>a2</code>).
         *
         * @param item the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder item(String item) {
            this.item = JsonField.ofNullable(item);
            return this;
        }

        /**
         * The first line (1-based).
         *
         * @param line the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder line(Integer line) {
            this.line = JsonField.ofNullable(line);
            return this;
        }

        /**
         * The last line, when it spans several.
         *
         * @param lineEnd the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lineEnd(Integer lineEnd) {
            this.lineEnd = JsonField.ofNullable(lineEnd);
            return this;
        }

        /**
         * The file (from the repository root), or the template's id.
         *
         * @param path the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder path(String path) {
            this.path = JsonField.ofNullable(path);
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(OriginSource source) {
            this.source = source;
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
         * The {@code DescribeOrigin}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DescribeOrigin build() {
            Utils.checkRequired(source, "source");
            return new DescribeOrigin(this);
        }
    }

    /**
     * Parse {@code json} as {@code DescribeOrigin}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DescribeOrigin fromJson(String json) {
        return Utils.parse(json, DescribeOrigin.class);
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
