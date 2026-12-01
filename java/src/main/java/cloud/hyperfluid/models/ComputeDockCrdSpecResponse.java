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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class ComputeDockCrdSpecResponse {
    @JsonProperty("accounting_enabled")
    private Boolean accountingEnabled;

    @JsonProperty("auto_suspend_enabled")
    private Boolean autoSuspendEnabled;

    @JsonProperty("auto_suspend_idle_minutes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> autoSuspendIdleMinutes = JsonField.missing();

    @JsonProperty("effective_volume_backend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EffectiveVolumeBackend> effectiveVolumeBackend = JsonField.missing();

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("engine")
    private String engine;

    @JsonProperty("home_size")
    private String homeSize;

    @JsonProperty("home_storage_class")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> homeStorageClass = JsonField.missing();

    @JsonProperty("login_enabled")
    private Boolean loginEnabled;

    @JsonProperty("login_replicas")
    private Integer loginReplicas;

    @JsonProperty("partitions")
    private List<ComputeDockCrdPartition> partitions;

    @JsonProperty("rest_api_enabled")
    private Boolean restApiEnabled;

    @JsonProperty("rest_api_replicas")
    private Integer restApiReplicas;

    @JsonProperty("version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> version = JsonField.missing();

    @JsonProperty("volume_backup_enabled")
    private Boolean volumeBackupEnabled;

    @JsonProperty("volume_backup_target")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> volumeBackupTarget = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ComputeDockCrdSpecResponse() {}

    private ComputeDockCrdSpecResponse(Builder builder) {
        this.accountingEnabled = builder.accountingEnabled;
        this.autoSuspendEnabled = builder.autoSuspendEnabled;
        this.autoSuspendIdleMinutes = builder.autoSuspendIdleMinutes;
        this.effectiveVolumeBackend = builder.effectiveVolumeBackend;
        this.enabled = builder.enabled;
        this.engine = builder.engine;
        this.homeSize = builder.homeSize;
        this.homeStorageClass = builder.homeStorageClass;
        this.loginEnabled = builder.loginEnabled;
        this.loginReplicas = builder.loginReplicas;
        this.partitions = Utils.copyList(builder.partitions);
        this.restApiEnabled = builder.restApiEnabled;
        this.restApiReplicas = builder.restApiReplicas;
        this.version = builder.version;
        this.volumeBackupEnabled = builder.volumeBackupEnabled;
        this.volumeBackupTarget = builder.volumeBackupTarget;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ComputeDockCrdSpecResponse}.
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
        builder.accountingEnabled = accountingEnabled;
        builder.autoSuspendEnabled = autoSuspendEnabled;
        builder.autoSuspendIdleMinutes = autoSuspendIdleMinutes;
        builder.effectiveVolumeBackend = effectiveVolumeBackend;
        builder.enabled = enabled;
        builder.engine = engine;
        builder.homeSize = homeSize;
        builder.homeStorageClass = homeStorageClass;
        builder.loginEnabled = loginEnabled;
        builder.loginReplicas = loginReplicas;
        builder.partitions = Utils.mutableList(partitions);
        builder.restApiEnabled = restApiEnabled;
        builder.restApiReplicas = restApiReplicas;
        builder.version = version;
        builder.volumeBackupEnabled = volumeBackupEnabled;
        builder.volumeBackupTarget = volumeBackupTarget;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code accounting_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean accountingEnabled() {
        return Utils.required(accountingEnabled, "accounting_enabled");
    }

    /**
     * The {@code auto_suspend_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean autoSuspendEnabled() {
        return Utils.required(autoSuspendEnabled, "auto_suspend_enabled");
    }

    /**
     * The {@code auto_suspend_idle_minutes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> autoSuspendIdleMinutes() {
        return autoSuspendIdleMinutes.asOptional();
    }

    /**
     * The {@code effective_volume_backend} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EffectiveVolumeBackend> effectiveVolumeBackend() {
        return effectiveVolumeBackend.asOptional();
    }

    /**
     * The {@code enabled} property.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * The {@code engine} property.
     *
     * @return the value, never null
     */
    public String engine() {
        return Utils.required(engine, "engine");
    }

    /**
     * The {@code home_size} property.
     *
     * @return the value, never null
     */
    public String homeSize() {
        return Utils.required(homeSize, "home_size");
    }

    /**
     * The {@code home_storage_class} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> homeStorageClass() {
        return homeStorageClass.asOptional();
    }

    /**
     * The {@code login_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean loginEnabled() {
        return Utils.required(loginEnabled, "login_enabled");
    }

    /**
     * The {@code login_replicas} property.
     *
     * @return the value, never null
     */
    public Integer loginReplicas() {
        return Utils.required(loginReplicas, "login_replicas");
    }

    /**
     * The {@code partitions} property.
     *
     * @return the value, never null
     */
    public List<ComputeDockCrdPartition> partitions() {
        return Utils.required(partitions, "partitions");
    }

    /**
     * The {@code rest_api_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean restApiEnabled() {
        return Utils.required(restApiEnabled, "rest_api_enabled");
    }

    /**
     * The {@code rest_api_replicas} property.
     *
     * @return the value, never null
     */
    public Integer restApiReplicas() {
        return Utils.required(restApiReplicas, "rest_api_replicas");
    }

    /**
     * The {@code version} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> version() {
        return version.asOptional();
    }

    /**
     * Whether the shared <code>/home</code> is backed up (<code>spec.volumeBackup</code>).
     *
     * @return the value, never null
     */
    public Boolean volumeBackupEnabled() {
        return Utils.required(volumeBackupEnabled, "volume_backup_enabled");
    }

    /**
     * The backup target (its name) the <code>/home</code> points go to, <code>null</code> for the
     * platform's.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> volumeBackupTarget() {
        return volumeBackupTarget.asOptional();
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
        ComputeDockCrdSpecResponse that = (ComputeDockCrdSpecResponse) o;
        return Objects.equals(accountingEnabled, that.accountingEnabled)
                && Objects.equals(autoSuspendEnabled, that.autoSuspendEnabled)
                && Objects.equals(autoSuspendIdleMinutes, that.autoSuspendIdleMinutes)
                && Objects.equals(effectiveVolumeBackend, that.effectiveVolumeBackend)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(engine, that.engine)
                && Objects.equals(homeSize, that.homeSize)
                && Objects.equals(homeStorageClass, that.homeStorageClass)
                && Objects.equals(loginEnabled, that.loginEnabled)
                && Objects.equals(loginReplicas, that.loginReplicas)
                && Objects.equals(partitions, that.partitions)
                && Objects.equals(restApiEnabled, that.restApiEnabled)
                && Objects.equals(restApiReplicas, that.restApiReplicas)
                && Objects.equals(version, that.version)
                && Objects.equals(volumeBackupEnabled, that.volumeBackupEnabled)
                && Objects.equals(volumeBackupTarget, that.volumeBackupTarget)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accountingEnabled,
                autoSuspendEnabled,
                autoSuspendIdleMinutes,
                effectiveVolumeBackend,
                enabled,
                engine,
                homeSize,
                homeStorageClass,
                loginEnabled,
                loginReplicas,
                partitions,
                restApiEnabled,
                restApiReplicas,
                version,
                volumeBackupEnabled,
                volumeBackupTarget,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ComputeDockCrdSpecResponse{"
                + "accountingEnabled="
                + accountingEnabled
                + ", autoSuspendEnabled="
                + autoSuspendEnabled
                + ", autoSuspendIdleMinutes="
                + autoSuspendIdleMinutes
                + ", effectiveVolumeBackend="
                + effectiveVolumeBackend
                + ", enabled="
                + enabled
                + ", engine="
                + engine
                + ", homeSize="
                + homeSize
                + ", homeStorageClass="
                + homeStorageClass
                + ", loginEnabled="
                + loginEnabled
                + ", loginReplicas="
                + loginReplicas
                + ", partitions="
                + partitions
                + ", restApiEnabled="
                + restApiEnabled
                + ", restApiReplicas="
                + restApiReplicas
                + ", version="
                + version
                + ", volumeBackupEnabled="
                + volumeBackupEnabled
                + ", volumeBackupTarget="
                + volumeBackupTarget
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ComputeDockCrdSpecResponse}. */
    public static final class Builder {
        private Boolean accountingEnabled;
        private Boolean autoSuspendEnabled;
        private JsonField<Integer> autoSuspendIdleMinutes = JsonField.missing();
        private JsonField<EffectiveVolumeBackend> effectiveVolumeBackend = JsonField.missing();
        private Boolean enabled;
        private String engine;
        private String homeSize;
        private JsonField<String> homeStorageClass = JsonField.missing();
        private Boolean loginEnabled;
        private Integer loginReplicas;
        private List<ComputeDockCrdPartition> partitions;
        private Boolean restApiEnabled;
        private Integer restApiReplicas;
        private JsonField<String> version = JsonField.missing();
        private Boolean volumeBackupEnabled;
        private JsonField<String> volumeBackupTarget = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code accounting_enabled} property.
         *
         * @param accountingEnabled the value
         * @return this builder
         */
        public Builder accountingEnabled(Boolean accountingEnabled) {
            this.accountingEnabled = accountingEnabled;
            return this;
        }

        /**
         * The {@code auto_suspend_enabled} property.
         *
         * @param autoSuspendEnabled the value
         * @return this builder
         */
        public Builder autoSuspendEnabled(Boolean autoSuspendEnabled) {
            this.autoSuspendEnabled = autoSuspendEnabled;
            return this;
        }

        /**
         * The {@code auto_suspend_idle_minutes} property.
         *
         * @param autoSuspendIdleMinutes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder autoSuspendIdleMinutes(Integer autoSuspendIdleMinutes) {
            this.autoSuspendIdleMinutes = JsonField.ofNullable(autoSuspendIdleMinutes);
            return this;
        }

        /**
         * The {@code effective_volume_backend} property.
         *
         * @param effectiveVolumeBackend the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effectiveVolumeBackend(EffectiveVolumeBackend effectiveVolumeBackend) {
            this.effectiveVolumeBackend = JsonField.ofNullable(effectiveVolumeBackend);
            return this;
        }

        /**
         * The {@code enabled} property.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * The {@code engine} property.
         *
         * @param engine the value
         * @return this builder
         */
        public Builder engine(String engine) {
            this.engine = engine;
            return this;
        }

        /**
         * The {@code home_size} property.
         *
         * @param homeSize the value
         * @return this builder
         */
        public Builder homeSize(String homeSize) {
            this.homeSize = homeSize;
            return this;
        }

        /**
         * The {@code home_storage_class} property.
         *
         * @param homeStorageClass the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder homeStorageClass(String homeStorageClass) {
            this.homeStorageClass = JsonField.ofNullable(homeStorageClass);
            return this;
        }

        /**
         * The {@code login_enabled} property.
         *
         * @param loginEnabled the value
         * @return this builder
         */
        public Builder loginEnabled(Boolean loginEnabled) {
            this.loginEnabled = loginEnabled;
            return this;
        }

        /**
         * The {@code login_replicas} property.
         *
         * @param loginReplicas the value
         * @return this builder
         */
        public Builder loginReplicas(Integer loginReplicas) {
            this.loginReplicas = loginReplicas;
            return this;
        }

        /**
         * The {@code partitions} property.
         *
         * @param partitions the value
         * @return this builder
         */
        public Builder partitions(List<ComputeDockCrdPartition> partitions) {
            this.partitions = Utils.mutableList(partitions);
            return this;
        }

        /**
         * Adds an item to {@code partitions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPartitionsItem(ComputeDockCrdPartition item) {
            if (this.partitions == null) {
                this.partitions = new ArrayList<>();
            }
            this.partitions.add(item);
            return this;
        }

        /**
         * The {@code rest_api_enabled} property.
         *
         * @param restApiEnabled the value
         * @return this builder
         */
        public Builder restApiEnabled(Boolean restApiEnabled) {
            this.restApiEnabled = restApiEnabled;
            return this;
        }

        /**
         * The {@code rest_api_replicas} property.
         *
         * @param restApiReplicas the value
         * @return this builder
         */
        public Builder restApiReplicas(Integer restApiReplicas) {
            this.restApiReplicas = restApiReplicas;
            return this;
        }

        /**
         * The {@code version} property.
         *
         * @param version the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder version(String version) {
            this.version = JsonField.ofNullable(version);
            return this;
        }

        /**
         * Whether the shared <code>/home</code> is backed up (<code>spec.volumeBackup</code>).
         *
         * @param volumeBackupEnabled the value
         * @return this builder
         */
        public Builder volumeBackupEnabled(Boolean volumeBackupEnabled) {
            this.volumeBackupEnabled = volumeBackupEnabled;
            return this;
        }

        /**
         * The backup target (its name) the <code>/home</code> points go to, <code>null</code> for
         * the platform's.
         *
         * @param volumeBackupTarget the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeBackupTarget(String volumeBackupTarget) {
            this.volumeBackupTarget = JsonField.ofNullable(volumeBackupTarget);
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
         * The {@code ComputeDockCrdSpecResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ComputeDockCrdSpecResponse build() {
            Utils.checkRequired(accountingEnabled, "accounting_enabled");
            Utils.checkRequired(autoSuspendEnabled, "auto_suspend_enabled");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(engine, "engine");
            Utils.checkRequired(homeSize, "home_size");
            Utils.checkRequired(loginEnabled, "login_enabled");
            Utils.checkRequired(loginReplicas, "login_replicas");
            Utils.checkRequired(partitions, "partitions");
            Utils.checkRequired(restApiEnabled, "rest_api_enabled");
            Utils.checkRequired(restApiReplicas, "rest_api_replicas");
            Utils.checkRequired(volumeBackupEnabled, "volume_backup_enabled");
            return new ComputeDockCrdSpecResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ComputeDockCrdSpecResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ComputeDockCrdSpecResponse fromJson(String json) {
        return Utils.parse(json, ComputeDockCrdSpecResponse.class);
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
