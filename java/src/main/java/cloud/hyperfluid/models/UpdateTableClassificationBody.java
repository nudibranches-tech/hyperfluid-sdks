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
 * Request to update a table classification.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateTableClassificationBody {
    @JsonProperty("compliance_tags")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> complianceTags = JsonField.missing();

    @JsonProperty("sensitivity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SensitivityLevel> sensitivity = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateTableClassificationBody() {}

    private UpdateTableClassificationBody(Builder builder) {
        this.complianceTags = builder.complianceTags.map(Utils::copyList);
        this.sensitivity = builder.sensitivity;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateTableClassificationBody}.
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
        builder.complianceTags = complianceTags.map(Utils::mutableList);
        builder.sensitivity = sensitivity;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code compliance_tags} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> complianceTags() {
        return complianceTags.asOptional();
    }

    /**
     * The {@code sensitivity} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SensitivityLevel> sensitivity() {
        return sensitivity.asOptional();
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
        UpdateTableClassificationBody that = (UpdateTableClassificationBody) o;
        return Objects.equals(complianceTags, that.complianceTags)
                && Objects.equals(sensitivity, that.sensitivity)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(complianceTags, sensitivity, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateTableClassificationBody{"
                + "complianceTags="
                + complianceTags
                + ", sensitivity="
                + sensitivity
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateTableClassificationBody}. */
    public static final class Builder {
        private JsonField<List<String>> complianceTags = JsonField.missing();
        private JsonField<SensitivityLevel> sensitivity = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code compliance_tags} property.
         *
         * @param complianceTags the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder complianceTags(List<String> complianceTags) {
            this.complianceTags = JsonField.ofNullable(Utils.mutableList(complianceTags));
            return this;
        }

        /**
         * Adds an item to {@code compliance_tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addComplianceTagsItem(String item) {
            List<String> items = this.complianceTags.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.complianceTags = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code sensitivity} property.
         *
         * @param sensitivity the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sensitivity(SensitivityLevel sensitivity) {
            this.sensitivity = JsonField.ofNullable(sensitivity);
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
         * The {@code UpdateTableClassificationBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateTableClassificationBody build() {
            return new UpdateTableClassificationBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateTableClassificationBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateTableClassificationBody fromJson(String json) {
        return Utils.parse(json, UpdateTableClassificationBody.class);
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
