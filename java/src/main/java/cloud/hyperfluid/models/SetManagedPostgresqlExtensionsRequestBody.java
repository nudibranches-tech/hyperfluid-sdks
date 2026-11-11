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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SetManagedPostgresqlExtensionsRequestBody {
    @JsonProperty("extensions")
    private List<ExtensionRequestItem> extensions;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SetManagedPostgresqlExtensionsRequestBody() {}

    private SetManagedPostgresqlExtensionsRequestBody(Builder builder) {
        this.extensions = Utils.copyList(builder.extensions);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SetManagedPostgresqlExtensionsRequestBody}.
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
        builder.extensions = Utils.mutableList(extensions);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The complete declared list. An installed extension left out of it stays installed and is
     * reported <code>unmanaged</code>; dropping is <code>ensure: absent</code>.
     *
     * @return the value, never null
     */
    public List<ExtensionRequestItem> extensions() {
        return Utils.required(extensions, "extensions");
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
        SetManagedPostgresqlExtensionsRequestBody that =
                (SetManagedPostgresqlExtensionsRequestBody) o;
        return Objects.equals(extensions, that.extensions)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(extensions, additionalProperties);
    }

    @Override
    public String toString() {
        return "SetManagedPostgresqlExtensionsRequestBody{"
                + "extensions="
                + extensions
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SetManagedPostgresqlExtensionsRequestBody}. */
    public static final class Builder {
        private List<ExtensionRequestItem> extensions;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The complete declared list. An installed extension left out of it stays installed and is
         * reported <code>unmanaged</code>; dropping is <code>ensure: absent</code>.
         *
         * @param extensions the value
         * @return this builder
         */
        public Builder extensions(List<ExtensionRequestItem> extensions) {
            this.extensions = Utils.mutableList(extensions);
            return this;
        }

        /**
         * Adds an item to {@code extensions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExtensionsItem(ExtensionRequestItem item) {
            if (this.extensions == null) {
                this.extensions = new ArrayList<>();
            }
            this.extensions.add(item);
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
         * The {@code SetManagedPostgresqlExtensionsRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SetManagedPostgresqlExtensionsRequestBody build() {
            Utils.checkRequired(extensions, "extensions");
            return new SetManagedPostgresqlExtensionsRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code SetManagedPostgresqlExtensionsRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SetManagedPostgresqlExtensionsRequestBody fromJson(String json) {
        return Utils.parse(json, SetManagedPostgresqlExtensionsRequestBody.class);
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
