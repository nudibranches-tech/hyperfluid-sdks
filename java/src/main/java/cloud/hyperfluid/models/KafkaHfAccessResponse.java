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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class KafkaHfAccessResponse {
    @JsonProperty("client_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> clientId = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("full_access")
    private Boolean fullAccess;

    @JsonProperty("grants")
    private List<KafkaGrantDto> grants;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("kafka_service_id")
    private UUID kafkaServiceId;

    @JsonProperty("managed_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> managedBy = JsonField.missing();

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("phase")
    private KafkaHfPhase phase;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaHfAccessResponse() {}

    private KafkaHfAccessResponse(Builder builder) {
        this.clientId = builder.clientId;
        this.createdAt = builder.createdAt;
        this.fullAccess = builder.fullAccess;
        this.grants = Utils.copyList(builder.grants);
        this.id = builder.id;
        this.kafkaServiceId = builder.kafkaServiceId;
        this.managedBy = builder.managedBy;
        this.message = builder.message;
        this.name = builder.name;
        this.phase = builder.phase;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaHfAccessResponse}.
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
        builder.clientId = clientId;
        builder.createdAt = createdAt;
        builder.fullAccess = fullAccess;
        builder.grants = Utils.mutableList(grants);
        builder.id = id;
        builder.kafkaServiceId = kafkaServiceId;
        builder.managedBy = managedBy;
        builder.message = message;
        builder.name = name;
        builder.phase = phase;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Absent for a system access.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> clientId() {
        return clientId.asOptional();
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
     * The {@code full_access} property.
     *
     * @return the value, never null
     */
    public Boolean fullAccess() {
        return Utils.required(fullAccess, "full_access");
    }

    /**
     * The {@code grants} property.
     *
     * @return the value, never null
     */
    public List<KafkaGrantDto> grants() {
        return Utils.required(grants, "grants");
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
     * <code>stream_connector</code> or <code>kafka_replication</code> for an access the platform
     * manages (a user can neither edit nor delete it).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> managedBy() {
        return managedBy.asOptional();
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
        KafkaHfAccessResponse that = (KafkaHfAccessResponse) o;
        return Objects.equals(clientId, that.clientId)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(fullAccess, that.fullAccess)
                && Objects.equals(grants, that.grants)
                && Objects.equals(id, that.id)
                && Objects.equals(kafkaServiceId, that.kafkaServiceId)
                && Objects.equals(managedBy, that.managedBy)
                && Objects.equals(message, that.message)
                && Objects.equals(name, that.name)
                && Objects.equals(phase, that.phase)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                clientId,
                createdAt,
                fullAccess,
                grants,
                id,
                kafkaServiceId,
                managedBy,
                message,
                name,
                phase,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaHfAccessResponse{"
                + "clientId="
                + clientId
                + ", createdAt="
                + createdAt
                + ", fullAccess="
                + fullAccess
                + ", grants="
                + grants
                + ", id="
                + id
                + ", kafkaServiceId="
                + kafkaServiceId
                + ", managedBy="
                + managedBy
                + ", message="
                + message
                + ", name="
                + name
                + ", phase="
                + phase
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaHfAccessResponse}. */
    public static final class Builder {
        private JsonField<UUID> clientId = JsonField.missing();
        private OffsetDateTime createdAt;
        private Boolean fullAccess;
        private List<KafkaGrantDto> grants;
        private UUID id;
        private UUID kafkaServiceId;
        private JsonField<String> managedBy = JsonField.missing();
        private JsonField<String> message = JsonField.missing();
        private String name;
        private KafkaHfPhase phase;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Absent for a system access.
         *
         * @param clientId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientId(UUID clientId) {
            this.clientId = JsonField.ofNullable(clientId);
            return this;
        }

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
         * The {@code full_access} property.
         *
         * @param fullAccess the value
         * @return this builder
         */
        public Builder fullAccess(Boolean fullAccess) {
            this.fullAccess = fullAccess;
            return this;
        }

        /**
         * The {@code grants} property.
         *
         * @param grants the value
         * @return this builder
         */
        public Builder grants(List<KafkaGrantDto> grants) {
            this.grants = Utils.mutableList(grants);
            return this;
        }

        /**
         * Adds an item to {@code grants}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGrantsItem(KafkaGrantDto item) {
            if (this.grants == null) {
                this.grants = new ArrayList<>();
            }
            this.grants.add(item);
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
         * <code>stream_connector</code> or <code>kafka_replication</code> for an access the
         * platform manages (a user can neither edit nor delete it).
         *
         * @param managedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder managedBy(String managedBy) {
            this.managedBy = JsonField.ofNullable(managedBy);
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
         * The {@code KafkaHfAccessResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaHfAccessResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(fullAccess, "full_access");
            Utils.checkRequired(grants, "grants");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kafkaServiceId, "kafka_service_id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(updatedAt, "updated_at");
            return new KafkaHfAccessResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaHfAccessResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaHfAccessResponse fromJson(String json) {
        return Utils.parse(json, KafkaHfAccessResponse.class);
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
