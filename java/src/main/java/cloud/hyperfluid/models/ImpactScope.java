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
 * Where the access would reach.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ImpactScope {
    @JsonProperty("environment")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EnvironmentRef> environment = JsonField.missing();

    @JsonProperty("everywhere")
    private Boolean everywhere;

    @JsonProperty("scope_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> scopePath = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ImpactScope() {}

    private ImpactScope(Builder builder) {
        this.environment = builder.environment;
        this.everywhere = builder.everywhere;
        this.scopePath = builder.scopePath;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ImpactScope}.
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
        builder.environment = environment;
        builder.everywhere = everywhere;
        builder.scopePath = scopePath;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code environment} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EnvironmentRef> environment() {
        return environment.asOptional();
    }

    /**
     * The whole organization, environments created later included.
     *
     * @return the value, never null
     */
    public Boolean everywhere() {
        return Utils.required(everywhere, "everywhere");
    }

    /**
     * The {@code scope_path} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> scopePath() {
        return scopePath.asOptional();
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
        ImpactScope that = (ImpactScope) o;
        return Objects.equals(environment, that.environment)
                && Objects.equals(everywhere, that.everywhere)
                && Objects.equals(scopePath, that.scopePath)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(environment, everywhere, scopePath, additionalProperties);
    }

    @Override
    public String toString() {
        return "ImpactScope{"
                + "environment="
                + environment
                + ", everywhere="
                + everywhere
                + ", scopePath="
                + scopePath
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ImpactScope}. */
    public static final class Builder {
        private JsonField<EnvironmentRef> environment = JsonField.missing();
        private Boolean everywhere;
        private JsonField<String> scopePath = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code environment} property.
         *
         * @param environment the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder environment(EnvironmentRef environment) {
            this.environment = JsonField.ofNullable(environment);
            return this;
        }

        /**
         * The whole organization, environments created later included.
         *
         * @param everywhere the value
         * @return this builder
         */
        public Builder everywhere(Boolean everywhere) {
            this.everywhere = everywhere;
            return this;
        }

        /**
         * The {@code scope_path} property.
         *
         * @param scopePath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scopePath(String scopePath) {
            this.scopePath = JsonField.ofNullable(scopePath);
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
         * The {@code ImpactScope}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ImpactScope build() {
            Utils.checkRequired(everywhere, "everywhere");
            return new ImpactScope(this);
        }
    }

    /**
     * Parse {@code json} as {@code ImpactScope}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ImpactScope fromJson(String json) {
        return Utils.parse(json, ImpactScope.class);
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
