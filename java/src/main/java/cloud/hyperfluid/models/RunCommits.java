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
 * A range of commits of a branch, <code>base</code> excluded.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RunCommits {
    @JsonProperty("base")
    private String base;

    @JsonProperty("head")
    private String head;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RunCommits() {}

    private RunCommits(Builder builder) {
        this.base = builder.base;
        this.head = builder.head;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RunCommits}.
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
        builder.base = base;
        builder.head = head;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code base} property.
     *
     * @return the value, never null
     */
    public String base() {
        return Utils.required(base, "base");
    }

    /**
     * The {@code head} property.
     *
     * @return the value, never null
     */
    public String head() {
        return Utils.required(head, "head");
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
        RunCommits that = (RunCommits) o;
        return Objects.equals(base, that.base)
                && Objects.equals(head, that.head)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(base, head, additionalProperties);
    }

    @Override
    public String toString() {
        return "RunCommits{"
                + "base="
                + base
                + ", head="
                + head
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RunCommits}. */
    public static final class Builder {
        private String base;
        private String head;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code base} property.
         *
         * @param base the value
         * @return this builder
         */
        public Builder base(String base) {
            this.base = base;
            return this;
        }

        /**
         * The {@code head} property.
         *
         * @param head the value
         * @return this builder
         */
        public Builder head(String head) {
            this.head = head;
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
         * The {@code RunCommits}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RunCommits build() {
            Utils.checkRequired(base, "base");
            Utils.checkRequired(head, "head");
            return new RunCommits(this);
        }
    }

    /**
     * Parse {@code json} as {@code RunCommits}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RunCommits fromJson(String json) {
        return Utils.parse(json, RunCommits.class);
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
