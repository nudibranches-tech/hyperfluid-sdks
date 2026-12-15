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
import java.util.Optional;

/**
 * What stops the next step before anyone presses it, with whom to ask.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Blocker {
    @JsonProperty("ask")
    private List<Assignee> ask;

    @JsonProperty("code")
    private String code;

    @JsonProperty("text")
    private String text;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Blocker() {}

    private Blocker(Builder builder) {
        this.ask = Utils.copyList(builder.ask);
        this.code = builder.code;
        this.text = builder.text;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Blocker}.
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
        builder.ask = Utils.mutableList(ask);
        builder.code = code;
        builder.text = text;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code ask} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Assignee>> ask() {
        return Optional.ofNullable(ask);
    }

    /**
     * <code>feature_missing</code>, <code>workstation_permission_missing</code>, <code>
     * runner_permission_missing</code>, <code>model_not_configured</code>, <code>branch_unprotected
     * </code>, <code>item_conflict</code>…
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * The plain sentence the Change shows.
     *
     * @return the value, never null
     */
    public String text() {
        return Utils.required(text, "text");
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
        Blocker that = (Blocker) o;
        return Objects.equals(ask, that.ask)
                && Objects.equals(code, that.code)
                && Objects.equals(text, that.text)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ask, code, text, additionalProperties);
    }

    @Override
    public String toString() {
        return "Blocker{"
                + "ask="
                + ask
                + ", code="
                + code
                + ", text="
                + text
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Blocker}. */
    public static final class Builder {
        private List<Assignee> ask;
        private String code;
        private String text;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code ask} property.
         *
         * @param ask the value
         * @return this builder
         */
        public Builder ask(List<Assignee> ask) {
            this.ask = Utils.mutableList(ask);
            return this;
        }

        /**
         * Adds an item to {@code ask}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAskItem(Assignee item) {
            if (this.ask == null) {
                this.ask = new ArrayList<>();
            }
            this.ask.add(item);
            return this;
        }

        /**
         * <code>feature_missing</code>, <code>workstation_permission_missing</code>, <code>
         * runner_permission_missing</code>, <code>model_not_configured</code>, <code>
         * branch_unprotected</code>, <code>item_conflict</code>…
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * The plain sentence the Change shows.
         *
         * @param text the value
         * @return this builder
         */
        public Builder text(String text) {
            this.text = text;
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
         * The {@code Blocker}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Blocker build() {
            Utils.checkRequired(code, "code");
            Utils.checkRequired(text, "text");
            return new Blocker(this);
        }
    }

    /**
     * Parse {@code json} as {@code Blocker}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Blocker fromJson(String json) {
        return Utils.parse(json, Blocker.class);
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
