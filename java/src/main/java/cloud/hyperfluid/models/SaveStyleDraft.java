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
 * Replaces the draft's values, as the caller saw it at <code>revision</code> (0: no row yet).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SaveStyleDraft {
    @JsonProperty("revision")
    private Integer revision;

    @JsonProperty("values")
    private StyleValues values;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SaveStyleDraft() {}

    private SaveStyleDraft(Builder builder) {
        this.revision = builder.revision;
        this.values = builder.values;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SaveStyleDraft}.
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
        builder.revision = revision;
        builder.values = values;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code revision} property.
     *
     * @return the value, never null
     */
    public Integer revision() {
        return Utils.required(revision, "revision");
    }

    /**
     * The {@code values} property.
     *
     * @return the value, never null
     */
    public StyleValues values() {
        return Utils.required(values, "values");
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
        SaveStyleDraft that = (SaveStyleDraft) o;
        return Objects.equals(revision, that.revision)
                && Objects.equals(values, that.values)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(revision, values, additionalProperties);
    }

    @Override
    public String toString() {
        return "SaveStyleDraft{"
                + "revision="
                + revision
                + ", values="
                + values
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SaveStyleDraft}. */
    public static final class Builder {
        private Integer revision;
        private StyleValues values;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code revision} property.
         *
         * @param revision the value
         * @return this builder
         */
        public Builder revision(Integer revision) {
            this.revision = revision;
            return this;
        }

        /**
         * The {@code values} property.
         *
         * @param values the value
         * @return this builder
         */
        public Builder values(StyleValues values) {
            this.values = values;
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
         * The {@code SaveStyleDraft}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SaveStyleDraft build() {
            Utils.checkRequired(revision, "revision");
            Utils.checkRequired(values, "values");
            return new SaveStyleDraft(this);
        }
    }

    /**
     * Parse {@code json} as {@code SaveStyleDraft}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SaveStyleDraft fromJson(String json) {
        return Utils.parse(json, SaveStyleDraft.class);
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
