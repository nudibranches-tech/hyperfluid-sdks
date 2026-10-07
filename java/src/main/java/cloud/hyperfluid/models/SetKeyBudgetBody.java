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
import java.util.UUID;

/**
 * Set one ceiling on one API key.
 *
 * <p>Organization-wide ceilings are deliberately NOT settable here: they bound the platform's
 * exposure and are the cockpit's to set. An org admin allocates inside what was sold.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SetKeyBudgetBody {
    @JsonProperty("api_key_id")
    private UUID apiKeyId;

    @JsonProperty("credits")
    private Long credits;

    @JsonProperty("window")
    private SpendWindow window;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SetKeyBudgetBody() {}

    private SetKeyBudgetBody(Builder builder) {
        this.apiKeyId = builder.apiKeyId;
        this.credits = builder.credits;
        this.window = builder.window;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SetKeyBudgetBody}.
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
        builder.apiKeyId = apiKeyId;
        builder.credits = credits;
        builder.window = window;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code api_key_id} property.
     *
     * @return the value, never null
     */
    public UUID apiKeyId() {
        return Utils.required(apiKeyId, "api_key_id");
    }

    /**
     * Whole credits, as a human types them.
     *
     * @return the value, never null
     */
    public Long credits() {
        return Utils.required(credits, "credits");
    }

    /**
     * The {@code window} property.
     *
     * @return the value, never null
     */
    public SpendWindow window() {
        return Utils.required(window, "window");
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
        SetKeyBudgetBody that = (SetKeyBudgetBody) o;
        return Objects.equals(apiKeyId, that.apiKeyId)
                && Objects.equals(credits, that.credits)
                && Objects.equals(window, that.window)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(apiKeyId, credits, window, additionalProperties);
    }

    @Override
    public String toString() {
        return "SetKeyBudgetBody{"
                + "apiKeyId="
                + apiKeyId
                + ", credits="
                + credits
                + ", window="
                + window
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SetKeyBudgetBody}. */
    public static final class Builder {
        private UUID apiKeyId;
        private Long credits;
        private SpendWindow window;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code api_key_id} property.
         *
         * @param apiKeyId the value
         * @return this builder
         */
        public Builder apiKeyId(UUID apiKeyId) {
            this.apiKeyId = apiKeyId;
            return this;
        }

        /**
         * Whole credits, as a human types them.
         *
         * @param credits the value
         * @return this builder
         */
        public Builder credits(Long credits) {
            this.credits = credits;
            return this;
        }

        /**
         * The {@code window} property.
         *
         * @param window the value
         * @return this builder
         */
        public Builder window(SpendWindow window) {
            this.window = window;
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
         * The {@code SetKeyBudgetBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SetKeyBudgetBody build() {
            Utils.checkRequired(apiKeyId, "api_key_id");
            Utils.checkRequired(credits, "credits");
            Utils.checkRequired(window, "window");
            return new SetKeyBudgetBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code SetKeyBudgetBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SetKeyBudgetBody fromJson(String json) {
        return Utils.parse(json, SetKeyBudgetBody.class);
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
