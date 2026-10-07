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

/**
 * Optional restore descriptor: bootstrap the new database from an existing backup, or from a source
 * database's continuous archive, instead of initializing it empty.
 *
 * <p>Exactly one source must be named, because the two answer different questions: - <code>
 * backup_id</code> — restore that one backup, as it was taken. - <code>source_instance_id</code> —
 * restore that database's continuous archive. This is the route a <code>target_time</code> needs:
 * CNPG selects the base backup itself from the target, so naming one alongside would be naming a
 * backup CNPG may not use.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RestoreFromBackup {
    @JsonProperty("backup_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> backupId = JsonField.missing();

    @JsonProperty("exclusive")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> exclusive = JsonField.missing();

    @JsonProperty("source_instance_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> sourceInstanceId = JsonField.missing();

    @JsonProperty("target_time")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> targetTime = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RestoreFromBackup() {}

    private RestoreFromBackup(Builder builder) {
        this.backupId = builder.backupId;
        this.exclusive = builder.exclusive;
        this.sourceInstanceId = builder.sourceInstanceId;
        this.targetTime = builder.targetTime;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RestoreFromBackup}.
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
        builder.backupId = backupId;
        builder.exclusive = exclusive;
        builder.sourceInstanceId = sourceInstanceId;
        builder.targetTime = targetTime;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * ID of the <code>ManagedPostgreSQLBackup</code> to restore. Must be <code>Completed</code> and
     * live in the same harbor as the new database. Mutually exclusive with <code>source_instance_id
     * </code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> backupId() {
        return backupId.asOptional();
    }

    /**
     * Stop immediately *before* <code>target_time</code> rather than at it. Only meaningful with
     * <code>target_time</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> exclusive() {
        return exclusive.asOptional();
    }

    /**
     * ID of the database whose continuous archive to restore from. Must live in the same harbor as
     * the new database. Mutually exclusive with <code>backup_id</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> sourceInstanceId() {
        return sourceInstanceId.asOptional();
    }

    /**
     * Point in time to recover to. Requires <code>source_instance_id</code>, and must fall inside
     * the source's recovery window (<code>first_recoverability_point</code> .. now). When absent,
     * recovery replays to the latest archived WAL.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> targetTime() {
        return targetTime.asOptional();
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
        RestoreFromBackup that = (RestoreFromBackup) o;
        return Objects.equals(backupId, that.backupId)
                && Objects.equals(exclusive, that.exclusive)
                && Objects.equals(sourceInstanceId, that.sourceInstanceId)
                && Objects.equals(targetTime, that.targetTime)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                backupId, exclusive, sourceInstanceId, targetTime, additionalProperties);
    }

    @Override
    public String toString() {
        return "RestoreFromBackup{"
                + "backupId="
                + backupId
                + ", exclusive="
                + exclusive
                + ", sourceInstanceId="
                + sourceInstanceId
                + ", targetTime="
                + targetTime
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RestoreFromBackup}. */
    public static final class Builder {
        private JsonField<UUID> backupId = JsonField.missing();
        private JsonField<Boolean> exclusive = JsonField.missing();
        private JsonField<UUID> sourceInstanceId = JsonField.missing();
        private JsonField<OffsetDateTime> targetTime = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * ID of the <code>ManagedPostgreSQLBackup</code> to restore. Must be <code>Completed</code>
         * and live in the same harbor as the new database. Mutually exclusive with <code>
         * source_instance_id</code>.
         *
         * @param backupId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backupId(UUID backupId) {
            this.backupId = JsonField.ofNullable(backupId);
            return this;
        }

        /**
         * Stop immediately *before* <code>target_time</code> rather than at it. Only meaningful
         * with <code>target_time</code>.
         *
         * @param exclusive the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder exclusive(Boolean exclusive) {
            this.exclusive = JsonField.ofNullable(exclusive);
            return this;
        }

        /**
         * ID of the database whose continuous archive to restore from. Must live in the same harbor
         * as the new database. Mutually exclusive with <code>backup_id</code>.
         *
         * @param sourceInstanceId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sourceInstanceId(UUID sourceInstanceId) {
            this.sourceInstanceId = JsonField.ofNullable(sourceInstanceId);
            return this;
        }

        /**
         * Point in time to recover to. Requires <code>source_instance_id</code>, and must fall
         * inside the source's recovery window (<code>first_recoverability_point</code> .. now).
         * When absent, recovery replays to the latest archived WAL.
         *
         * @param targetTime the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder targetTime(OffsetDateTime targetTime) {
            this.targetTime = JsonField.ofNullable(targetTime);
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
         * The {@code RestoreFromBackup}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RestoreFromBackup build() {
            return new RestoreFromBackup(this);
        }
    }

    /**
     * Parse {@code json} as {@code RestoreFromBackup}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RestoreFromBackup fromJson(String json) {
        return Utils.parse(json, RestoreFromBackup.class);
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
