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
 * One side of Change › Design: the commit and its Build's capture.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DesignSide {
    @JsonProperty("build")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DesignBuild> build_ = JsonField.missing();

    @JsonProperty("capture")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CaptureSummary> capture = JsonField.missing();

    @JsonProperty("commit_sha")
    private String commitSha;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DesignSide() {}

    private DesignSide(Builder builder) {
        this.build_ = builder.build_;
        this.capture = builder.capture;
        this.commitSha = builder.commitSha;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DesignSide}.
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
        builder.capture = capture;
        builder.commitSha = commitSha;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code build} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DesignBuild> build_() {
        return build_.asOptional();
    }

    /**
     * The {@code capture} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CaptureSummary> capture() {
        return capture.asOptional();
    }

    /**
     * The {@code commit_sha} property.
     *
     * @return the value, never null
     */
    public String commitSha() {
        return Utils.required(commitSha, "commit_sha");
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
        DesignSide that = (DesignSide) o;
        return Objects.equals(build_, that.build_)
                && Objects.equals(capture, that.capture)
                && Objects.equals(commitSha, that.commitSha)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(build_, capture, commitSha, additionalProperties);
    }

    @Override
    public String toString() {
        return "DesignSide{"
                + "build_="
                + build_
                + ", capture="
                + capture
                + ", commitSha="
                + commitSha
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DesignSide}. */
    public static final class Builder {
        private JsonField<DesignBuild> build_ = JsonField.missing();
        private JsonField<CaptureSummary> capture = JsonField.missing();
        private String commitSha;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code build} property.
         *
         * @param build_ the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder build_(DesignBuild build_) {
            this.build_ = JsonField.ofNullable(build_);
            return this;
        }

        /**
         * The {@code capture} property.
         *
         * @param capture the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder capture(CaptureSummary capture) {
            this.capture = JsonField.ofNullable(capture);
            return this;
        }

        /**
         * The {@code commit_sha} property.
         *
         * @param commitSha the value
         * @return this builder
         */
        public Builder commitSha(String commitSha) {
            this.commitSha = commitSha;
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
         * The {@code DesignSide}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DesignSide build() {
            Utils.checkRequired(commitSha, "commit_sha");
            return new DesignSide(this);
        }
    }

    /**
     * Parse {@code json} as {@code DesignSide}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DesignSide fromJson(String json) {
        return Utils.parse(json, DesignSide.class);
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
