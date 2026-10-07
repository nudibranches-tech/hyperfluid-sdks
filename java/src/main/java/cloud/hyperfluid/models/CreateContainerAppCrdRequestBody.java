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
public final class CreateContainerAppCrdRequestBody {
    @JsonProperty("custom_domains")
    private List<CustomDomainInput> customDomains;

    @JsonProperty("custom_resources")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CustomResourceInput> customResources = JsonField.missing();

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("env")
    private List<EnvVarInput> env;

    @JsonProperty("expose_to_internet")
    private Boolean exposeToInternet;

    @JsonProperty("file_mounts")
    private List<FileMountInput> fileMounts;

    @JsonProperty("health_check_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> healthCheckPath = JsonField.missing();

    @JsonProperty("health_check_port")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> healthCheckPort = JsonField.missing();

    @JsonProperty("image_pull_secrets")
    private List<String> imagePullSecrets;

    @JsonProperty("image_repository")
    private String imageRepository;

    @JsonProperty("image_tag")
    private String imageTag;

    @JsonProperty("metrics")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ContainerAppMetrics> metrics = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("persistence")
    private List<PersistenceInput> persistence;

    @JsonProperty("port")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> port = JsonField.missing();

    @JsonProperty("ports")
    private List<ContainerAppPortInput> ports;

    @JsonProperty("replicas")
    private Integer replicas;

    @JsonProperty("resource_mode")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceMode> resourceMode = JsonField.missing();

    @JsonProperty("resource_tier")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceTier> resourceTier = JsonField.missing();

    @JsonProperty("secret_refs")
    private List<SecretRefInput> secretRefs;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateContainerAppCrdRequestBody() {}

    private CreateContainerAppCrdRequestBody(Builder builder) {
        this.customDomains = Utils.copyList(builder.customDomains);
        this.customResources = builder.customResources;
        this.enabled = builder.enabled;
        this.env = Utils.copyList(builder.env);
        this.exposeToInternet = builder.exposeToInternet;
        this.fileMounts = Utils.copyList(builder.fileMounts);
        this.healthCheckPath = builder.healthCheckPath;
        this.healthCheckPort = builder.healthCheckPort;
        this.imagePullSecrets = Utils.copyList(builder.imagePullSecrets);
        this.imageRepository = builder.imageRepository;
        this.imageTag = builder.imageTag;
        this.metrics = builder.metrics;
        this.name = builder.name;
        this.persistence = Utils.copyList(builder.persistence);
        this.port = builder.port;
        this.ports = Utils.copyList(builder.ports);
        this.replicas = builder.replicas;
        this.resourceMode = builder.resourceMode;
        this.resourceTier = builder.resourceTier;
        this.secretRefs = Utils.copyList(builder.secretRefs);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateContainerAppCrdRequestBody}.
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
        builder.customDomains = Utils.mutableList(customDomains);
        builder.customResources = customResources;
        builder.enabled = enabled;
        builder.env = Utils.mutableList(env);
        builder.exposeToInternet = exposeToInternet;
        builder.fileMounts = Utils.mutableList(fileMounts);
        builder.healthCheckPath = healthCheckPath;
        builder.healthCheckPort = healthCheckPort;
        builder.imagePullSecrets = Utils.mutableList(imagePullSecrets);
        builder.imageRepository = imageRepository;
        builder.imageTag = imageTag;
        builder.metrics = metrics;
        builder.name = name;
        builder.persistence = Utils.mutableList(persistence);
        builder.port = port;
        builder.ports = Utils.mutableList(ports);
        builder.replicas = replicas;
        builder.resourceMode = resourceMode;
        builder.resourceTier = resourceTier;
        builder.secretRefs = Utils.mutableList(secretRefs);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Bring-your-own custom domains. Each FQDN's apex must have a <code>Verified</code> <code>
     * DomainVerification</code> for the operator to provision a route + cert; otherwise the
     * per-domain status sits in <code>PendingVerification</code> until the user completes ownership
     * verification.
     *
     * @return the value, empty when unset
     */
    public Optional<List<CustomDomainInput>> customDomains() {
        return Optional.ofNullable(customDomains);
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
     * The {@code enabled} property.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * The {@code env} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<EnvVarInput>> env() {
        return Optional.ofNullable(env);
    }

    /**
     * Whether to create internet-facing routes (platform host route and custom-domain routes) for
     * this app. Defaults to <code>false</code> — new apps are private by default. When <code>false
     * </code>, the operator keeps the ClusterIP Service so the app is still reachable in-cluster.
     * Set to <code>true</code> to opt into a public endpoint explicitly.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> exposeToInternet() {
        return Optional.ofNullable(exposeToInternet);
    }

    /**
     * Files to mount into the container at startup. Each entry is either an inline literal or a
     * reference to a platform secret. Inline content is hard-capped at 8 KiB per file and 32 KiB
     * total across all entries — file mounts are for small configs, not data.
     *
     * @return the value, empty when unset
     */
    public Optional<List<FileMountInput>> fileMounts() {
        return Optional.ofNullable(fileMounts);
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
     * Names of secrets from the secret store to use as image pull secrets.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> imagePullSecrets() {
        return Optional.ofNullable(imagePullSecrets);
    }

    /**
     * The {@code image_repository} property.
     *
     * @return the value, never null
     */
    public String imageRepository() {
        return Utils.required(imageRepository, "image_repository");
    }

    /**
     * The {@code image_tag} property.
     *
     * @return the value, never null
     */
    public String imageTag() {
        return Utils.required(imageTag, "image_tag");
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
     * Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a
     * hyphen.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Persistent volumes attached to the container. Each entry is reconciled into a <code>
     * PersistentVolumeClaim</code> owned by the <code>ContainerApp</code>. Capped at 8 entries.
     * PVCs are always <code>ReadWriteOnce</code>; <code>size</code> and <code>storageClass</code>
     * are immutable after creation in v1 — volume expansion is not yet supported.
     *
     * @return the value, empty when unset
     */
    public Optional<List<PersistenceInput>> persistence() {
        return Optional.ofNullable(persistence);
    }

    /**
     * **Deprecated — use <code>ports</code>.** Written to the CR only when supplied, so a request
     * that omits it leaves the field off the spec entirely.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> port() {
        return port.asOptional();
    }

    /**
     * Ports the container listens on. When non-empty this replaces <code>port</code>. Only the
     * primary port gets a public route; the others are reachable in-cluster through the app's
     * Service.
     *
     * @return the value, empty when unset
     */
    public Optional<List<ContainerAppPortInput>> ports() {
        return Optional.ofNullable(ports);
    }

    /**
     * The {@code replicas} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> replicas() {
        return Optional.ofNullable(replicas);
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
     * The {@code secret_refs} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<SecretRefInput>> secretRefs() {
        return Optional.ofNullable(secretRefs);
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
        CreateContainerAppCrdRequestBody that = (CreateContainerAppCrdRequestBody) o;
        return Objects.equals(customDomains, that.customDomains)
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
                && Objects.equals(name, that.name)
                && Objects.equals(persistence, that.persistence)
                && Objects.equals(port, that.port)
                && Objects.equals(ports, that.ports)
                && Objects.equals(replicas, that.replicas)
                && Objects.equals(resourceMode, that.resourceMode)
                && Objects.equals(resourceTier, that.resourceTier)
                && Objects.equals(secretRefs, that.secretRefs)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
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
                name,
                persistence,
                port,
                ports,
                replicas,
                resourceMode,
                resourceTier,
                secretRefs,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateContainerAppCrdRequestBody{"
                + "customDomains="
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
                + ", name="
                + name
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
                + ", secretRefs="
                + secretRefs
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateContainerAppCrdRequestBody}. */
    public static final class Builder {
        private List<CustomDomainInput> customDomains;
        private JsonField<CustomResourceInput> customResources = JsonField.missing();
        private Boolean enabled;
        private List<EnvVarInput> env;
        private Boolean exposeToInternet;
        private List<FileMountInput> fileMounts;
        private JsonField<String> healthCheckPath = JsonField.missing();
        private JsonField<Integer> healthCheckPort = JsonField.missing();
        private List<String> imagePullSecrets;
        private String imageRepository;
        private String imageTag;
        private JsonField<ContainerAppMetrics> metrics = JsonField.missing();
        private String name;
        private List<PersistenceInput> persistence;
        private JsonField<Integer> port = JsonField.missing();
        private List<ContainerAppPortInput> ports;
        private Integer replicas;
        private JsonField<ResourceMode> resourceMode = JsonField.missing();
        private JsonField<ResourceTier> resourceTier = JsonField.missing();
        private List<SecretRefInput> secretRefs;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Bring-your-own custom domains. Each FQDN's apex must have a <code>Verified</code> <code>
         * DomainVerification</code> for the operator to provision a route + cert; otherwise the
         * per-domain status sits in <code>PendingVerification</code> until the user completes
         * ownership verification.
         *
         * @param customDomains the value
         * @return this builder
         */
        public Builder customDomains(List<CustomDomainInput> customDomains) {
            this.customDomains = Utils.mutableList(customDomains);
            return this;
        }

        /**
         * Adds an item to {@code custom_domains}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCustomDomainsItem(CustomDomainInput item) {
            if (this.customDomains == null) {
                this.customDomains = new ArrayList<>();
            }
            this.customDomains.add(item);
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
         * The {@code env} property.
         *
         * @param env the value
         * @return this builder
         */
        public Builder env(List<EnvVarInput> env) {
            this.env = Utils.mutableList(env);
            return this;
        }

        /**
         * Adds an item to {@code env}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEnvItem(EnvVarInput item) {
            if (this.env == null) {
                this.env = new ArrayList<>();
            }
            this.env.add(item);
            return this;
        }

        /**
         * Whether to create internet-facing routes (platform host route and custom-domain routes)
         * for this app. Defaults to <code>false</code> — new apps are private by default. When
         * <code>false</code>, the operator keeps the ClusterIP Service so the app is still
         * reachable in-cluster. Set to <code>true</code> to opt into a public endpoint explicitly.
         *
         * @param exposeToInternet the value
         * @return this builder
         */
        public Builder exposeToInternet(Boolean exposeToInternet) {
            this.exposeToInternet = exposeToInternet;
            return this;
        }

        /**
         * Files to mount into the container at startup. Each entry is either an inline literal or a
         * reference to a platform secret. Inline content is hard-capped at 8 KiB per file and 32
         * KiB total across all entries — file mounts are for small configs, not data.
         *
         * @param fileMounts the value
         * @return this builder
         */
        public Builder fileMounts(List<FileMountInput> fileMounts) {
            this.fileMounts = Utils.mutableList(fileMounts);
            return this;
        }

        /**
         * Adds an item to {@code file_mounts}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFileMountsItem(FileMountInput item) {
            if (this.fileMounts == null) {
                this.fileMounts = new ArrayList<>();
            }
            this.fileMounts.add(item);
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
         * Names of secrets from the secret store to use as image pull secrets.
         *
         * @param imagePullSecrets the value
         * @return this builder
         */
        public Builder imagePullSecrets(List<String> imagePullSecrets) {
            this.imagePullSecrets = Utils.mutableList(imagePullSecrets);
            return this;
        }

        /**
         * Adds an item to {@code image_pull_secrets}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addImagePullSecretsItem(String item) {
            if (this.imagePullSecrets == null) {
                this.imagePullSecrets = new ArrayList<>();
            }
            this.imagePullSecrets.add(item);
            return this;
        }

        /**
         * The {@code image_repository} property.
         *
         * @param imageRepository the value
         * @return this builder
         */
        public Builder imageRepository(String imageRepository) {
            this.imageRepository = imageRepository;
            return this;
        }

        /**
         * The {@code image_tag} property.
         *
         * @param imageTag the value
         * @return this builder
         */
        public Builder imageTag(String imageTag) {
            this.imageTag = imageTag;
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
         * Persistent volumes attached to the container. Each entry is reconciled into a <code>
         * PersistentVolumeClaim</code> owned by the <code>ContainerApp</code>. Capped at 8 entries.
         * PVCs are always <code>ReadWriteOnce</code>; <code>size</code> and <code>storageClass
         * </code> are immutable after creation in v1 — volume expansion is not yet supported.
         *
         * @param persistence the value
         * @return this builder
         */
        public Builder persistence(List<PersistenceInput> persistence) {
            this.persistence = Utils.mutableList(persistence);
            return this;
        }

        /**
         * Adds an item to {@code persistence}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPersistenceItem(PersistenceInput item) {
            if (this.persistence == null) {
                this.persistence = new ArrayList<>();
            }
            this.persistence.add(item);
            return this;
        }

        /**
         * **Deprecated — use <code>ports</code>.** Written to the CR only when supplied, so a
         * request that omits it leaves the field off the spec entirely.
         *
         * @param port the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder port(Integer port) {
            this.port = JsonField.ofNullable(port);
            return this;
        }

        /**
         * Ports the container listens on. When non-empty this replaces <code>port</code>. Only the
         * primary port gets a public route; the others are reachable in-cluster through the app's
         * Service.
         *
         * @param ports the value
         * @return this builder
         */
        public Builder ports(List<ContainerAppPortInput> ports) {
            this.ports = Utils.mutableList(ports);
            return this;
        }

        /**
         * Adds an item to {@code ports}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPortsItem(ContainerAppPortInput item) {
            if (this.ports == null) {
                this.ports = new ArrayList<>();
            }
            this.ports.add(item);
            return this;
        }

        /**
         * The {@code replicas} property.
         *
         * @param replicas the value
         * @return this builder
         */
        public Builder replicas(Integer replicas) {
            this.replicas = replicas;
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
         * The {@code secret_refs} property.
         *
         * @param secretRefs the value
         * @return this builder
         */
        public Builder secretRefs(List<SecretRefInput> secretRefs) {
            this.secretRefs = Utils.mutableList(secretRefs);
            return this;
        }

        /**
         * Adds an item to {@code secret_refs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSecretRefsItem(SecretRefInput item) {
            if (this.secretRefs == null) {
                this.secretRefs = new ArrayList<>();
            }
            this.secretRefs.add(item);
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
         * The {@code CreateContainerAppCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateContainerAppCrdRequestBody build() {
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(imageRepository, "image_repository");
            Utils.checkRequired(imageTag, "image_tag");
            Utils.checkRequired(name, "name");
            return new CreateContainerAppCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateContainerAppCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateContainerAppCrdRequestBody fromJson(String json) {
        return Utils.parse(json, CreateContainerAppCrdRequestBody.class);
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
