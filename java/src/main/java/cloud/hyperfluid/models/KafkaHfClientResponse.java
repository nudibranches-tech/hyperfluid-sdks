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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KafkaHfClientResponse {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("kafka_service_id")
    private UUID kafkaServiceId;

    @JsonProperty("keycloak_client_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> keycloakClientId = JsonField.missing();

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("phase")
    private KafkaHfPhase phase;

    @JsonProperty("principal")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> principal = JsonField.missing();

    @JsonProperty("quotas")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<KafkaClientQuotasDto> quotas = JsonField.missing();

    @JsonProperty("registry_access")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<KafkaRegistryAccessDto> registryAccess = JsonField.missing();

    @JsonProperty("role")
    private KafkaClientRoleDto role;

    @JsonProperty("secret_revealable")
    private Boolean secretRevealable;

    @JsonProperty("secret_version")
    private Integer secretVersion;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaHfClientResponse() {}

    private KafkaHfClientResponse(Builder builder) {
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.id = builder.id;
        this.kafkaServiceId = builder.kafkaServiceId;
        this.keycloakClientId = builder.keycloakClientId;
        this.message = builder.message;
        this.name = builder.name;
        this.phase = builder.phase;
        this.principal = builder.principal;
        this.quotas = builder.quotas;
        this.registryAccess = builder.registryAccess;
        this.role = builder.role;
        this.secretRevealable = builder.secretRevealable;
        this.secretVersion = builder.secretVersion;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaHfClientResponse}.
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
        builder.createdAt = createdAt;
        builder.description = description;
        builder.id = id;
        builder.kafkaServiceId = kafkaServiceId;
        builder.keycloakClientId = keycloakClientId;
        builder.message = message;
        builder.name = name;
        builder.phase = phase;
        builder.principal = principal;
        builder.quotas = quotas;
        builder.registryAccess = registryAccess;
        builder.role = role;
        builder.secretRevealable = secretRevealable;
        builder.secretVersion = secretVersion;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code kafka_service_id} property.
     *
     * @return the value, never null
     */
    public UUID kafkaServiceId() {
        return Utils.required(kafkaServiceId, "kafka_service_id");
    }

    /**
     * The {@code keycloak_client_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> keycloakClientId() {
        return keycloakClientId.asOptional();
    }

    /**
     * The {@code message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, never null
     */
    public KafkaHfPhase phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * The {@code principal} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> principal() {
        return principal.asOptional();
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
     * The {@code role} property.
     *
     * @return the value, never null
     */
    public KafkaClientRoleDto role() {
        return Utils.required(role, "role");
    }

    /**
     * Whether <code>reveal</code> would show a secret now: the client is ready and its current
     * secret version was not shown yet.
     *
     * @return the value, never null
     */
    public Boolean secretRevealable() {
        return Utils.required(secretRevealable, "secret_revealable");
    }

    /**
     * Raised each time the platform creates a new secret for the client.
     *
     * @return the value, never null
     */
    public Integer secretVersion() {
        return Utils.required(secretVersion, "secret_version");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        KafkaHfClientResponse that = (KafkaHfClientResponse) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(id, that.id)
                && Objects.equals(kafkaServiceId, that.kafkaServiceId)
                && Objects.equals(keycloakClientId, that.keycloakClientId)
                && Objects.equals(message, that.message)
                && Objects.equals(name, that.name)
                && Objects.equals(phase, that.phase)
                && Objects.equals(principal, that.principal)
                && Objects.equals(quotas, that.quotas)
                && Objects.equals(registryAccess, that.registryAccess)
                && Objects.equals(role, that.role)
                && Objects.equals(secretRevealable, that.secretRevealable)
                && Objects.equals(secretVersion, that.secretVersion)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                description,
                id,
                kafkaServiceId,
                keycloakClientId,
                message,
                name,
                phase,
                principal,
                quotas,
                registryAccess,
                role,
                secretRevealable,
                secretVersion,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaHfClientResponse{"
                + "createdAt="
                + createdAt
                + ", description="
                + description
                + ", id="
                + id
                + ", kafkaServiceId="
                + kafkaServiceId
                + ", keycloakClientId="
                + keycloakClientId
                + ", message="
                + message
                + ", name="
                + name
                + ", phase="
                + phase
                + ", principal="
                + principal
                + ", quotas="
                + quotas
                + ", registryAccess="
                + registryAccess
                + ", role="
                + role
                + ", secretRevealable="
                + secretRevealable
                + ", secretVersion="
                + secretVersion
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaHfClientResponse}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private JsonField<String> description = JsonField.missing();
        private UUID id;
        private UUID kafkaServiceId;
        private JsonField<String> keycloakClientId = JsonField.missing();
        private JsonField<String> message = JsonField.missing();
        private String name;
        private KafkaHfPhase phase;
        private JsonField<String> principal = JsonField.missing();
        private JsonField<KafkaClientQuotasDto> quotas = JsonField.missing();
        private JsonField<KafkaRegistryAccessDto> registryAccess = JsonField.missing();
        private KafkaClientRoleDto role;
        private Boolean secretRevealable;
        private Integer secretVersion;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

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
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code kafka_service_id} property.
         *
         * @param kafkaServiceId the value
         * @return this builder
         */
        public Builder kafkaServiceId(UUID kafkaServiceId) {
            this.kafkaServiceId = kafkaServiceId;
            return this;
        }

        /**
         * The {@code keycloak_client_id} property.
         *
         * @param keycloakClientId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder keycloakClientId(String keycloakClientId) {
            this.keycloakClientId = JsonField.ofNullable(keycloakClientId);
            return this;
        }

        /**
         * The {@code message} property.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(KafkaHfPhase phase) {
            this.phase = phase;
            return this;
        }

        /**
         * The {@code principal} property.
         *
         * @param principal the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder principal(String principal) {
            this.principal = JsonField.ofNullable(principal);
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
         * The {@code role} property.
         *
         * @param role the value
         * @return this builder
         */
        public Builder role(KafkaClientRoleDto role) {
            this.role = role;
            return this;
        }

        /**
         * Whether <code>reveal</code> would show a secret now: the client is ready and its current
         * secret version was not shown yet.
         *
         * @param secretRevealable the value
         * @return this builder
         */
        public Builder secretRevealable(Boolean secretRevealable) {
            this.secretRevealable = secretRevealable;
            return this;
        }

        /**
         * Raised each time the platform creates a new secret for the client.
         *
         * @param secretVersion the value
         * @return this builder
         */
        public Builder secretVersion(Integer secretVersion) {
            this.secretVersion = secretVersion;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code KafkaHfClientResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaHfClientResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kafkaServiceId, "kafka_service_id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(role, "role");
            Utils.checkRequired(secretRevealable, "secret_revealable");
            Utils.checkRequired(secretVersion, "secret_version");
            Utils.checkRequired(updatedAt, "updated_at");
            return new KafkaHfClientResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaHfClientResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaHfClientResponse fromJson(String json) {
        return Utils.parse(json, KafkaHfClientResponse.class);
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
