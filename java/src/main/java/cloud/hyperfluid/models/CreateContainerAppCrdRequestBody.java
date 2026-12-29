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
    @JsonProperty("alert_on_sync_failure")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> alertOnSyncFailure = JsonField.missing();

    @JsonProperty("args")
    private List<String> args;

    @JsonProperty("autoscaling")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AutoscalingSpec> autoscaling = JsonField.missing();

    @JsonProperty("bucket_refs")
    private List<BucketRefInput> bucketRefs;

    @JsonProperty("command")
    private List<String> command;

    @JsonProperty("cron_job")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CronJobInput> cronJob = JsonField.missing();

    @JsonProperty("custom_domains")
    private List<CustomDomainInput> customDomains;

    @JsonProperty("custom_resources")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CustomResourceInput> customResources = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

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

    @JsonProperty("image_digest")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> imageDigest = JsonField.missing();

    @JsonProperty("image_pull_secrets")
    private List<String> imagePullSecrets;

    @JsonProperty("image_repository")
    private String imageRepository;

    @JsonProperty("image_source")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ImageSource> imageSource = JsonField.missing();

    @JsonProperty("image_tag")
    private String imageTag;

    @JsonProperty("init_containers")
    private List<InitContainerInput> initContainers;

    @JsonProperty("metrics")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ContainerAppMetrics> metrics = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("network")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ContainerAppNetworkInput> network = JsonField.missing();

    @JsonProperty("persistence")
    private List<PersistenceInput> persistence;

    @JsonProperty("placement_group")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> placementGroup = JsonField.missing();

    @JsonProperty("port")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> port = JsonField.missing();

    @JsonProperty("port_forward")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> portForward = JsonField.missing();

    @JsonProperty("ports")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<ContainerAppPortInput>> ports = JsonField.missing();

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

    @JsonProperty("slug")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> slug = JsonField.missing();

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("volume_backup")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VolumeBackupInput> volumeBackup = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateContainerAppCrdRequestBody() {}

    private CreateContainerAppCrdRequestBody(Builder builder) {
        this.alertOnSyncFailure = builder.alertOnSyncFailure;
        this.args = Utils.copyList(builder.args);
        this.autoscaling = builder.autoscaling;
        this.bucketRefs = Utils.copyList(builder.bucketRefs);
        this.command = Utils.copyList(builder.command);
        this.cronJob = builder.cronJob;
        this.customDomains = Utils.copyList(builder.customDomains);
        this.customResources = builder.customResources;
        this.description = builder.description;
        this.egress = builder.egress;
        this.enabled = builder.enabled;
        this.env = Utils.copyList(builder.env);
        this.exposeToInternet = builder.exposeToInternet;
        this.fileMounts = Utils.copyList(builder.fileMounts);
        this.healthCheckPath = builder.healthCheckPath;
        this.healthCheckPort = builder.healthCheckPort;
        this.imageDigest = builder.imageDigest;
        this.imagePullSecrets = Utils.copyList(builder.imagePullSecrets);
        this.imageRepository = builder.imageRepository;
        this.imageSource = builder.imageSource;
        this.imageTag = builder.imageTag;
        this.initContainers = Utils.copyList(builder.initContainers);
        this.metrics = builder.metrics;
        this.name = builder.name;
        this.network = builder.network;
        this.persistence = Utils.copyList(builder.persistence);
        this.placementGroup = builder.placementGroup;
        this.port = builder.port;
        this.portForward = builder.portForward;
        this.ports = builder.ports.map(Utils::copyList);
        this.replicas = builder.replicas;
        this.resourceMode = builder.resourceMode;
        this.resourceTier = builder.resourceTier;
        this.secretRefs = Utils.copyList(builder.secretRefs);
        this.slug = builder.slug;
        this.tags = Utils.copyList(builder.tags);
        this.volumeBackup = builder.volumeBackup;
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
        builder.alertOnSyncFailure = alertOnSyncFailure;
        builder.args = Utils.mutableList(args);
        builder.autoscaling = autoscaling;
        builder.bucketRefs = Utils.mutableList(bucketRefs);
        builder.command = Utils.mutableList(command);
        builder.cronJob = cronJob;
        builder.customDomains = Utils.mutableList(customDomains);
        builder.customResources = customResources;
        builder.description = description;
        builder.egress = egress;
        builder.enabled = enabled;
        builder.env = Utils.mutableList(env);
        builder.exposeToInternet = exposeToInternet;
        builder.fileMounts = Utils.mutableList(fileMounts);
        builder.healthCheckPath = healthCheckPath;
        builder.healthCheckPort = healthCheckPort;
        builder.imageDigest = imageDigest;
        builder.imagePullSecrets = Utils.mutableList(imagePullSecrets);
        builder.imageRepository = imageRepository;
        builder.imageSource = imageSource;
        builder.imageTag = imageTag;
        builder.initContainers = Utils.mutableList(initContainers);
        builder.metrics = metrics;
        builder.name = name;
        builder.network = network;
        builder.persistence = Utils.mutableList(persistence);
        builder.placementGroup = placementGroup;
        builder.port = port;
        builder.portForward = portForward;
        builder.ports = ports.map(Utils::mutableList);
        builder.replicas = replicas;
        builder.resourceMode = resourceMode;
        builder.resourceTier = resourceTier;
        builder.secretRefs = Utils.mutableList(secretRefs);
        builder.slug = slug;
        builder.tags = Utils.mutableList(tags);
        builder.volumeBackup = volumeBackup;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * With <code>image_source</code>: whether to create the default "Git sync failed" alert rule.
     * Absent means yes.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> alertOnSyncFailure() {
        return alertOnSyncFailure.asOptional();
    }

    /**
     * Arguments passed to the main container's entrypoint. Empty (or omitted) keeps the image's
     * CMD.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> args() {
        return Optional.ofNullable(args);
    }

    /**
     * The {@code autoscaling} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AutoscalingSpec> autoscaling() {
        return autoscaling.asOptional();
    }

    /**
     * Env vars resolved from a bucket of the organization (endpoint, name, credentials…). See
     * <code>BucketRefInput</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<BucketRefInput>> bucketRefs() {
        return Optional.ofNullable(bucketRefs);
    }

    /**
     * Entrypoint of the main container. Empty (or omitted) keeps the image's ENTRYPOINT.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> command() {
        return Optional.ofNullable(command);
    }

    /**
     * The {@code cron_job} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CronJobInput> cronJob() {
        return cronJob.asOptional();
    }

    /**
     * Bring-your-own custom domains. Each FQDN's apex must have a <code>Verified</code> <code>
     * DomainVerification</code> for the platform to provision a route + cert; otherwise the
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
     * Free-text description, at most 1000 characters. A blank value is the same as leaving it out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code egress} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadEgress> egress() {
        return egress.asOptional();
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
     * </code>, the platform keeps the ClusterIP Service so the app is still reachable in-cluster.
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
     * Content digest (<code>sha256:&lt;64 lowercase hex&gt;</code>) that pins the literal image:
     * the pod runs <code>image_repository:image_tag&#64;image_digest</code>, so what runs is
     * exactly what was built even if the tag moves. Refused with <code>image_source</code>, whose
     * digest comes from <code>hyperfluid.toml</code>. Absent leaves the spec without a digest.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> imageDigest() {
        return imageDigest.asOptional();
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
     * Required unless <code>image_source</code> is set, and refused with it.
     *
     * @return the value, empty when unset
     */
    public Optional<String> imageRepository() {
        return Optional.ofNullable(imageRepository);
    }

    /**
     * The {@code image_source} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ImageSource> imageSource() {
        return imageSource.asOptional();
    }

    /**
     * Required unless <code>image_source</code> is set, and refused with it.
     *
     * @return the value, empty when unset
     */
    public Optional<String> imageTag() {
        return Optional.ofNullable(imageTag);
    }

    /**
     * Init containers, run to completion (in order) before the main container starts. Each inherits
     * the app's resolved env and persistent volumes by default. Capped at 4 entries.
     *
     * @return the value, empty when unset
     */
    public Optional<List<InitContainerInput>> initContainers() {
        return Optional.ofNullable(initContainers);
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
     * Display name shown in the console, at most 255 characters. Several apps may share one; only
     * <code>slug</code> is unique.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code network} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ContainerAppNetworkInput> network() {
        return network.asOptional();
    }

    /**
     * Persistent volumes attached to the container. Capped at 8 entries. PVCs are always <code>
     * ReadWriteOnce</code>; <code>size</code> and <code>storageClass</code> are immutable after
     * creation in v1 — volume expansion is not yet supported.
     *
     * @return the value, empty when unset
     */
    public Optional<List<PersistenceInput>> persistence() {
        return Optional.ofNullable(persistence);
    }

    /**
     * The placement group to run in, <code>shared-pool</code> included: id from <code>
     * GET .../placement-groups?product=ContainerApp</code>. Absent takes the defaults, resolved by
     * the platform when the app is created and never written into the app. A group that does not
     * exist or that the organization may not use is refused with 422 <code>
     * PLACEMENT_GROUP_NOT_USABLE</code>; a volume that would land on storage not serving the group
     * with 422 <code>STORAGE_NOT_SERVING</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> placementGroup() {
        return placementGroup.asOptional();
    }

    /**
     * **Deprecated — use <code>ports</code>.** With <code>ports</code> omitted, it becomes the
     * app's single <code>http</code> port; it is never stored on the app itself.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> port() {
        return port.asOptional();
    }

    /**
     * Port forwarding: <code>true</code> lets principals holding <code>container_app:port_forward
     * </code> on this app open tunnels to its TCP ports with <code>
     * hfctl port-forward app/&lt;slug&gt; &lt;port&gt;</code>. Omit, or <code>false</code>, to keep
     * it off. <code>true</code> is refused with 403 <code>PORT_FORWARD_DISABLED</code> while the
     * platform administrator keeps the <code>container_apps_port_forward</code> rule off.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> portForward() {
        return portForward.asOptional();
    }

    /**
     * Ports the container listens on. When present this replaces <code>port</code>. Omitted along
     * with <code>port</code>, or empty, the app listens on no port, which no other application or
     * internet visitor can reach; an empty array is refused beside <code>port</code>, and either is
     * refused with a health check that has no port to probe. Only the primary port gets a public
     * route; the others are reachable in-cluster through the app's Service.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<ContainerAppPortInput>> ports() {
        return ports.asOptional();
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
     * The app's identifier, unique in its environment, used in its URL and Kubernetes resource
     * names; it cannot change later. Lowercase letters, digits and single hyphens, not starting or
     * ending with a hyphen, at most 49 characters. Derived from <code>name</code> when omitted, so
     * a <code>name</code> that is already a valid slug is used as is.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> slug() {
        return slug.asOptional();
    }

    /**
     * Tags shown on the app, under the platform tag rule: at most 20, none blank, each at most 64
     * bytes, none reserved for the platform.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> tags() {
        return Optional.ofNullable(tags);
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
        CreateContainerAppCrdRequestBody that = (CreateContainerAppCrdRequestBody) o;
        return Objects.equals(alertOnSyncFailure, that.alertOnSyncFailure)
                && Objects.equals(args, that.args)
                && Objects.equals(autoscaling, that.autoscaling)
                && Objects.equals(bucketRefs, that.bucketRefs)
                && Objects.equals(command, that.command)
                && Objects.equals(cronJob, that.cronJob)
                && Objects.equals(customDomains, that.customDomains)
                && Objects.equals(customResources, that.customResources)
                && Objects.equals(description, that.description)
                && Objects.equals(egress, that.egress)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(env, that.env)
                && Objects.equals(exposeToInternet, that.exposeToInternet)
                && Objects.equals(fileMounts, that.fileMounts)
                && Objects.equals(healthCheckPath, that.healthCheckPath)
                && Objects.equals(healthCheckPort, that.healthCheckPort)
                && Objects.equals(imageDigest, that.imageDigest)
                && Objects.equals(imagePullSecrets, that.imagePullSecrets)
                && Objects.equals(imageRepository, that.imageRepository)
                && Objects.equals(imageSource, that.imageSource)
                && Objects.equals(imageTag, that.imageTag)
                && Objects.equals(initContainers, that.initContainers)
                && Objects.equals(metrics, that.metrics)
                && Objects.equals(name, that.name)
                && Objects.equals(network, that.network)
                && Objects.equals(persistence, that.persistence)
                && Objects.equals(placementGroup, that.placementGroup)
                && Objects.equals(port, that.port)
                && Objects.equals(portForward, that.portForward)
                && Objects.equals(ports, that.ports)
                && Objects.equals(replicas, that.replicas)
                && Objects.equals(resourceMode, that.resourceMode)
                && Objects.equals(resourceTier, that.resourceTier)
                && Objects.equals(secretRefs, that.secretRefs)
                && Objects.equals(slug, that.slug)
                && Objects.equals(tags, that.tags)
                && Objects.equals(volumeBackup, that.volumeBackup)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                alertOnSyncFailure,
                args,
                autoscaling,
                bucketRefs,
                command,
                cronJob,
                customDomains,
                customResources,
                description,
                egress,
                enabled,
                env,
                exposeToInternet,
                fileMounts,
                healthCheckPath,
                healthCheckPort,
                imageDigest,
                imagePullSecrets,
                imageRepository,
                imageSource,
                imageTag,
                initContainers,
                metrics,
                name,
                network,
                persistence,
                placementGroup,
                port,
                portForward,
                ports,
                replicas,
                resourceMode,
                resourceTier,
                secretRefs,
                slug,
                tags,
                volumeBackup,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateContainerAppCrdRequestBody{"
                + "alertOnSyncFailure="
                + alertOnSyncFailure
                + ", args="
                + args
                + ", autoscaling="
                + autoscaling
                + ", bucketRefs="
                + bucketRefs
                + ", command="
                + command
                + ", cronJob="
                + cronJob
                + ", customDomains="
                + customDomains
                + ", customResources="
                + customResources
                + ", description="
                + description
                + ", egress="
                + egress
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
                + ", imageDigest="
                + imageDigest
                + ", imagePullSecrets="
                + imagePullSecrets
                + ", imageRepository="
                + imageRepository
                + ", imageSource="
                + imageSource
                + ", imageTag="
                + imageTag
                + ", initContainers="
                + initContainers
                + ", metrics="
                + metrics
                + ", name="
                + name
                + ", network="
                + network
                + ", persistence="
                + persistence
                + ", placementGroup="
                + placementGroup
                + ", port="
                + port
                + ", portForward="
                + portForward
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
                + ", slug="
                + slug
                + ", tags="
                + tags
                + ", volumeBackup="
                + volumeBackup
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateContainerAppCrdRequestBody}. */
    public static final class Builder {
        private JsonField<Boolean> alertOnSyncFailure = JsonField.missing();
        private List<String> args;
        private JsonField<AutoscalingSpec> autoscaling = JsonField.missing();
        private List<BucketRefInput> bucketRefs;
        private List<String> command;
        private JsonField<CronJobInput> cronJob = JsonField.missing();
        private List<CustomDomainInput> customDomains;
        private JsonField<CustomResourceInput> customResources = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private Boolean enabled;
        private List<EnvVarInput> env;
        private Boolean exposeToInternet;
        private List<FileMountInput> fileMounts;
        private JsonField<String> healthCheckPath = JsonField.missing();
        private JsonField<Integer> healthCheckPort = JsonField.missing();
        private JsonField<String> imageDigest = JsonField.missing();
        private List<String> imagePullSecrets;
        private String imageRepository;
        private JsonField<ImageSource> imageSource = JsonField.missing();
        private String imageTag;
        private List<InitContainerInput> initContainers;
        private JsonField<ContainerAppMetrics> metrics = JsonField.missing();
        private String name;
        private JsonField<ContainerAppNetworkInput> network = JsonField.missing();
        private List<PersistenceInput> persistence;
        private JsonField<String> placementGroup = JsonField.missing();
        private JsonField<Integer> port = JsonField.missing();
        private JsonField<Boolean> portForward = JsonField.missing();
        private JsonField<List<ContainerAppPortInput>> ports = JsonField.missing();
        private Integer replicas;
        private JsonField<ResourceMode> resourceMode = JsonField.missing();
        private JsonField<ResourceTier> resourceTier = JsonField.missing();
        private List<SecretRefInput> secretRefs;
        private JsonField<String> slug = JsonField.missing();
        private List<String> tags;
        private JsonField<VolumeBackupInput> volumeBackup = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * With <code>image_source</code>: whether to create the default "Git sync failed" alert
         * rule. Absent means yes.
         *
         * @param alertOnSyncFailure the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder alertOnSyncFailure(Boolean alertOnSyncFailure) {
            this.alertOnSyncFailure = JsonField.ofNullable(alertOnSyncFailure);
            return this;
        }

        /**
         * Arguments passed to the main container's entrypoint. Empty (or omitted) keeps the image's
         * CMD.
         *
         * @param args the value
         * @return this builder
         */
        public Builder args(List<String> args) {
            this.args = Utils.mutableList(args);
            return this;
        }

        /**
         * Adds an item to {@code args}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addArgsItem(String item) {
            if (this.args == null) {
                this.args = new ArrayList<>();
            }
            this.args.add(item);
            return this;
        }

        /**
         * The {@code autoscaling} property.
         *
         * @param autoscaling the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder autoscaling(AutoscalingSpec autoscaling) {
            this.autoscaling = JsonField.ofNullable(autoscaling);
            return this;
        }

        /**
         * Env vars resolved from a bucket of the organization (endpoint, name, credentials…). See
         * <code>BucketRefInput</code>.
         *
         * @param bucketRefs the value
         * @return this builder
         */
        public Builder bucketRefs(List<BucketRefInput> bucketRefs) {
            this.bucketRefs = Utils.mutableList(bucketRefs);
            return this;
        }

        /**
         * Adds an item to {@code bucket_refs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addBucketRefsItem(BucketRefInput item) {
            if (this.bucketRefs == null) {
                this.bucketRefs = new ArrayList<>();
            }
            this.bucketRefs.add(item);
            return this;
        }

        /**
         * Entrypoint of the main container. Empty (or omitted) keeps the image's ENTRYPOINT.
         *
         * @param command the value
         * @return this builder
         */
        public Builder command(List<String> command) {
            this.command = Utils.mutableList(command);
            return this;
        }

        /**
         * Adds an item to {@code command}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCommandItem(String item) {
            if (this.command == null) {
                this.command = new ArrayList<>();
            }
            this.command.add(item);
            return this;
        }

        /**
         * The {@code cron_job} property.
         *
         * @param cronJob the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cronJob(CronJobInput cronJob) {
            this.cronJob = JsonField.ofNullable(cronJob);
            return this;
        }

        /**
         * Bring-your-own custom domains. Each FQDN's apex must have a <code>Verified</code> <code>
         * DomainVerification</code> for the platform to provision a route + cert; otherwise the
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
         * Free-text description, at most 1000 characters. A blank value is the same as leaving it
         * out.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code egress} property.
         *
         * @param egress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egress(WorkloadEgress egress) {
            this.egress = JsonField.ofNullable(egress);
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
         * <code>false</code>, the platform keeps the ClusterIP Service so the app is still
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
         * Content digest (<code>sha256:&lt;64 lowercase hex&gt;</code>) that pins the literal
         * image: the pod runs <code>image_repository:image_tag&#64;image_digest</code>, so what
         * runs is exactly what was built even if the tag moves. Refused with <code>image_source
         * </code>, whose digest comes from <code>hyperfluid.toml</code>. Absent leaves the spec
         * without a digest.
         *
         * @param imageDigest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imageDigest(String imageDigest) {
            this.imageDigest = JsonField.ofNullable(imageDigest);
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
         * Required unless <code>image_source</code> is set, and refused with it.
         *
         * @param imageRepository the value
         * @return this builder
         */
        public Builder imageRepository(String imageRepository) {
            this.imageRepository = imageRepository;
            return this;
        }

        /**
         * The {@code image_source} property.
         *
         * @param imageSource the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imageSource(ImageSource imageSource) {
            this.imageSource = JsonField.ofNullable(imageSource);
            return this;
        }

        /**
         * Required unless <code>image_source</code> is set, and refused with it.
         *
         * @param imageTag the value
         * @return this builder
         */
        public Builder imageTag(String imageTag) {
            this.imageTag = imageTag;
            return this;
        }

        /**
         * Init containers, run to completion (in order) before the main container starts. Each
         * inherits the app's resolved env and persistent volumes by default. Capped at 4 entries.
         *
         * @param initContainers the value
         * @return this builder
         */
        public Builder initContainers(List<InitContainerInput> initContainers) {
            this.initContainers = Utils.mutableList(initContainers);
            return this;
        }

        /**
         * Adds an item to {@code init_containers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addInitContainersItem(InitContainerInput item) {
            if (this.initContainers == null) {
                this.initContainers = new ArrayList<>();
            }
            this.initContainers.add(item);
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
         * Display name shown in the console, at most 255 characters. Several apps may share one;
         * only <code>slug</code> is unique.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code network} property.
         *
         * @param network the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder network(ContainerAppNetworkInput network) {
            this.network = JsonField.ofNullable(network);
            return this;
        }

        /**
         * Persistent volumes attached to the container. Capped at 8 entries. PVCs are always <code>
         * ReadWriteOnce</code>; <code>size</code> and <code>storageClass</code> are immutable after
         * creation in v1 — volume expansion is not yet supported.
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
         * The placement group to run in, <code>shared-pool</code> included: id from <code>
         * GET .../placement-groups?product=ContainerApp</code>. Absent takes the defaults, resolved
         * by the platform when the app is created and never written into the app. A group that does
         * not exist or that the organization may not use is refused with 422 <code>
         * PLACEMENT_GROUP_NOT_USABLE</code>; a volume that would land on storage not serving the
         * group with 422 <code>STORAGE_NOT_SERVING</code>.
         *
         * @param placementGroup the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder placementGroup(String placementGroup) {
            this.placementGroup = JsonField.ofNullable(placementGroup);
            return this;
        }

        /**
         * **Deprecated — use <code>ports</code>.** With <code>ports</code> omitted, it becomes the
         * app's single <code>http</code> port; it is never stored on the app itself.
         *
         * @param port the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder port(Integer port) {
            this.port = JsonField.ofNullable(port);
            return this;
        }

        /**
         * Port forwarding: <code>true</code> lets principals holding <code>
         * container_app:port_forward</code> on this app open tunnels to its TCP ports with <code>
         * hfctl port-forward app/&lt;slug&gt; &lt;port&gt;</code>. Omit, or <code>false</code>, to
         * keep it off. <code>true</code> is refused with 403 <code>PORT_FORWARD_DISABLED</code>
         * while the platform administrator keeps the <code>container_apps_port_forward</code> rule
         * off.
         *
         * @param portForward the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder portForward(Boolean portForward) {
            this.portForward = JsonField.ofNullable(portForward);
            return this;
        }

        /**
         * Ports the container listens on. When present this replaces <code>port</code>. Omitted
         * along with <code>port</code>, or empty, the app listens on no port, which no other
         * application or internet visitor can reach; an empty array is refused beside <code>port
         * </code>, and either is refused with a health check that has no port to probe. Only the
         * primary port gets a public route; the others are reachable in-cluster through the app's
         * Service.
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
         * The app's identifier, unique in its environment, used in its URL and Kubernetes resource
         * names; it cannot change later. Lowercase letters, digits and single hyphens, not starting
         * or ending with a hyphen, at most 49 characters. Derived from <code>name</code> when
         * omitted, so a <code>name</code> that is already a valid slug is used as is.
         *
         * @param slug the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = JsonField.ofNullable(slug);
            return this;
        }

        /**
         * Tags shown on the app, under the platform tag rule: at most 20, none blank, each at most
         * 64 bytes, none reserved for the platform.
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
         * The {@code CreateContainerAppCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateContainerAppCrdRequestBody build() {
            Utils.checkRequired(enabled, "enabled");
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
