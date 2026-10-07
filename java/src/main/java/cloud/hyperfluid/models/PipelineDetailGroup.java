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
 * One section of a pipeline's configuration — its connections, or one step.
 *
 * <p>Grouped rather than flat because the flat form had to carry the structure in every label
 * ("Labelize · Api key"), repeating the step name down the panel and leaving the reader to spot
 * where one step ended and the next began.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PipelineDetailGroup {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("fields")
    private List<PipelineDetailField> fields;

    @JsonProperty("step_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> stepType = JsonField.missing();

    @JsonProperty("title")
    private String title;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PipelineDetailGroup() {}

    private PipelineDetailGroup(Builder builder) {
        this.description = builder.description;
        this.fields = Utils.copyList(builder.fields);
        this.stepType = builder.stepType;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PipelineDetailGroup}.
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
        builder.description = description;
        builder.fields = Utils.mutableList(fields);
        builder.stepType = stepType;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What the step does, where the spec says so.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code fields} property.
     *
     * @return the value, never null
     */
    public List<PipelineDetailField> fields() {
        return Utils.required(fields, "fields");
    }

    /**
     * The executor step type this section describes, e.g. <code>hyperfluid.builtins.labelize</code>
     * . Passed through rather than translated: naming and iconography for a step belong to the
     * console, which owns the graph vocabulary the reader has just seen above. Absent for the
     * connections section, and for a step whose spec omits its type.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> stepType() {
        return stepType.asOptional();
    }

    /**
     * The step's name, or the heading for the pipeline's connections.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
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
        PipelineDetailGroup that = (PipelineDetailGroup) o;
        return Objects.equals(description, that.description)
                && Objects.equals(fields, that.fields)
                && Objects.equals(stepType, that.stepType)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, fields, stepType, title, additionalProperties);
    }

    @Override
    public String toString() {
        return "PipelineDetailGroup{"
                + "description="
                + description
                + ", fields="
                + fields
                + ", stepType="
                + stepType
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PipelineDetailGroup}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private List<PipelineDetailField> fields;
        private JsonField<String> stepType = JsonField.missing();
        private String title;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What the step does, where the spec says so.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code fields} property.
         *
         * @param fields the value
         * @return this builder
         */
        public Builder fields(List<PipelineDetailField> fields) {
            this.fields = Utils.mutableList(fields);
            return this;
        }

        /**
         * Adds an item to {@code fields}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFieldsItem(PipelineDetailField item) {
            if (this.fields == null) {
                this.fields = new ArrayList<>();
            }
            this.fields.add(item);
            return this;
        }

        /**
         * The executor step type this section describes, e.g. <code>hyperfluid.builtins.labelize
         * </code>. Passed through rather than translated: naming and iconography for a step belong
         * to the console, which owns the graph vocabulary the reader has just seen above. Absent
         * for the connections section, and for a step whose spec omits its type.
         *
         * @param stepType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder stepType(String stepType) {
            this.stepType = JsonField.ofNullable(stepType);
            return this;
        }

        /**
         * The step's name, or the heading for the pipeline's connections.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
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
         * The {@code PipelineDetailGroup}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PipelineDetailGroup build() {
            Utils.checkRequired(fields, "fields");
            Utils.checkRequired(title, "title");
            return new PipelineDetailGroup(this);
        }
    }

    /**
     * Parse {@code json} as {@code PipelineDetailGroup}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PipelineDetailGroup fromJson(String json) {
        return Utils.parse(json, PipelineDetailGroup.class);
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
