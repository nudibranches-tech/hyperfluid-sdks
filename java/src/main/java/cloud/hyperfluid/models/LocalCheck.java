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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LocalCheck {
    @JsonProperty("agent_id")
    private String agentId;

    @JsonProperty("artifact")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> artifact = JsonField.missing();

    @JsonProperty("invariant")
    private String invariant;

    @JsonProperty("method")
    private CheckMethod method;

    @JsonProperty("result")
    private String result;

    @JsonProperty("reviewed_paths")
    private List<String> reviewedPaths;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LocalCheck() {}

    private LocalCheck(Builder builder) {
        this.agentId = builder.agentId;
        this.artifact = builder.artifact;
        this.invariant = builder.invariant;
        this.method = builder.method;
        this.result = builder.result;
        this.reviewedPaths = Utils.copyList(builder.reviewedPaths);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LocalCheck}.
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
        builder.agentId = agentId;
        builder.artifact = artifact;
        builder.invariant = invariant;
        builder.method = method;
        builder.result = result;
        builder.reviewedPaths = Utils.mutableList(reviewedPaths);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code agent_id} property.
     *
     * @return the value, never null
     */
    public String agentId() {
        return Utils.required(agentId, "agent_id");
    }

    /**
     * Always <code>null</code> in v1 (<code>method: "source"</code>); serialized as <code>null
     * </code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> artifact() {
        return artifact.asOptional();
    }

    /**
     * The {@code invariant} property.
     *
     * @return the value, never null
     */
    public String invariant() {
        return Utils.required(invariant, "invariant");
    }

    /**
     * The {@code method} property.
     *
     * @return the value, never null
     */
    public CheckMethod method() {
        return Utils.required(method, "method");
    }

    /**
     * The {@code result} property.
     *
     * @return the value, never null
     */
    public String result() {
        return Utils.required(result, "result");
    }

    /**
     * The {@code reviewed_paths} property.
     *
     * @return the value, never null
     */
    public List<String> reviewedPaths() {
        return Utils.required(reviewedPaths, "reviewed_paths");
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
        LocalCheck that = (LocalCheck) o;
        return Objects.equals(agentId, that.agentId)
                && Objects.equals(artifact, that.artifact)
                && Objects.equals(invariant, that.invariant)
                && Objects.equals(method, that.method)
                && Objects.equals(result, that.result)
                && Objects.equals(reviewedPaths, that.reviewedPaths)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                agentId, artifact, invariant, method, result, reviewedPaths, additionalProperties);
    }

    @Override
    public String toString() {
        return "LocalCheck{"
                + "agentId="
                + agentId
                + ", artifact="
                + artifact
                + ", invariant="
                + invariant
                + ", method="
                + method
                + ", result="
                + result
                + ", reviewedPaths="
                + reviewedPaths
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LocalCheck}. */
    public static final class Builder {
        private String agentId;
        private JsonField<String> artifact = JsonField.missing();
        private String invariant;
        private CheckMethod method;
        private String result;
        private List<String> reviewedPaths;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code agent_id} property.
         *
         * @param agentId the value
         * @return this builder
         */
        public Builder agentId(String agentId) {
            this.agentId = agentId;
            return this;
        }

        /**
         * Always <code>null</code> in v1 (<code>method: "source"</code>); serialized as <code>null
         * </code>.
         *
         * @param artifact the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder artifact(String artifact) {
            this.artifact = JsonField.ofNullable(artifact);
            return this;
        }

        /**
         * The {@code invariant} property.
         *
         * @param invariant the value
         * @return this builder
         */
        public Builder invariant(String invariant) {
            this.invariant = invariant;
            return this;
        }

        /**
         * The {@code method} property.
         *
         * @param method the value
         * @return this builder
         */
        public Builder method(CheckMethod method) {
            this.method = method;
            return this;
        }

        /**
         * The {@code result} property.
         *
         * @param result the value
         * @return this builder
         */
        public Builder result(String result) {
            this.result = result;
            return this;
        }

        /**
         * The {@code reviewed_paths} property.
         *
         * @param reviewedPaths the value
         * @return this builder
         */
        public Builder reviewedPaths(List<String> reviewedPaths) {
            this.reviewedPaths = Utils.mutableList(reviewedPaths);
            return this;
        }

        /**
         * Adds an item to {@code reviewed_paths}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addReviewedPathsItem(String item) {
            if (this.reviewedPaths == null) {
                this.reviewedPaths = new ArrayList<>();
            }
            this.reviewedPaths.add(item);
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
         * The {@code LocalCheck}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LocalCheck build() {
            Utils.checkRequired(agentId, "agent_id");
            Utils.checkRequired(invariant, "invariant");
            Utils.checkRequired(method, "method");
            Utils.checkRequired(result, "result");
            Utils.checkRequired(reviewedPaths, "reviewed_paths");
            return new LocalCheck(this);
        }
    }

    /**
     * Parse {@code json} as {@code LocalCheck}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LocalCheck fromJson(String json) {
        return Utils.parse(json, LocalCheck.class);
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
