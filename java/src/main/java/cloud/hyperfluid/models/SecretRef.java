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
import java.util.UUID;

/**
 * A Passe-Partout secret, addressed the way the secret store addresses one: <code>
 * organizations/{organization_id}/{secret_id}</code>.
 *
 * <p>Deliberately not <code>hf_lib_domain_core::dev_workstations::crd::ScmSecretRef</code>, which
 * carries the same two fields for the agent's model key: that one is named for source-control
 * credentials, lives in the workstation module, and derives neither <code>PartialEq</code> nor
 * <code>ToSchema</code>, both of which this needs. Kept structurally identical so the two can be
 * merged if a neutral home appears.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SecretRef {
    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("secret_id")
    private UUID secretId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SecretRef() {}

    private SecretRef(Builder builder) {
        this.organizationId = builder.organizationId;
        this.secretId = builder.secretId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SecretRef}.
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
        builder.organizationId = organizationId;
        builder.secretId = secretId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code secret_id} property.
     *
     * @return the value, never null
     */
    public UUID secretId() {
        return Utils.required(secretId, "secret_id");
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
        SecretRef that = (SecretRef) o;
        return Objects.equals(organizationId, that.organizationId)
                && Objects.equals(secretId, that.secretId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(organizationId, secretId, additionalProperties);
    }

    @Override
    public String toString() {
        return "SecretRef{"
                + "organizationId="
                + organizationId
                + ", secretId="
                + secretId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SecretRef}. */
    public static final class Builder {
        private UUID organizationId;
        private UUID secretId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The {@code secret_id} property.
         *
         * @param secretId the value
         * @return this builder
         */
        public Builder secretId(UUID secretId) {
            this.secretId = secretId;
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
         * The {@code SecretRef}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SecretRef build() {
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(secretId, "secret_id");
            return new SecretRef(this);
        }
    }

    /**
     * Parse {@code json} as {@code SecretRef}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SecretRef fromJson(String json) {
        return Utils.parse(json, SecretRef.class);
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
