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
 * A database and user of a managed PostgreSQL instance of the same harbor.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FlinkPostgresDto {
    @JsonProperty("database_name")
    private String databaseName;

    @JsonProperty("managed_postgresql_id")
    private UUID managedPostgresqlId;

    @JsonProperty("user_id")
    private UUID userId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FlinkPostgresDto() {}

    private FlinkPostgresDto(Builder builder) {
        this.databaseName = builder.databaseName;
        this.managedPostgresqlId = builder.managedPostgresqlId;
        this.userId = builder.userId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FlinkPostgresDto}.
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
        builder.databaseName = databaseName;
        builder.managedPostgresqlId = managedPostgresqlId;
        builder.userId = userId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code database_name} property.
     *
     * @return the value, never null
     */
    public String databaseName() {
        return Utils.required(databaseName, "database_name");
    }

    /**
     * The {@code managed_postgresql_id} property.
     *
     * @return the value, never null
     */
    public UUID managedPostgresqlId() {
        return Utils.required(managedPostgresqlId, "managed_postgresql_id");
    }

    /**
     * The {@code user_id} property.
     *
     * @return the value, never null
     */
    public UUID userId() {
        return Utils.required(userId, "user_id");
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
        FlinkPostgresDto that = (FlinkPostgresDto) o;
        return Objects.equals(databaseName, that.databaseName)
                && Objects.equals(managedPostgresqlId, that.managedPostgresqlId)
                && Objects.equals(userId, that.userId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(databaseName, managedPostgresqlId, userId, additionalProperties);
    }

    @Override
    public String toString() {
        return "FlinkPostgresDto{"
                + "databaseName="
                + databaseName
                + ", managedPostgresqlId="
                + managedPostgresqlId
                + ", userId="
                + userId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FlinkPostgresDto}. */
    public static final class Builder {
        private String databaseName;
        private UUID managedPostgresqlId;
        private UUID userId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code database_name} property.
         *
         * @param databaseName the value
         * @return this builder
         */
        public Builder databaseName(String databaseName) {
            this.databaseName = databaseName;
            return this;
        }

        /**
         * The {@code managed_postgresql_id} property.
         *
         * @param managedPostgresqlId the value
         * @return this builder
         */
        public Builder managedPostgresqlId(UUID managedPostgresqlId) {
            this.managedPostgresqlId = managedPostgresqlId;
            return this;
        }

        /**
         * The {@code user_id} property.
         *
         * @param userId the value
         * @return this builder
         */
        public Builder userId(UUID userId) {
            this.userId = userId;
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
         * The {@code FlinkPostgresDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FlinkPostgresDto build() {
            Utils.checkRequired(databaseName, "database_name");
            Utils.checkRequired(managedPostgresqlId, "managed_postgresql_id");
            Utils.checkRequired(userId, "user_id");
            return new FlinkPostgresDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code FlinkPostgresDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FlinkPostgresDto fromJson(String json) {
        return Utils.parse(json, FlinkPostgresDto.class);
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
