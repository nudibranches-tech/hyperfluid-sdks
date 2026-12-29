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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class McpServerCredentialView {
    @JsonProperty("entered_for")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> enteredFor = JsonField.missing();

    @JsonProperty("mode")
    private McpCredentialMode mode;

    @JsonProperty("origin")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> origin = JsonField.missing();

    @JsonProperty("state")
    private McpCredentialState state;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private McpServerCredentialView() {}

    private McpServerCredentialView(Builder builder) {
        this.enteredFor = builder.enteredFor;
        this.mode = builder.mode;
        this.origin = builder.origin;
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code McpServerCredentialView}.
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
        builder.enteredFor = enteredFor;
        builder.mode = mode;
        builder.origin = origin;
        builder.state = state;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Address the stored credential is sent to, for a public server.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> enteredFor() {
        return enteredFor.asOptional();
    }

    /**
     * The {@code mode} property.
     *
     * @return the value, never null
     */
    public McpCredentialMode mode() {
        return Utils.required(mode, "mode");
    }

    /**
     * Address one entered now would be sent to.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> origin() {
        return origin.asOptional();
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public McpCredentialState state() {
        return Utils.required(state, "state");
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
        McpServerCredentialView that = (McpServerCredentialView) o;
        return Objects.equals(enteredFor, that.enteredFor)
                && Objects.equals(mode, that.mode)
                && Objects.equals(origin, that.origin)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(enteredFor, mode, origin, state, additionalProperties);
    }

    @Override
    public String toString() {
        return "McpServerCredentialView{"
                + "enteredFor="
                + enteredFor
                + ", mode="
                + mode
                + ", origin="
                + origin
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link McpServerCredentialView}. */
    public static final class Builder {
        private JsonField<String> enteredFor = JsonField.missing();
        private McpCredentialMode mode;
        private JsonField<String> origin = JsonField.missing();
        private McpCredentialState state;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Address the stored credential is sent to, for a public server.
         *
         * @param enteredFor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder enteredFor(String enteredFor) {
            this.enteredFor = JsonField.ofNullable(enteredFor);
            return this;
        }

        /**
         * The {@code mode} property.
         *
         * @param mode the value
         * @return this builder
         */
        public Builder mode(McpCredentialMode mode) {
            this.mode = mode;
            return this;
        }

        /**
         * Address one entered now would be sent to.
         *
         * @param origin the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder origin(String origin) {
            this.origin = JsonField.ofNullable(origin);
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(McpCredentialState state) {
            this.state = state;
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
         * The {@code McpServerCredentialView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public McpServerCredentialView build() {
            Utils.checkRequired(mode, "mode");
            Utils.checkRequired(state, "state");
            return new McpServerCredentialView(this);
        }
    }

    /**
     * Parse {@code json} as {@code McpServerCredentialView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static McpServerCredentialView fromJson(String json) {
        return Utils.parse(json, McpServerCredentialView.class);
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
