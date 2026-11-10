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
 * Decision models the agent consults (decision-models.md section 6.2). <code>routing</code> is
 * accepted on a routing agent only, <code>grounding</code> on an agent that can retrieve content (
 * <code>search</code> or <code>query</code>). A threshold left out is the runtime's constant
 * (routing 0.80, grounding 0.50) and is never filled in here.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentDecisionsDto {
    @JsonProperty("grounding")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AgentDecisionUseDto> grounding = JsonField.missing();

    @JsonProperty("routing")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AgentDecisionUseDto> routing = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentDecisionsDto() {}

    private AiAgentDecisionsDto(Builder builder) {
        this.grounding = builder.grounding;
        this.routing = builder.routing;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentDecisionsDto}.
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
        builder.grounding = grounding;
        builder.routing = routing;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code grounding} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AgentDecisionUseDto> grounding() {
        return grounding.asOptional();
    }

    /**
     * The {@code routing} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AgentDecisionUseDto> routing() {
        return routing.asOptional();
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
        AiAgentDecisionsDto that = (AiAgentDecisionsDto) o;
        return Objects.equals(grounding, that.grounding)
                && Objects.equals(routing, that.routing)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(grounding, routing, additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentDecisionsDto{"
                + "grounding="
                + grounding
                + ", routing="
                + routing
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentDecisionsDto}. */
    public static final class Builder {
        private JsonField<AgentDecisionUseDto> grounding = JsonField.missing();
        private JsonField<AgentDecisionUseDto> routing = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code grounding} property.
         *
         * @param grounding the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder grounding(AgentDecisionUseDto grounding) {
            this.grounding = JsonField.ofNullable(grounding);
            return this;
        }

        /**
         * The {@code routing} property.
         *
         * @param routing the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder routing(AgentDecisionUseDto routing) {
            this.routing = JsonField.ofNullable(routing);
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
         * The {@code AiAgentDecisionsDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentDecisionsDto build() {
            return new AiAgentDecisionsDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentDecisionsDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentDecisionsDto fromJson(String json) {
        return Utils.parse(json, AiAgentDecisionsDto.class);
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
