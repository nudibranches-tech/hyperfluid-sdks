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
 * One resolved row of an object type's backing table, keyed by property <code>api_name</code> (not
 * physical column) so the shape matches the semantic model.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ObjectInstance {
    @JsonProperty("primary_key")
    private Object primaryKey;

    @JsonProperty("properties")
    private Object properties;

    @JsonProperty("title")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> title = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ObjectInstance() {}

    private ObjectInstance(Builder builder) {
        this.primaryKey = builder.primaryKey;
        this.properties = builder.properties;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ObjectInstance}.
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
        builder.primaryKey = primaryKey;
        builder.properties = properties;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Value of the primary-key column for this row — the handle used to fetch this instance or
     * traverse a link from it.
     *
     * @return the value, never null
     */
    public Object primaryKey() {
        return Utils.required(primaryKey, "primary_key");
    }

    /**
     * <code>property api_name -&gt; value</code> for every source-column-mapped property.
     *
     * @return the value, never null
     */
    public Object properties() {
        return Utils.required(properties, "properties");
    }

    /**
     * The <code>is_title</code> property's value when the object type designates one — a human
     * label for the instance (e.g. a patient's name).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> title() {
        return title.asOptional();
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
        ObjectInstance that = (ObjectInstance) o;
        return Objects.equals(primaryKey, that.primaryKey)
                && Objects.equals(properties, that.properties)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(primaryKey, properties, title, additionalProperties);
    }

    @Override
    public String toString() {
        return "ObjectInstance{"
                + "primaryKey="
                + primaryKey
                + ", properties="
                + properties
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ObjectInstance}. */
    public static final class Builder {
        private Object primaryKey;
        private Object properties;
        private JsonField<String> title = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Value of the primary-key column for this row — the handle used to fetch this instance or
         * traverse a link from it.
         *
         * @param primaryKey the value
         * @return this builder
         */
        public Builder primaryKey(Object primaryKey) {
            this.primaryKey = primaryKey;
            return this;
        }

        /**
         * <code>property api_name -&gt; value</code> for every source-column-mapped property.
         *
         * @param properties the value
         * @return this builder
         */
        public Builder properties(Object properties) {
            this.properties = properties;
            return this;
        }

        /**
         * The <code>is_title</code> property's value when the object type designates one — a human
         * label for the instance (e.g. a patient's name).
         *
         * @param title the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder title(String title) {
            this.title = JsonField.ofNullable(title);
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
         * The {@code ObjectInstance}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ObjectInstance build() {
            Utils.checkRequired(primaryKey, "primary_key");
            Utils.checkRequired(properties, "properties");
            return new ObjectInstance(this);
        }
    }

    /**
     * Parse {@code json} as {@code ObjectInstance}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ObjectInstance fromJson(String json) {
        return Utils.parse(json, ObjectInstance.class);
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
