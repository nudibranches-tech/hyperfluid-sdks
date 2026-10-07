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
 * One node of the resource hierarchy: a family and the family it nests under.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ResourceFamily {
    @JsonProperty("family")
    private String family;

    @JsonProperty("parent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> parent = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ResourceFamily() {}

    private ResourceFamily(Builder builder) {
        this.family = builder.family;
        this.parent = builder.parent;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ResourceFamily}.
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
        builder.family = family;
        builder.parent = parent;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Family key, e.g. <code>secret</code>, <code>data_dock</code>, <code>bucket</code>.
     *
     * @return the value, never null
     */
    public String family() {
        return Utils.required(family, "family");
    }

    /**
     * The family this one nests under (ancestor grants cascade down), or <code>null</code> for a
     * root / org-scoped family.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> parent() {
        return parent.asOptional();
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
        ResourceFamily that = (ResourceFamily) o;
        return Objects.equals(family, that.family)
                && Objects.equals(parent, that.parent)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(family, parent, additionalProperties);
    }

    @Override
    public String toString() {
        return "ResourceFamily{"
                + "family="
                + family
                + ", parent="
                + parent
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ResourceFamily}. */
    public static final class Builder {
        private String family;
        private JsonField<String> parent = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Family key, e.g. <code>secret</code>, <code>data_dock</code>, <code>bucket</code>.
         *
         * @param family the value
         * @return this builder
         */
        public Builder family(String family) {
            this.family = family;
            return this;
        }

        /**
         * The family this one nests under (ancestor grants cascade down), or <code>null</code> for
         * a root / org-scoped family.
         *
         * @param parent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder parent(String parent) {
            this.parent = JsonField.ofNullable(parent);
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
         * The {@code ResourceFamily}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ResourceFamily build() {
            Utils.checkRequired(family, "family");
            return new ResourceFamily(this);
        }
    }

    /**
     * Parse {@code json} as {@code ResourceFamily}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ResourceFamily fromJson(String json) {
        return Utils.parse(json, ResourceFamily.class);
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
