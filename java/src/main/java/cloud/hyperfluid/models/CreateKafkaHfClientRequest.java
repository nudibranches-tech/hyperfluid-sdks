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
public final class CreateKafkaHfClientRequest {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("quotas")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<KafkaClientQuotasDto> quotas = JsonField.missing();

    @JsonProperty("registry_access")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<KafkaRegistryAccessDto> registryAccess = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateKafkaHfClientRequest() {}

    private CreateKafkaHfClientRequest(Builder builder) {
        this.description = builder.description;
        this.name = builder.name;
        this.quotas = builder.quotas;
        this.registryAccess = builder.registryAccess;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateKafkaHfClientRequest}.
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
        builder.name = name;
        builder.quotas = quotas;
        builder.registryAccess = registryAccess;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * A DNS label of at most 40 characters that does not start with <code>hf-</code>.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code quotas} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<KafkaClientQuotasDto> quotas() {
        return quotas.asOptional();
    }

    /**
     * The {@code registry_access} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<KafkaRegistryAccessDto> registryAccess() {
        return registryAccess.asOptional();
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
        CreateKafkaHfClientRequest that = (CreateKafkaHfClientRequest) o;
        return Objects.equals(description, that.description)
                && Objects.equals(name, that.name)
                && Objects.equals(quotas, that.quotas)
                && Objects.equals(registryAccess, that.registryAccess)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, name, quotas, registryAccess, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateKafkaHfClientRequest{"
                + "description="
                + description
                + ", name="
                + name
                + ", quotas="
                + quotas
                + ", registryAccess="
                + registryAccess
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateKafkaHfClientRequest}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private String name;
        private JsonField<KafkaClientQuotasDto> quotas = JsonField.missing();
        private JsonField<KafkaRegistryAccessDto> registryAccess = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * A DNS label of at most 40 characters that does not start with <code>hf-</code>.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code quotas} property.
         *
         * @param quotas the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder quotas(KafkaClientQuotasDto quotas) {
            this.quotas = JsonField.ofNullable(quotas);
            return this;
        }

        /**
         * The {@code registry_access} property.
         *
         * @param registryAccess the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder registryAccess(KafkaRegistryAccessDto registryAccess) {
            this.registryAccess = JsonField.ofNullable(registryAccess);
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
         * The {@code CreateKafkaHfClientRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateKafkaHfClientRequest build() {
            Utils.checkRequired(name, "name");
            return new CreateKafkaHfClientRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateKafkaHfClientRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateKafkaHfClientRequest fromJson(String json) {
        return Utils.parse(json, CreateKafkaHfClientRequest.class);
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
