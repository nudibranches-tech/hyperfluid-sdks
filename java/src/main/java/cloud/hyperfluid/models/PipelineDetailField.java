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
 * A single labeled field shown on a connector detail page. Sensitive fields are masked in the UI;
 * copyable fields show a copy button.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PipelineDetailField {
    @JsonProperty("copyable")
    private Boolean copyable;

    @JsonProperty("label")
    private String label;

    @JsonProperty("reference")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PipelineFieldReference> reference = JsonField.missing();

    @JsonProperty("sensitive")
    private Boolean sensitive;

    @JsonProperty("value")
    private String value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PipelineDetailField() {}

    private PipelineDetailField(Builder builder) {
        this.copyable = builder.copyable;
        this.label = builder.label;
        this.reference = builder.reference;
        this.sensitive = builder.sensitive;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PipelineDetailField}.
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
        builder.copyable = copyable;
        builder.label = label;
        builder.reference = reference;
        builder.sensitive = sensitive;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code copyable} property.
     *
     * @return the value, never null
     */
    public Boolean copyable() {
        return Utils.required(copyable, "copyable");
    }

    /**
     * The {@code label} property.
     *
     * @return the value, never null
     */
    public String label() {
        return Utils.required(label, "label");
    }

    /**
     * The {@code reference} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PipelineFieldReference> reference() {
        return reference.asOptional();
    }

    /**
     * The {@code sensitive} property.
     *
     * @return the value, never null
     */
    public Boolean sensitive() {
        return Utils.required(sensitive, "sensitive");
    }

    /**
     * The {@code value} property.
     *
     * @return the value, never null
     */
    public String value() {
        return Utils.required(value, "value");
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
        PipelineDetailField that = (PipelineDetailField) o;
        return Objects.equals(copyable, that.copyable)
                && Objects.equals(label, that.label)
                && Objects.equals(reference, that.reference)
                && Objects.equals(sensitive, that.sensitive)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(copyable, label, reference, sensitive, value, additionalProperties);
    }

    @Override
    public String toString() {
        return "PipelineDetailField{"
                + "copyable="
                + copyable
                + ", label="
                + label
                + ", reference="
                + reference
                + ", sensitive="
                + sensitive
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PipelineDetailField}. */
    public static final class Builder {
        private Boolean copyable;
        private String label;
        private JsonField<PipelineFieldReference> reference = JsonField.missing();
        private Boolean sensitive;
        private String value;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code copyable} property.
         *
         * @param copyable the value
         * @return this builder
         */
        public Builder copyable(Boolean copyable) {
            this.copyable = copyable;
            return this;
        }

        /**
         * The {@code label} property.
         *
         * @param label the value
         * @return this builder
         */
        public Builder label(String label) {
            this.label = label;
            return this;
        }

        /**
         * The {@code reference} property.
         *
         * @param reference the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reference(PipelineFieldReference reference) {
            this.reference = JsonField.ofNullable(reference);
            return this;
        }

        /**
         * The {@code sensitive} property.
         *
         * @param sensitive the value
         * @return this builder
         */
        public Builder sensitive(Boolean sensitive) {
            this.sensitive = sensitive;
            return this;
        }

        /**
         * The {@code value} property.
         *
         * @param value the value
         * @return this builder
         */
        public Builder value(String value) {
            this.value = value;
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
         * The {@code PipelineDetailField}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PipelineDetailField build() {
            Utils.checkRequired(copyable, "copyable");
            Utils.checkRequired(label, "label");
            Utils.checkRequired(sensitive, "sensitive");
            Utils.checkRequired(value, "value");
            return new PipelineDetailField(this);
        }
    }

    /**
     * Parse {@code json} as {@code PipelineDetailField}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PipelineDetailField fromJson(String json) {
        return Utils.parse(json, PipelineDetailField.class);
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
