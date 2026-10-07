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
 * Patch a harbor registry. Absent fields are untouched; an empty string clears a nullable one.
 * <code>name</code> is absent by design — it is immutable.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateSkillRegistryRequest {
    @JsonProperty("auto_attach")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> autoAttach = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("root_doc")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> rootDoc = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateSkillRegistryRequest() {}

    private UpdateSkillRegistryRequest(Builder builder) {
        this.autoAttach = builder.autoAttach;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.rootDoc = builder.rootDoc;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateSkillRegistryRequest}.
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
        builder.autoAttach = autoAttach;
        builder.description = description;
        builder.displayName = displayName;
        builder.rootDoc = rootDoc;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code auto_attach} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> autoAttach() {
        return autoAttach.asOptional();
    }

    /**
     * Empty string clears it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * Empty string clears it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> displayName() {
        return displayName.asOptional();
    }

    /**
     * Empty string clears it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> rootDoc() {
        return rootDoc.asOptional();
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
        UpdateSkillRegistryRequest that = (UpdateSkillRegistryRequest) o;
        return Objects.equals(autoAttach, that.autoAttach)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(rootDoc, that.rootDoc)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(autoAttach, description, displayName, rootDoc, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateSkillRegistryRequest{"
                + "autoAttach="
                + autoAttach
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", rootDoc="
                + rootDoc
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateSkillRegistryRequest}. */
    public static final class Builder {
        private JsonField<Boolean> autoAttach = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> displayName = JsonField.missing();
        private JsonField<String> rootDoc = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code auto_attach} property.
         *
         * @param autoAttach the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder autoAttach(Boolean autoAttach) {
            this.autoAttach = JsonField.ofNullable(autoAttach);
            return this;
        }

        /**
         * Empty string clears it.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * Empty string clears it.
         *
         * @param displayName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = JsonField.ofNullable(displayName);
            return this;
        }

        /**
         * Empty string clears it.
         *
         * @param rootDoc the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rootDoc(String rootDoc) {
            this.rootDoc = JsonField.ofNullable(rootDoc);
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
         * The {@code UpdateSkillRegistryRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateSkillRegistryRequest build() {
            return new UpdateSkillRegistryRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateSkillRegistryRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateSkillRegistryRequest fromJson(String json) {
        return Utils.parse(json, UpdateSkillRegistryRequest.class);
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
