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
import java.util.Optional;

/**
 * One declared parameter of an [<code>ActionType</code>] — a named input mapped to a backing column
 * *through* a property of the target object type (<code>property_api_name</code>), never a raw
 * column. At execution the property resolves to its <code>source_column</code> + <code>data_type
 * </code>, and the caller-supplied value is rendered to a typed SQL literal — the only way a value
 * enters DML.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ActionParameter {
    @JsonProperty("api_name")
    private String apiName;

    @JsonProperty("data_type")
    private String dataType;

    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("property_api_name")
    private String propertyApiName;

    @JsonProperty("required")
    private Boolean required;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ActionParameter() {}

    private ActionParameter(Builder builder) {
        this.apiName = builder.apiName;
        this.dataType = builder.dataType;
        this.displayName = builder.displayName;
        this.propertyApiName = builder.propertyApiName;
        this.required = builder.required;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ActionParameter}.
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
        builder.apiName = apiName;
        builder.dataType = dataType;
        builder.displayName = displayName;
        builder.propertyApiName = propertyApiName;
        builder.required = required;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Machine name the caller uses as the key in <code>ExecuteActionRequest.parameters</code>.
     *
     * @return the value, never null
     */
    public String apiName() {
        return Utils.required(apiName, "api_name");
    }

    /**
     * Semantic type driving literal rendering (string/integer/double/...), re-derived from the
     * resolved property at execution time; carried here so the definition is self-describing.
     *
     * @return the value, never null
     */
    public String dataType() {
        return Utils.required(dataType, "data_type");
    }

    /**
     * The {@code display_name} property.
     *
     * @return the value, never null
     */
    public String displayName() {
        return Utils.required(displayName, "display_name");
    }

    /**
     * The target object type's property this parameter writes — resolved to a physical <code>
     * source_column</code> at execution time.
     *
     * @return the value, never null
     */
    public String propertyApiName() {
        return Utils.required(propertyApiName, "property_api_name");
    }

    /**
     * The {@code required} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> required() {
        return Optional.ofNullable(required);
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
        ActionParameter that = (ActionParameter) o;
        return Objects.equals(apiName, that.apiName)
                && Objects.equals(dataType, that.dataType)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(propertyApiName, that.propertyApiName)
                && Objects.equals(required, that.required)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                apiName, dataType, displayName, propertyApiName, required, additionalProperties);
    }

    @Override
    public String toString() {
        return "ActionParameter{"
                + "apiName="
                + apiName
                + ", dataType="
                + dataType
                + ", displayName="
                + displayName
                + ", propertyApiName="
                + propertyApiName
                + ", required="
                + required
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ActionParameter}. */
    public static final class Builder {
        private String apiName;
        private String dataType;
        private String displayName;
        private String propertyApiName;
        private Boolean required;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Machine name the caller uses as the key in <code>ExecuteActionRequest.parameters</code>.
         *
         * @param apiName the value
         * @return this builder
         */
        public Builder apiName(String apiName) {
            this.apiName = apiName;
            return this;
        }

        /**
         * Semantic type driving literal rendering (string/integer/double/...), re-derived from the
         * resolved property at execution time; carried here so the definition is self-describing.
         *
         * @param dataType the value
         * @return this builder
         */
        public Builder dataType(String dataType) {
            this.dataType = dataType;
            return this;
        }

        /**
         * The {@code display_name} property.
         *
         * @param displayName the value
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * The target object type's property this parameter writes — resolved to a physical <code>
         * source_column</code> at execution time.
         *
         * @param propertyApiName the value
         * @return this builder
         */
        public Builder propertyApiName(String propertyApiName) {
            this.propertyApiName = propertyApiName;
            return this;
        }

        /**
         * The {@code required} property.
         *
         * @param required the value
         * @return this builder
         */
        public Builder required(Boolean required) {
            this.required = required;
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
         * The {@code ActionParameter}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ActionParameter build() {
            Utils.checkRequired(apiName, "api_name");
            Utils.checkRequired(dataType, "data_type");
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(propertyApiName, "property_api_name");
            return new ActionParameter(this);
        }
    }

    /**
     * Parse {@code json} as {@code ActionParameter}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ActionParameter fromJson(String json) {
        return Utils.parse(json, ActionParameter.class);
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
