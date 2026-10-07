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
public final class ManagedPostgresqlBackupCrdResponse {
    @JsonProperty("backup_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> backupId = JsonField.missing();

    @JsonProperty("backup_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> backupName = JsonField.missing();

    @JsonProperty("cluster_name")
    private String clusterName;

    @JsonProperty("cnpg_backup_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cnpgBackupName = JsonField.missing();

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> error = JsonField.missing();

    @JsonProperty("method")
    private String method;

    @JsonProperty("phase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> phase = JsonField.missing();

    @JsonProperty("started_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> startedAt = JsonField.missing();

    @JsonProperty("stopped_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> stoppedAt = JsonField.missing();

    @JsonProperty("target")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> target = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ManagedPostgresqlBackupCrdResponse() {}

    private ManagedPostgresqlBackupCrdResponse(Builder builder) {
        this.backupId = builder.backupId;
        this.backupName = builder.backupName;
        this.clusterName = builder.clusterName;
        this.cnpgBackupName = builder.cnpgBackupName;
        this.error = builder.error;
        this.method = builder.method;
        this.phase = builder.phase;
        this.startedAt = builder.startedAt;
        this.stoppedAt = builder.stoppedAt;
        this.target = builder.target;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ManagedPostgresqlBackupCrdResponse}.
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
        builder.backupName = backupName;
        builder.clusterName = clusterName;
        builder.cnpgBackupName = cnpgBackupName;
        builder.error = error;
        builder.method = method;
        builder.phase = phase;
        builder.startedAt = startedAt;
        builder.stoppedAt = stoppedAt;
        builder.target = target;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code backup_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> backupId() {
        return backupId.asOptional();
    }

    /**
     * The {@code backup_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> backupName() {
        return backupName.asOptional();
    }

    /**
     * The {@code cluster_name} property.
     *
     * @return the value, never null
     */
    public String clusterName() {
        return Utils.required(clusterName, "cluster_name");
    }

    /**
     * The {@code cnpg_backup_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cnpgBackupName() {
        return cnpgBackupName.asOptional();
    }

    /**
     * The {@code error} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> error() {
        return error.asOptional();
    }

    /**
     * The {@code method} property.
     *
     * @return the value, never null
     */
    public String method() {
        return Utils.required(method, "method");
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> phase() {
        return phase.asOptional();
    }

    /**
     * The {@code started_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> startedAt() {
        return startedAt.asOptional();
    }

    /**
     * The {@code stopped_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> stoppedAt() {
        return stoppedAt.asOptional();
    }

    /**
     * The {@code target} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> target() {
        return target.asOptional();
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
        ManagedPostgresqlBackupCrdResponse that = (ManagedPostgresqlBackupCrdResponse) o;
        return Objects.equals(backupId, that.backupId)
                && Objects.equals(backupName, that.backupName)
                && Objects.equals(clusterName, that.clusterName)
                && Objects.equals(cnpgBackupName, that.cnpgBackupName)
                && Objects.equals(error, that.error)
                && Objects.equals(method, that.method)
                && Objects.equals(phase, that.phase)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(stoppedAt, that.stoppedAt)
                && Objects.equals(target, that.target)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                backupId,
                backupName,
                clusterName,
                cnpgBackupName,
                error,
                method,
                phase,
                startedAt,
                stoppedAt,
                target,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ManagedPostgresqlBackupCrdResponse{"
                + "backupId="
                + backupId
                + ", backupName="
                + backupName
                + ", clusterName="
                + clusterName
                + ", cnpgBackupName="
                + cnpgBackupName
                + ", error="
                + error
                + ", method="
                + method
                + ", phase="
                + phase
                + ", startedAt="
                + startedAt
                + ", stoppedAt="
                + stoppedAt
                + ", target="
                + target
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ManagedPostgresqlBackupCrdResponse}. */
    public static final class Builder {
        private JsonField<String> backupId = JsonField.missing();
        private JsonField<String> backupName = JsonField.missing();
        private String clusterName;
        private JsonField<String> cnpgBackupName = JsonField.missing();
        private JsonField<String> error = JsonField.missing();
        private String method;
        private JsonField<String> phase = JsonField.missing();
        private JsonField<String> startedAt = JsonField.missing();
        private JsonField<String> stoppedAt = JsonField.missing();
        private JsonField<String> target = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code backup_id} property.
         *
         * @param backupId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backupId(String backupId) {
            this.backupId = JsonField.ofNullable(backupId);
            return this;
        }

        /**
         * The {@code backup_name} property.
         *
         * @param backupName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backupName(String backupName) {
            this.backupName = JsonField.ofNullable(backupName);
            return this;
        }

        /**
         * The {@code cluster_name} property.
         *
         * @param clusterName the value
         * @return this builder
         */
        public Builder clusterName(String clusterName) {
            this.clusterName = clusterName;
            return this;
        }

        /**
         * The {@code cnpg_backup_name} property.
         *
         * @param cnpgBackupName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cnpgBackupName(String cnpgBackupName) {
            this.cnpgBackupName = JsonField.ofNullable(cnpgBackupName);
            return this;
        }

        /**
         * The {@code error} property.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(String error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * The {@code method} property.
         *
         * @param method the value
         * @return this builder
         */
        public Builder method(String method) {
            this.method = method;
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = JsonField.ofNullable(phase);
            return this;
        }

        /**
         * The {@code started_at} property.
         *
         * @param startedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder startedAt(String startedAt) {
            this.startedAt = JsonField.ofNullable(startedAt);
            return this;
        }

        /**
         * The {@code stopped_at} property.
         *
         * @param stoppedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder stoppedAt(String stoppedAt) {
            this.stoppedAt = JsonField.ofNullable(stoppedAt);
            return this;
        }

        /**
         * The {@code target} property.
         *
         * @param target the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder target(String target) {
            this.target = JsonField.ofNullable(target);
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
         * The {@code ManagedPostgresqlBackupCrdResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ManagedPostgresqlBackupCrdResponse build() {
            Utils.checkRequired(clusterName, "cluster_name");
            Utils.checkRequired(method, "method");
            return new ManagedPostgresqlBackupCrdResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ManagedPostgresqlBackupCrdResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ManagedPostgresqlBackupCrdResponse fromJson(String json) {
        return Utils.parse(json, ManagedPostgresqlBackupCrdResponse.class);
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
