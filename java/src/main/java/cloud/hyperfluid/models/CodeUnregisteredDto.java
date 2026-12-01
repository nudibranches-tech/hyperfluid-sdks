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

/**
 * A session of the caller's without a console id: still waiting for the operator to register it, or
 * refused (an owner it does not resolve, a CR outside its environment's namespace…). It is
 * addressed by its CR name under <code>/sessions/by-name/{name}</code>, for deletion and, once
 * refused, retry only.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeUnregisteredDto {
    @JsonProperty("conditions")
    private List<CodeSessionConditionDto> conditions;

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("recent")
    private Boolean recent;

    @JsonProperty("retry_pending")
    private Boolean retryPending;

    @JsonProperty("state")
    private CodeUnregisteredState state;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeUnregisteredDto() {}

    private CodeUnregisteredDto(Builder builder) {
        this.conditions = Utils.copyList(builder.conditions);
        this.message = builder.message;
        this.recent = builder.recent;
        this.retryPending = builder.retryPending;
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeUnregisteredDto}.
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
        builder.conditions = Utils.mutableList(conditions);
        builder.message = message;
        builder.recent = recent;
        builder.retryPending = retryPending;
        builder.state = state;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code conditions} property.
     *
     * @return the value, never null
     */
    public List<CodeSessionConditionDto> conditions() {
        return Utils.required(conditions, "conditions");
    }

    /**
     * What the operator reported, when it wrote something.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * Its last activity is under two minutes old (the server's clock): a pending one is worth
     * polling for.
     *
     * @return the value, never null
     */
    public Boolean recent() {
        return Utils.required(recent, "recent");
    }

    /**
     * A retry was requested and the operator has not acted on it yet (for at most two minutes).
     *
     * @return the value, never null
     */
    public Boolean retryPending() {
        return Utils.required(retryPending, "retry_pending");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public CodeUnregisteredState state() {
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
        CodeUnregisteredDto that = (CodeUnregisteredDto) o;
        return Objects.equals(conditions, that.conditions)
                && Objects.equals(message, that.message)
                && Objects.equals(recent, that.recent)
                && Objects.equals(retryPending, that.retryPending)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(conditions, message, recent, retryPending, state, additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeUnregisteredDto{"
                + "conditions="
                + conditions
                + ", message="
                + message
                + ", recent="
                + recent
                + ", retryPending="
                + retryPending
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeUnregisteredDto}. */
    public static final class Builder {
        private List<CodeSessionConditionDto> conditions;
        private JsonField<String> message = JsonField.missing();
        private Boolean recent;
        private Boolean retryPending;
        private CodeUnregisteredState state;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code conditions} property.
         *
         * @param conditions the value
         * @return this builder
         */
        public Builder conditions(List<CodeSessionConditionDto> conditions) {
            this.conditions = Utils.mutableList(conditions);
            return this;
        }

        /**
         * Adds an item to {@code conditions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addConditionsItem(CodeSessionConditionDto item) {
            if (this.conditions == null) {
                this.conditions = new ArrayList<>();
            }
            this.conditions.add(item);
            return this;
        }

        /**
         * What the operator reported, when it wrote something.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * Its last activity is under two minutes old (the server's clock): a pending one is worth
         * polling for.
         *
         * @param recent the value
         * @return this builder
         */
        public Builder recent(Boolean recent) {
            this.recent = recent;
            return this;
        }

        /**
         * A retry was requested and the operator has not acted on it yet (for at most two minutes).
         *
         * @param retryPending the value
         * @return this builder
         */
        public Builder retryPending(Boolean retryPending) {
            this.retryPending = retryPending;
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(CodeUnregisteredState state) {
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
         * The {@code CodeUnregisteredDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeUnregisteredDto build() {
            Utils.checkRequired(conditions, "conditions");
            Utils.checkRequired(recent, "recent");
            Utils.checkRequired(retryPending, "retry_pending");
            Utils.checkRequired(state, "state");
            return new CodeUnregisteredDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeUnregisteredDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeUnregisteredDto fromJson(String json) {
        return Utils.parse(json, CodeUnregisteredDto.class);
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
