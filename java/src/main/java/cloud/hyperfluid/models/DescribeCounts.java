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

/**
 * How many proposals stand where.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DescribeCounts {
    @JsonProperty("dropped")
    private Integer dropped;

    @JsonProperty("from_files")
    private Integer fromFiles;

    @JsonProperty("kept")
    private Integer kept;

    @JsonProperty("proposed")
    private Integer proposed;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DescribeCounts() {}

    private DescribeCounts(Builder builder) {
        this.dropped = builder.dropped;
        this.fromFiles = builder.fromFiles;
        this.kept = builder.kept;
        this.proposed = builder.proposed;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DescribeCounts}.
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
        builder.dropped = dropped;
        builder.fromFiles = fromFiles;
        builder.kept = kept;
        builder.proposed = proposed;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code dropped} property.
     *
     * @return the value, never null
     */
    public Integer dropped() {
        return Utils.required(dropped, "dropped");
    }

    /**
     * Proposed, read from files (not the Assistant), and keepable: "Keep all from files (n)".
     *
     * @return the value, never null
     */
    public Integer fromFiles() {
        return Utils.required(fromFiles, "from_files");
    }

    /**
     * The {@code kept} property.
     *
     * @return the value, never null
     */
    public Integer kept() {
        return Utils.required(kept, "kept");
    }

    /**
     * The {@code proposed} property.
     *
     * @return the value, never null
     */
    public Integer proposed() {
        return Utils.required(proposed, "proposed");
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
        DescribeCounts that = (DescribeCounts) o;
        return Objects.equals(dropped, that.dropped)
                && Objects.equals(fromFiles, that.fromFiles)
                && Objects.equals(kept, that.kept)
                && Objects.equals(proposed, that.proposed)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dropped, fromFiles, kept, proposed, additionalProperties);
    }

    @Override
    public String toString() {
        return "DescribeCounts{"
                + "dropped="
                + dropped
                + ", fromFiles="
                + fromFiles
                + ", kept="
                + kept
                + ", proposed="
                + proposed
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DescribeCounts}. */
    public static final class Builder {
        private Integer dropped;
        private Integer fromFiles;
        private Integer kept;
        private Integer proposed;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code dropped} property.
         *
         * @param dropped the value
         * @return this builder
         */
        public Builder dropped(Integer dropped) {
            this.dropped = dropped;
            return this;
        }

        /**
         * Proposed, read from files (not the Assistant), and keepable: "Keep all from files (n)".
         *
         * @param fromFiles the value
         * @return this builder
         */
        public Builder fromFiles(Integer fromFiles) {
            this.fromFiles = fromFiles;
            return this;
        }

        /**
         * The {@code kept} property.
         *
         * @param kept the value
         * @return this builder
         */
        public Builder kept(Integer kept) {
            this.kept = kept;
            return this;
        }

        /**
         * The {@code proposed} property.
         *
         * @param proposed the value
         * @return this builder
         */
        public Builder proposed(Integer proposed) {
            this.proposed = proposed;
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
         * The {@code DescribeCounts}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DescribeCounts build() {
            Utils.checkRequired(dropped, "dropped");
            Utils.checkRequired(fromFiles, "from_files");
            Utils.checkRequired(kept, "kept");
            Utils.checkRequired(proposed, "proposed");
            return new DescribeCounts(this);
        }
    }

    /**
     * Parse {@code json} as {@code DescribeCounts}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DescribeCounts fromJson(String json) {
        return Utils.parse(json, DescribeCounts.class);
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
