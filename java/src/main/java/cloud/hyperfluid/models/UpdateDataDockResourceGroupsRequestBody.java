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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateDataDockResourceGroupsRequestBody {
    @JsonProperty("resource_groups")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TrinoResourceGroups> resourceGroups = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateDataDockResourceGroupsRequestBody() {}

    private UpdateDataDockResourceGroupsRequestBody(Builder builder) {
        this.resourceGroups = builder.resourceGroups;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateDataDockResourceGroupsRequestBody}.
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
        builder.resourceGroups = resourceGroups;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code resource_groups} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TrinoResourceGroups> resourceGroups() {
        return resourceGroups.asOptional();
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
        UpdateDataDockResourceGroupsRequestBody that = (UpdateDataDockResourceGroupsRequestBody) o;
        return Objects.equals(resourceGroups, that.resourceGroups)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(resourceGroups, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateDataDockResourceGroupsRequestBody{"
                + "resourceGroups="
                + resourceGroups
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateDataDockResourceGroupsRequestBody}. */
    public static final class Builder {
        private JsonField<TrinoResourceGroups> resourceGroups = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code resource_groups} property.
         *
         * @param resourceGroups the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceGroups(TrinoResourceGroups resourceGroups) {
            this.resourceGroups = JsonField.ofNullable(resourceGroups);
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
         * The {@code UpdateDataDockResourceGroupsRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateDataDockResourceGroupsRequestBody build() {
            return new UpdateDataDockResourceGroupsRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateDataDockResourceGroupsRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateDataDockResourceGroupsRequestBody fromJson(String json) {
        return Utils.parse(json, UpdateDataDockResourceGroupsRequestBody.class);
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
