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

/**
 * What a press of Build started: a run of the Builder, or, when no AI Task is left to run, the
 * Build of the head.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BuildStarted {
    @JsonProperty("build")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BuildView> build_ = JsonField.missing();

    @JsonProperty("run")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RunView> run = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BuildStarted() {}

    private BuildStarted(Builder builder) {
        this.build_ = builder.build_;
        this.run = builder.run;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BuildStarted}.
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
        builder.run = run;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code build} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BuildView> build_() {
        return build_.asOptional();
    }

    /**
     * The {@code run} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RunView> run() {
        return run.asOptional();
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
        BuildStarted that = (BuildStarted) o;
        return Objects.equals(build_, that.build_)
                && Objects.equals(run, that.run)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(build_, run, additionalProperties);
    }

    @Override
    public String toString() {
        return "BuildStarted{"
                + "build_="
                + build_
                + ", run="
                + run
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BuildStarted}. */
    public static final class Builder {
        private JsonField<BuildView> build_ = JsonField.missing();
        private JsonField<RunView> run = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code build} property.
         *
         * @param build_ the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder build_(BuildView build_) {
            this.build_ = JsonField.ofNullable(build_);
            return this;
        }

        /**
         * The {@code run} property.
         *
         * @param run the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder run(RunView run) {
            this.run = JsonField.ofNullable(run);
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
         * The {@code BuildStarted}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BuildStarted build() {
            return new BuildStarted(this);
        }
    }

    /**
     * Parse {@code json} as {@code BuildStarted}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BuildStarted fromJson(String json) {
        return Utils.parse(json, BuildStarted.class);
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
