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
 * Request to update a contextual restriction.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateContextualRestrictionBody {
    @JsonProperty("data_selector")
    private Object dataSelector;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("enabled")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> enabled = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("priority")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> priority = JsonField.missing();

    @JsonProperty("user_requirement")
    private Object userRequirement;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateContextualRestrictionBody() {}

    private UpdateContextualRestrictionBody(Builder builder) {
        this.dataSelector = builder.dataSelector;
        this.description = builder.description;
        this.enabled = builder.enabled;
        this.name = builder.name;
        this.priority = builder.priority;
        this.userRequirement = builder.userRequirement;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateContextualRestrictionBody}.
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
        builder.dataSelector = dataSelector;
        builder.description = description;
        builder.enabled = enabled;
        builder.name = name;
        builder.priority = priority;
        builder.userRequirement = userRequirement;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code data_selector} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> dataSelector() {
        return Optional.ofNullable(dataSelector);
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code enabled} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> enabled() {
        return enabled.asOptional();
    }

    /**
     * The {@code name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * The {@code priority} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> priority() {
        return priority.asOptional();
    }

    /**
     * The {@code user_requirement} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> userRequirement() {
        return Optional.ofNullable(userRequirement);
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
        UpdateContextualRestrictionBody that = (UpdateContextualRestrictionBody) o;
        return Objects.equals(dataSelector, that.dataSelector)
                && Objects.equals(description, that.description)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(name, that.name)
                && Objects.equals(priority, that.priority)
                && Objects.equals(userRequirement, that.userRequirement)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                dataSelector,
                description,
                enabled,
                name,
                priority,
                userRequirement,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateContextualRestrictionBody{"
                + "dataSelector="
                + dataSelector
                + ", description="
                + description
                + ", enabled="
                + enabled
                + ", name="
                + name
                + ", priority="
                + priority
                + ", userRequirement="
                + userRequirement
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateContextualRestrictionBody}. */
    public static final class Builder {
        private Object dataSelector;
        private JsonField<String> description = JsonField.missing();
        private JsonField<Boolean> enabled = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private JsonField<Integer> priority = JsonField.missing();
        private Object userRequirement;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code data_selector} property.
         *
         * @param dataSelector the value
         * @return this builder
         */
        public Builder dataSelector(Object dataSelector) {
            this.dataSelector = dataSelector;
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code enabled} property.
         *
         * @param enabled the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = JsonField.ofNullable(enabled);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * The {@code priority} property.
         *
         * @param priority the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder priority(Integer priority) {
            this.priority = JsonField.ofNullable(priority);
            return this;
        }

        /**
         * The {@code user_requirement} property.
         *
         * @param userRequirement the value
         * @return this builder
         */
        public Builder userRequirement(Object userRequirement) {
            this.userRequirement = userRequirement;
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
         * The {@code UpdateContextualRestrictionBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateContextualRestrictionBody build() {
            return new UpdateContextualRestrictionBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateContextualRestrictionBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateContextualRestrictionBody fromJson(String json) {
        return Utils.parse(json, UpdateContextualRestrictionBody.class);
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
