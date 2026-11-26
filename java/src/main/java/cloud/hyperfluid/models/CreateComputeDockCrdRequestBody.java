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
public final class CreateComputeDockCrdRequestBody {
    @JsonProperty("accounting_enabled")
    private Boolean accountingEnabled;

    @JsonProperty("auto_suspend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AutoSuspendInput> autoSuspend = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("engine")
    private ComputeEngineInput engine;

    @JsonProperty("home_size")
    private String homeSize;

    @JsonProperty("home_storage_class")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> homeStorageClass = JsonField.missing();

    @JsonProperty("login_enabled")
    private Boolean loginEnabled;

    @JsonProperty("login_replicas")
    private Integer loginReplicas;

    @JsonProperty("name")
    private String name;

    @JsonProperty("oci_jobs")
    private Boolean ociJobs;

    @JsonProperty("partitions")
    private List<PartitionInput> partitions;

    @JsonProperty("rest_api_enabled")
    private Boolean restApiEnabled;

    @JsonProperty("rest_api_replicas")
    private Integer restApiReplicas;

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> version = JsonField.missing();

    @JsonProperty("volume_backend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> volumeBackend = JsonField.missing();

    @JsonProperty("volume_backup")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VolumeBackupInput> volumeBackup = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateComputeDockCrdRequestBody() {}

    private CreateComputeDockCrdRequestBody(Builder builder) {
        this.accountingEnabled = builder.accountingEnabled;
        this.autoSuspend = builder.autoSuspend;
        this.description = builder.description;
        this.enabled = builder.enabled;
        this.engine = builder.engine;
        this.homeSize = builder.homeSize;
        this.homeStorageClass = builder.homeStorageClass;
        this.loginEnabled = builder.loginEnabled;
        this.loginReplicas = builder.loginReplicas;
        this.name = builder.name;
        this.ociJobs = builder.ociJobs;
        this.partitions = Utils.copyList(builder.partitions);
        this.restApiEnabled = builder.restApiEnabled;
        this.restApiReplicas = builder.restApiReplicas;
        this.tags = Utils.copyList(builder.tags);
        this.version = builder.version;
        this.volumeBackend = builder.volumeBackend;
        this.volumeBackup = builder.volumeBackup;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateComputeDockCrdRequestBody}.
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
        builder.autoSuspend = autoSuspend;
        builder.description = description;
        builder.enabled = enabled;
        builder.engine = engine;
        builder.homeSize = homeSize;
        builder.homeStorageClass = homeStorageClass;
        builder.loginEnabled = loginEnabled;
        builder.loginReplicas = loginReplicas;
        builder.name = name;
        builder.ociJobs = ociJobs;
        builder.partitions = Utils.mutableList(partitions);
        builder.restApiEnabled = restApiEnabled;
        builder.restApiReplicas = restApiReplicas;
        builder.tags = Utils.mutableList(tags);
        builder.version = version;
        builder.volumeBackend = volumeBackend;
        builder.volumeBackup = volumeBackup;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether to run <code>slurmdbd</code> accounting (<code>sacct</code> history). Off by default,
     * and only honoured on a cluster whose operator is configured with an accounting database
     * (ADR-0040).
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> accountingEnabled() {
        return Optional.ofNullable(accountingEnabled);
    }

    /**
     * The {@code auto_suspend} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AutoSuspendInput> autoSuspend() {
        return autoSuspend.asOptional();
    }

    /**
     * Optional description (DB-only, not stored in the CRD).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * When false, the operator suspends the cluster. Defaults to true.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> enabled() {
        return Optional.ofNullable(enabled);
    }

    /**
     * The {@code engine} property.
     *
     * @return the value, empty when unset
     */
    public Optional<ComputeEngineInput> engine() {
        return Optional.ofNullable(engine);
    }

    /**
     * Shared <code>/home</code> volume size (K8s <code>Quantity</code>, e.g. <code>"20Gi"</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<String> homeSize() {
        return Optional.ofNullable(homeSize);
    }

    /**
     * RWX StorageClass for <code>/home</code>. Falls back to the operator default. Under the <code>
     * Enforced</code> volume catalogue the class must belong to a backend granted to the
     * environment (else 422); prefer <code>volume_backend</code>. Mutually exclusive with <code>
     * volume_backend</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> homeStorageClass() {
        return homeStorageClass.asOptional();
    }

    /**
     * Whether to run an SSH login node. Defaults to true.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> loginEnabled() {
        return Optional.ofNullable(loginEnabled);
    }

    /**
     * Number of load-balanced login replicas.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> loginReplicas() {
        return Optional.ofNullable(loginReplicas);
    }

    /**
     * Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a
     * hyphen.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Let jobs run inside their own OCI image via Pyxis/enroot (<code>srun --container-image=...
     * </code>). Off by default (ADR-0041).
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> ociJobs() {
        return Optional.ofNullable(ociJobs);
    }

    /**
     * Compute partitions. At least one is required.
     *
     * @return the value, never null
     */
    public List<PartitionInput> partitions() {
        return Utils.required(partitions, "partitions");
    }

    /**
     * Whether to run <code>slurmrestd</code> (REST submission). Defaults to true.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> restApiEnabled() {
        return Optional.ofNullable(restApiEnabled);
    }

    /**
     * Number of <code>slurmrestd</code> replicas.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> restApiReplicas() {
        return Optional.ofNullable(restApiReplicas);
    }

    /**
     * User-defined tags (DB-only, not stored in the CRD).
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> tags() {
        return Optional.ofNullable(tags);
    }

    /**
     * Slinky image tag shared by all Slurm components. When omitted the operator uses its
     * configured default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> version() {
        return version.asOptional();
    }

    /**
     * Volume backend (a <code>VolumeBackend</code> id, from <code>
     * GET /organizations/{id}/volume-backends?product=ComputeDockHome</code>) for <code>/home
     * </code>, which needs <code>ReadWriteMany</code>. Absent, the platform resolves the default
     * when the dock is reconciled and nothing is stored. Mutually exclusive with <code>
     * home_storage_class</code>; <code>403</code> when the backend is not granted to the
     * environment, <code>422</code> when it is not ready or is not <code>ReadWriteMany</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> volumeBackend() {
        return volumeBackend.asOptional();
    }

    /**
     * The {@code volume_backup} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VolumeBackupInput> volumeBackup() {
        return volumeBackup.asOptional();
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
        CreateComputeDockCrdRequestBody that = (CreateComputeDockCrdRequestBody) o;
        return Objects.equals(accountingEnabled, that.accountingEnabled)
                && Objects.equals(autoSuspend, that.autoSuspend)
                && Objects.equals(description, that.description)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(engine, that.engine)
                && Objects.equals(homeSize, that.homeSize)
                && Objects.equals(homeStorageClass, that.homeStorageClass)
                && Objects.equals(loginEnabled, that.loginEnabled)
                && Objects.equals(loginReplicas, that.loginReplicas)
                && Objects.equals(name, that.name)
                && Objects.equals(ociJobs, that.ociJobs)
                && Objects.equals(partitions, that.partitions)
                && Objects.equals(restApiEnabled, that.restApiEnabled)
                && Objects.equals(restApiReplicas, that.restApiReplicas)
                && Objects.equals(tags, that.tags)
                && Objects.equals(version, that.version)
                && Objects.equals(volumeBackend, that.volumeBackend)
                && Objects.equals(volumeBackup, that.volumeBackup)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accountingEnabled,
                autoSuspend,
                description,
                enabled,
                engine,
                homeSize,
                homeStorageClass,
                loginEnabled,
                loginReplicas,
                name,
                ociJobs,
                partitions,
                restApiEnabled,
                restApiReplicas,
                tags,
                version,
                volumeBackend,
                volumeBackup,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateComputeDockCrdRequestBody{"
                + "accountingEnabled="
                + accountingEnabled
                + ", autoSuspend="
                + autoSuspend
                + ", description="
                + description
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
                + ", name="
                + name
                + ", ociJobs="
                + ociJobs
                + ", partitions="
                + partitions
                + ", restApiEnabled="
                + restApiEnabled
                + ", restApiReplicas="
                + restApiReplicas
                + ", tags="
                + tags
                + ", version="
                + version
                + ", volumeBackend="
                + volumeBackend
                + ", volumeBackup="
                + volumeBackup
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateComputeDockCrdRequestBody}. */
    public static final class Builder {
        private Boolean accountingEnabled;
        private JsonField<AutoSuspendInput> autoSuspend = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private Boolean enabled;
        private ComputeEngineInput engine;
        private String homeSize;
        private JsonField<String> homeStorageClass = JsonField.missing();
        private Boolean loginEnabled;
        private Integer loginReplicas;
        private String name;
        private Boolean ociJobs;
        private List<PartitionInput> partitions;
        private Boolean restApiEnabled;
        private Integer restApiReplicas;
        private List<String> tags;
        private JsonField<String> version = JsonField.missing();
        private JsonField<String> volumeBackend = JsonField.missing();
        private JsonField<VolumeBackupInput> volumeBackup = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether to run <code>slurmdbd</code> accounting (<code>sacct</code> history). Off by
         * default, and only honoured on a cluster whose operator is configured with an accounting
         * database (ADR-0040).
         *
         * @param accountingEnabled the value
         * @return this builder
         */
        public Builder accountingEnabled(Boolean accountingEnabled) {
            this.accountingEnabled = accountingEnabled;
            return this;
        }

        /**
         * The {@code auto_suspend} property.
         *
         * @param autoSuspend the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder autoSuspend(AutoSuspendInput autoSuspend) {
            this.autoSuspend = JsonField.ofNullable(autoSuspend);
            return this;
        }

        /**
         * Optional description (DB-only, not stored in the CRD).
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * When false, the operator suspends the cluster. Defaults to true.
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
        public Builder engine(ComputeEngineInput engine) {
            this.engine = engine;
            return this;
        }

        /**
         * Shared <code>/home</code> volume size (K8s <code>Quantity</code>, e.g. <code>"20Gi"
         * </code>).
         *
         * @param homeSize the value
         * @return this builder
         */
        public Builder homeSize(String homeSize) {
            this.homeSize = homeSize;
            return this;
        }

        /**
         * RWX StorageClass for <code>/home</code>. Falls back to the operator default. Under the
         * <code>Enforced</code> volume catalogue the class must belong to a backend granted to the
         * environment (else 422); prefer <code>volume_backend</code>. Mutually exclusive with
         * <code>volume_backend</code>.
         *
         * @param homeStorageClass the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder homeStorageClass(String homeStorageClass) {
            this.homeStorageClass = JsonField.ofNullable(homeStorageClass);
            return this;
        }

        /**
         * Whether to run an SSH login node. Defaults to true.
         *
         * @param loginEnabled the value
         * @return this builder
         */
        public Builder loginEnabled(Boolean loginEnabled) {
            this.loginEnabled = loginEnabled;
            return this;
        }

        /**
         * Number of load-balanced login replicas.
         *
         * @param loginReplicas the value
         * @return this builder
         */
        public Builder loginReplicas(Integer loginReplicas) {
            this.loginReplicas = loginReplicas;
            return this;
        }

        /**
         * Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end
         * with a hyphen.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Let jobs run inside their own OCI image via Pyxis/enroot (<code>
         * srun --container-image=...</code>). Off by default (ADR-0041).
         *
         * @param ociJobs the value
         * @return this builder
         */
        public Builder ociJobs(Boolean ociJobs) {
            this.ociJobs = ociJobs;
            return this;
        }

        /**
         * Compute partitions. At least one is required.
         *
         * @param partitions the value
         * @return this builder
         */
        public Builder partitions(List<PartitionInput> partitions) {
            this.partitions = Utils.mutableList(partitions);
            return this;
        }

        /**
         * Adds an item to {@code partitions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPartitionsItem(PartitionInput item) {
            if (this.partitions == null) {
                this.partitions = new ArrayList<>();
            }
            this.partitions.add(item);
            return this;
        }

        /**
         * Whether to run <code>slurmrestd</code> (REST submission). Defaults to true.
         *
         * @param restApiEnabled the value
         * @return this builder
         */
        public Builder restApiEnabled(Boolean restApiEnabled) {
            this.restApiEnabled = restApiEnabled;
            return this;
        }

        /**
         * Number of <code>slurmrestd</code> replicas.
         *
         * @param restApiReplicas the value
         * @return this builder
         */
        public Builder restApiReplicas(Integer restApiReplicas) {
            this.restApiReplicas = restApiReplicas;
            return this;
        }

        /**
         * User-defined tags (DB-only, not stored in the CRD).
         *
         * @param tags the value
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = Utils.mutableList(tags);
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            if (this.tags == null) {
                this.tags = new ArrayList<>();
            }
            this.tags.add(item);
            return this;
        }

        /**
         * Slinky image tag shared by all Slurm components. When omitted the operator uses its
         * configured default.
         *
         * @param version the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder version(String version) {
            this.version = JsonField.ofNullable(version);
            return this;
        }

        /**
         * Volume backend (a <code>VolumeBackend</code> id, from <code>
         * GET /organizations/{id}/volume-backends?product=ComputeDockHome</code>) for <code>/home
         * </code>, which needs <code>ReadWriteMany</code>. Absent, the platform resolves the
         * default when the dock is reconciled and nothing is stored. Mutually exclusive with <code>
         * home_storage_class</code>; <code>403</code> when the backend is not granted to the
         * environment, <code>422</code> when it is not ready or is not <code>ReadWriteMany</code>.
         *
         * @param volumeBackend the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeBackend(String volumeBackend) {
            this.volumeBackend = JsonField.ofNullable(volumeBackend);
            return this;
        }

        /**
         * The {@code volume_backup} property.
         *
         * @param volumeBackup the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeBackup(VolumeBackupInput volumeBackup) {
            this.volumeBackup = JsonField.ofNullable(volumeBackup);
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
         * The {@code CreateComputeDockCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateComputeDockCrdRequestBody build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(partitions, "partitions");
            return new CreateComputeDockCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateComputeDockCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateComputeDockCrdRequestBody fromJson(String json) {
        return Utils.parse(json, CreateComputeDockCrdRequestBody.class);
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
