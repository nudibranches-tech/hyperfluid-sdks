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
public final class AiAgentMatrixChannelView {
    @JsonProperty("config")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiAgentMatrixChannelConfig> config = JsonField.missing();

    @JsonProperty("relogin_pending")
    private Boolean reloginPending;

    @JsonProperty("relogin_required")
    private Boolean reloginRequired;

    @JsonProperty("state")
    private AiAgentChannelStateDto state;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentMatrixChannelView() {}

    private AiAgentMatrixChannelView(Builder builder) {
        this.config = builder.config;
        this.reloginPending = builder.reloginPending;
        this.reloginRequired = builder.reloginRequired;
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentMatrixChannelView}.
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
        builder.config = config;
        builder.reloginPending = reloginPending;
        builder.reloginRequired = reloginRequired;
        builder.state = state;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code config} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiAgentMatrixChannelConfig> config() {
        return config.asOptional();
    }

    /**
     * A re-login was requested and the bot has not reconnected since.
     *
     * @return the value, never null
     */
    public Boolean reloginPending() {
        return Utils.required(reloginPending, "relogin_pending");
    }

    /**
     * The bot's session ended after its first device and logging in again needs a request: <code>
     * POST …/channels/matrix/relogin</code>.
     *
     * @return the value, never null
     */
    public Boolean reloginRequired() {
        return Utils.required(reloginRequired, "relogin_required");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public AiAgentChannelStateDto state() {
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
        AiAgentMatrixChannelView that = (AiAgentMatrixChannelView) o;
        return Objects.equals(config, that.config)
                && Objects.equals(reloginPending, that.reloginPending)
                && Objects.equals(reloginRequired, that.reloginRequired)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(config, reloginPending, reloginRequired, state, additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentMatrixChannelView{"
                + "config="
                + config
                + ", reloginPending="
                + reloginPending
                + ", reloginRequired="
                + reloginRequired
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentMatrixChannelView}. */
    public static final class Builder {
        private JsonField<AiAgentMatrixChannelConfig> config = JsonField.missing();
        private Boolean reloginPending;
        private Boolean reloginRequired;
        private AiAgentChannelStateDto state;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code config} property.
         *
         * @param config the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder config(AiAgentMatrixChannelConfig config) {
            this.config = JsonField.ofNullable(config);
            return this;
        }

        /**
         * A re-login was requested and the bot has not reconnected since.
         *
         * @param reloginPending the value
         * @return this builder
         */
        public Builder reloginPending(Boolean reloginPending) {
            this.reloginPending = reloginPending;
            return this;
        }

        /**
         * The bot's session ended after its first device and logging in again needs a request:
         * <code>POST …/channels/matrix/relogin</code>.
         *
         * @param reloginRequired the value
         * @return this builder
         */
        public Builder reloginRequired(Boolean reloginRequired) {
            this.reloginRequired = reloginRequired;
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(AiAgentChannelStateDto state) {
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
         * The {@code AiAgentMatrixChannelView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentMatrixChannelView build() {
            Utils.checkRequired(reloginPending, "relogin_pending");
            Utils.checkRequired(reloginRequired, "relogin_required");
            Utils.checkRequired(state, "state");
            return new AiAgentMatrixChannelView(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentMatrixChannelView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentMatrixChannelView fromJson(String json) {
        return Utils.parse(json, AiAgentMatrixChannelView.class);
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
