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
public final class PatchContainerAppCrdRequestBody {
    @JsonProperty("clear_health_check")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> clearHealthCheck = JsonField.missing();

    @JsonProperty("clear_metrics")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> clearMetrics = JsonField.missing();

    @JsonProperty("custom_domains")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<CustomDomainInput>> customDomains = JsonField.missing();

    @JsonProperty("custom_resources")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CustomResourceInput> customResources = JsonField.missing();

    @JsonProperty("enabled")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> enabled = JsonField.missing();

    @JsonProperty("env")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<EnvVarInput>> env = JsonField.missing();

    @JsonProperty("expose_to_internet")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> exposeToInternet = JsonField.missing();

    @JsonProperty("file_mounts")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<FileMountInput>> fileMounts = JsonField.missing();

    @JsonProperty("health_check_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> healthCheckPath = JsonField.missing();

    @JsonProperty("health_check_port")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> healthCheckPort = JsonField.missing();

    @JsonProperty("image_pull_secrets")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> imagePullSecrets = JsonField.missing();

    @JsonProperty("image_repository")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> imageRepository = JsonField.missing();

    @JsonProperty("image_tag")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> imageTag = JsonField.missing();

    @JsonProperty("metrics")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ContainerAppMetrics> metrics = JsonField.missing();

    @JsonProperty("persistence")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<PersistenceInput>> persistence = JsonField.missing();

    @JsonProperty("port")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> port = JsonField.missing();

    @JsonProperty("ports")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<ContainerAppPortInput>> ports = JsonField.missing();

    @JsonProperty("replicas")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> replicas = JsonField.missing();

    @JsonProperty("resource_mode")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceMode> resourceMode = JsonField.missing();

    @JsonProperty("resource_tier")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceTier> resourceTier = JsonField.missing();

    @JsonProperty("resource_version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceVersion = JsonField.missing();

    @JsonProperty("secret_refs")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<SecretRefInput>> secretRefs = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PatchContainerAppCrdRequestBody() {}

    private PatchContainerAppCrdRequestBody(Builder builder) {
        this.clearHealthCheck = builder.clearHealthCheck;
        this.clearMetrics = builder.clearMetrics;
        this.customDomains = builder.customDomains.map(Utils::copyList);
        this.customResources = builder.customResources;
        this.enabled = builder.enabled;
        this.env = builder.env.map(Utils::copyList);
        this.exposeToInternet = builder.exposeToInternet;
        this.fileMounts = builder.fileMounts.map(Utils::copyList);
        this.healthCheckPath = builder.healthCheckPath;
        this.healthCheckPort = builder.healthCheckPort;
        this.imagePullSecrets = builder.imagePullSecrets.map(Utils::copyList);
        this.imageRepository = builder.imageRepository;
        this.imageTag = builder.imageTag;
        this.metrics = builder.metrics;
        this.persistence = builder.persistence.map(Utils::copyList);
        this.port = builder.port;
        this.ports = builder.ports.map(Utils::copyList);
        this.replicas = builder.replicas;
        this.resourceMode = builder.resourceMode;
        this.resourceTier = builder.resourceTier;
        this.resourceVersion = builder.resourceVersion;
        this.secretRefs = builder.secretRefs.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PatchContainerAppCrdRequestBody}.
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
        builder.clearHealthCheck = clearHealthCheck;
        builder.clearMetrics = clearMetrics;
        builder.customDomains = customDomains.map(Utils::mutableList);
        builder.customResources = customResources;
        builder.enabled = enabled;
        builder.env = env.map(Utils::mutableList);
        builder.exposeToInternet = exposeToInternet;
        builder.fileMounts = fileMounts.map(Utils::mutableList);
        builder.healthCheckPath = healthCheckPath;
        builder.healthCheckPort = healthCheckPort;
        builder.imagePullSecrets = imagePullSecrets.map(Utils::mutableList);
        builder.imageRepository = imageRepository;
        builder.imageTag = imageTag;
        builder.metrics = metrics;
        builder.persistence = persistence.map(Utils::mutableList);
        builder.port = port;
        builder.ports = ports.map(Utils::mutableList);
        builder.replicas = replicas;
        builder.resourceMode = resourceMode;
        builder.resourceTier = resourceTier;
        builder.resourceVersion = resourceVersion;
        builder.secretRefs = secretRefs.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * When <code>true</code>, removes any existing health check from the spec. Mutually exclusive
     * with <code>health_check_path</code> / <code>health_check_port</code>: sending both returns a
     * 400 Bad Request.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> clearHealthCheck() {
        return clearHealthCheck.asOptional();
    }

    /**
     * When <code>true</code>, removes the metrics declaration. Mutually exclusive with <code>
     * metrics</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> clearMetrics() {
        return clearMetrics.asOptional();
    }

    /**
     * Custom domains to expose the app on. PATCH semantics: <code>null</code> (omit) leaves
     * existing entries alone; an empty array clears them; a non-empty array replaces the full list.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<CustomDomainInput>> customDomains() {
        return customDomains.asOptional();
    }

    /**
     * The {@code custom_resources} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CustomResourceInput> customResources() {
        return customResources.asOptional();
    }

    /**
     * Stop (<code>false</code>) or start (<code>true</code>) the application. <code>false</code>
     * scales the workload to zero while keeping <code>replicas</code> in the spec; <code>true
     * </code> runs that count again. Starting an app whose <code>replicas</code> is 0 (scaled down
     * by hand) restores one replica unless <code>replicas</code> is set in the same call. Omit to
     * leave the current value unchanged.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> enabled() {
        return enabled.asOptional();
    }

    /**
     * The {@code env} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<EnvVarInput>> env() {
        return env.asOptional();
    }

    /**
     * When set, flips internet exposure on or off. <code>false</code> removes the platform host
     * route and all custom-domain routes while keeping the ClusterIP Service. <code>true</code>
     * restores them. Omit to leave the current value unchanged.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> exposeToInternet() {
        return exposeToInternet.asOptional();
    }

    /**
     * Files to mount into the container. PATCH semantics: <code>null</code> (omit) leaves existing
     * entries alone; an empty array clears them; a non-empty array replaces the full list. Subject
     * to the same per-file and total inline size caps as <code>POST</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<FileMountInput>> fileMounts() {
        return fileMounts.asOptional();
    }

    /**
     * The {@code health_check_path} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> healthCheckPath() {
        return healthCheckPath.asOptional();
    }

    /**
     * The {@code health_check_port} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> healthCheckPort() {
        return healthCheckPort.asOptional();
    }

    /**
     * Names of secrets from the secret store to use as image pull secrets. Replaces existing pull
     * secrets when set.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> imagePullSecrets() {
        return imagePullSecrets.asOptional();
    }

    /**
     * The {@code image_repository} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> imageRepository() {
        return imageRepository.asOptional();
    }

    /**
     * The {@code image_tag} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> imageTag() {
        return imageTag.asOptional();
    }

    /**
     * The {@code metrics} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ContainerAppMetrics> metrics() {
        return metrics.asOptional();
    }

    /**
     * Persistent volumes attached to the container. PATCH semantics: <code>null</code> (omit)
     * leaves existing entries alone; an empty array removes every entry from the spec; a non-empty
     * array replaces the full list.
     *
     * <p>Note: removing an entry does NOT delete the underlying PVC. The operator surfaces <code>
     * PersistenceReady=False</code> (<code>OrphanPersistenceVolumes</code>) listing the
     * now-unreferenced PVCs and leaves them intact so data is never lost by accident. The only way
     * to release the volumes is to delete the <code>ContainerApp</code> itself, at which point
     * owner-reference GC releases the underlying PVs per the StorageClass <code>reclaimPolicy
     * </code>. <code>size</code> and <code>storageClass</code> are immutable per entry — the
     * operator surfaces <code>PersistenceReady=False</code> (<code>ImmutablePersistenceChanged
     * </code>) and refuses to apply the workload until the change is reverted. Adding or removing
     * entries is allowed (subject to the orphan behavior above).
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<PersistenceInput>> persistence() {
        return persistence.asOptional();
    }

    /**
     * **Deprecated — use <code>ports</code>.** Ignored by the operator once the spec carries a
     * non-empty <code>ports</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> port() {
        return port.asOptional();
    }

    /**
     * Ports the container listens on. PATCH semantics: <code>null</code> (omit) leaves existing
     * entries alone; an empty array clears them, falling back to the deprecated single <code>port
     * </code>; a non-empty array replaces the full list.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<ContainerAppPortInput>> ports() {
        return ports.asOptional();
    }

    /**
     * The {@code replicas} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> replicas() {
        return replicas.asOptional();
    }

    /**
     * The {@code resource_mode} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResourceMode> resourceMode() {
        return resourceMode.asOptional();
    }

    /**
     * The {@code resource_tier} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResourceTier> resourceTier() {
        return resourceTier.asOptional();
    }

    /**
     * If set, the patch will be rejected with 409 Conflict when the live object's resourceVersion
     * differs. Recommended for any UI-driven edit to prevent silent last-write-wins on concurrent
     * modifications.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resourceVersion() {
        return resourceVersion.asOptional();
    }

    /**
     * The {@code secret_refs} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<SecretRefInput>> secretRefs() {
        return secretRefs.asOptional();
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
        PatchContainerAppCrdRequestBody that = (PatchContainerAppCrdRequestBody) o;
        return Objects.equals(clearHealthCheck, that.clearHealthCheck)
                && Objects.equals(clearMetrics, that.clearMetrics)
                && Objects.equals(customDomains, that.customDomains)
                && Objects.equals(customResources, that.customResources)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(env, that.env)
                && Objects.equals(exposeToInternet, that.exposeToInternet)
                && Objects.equals(fileMounts, that.fileMounts)
                && Objects.equals(healthCheckPath, that.healthCheckPath)
                && Objects.equals(healthCheckPort, that.healthCheckPort)
                && Objects.equals(imagePullSecrets, that.imagePullSecrets)
                && Objects.equals(imageRepository, that.imageRepository)
                && Objects.equals(imageTag, that.imageTag)
                && Objects.equals(metrics, that.metrics)
                && Objects.equals(persistence, that.persistence)
                && Objects.equals(port, that.port)
                && Objects.equals(ports, that.ports)
                && Objects.equals(replicas, that.replicas)
                && Objects.equals(resourceMode, that.resourceMode)
                && Objects.equals(resourceTier, that.resourceTier)
                && Objects.equals(resourceVersion, that.resourceVersion)
                && Objects.equals(secretRefs, that.secretRefs)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                clearHealthCheck,
                clearMetrics,
                customDomains,
                customResources,
                enabled,
                env,
                exposeToInternet,
                fileMounts,
                healthCheckPath,
                healthCheckPort,
                imagePullSecrets,
                imageRepository,
                imageTag,
                metrics,
                persistence,
                port,
                ports,
                replicas,
                resourceMode,
                resourceTier,
                resourceVersion,
                secretRefs,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PatchContainerAppCrdRequestBody{"
                + "clearHealthCheck="
                + clearHealthCheck
                + ", clearMetrics="
                + clearMetrics
                + ", customDomains="
                + customDomains
                + ", customResources="
                + customResources
                + ", enabled="
                + enabled
                + ", env="
                + env
                + ", exposeToInternet="
                + exposeToInternet
                + ", fileMounts="
                + fileMounts
                + ", healthCheckPath="
                + healthCheckPath
                + ", healthCheckPort="
                + healthCheckPort
                + ", imagePullSecrets="
                + imagePullSecrets
                + ", imageRepository="
                + imageRepository
                + ", imageTag="
                + imageTag
                + ", metrics="
                + metrics
                + ", persistence="
                + persistence
                + ", port="
                + port
                + ", ports="
                + ports
                + ", replicas="
                + replicas
                + ", resourceMode="
                + resourceMode
                + ", resourceTier="
                + resourceTier
                + ", resourceVersion="
                + resourceVersion
                + ", secretRefs="
                + secretRefs
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PatchContainerAppCrdRequestBody}. */
    public static final class Builder {
        private JsonField<Boolean> clearHealthCheck = JsonField.missing();
        private JsonField<Boolean> clearMetrics = JsonField.missing();
        private JsonField<List<CustomDomainInput>> customDomains = JsonField.missing();
        private JsonField<CustomResourceInput> customResources = JsonField.missing();
        private JsonField<Boolean> enabled = JsonField.missing();
        private JsonField<List<EnvVarInput>> env = JsonField.missing();
        private JsonField<Boolean> exposeToInternet = JsonField.missing();
        private JsonField<List<FileMountInput>> fileMounts = JsonField.missing();
        private JsonField<String> healthCheckPath = JsonField.missing();
        private JsonField<Integer> healthCheckPort = JsonField.missing();
        private JsonField<List<String>> imagePullSecrets = JsonField.missing();
        private JsonField<String> imageRepository = JsonField.missing();
        private JsonField<String> imageTag = JsonField.missing();
        private JsonField<ContainerAppMetrics> metrics = JsonField.missing();
        private JsonField<List<PersistenceInput>> persistence = JsonField.missing();
        private JsonField<Integer> port = JsonField.missing();
        private JsonField<List<ContainerAppPortInput>> ports = JsonField.missing();
        private JsonField<Integer> replicas = JsonField.missing();
        private JsonField<ResourceMode> resourceMode = JsonField.missing();
        private JsonField<ResourceTier> resourceTier = JsonField.missing();
        private JsonField<String> resourceVersion = JsonField.missing();
        private JsonField<List<SecretRefInput>> secretRefs = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * When <code>true</code>, removes any existing health check from the spec. Mutually
         * exclusive with <code>health_check_path</code> / <code>health_check_port</code>: sending
         * both returns a 400 Bad Request.
         *
         * @param clearHealthCheck the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clearHealthCheck(Boolean clearHealthCheck) {
            this.clearHealthCheck = JsonField.ofNullable(clearHealthCheck);
            return this;
        }

        /**
         * When <code>true</code>, removes the metrics declaration. Mutually exclusive with <code>
         * metrics</code>.
         *
         * @param clearMetrics the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clearMetrics(Boolean clearMetrics) {
            this.clearMetrics = JsonField.ofNullable(clearMetrics);
            return this;
        }

        /**
         * Custom domains to expose the app on. PATCH semantics: <code>null</code> (omit) leaves
         * existing entries alone; an empty array clears them; a non-empty array replaces the full
         * list.
         *
         * @param customDomains the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder customDomains(List<CustomDomainInput> customDomains) {
            this.customDomains = JsonField.ofNullable(Utils.mutableList(customDomains));
            return this;
        }

        /**
         * Adds an item to {@code custom_domains}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCustomDomainsItem(CustomDomainInput item) {
            List<CustomDomainInput> items = this.customDomains.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.customDomains = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code custom_resources} property.
         *
         * @param customResources the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder customResources(CustomResourceInput customResources) {
            this.customResources = JsonField.ofNullable(customResources);
            return this;
        }

        /**
         * Stop (<code>false</code>) or start (<code>true</code>) the application. <code>false
         * </code> scales the workload to zero while keeping <code>replicas</code> in the spec;
         * <code>true</code> runs that count again. Starting an app whose <code>replicas</code> is 0
         * (scaled down by hand) restores one replica unless <code>replicas</code> is set in the
         * same call. Omit to leave the current value unchanged.
         *
         * @param enabled the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = JsonField.ofNullable(enabled);
            return this;
        }

        /**
         * The {@code env} property.
         *
         * @param env the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder env(List<EnvVarInput> env) {
            this.env = JsonField.ofNullable(Utils.mutableList(env));
            return this;
        }

        /**
         * Adds an item to {@code env}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEnvItem(EnvVarInput item) {
            List<EnvVarInput> items = this.env.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.env = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * When set, flips internet exposure on or off. <code>false</code> removes the platform host
         * route and all custom-domain routes while keeping the ClusterIP Service. <code>true</code>
         * restores them. Omit to leave the current value unchanged.
         *
         * @param exposeToInternet the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder exposeToInternet(Boolean exposeToInternet) {
            this.exposeToInternet = JsonField.ofNullable(exposeToInternet);
            return this;
        }

        /**
         * Files to mount into the container. PATCH semantics: <code>null</code> (omit) leaves
         * existing entries alone; an empty array clears them; a non-empty array replaces the full
         * list. Subject to the same per-file and total inline size caps as <code>POST</code>.
         *
         * @param fileMounts the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fileMounts(List<FileMountInput> fileMounts) {
            this.fileMounts = JsonField.ofNullable(Utils.mutableList(fileMounts));
            return this;
        }

        /**
         * Adds an item to {@code file_mounts}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFileMountsItem(FileMountInput item) {
            List<FileMountInput> items = this.fileMounts.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.fileMounts = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code health_check_path} property.
         *
         * @param healthCheckPath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder healthCheckPath(String healthCheckPath) {
            this.healthCheckPath = JsonField.ofNullable(healthCheckPath);
            return this;
        }

        /**
         * The {@code health_check_port} property.
         *
         * @param healthCheckPort the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder healthCheckPort(Integer healthCheckPort) {
            this.healthCheckPort = JsonField.ofNullable(healthCheckPort);
            return this;
        }

        /**
         * Names of secrets from the secret store to use as image pull secrets. Replaces existing
         * pull secrets when set.
         *
         * @param imagePullSecrets the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imagePullSecrets(List<String> imagePullSecrets) {
            this.imagePullSecrets = JsonField.ofNullable(Utils.mutableList(imagePullSecrets));
            return this;
        }

        /**
         * Adds an item to {@code image_pull_secrets}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addImagePullSecretsItem(String item) {
            List<String> items = this.imagePullSecrets.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.imagePullSecrets = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code image_repository} property.
         *
         * @param imageRepository the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imageRepository(String imageRepository) {
            this.imageRepository = JsonField.ofNullable(imageRepository);
            return this;
        }

        /**
         * The {@code image_tag} property.
         *
         * @param imageTag the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imageTag(String imageTag) {
            this.imageTag = JsonField.ofNullable(imageTag);
            return this;
        }

        /**
         * The {@code metrics} property.
         *
         * @param metrics the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder metrics(ContainerAppMetrics metrics) {
            this.metrics = JsonField.ofNullable(metrics);
            return this;
        }

        /**
         * Persistent volumes attached to the container. PATCH semantics: <code>null</code> (omit)
         * leaves existing entries alone; an empty array removes every entry from the spec; a
         * non-empty array replaces the full list.
         *
         * <p>Note: removing an entry does NOT delete the underlying PVC. The operator surfaces
         * <code>PersistenceReady=False</code> (<code>OrphanPersistenceVolumes</code>) listing the
         * now-unreferenced PVCs and leaves them intact so data is never lost by accident. The only
         * way to release the volumes is to delete the <code>ContainerApp</code> itself, at which
         * point owner-reference GC releases the underlying PVs per the StorageClass <code>
         * reclaimPolicy</code>. <code>size</code> and <code>storageClass</code> are immutable per
         * entry — the operator surfaces <code>PersistenceReady=False</code> (<code>
         * ImmutablePersistenceChanged</code>) and refuses to apply the workload until the change is
         * reverted. Adding or removing entries is allowed (subject to the orphan behavior above).
         *
         * @param persistence the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder persistence(List<PersistenceInput> persistence) {
            this.persistence = JsonField.ofNullable(Utils.mutableList(persistence));
            return this;
        }

        /**
         * Adds an item to {@code persistence}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPersistenceItem(PersistenceInput item) {
            List<PersistenceInput> items = this.persistence.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.persistence = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * **Deprecated — use <code>ports</code>.** Ignored by the operator once the spec carries a
         * non-empty <code>ports</code>.
         *
         * @param port the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder port(Integer port) {
            this.port = JsonField.ofNullable(port);
            return this;
        }

        /**
         * Ports the container listens on. PATCH semantics: <code>null</code> (omit) leaves existing
         * entries alone; an empty array clears them, falling back to the deprecated single <code>
         * port</code>; a non-empty array replaces the full list.
         *
         * @param ports the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ports(List<ContainerAppPortInput> ports) {
            this.ports = JsonField.ofNullable(Utils.mutableList(ports));
            return this;
        }

        /**
         * Adds an item to {@code ports}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPortsItem(ContainerAppPortInput item) {
            List<ContainerAppPortInput> items = this.ports.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.ports = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code replicas} property.
         *
         * @param replicas the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder replicas(Integer replicas) {
            this.replicas = JsonField.ofNullable(replicas);
            return this;
        }

        /**
         * The {@code resource_mode} property.
         *
         * @param resourceMode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceMode(ResourceMode resourceMode) {
            this.resourceMode = JsonField.ofNullable(resourceMode);
            return this;
        }

        /**
         * The {@code resource_tier} property.
         *
         * @param resourceTier the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceTier(ResourceTier resourceTier) {
            this.resourceTier = JsonField.ofNullable(resourceTier);
            return this;
        }

        /**
         * If set, the patch will be rejected with 409 Conflict when the live object's
         * resourceVersion differs. Recommended for any UI-driven edit to prevent silent
         * last-write-wins on concurrent modifications.
         *
         * @param resourceVersion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceVersion(String resourceVersion) {
            this.resourceVersion = JsonField.ofNullable(resourceVersion);
            return this;
        }

        /**
         * The {@code secret_refs} property.
         *
         * @param secretRefs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder secretRefs(List<SecretRefInput> secretRefs) {
            this.secretRefs = JsonField.ofNullable(Utils.mutableList(secretRefs));
            return this;
        }

        /**
         * Adds an item to {@code secret_refs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSecretRefsItem(SecretRefInput item) {
            List<SecretRefInput> items = this.secretRefs.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.secretRefs = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code PatchContainerAppCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PatchContainerAppCrdRequestBody build() {
            return new PatchContainerAppCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code PatchContainerAppCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PatchContainerAppCrdRequestBody fromJson(String json) {
        return Utils.parse(json, PatchContainerAppCrdRequestBody.class);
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
