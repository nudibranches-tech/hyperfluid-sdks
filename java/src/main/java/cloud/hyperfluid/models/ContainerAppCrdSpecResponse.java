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
public final class ContainerAppCrdSpecResponse {
    @JsonProperty("alert_on_sync_failure")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> alertOnSyncFailure = JsonField.missing();

    @JsonProperty("args")
    private List<String> args;

    @JsonProperty("auth")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AuthSpec> auth = JsonField.missing();

    @JsonProperty("auth_status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ContainerAppAuthStatus> authStatus = JsonField.missing();

    @JsonProperty("autoscaling")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AutoscalingSpec> autoscaling = JsonField.missing();

    @JsonProperty("bonus_cpu_millis")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> bonusCpuMillis = JsonField.missing();

    @JsonProperty("bucket_refs")
    private List<BucketRefSpecResponse> bucketRefs;

    @JsonProperty("command")
    private List<String> command;

    @JsonProperty("cpu_limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cpuLimit = JsonField.missing();

    @JsonProperty("cpu_request")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cpuRequest = JsonField.missing();

    @JsonProperty("cron_job")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CronJobResponse> cronJob = JsonField.missing();

    @JsonProperty("custom_domains")
    private List<CustomDomainResponse> customDomains;

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("entitlement_cpu_millis")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> entitlementCpuMillis = JsonField.missing();

    @JsonProperty("env")
    private List<EnvVarSpecResponse> env;

    @JsonProperty("expose_to_internet")
    private Boolean exposeToInternet;

    @JsonProperty("external_networks")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<ExternalNetworkAttachment>> externalNetworks = JsonField.missing();

    @JsonProperty("external_networks_status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<ExternalNetworkAttachmentStatus>> externalNetworksStatus =
            JsonField.missing();

    @JsonProperty("file_mounts")
    private List<FileMountResponse> fileMounts;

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

    @JsonProperty("image_source_status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ImageSourceStatus> imageSourceStatus = JsonField.missing();

    @JsonProperty("image_tag")
    private String imageTag;

    @JsonProperty("init_containers")
    private List<InitContainerResponse> initContainers;

    @JsonProperty("memory_limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> memoryLimit = JsonField.missing();

    @JsonProperty("memory_limit_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> memoryLimitBytes = JsonField.missing();

    @JsonProperty("memory_request")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> memoryRequest = JsonField.missing();

    @JsonProperty("memory_request_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> memoryRequestBytes = JsonField.missing();

    @JsonProperty("metrics")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ContainerAppMetrics> metrics = JsonField.missing();

    @JsonProperty("persistence")
    private List<PersistenceResponse> persistence;

    @JsonProperty("placement_group")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> placementGroup = JsonField.missing();

    @JsonProperty("port")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> port = JsonField.missing();

    @JsonProperty("port_forward")
    private Boolean portForward;

    @JsonProperty("port_forward_allowed")
    private Boolean portForwardAllowed;

    @JsonProperty("ports")
    private List<ContainerAppPortResponse> ports;

    @JsonProperty("replicas")
    private Integer replicas;

    @JsonProperty("resource_mode")
    private ResourceMode resourceMode;

    @JsonProperty("resource_tier")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceTier> resourceTier = JsonField.missing();

    @JsonProperty("resource_version")
    private String resourceVersion;

    @JsonProperty("rightsizing")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RightsizingSuggestionResponse> rightsizing = JsonField.missing();

    @JsonProperty("secret_refs")
    private List<SecretRefSpecResponse> secretRefs;

    @JsonProperty("tag_is_floating")
    private Boolean tagIsFloating;

    @JsonProperty("volume_backup_enabled")
    private Boolean volumeBackupEnabled;

    @JsonProperty("volume_backup_target")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> volumeBackupTarget = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ContainerAppCrdSpecResponse() {}

    private ContainerAppCrdSpecResponse(Builder builder) {
        this.alertOnSyncFailure = builder.alertOnSyncFailure;
        this.args = Utils.copyList(builder.args);
        this.auth = builder.auth;
        this.authStatus = builder.authStatus;
        this.autoscaling = builder.autoscaling;
        this.bonusCpuMillis = builder.bonusCpuMillis;
        this.bucketRefs = Utils.copyList(builder.bucketRefs);
        this.command = Utils.copyList(builder.command);
        this.cpuLimit = builder.cpuLimit;
        this.cpuRequest = builder.cpuRequest;
        this.cronJob = builder.cronJob;
        this.customDomains = Utils.copyList(builder.customDomains);
        this.enabled = builder.enabled;
        this.entitlementCpuMillis = builder.entitlementCpuMillis;
        this.env = Utils.copyList(builder.env);
        this.exposeToInternet = builder.exposeToInternet;
        this.externalNetworks = builder.externalNetworks.map(Utils::copyList);
        this.externalNetworksStatus = builder.externalNetworksStatus.map(Utils::copyList);
        this.fileMounts = Utils.copyList(builder.fileMounts);
        this.healthCheckPath = builder.healthCheckPath;
        this.healthCheckPort = builder.healthCheckPort;
        this.imageDigest = builder.imageDigest;
        this.imagePullSecrets = Utils.copyList(builder.imagePullSecrets);
        this.imageRepository = builder.imageRepository;
        this.imageSource = builder.imageSource;
        this.imageSourceStatus = builder.imageSourceStatus;
        this.imageTag = builder.imageTag;
        this.initContainers = Utils.copyList(builder.initContainers);
        this.memoryLimit = builder.memoryLimit;
        this.memoryLimitBytes = builder.memoryLimitBytes;
        this.memoryRequest = builder.memoryRequest;
        this.memoryRequestBytes = builder.memoryRequestBytes;
        this.metrics = builder.metrics;
        this.persistence = Utils.copyList(builder.persistence);
        this.placementGroup = builder.placementGroup;
        this.port = builder.port;
        this.portForward = builder.portForward;
        this.portForwardAllowed = builder.portForwardAllowed;
        this.ports = Utils.copyList(builder.ports);
        this.replicas = builder.replicas;
        this.resourceMode = builder.resourceMode;
        this.resourceTier = builder.resourceTier;
        this.resourceVersion = builder.resourceVersion;
        this.rightsizing = builder.rightsizing;
        this.secretRefs = Utils.copyList(builder.secretRefs);
        this.tagIsFloating = builder.tagIsFloating;
        this.volumeBackupEnabled = builder.volumeBackupEnabled;
        this.volumeBackupTarget = builder.volumeBackupTarget;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ContainerAppCrdSpecResponse}.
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
        builder.auth = auth;
        builder.authStatus = authStatus;
        builder.autoscaling = autoscaling;
        builder.bonusCpuMillis = bonusCpuMillis;
        builder.bucketRefs = Utils.mutableList(bucketRefs);
        builder.command = Utils.mutableList(command);
        builder.cpuLimit = cpuLimit;
        builder.cpuRequest = cpuRequest;
        builder.cronJob = cronJob;
        builder.customDomains = Utils.mutableList(customDomains);
        builder.enabled = enabled;
        builder.entitlementCpuMillis = entitlementCpuMillis;
        builder.env = Utils.mutableList(env);
        builder.exposeToInternet = exposeToInternet;
        builder.externalNetworks = externalNetworks.map(Utils::mutableList);
        builder.externalNetworksStatus = externalNetworksStatus.map(Utils::mutableList);
        builder.fileMounts = Utils.mutableList(fileMounts);
        builder.healthCheckPath = healthCheckPath;
        builder.healthCheckPort = healthCheckPort;
        builder.imageDigest = imageDigest;
        builder.imagePullSecrets = Utils.mutableList(imagePullSecrets);
        builder.imageRepository = imageRepository;
        builder.imageSource = imageSource;
        builder.imageSourceStatus = imageSourceStatus;
        builder.imageTag = imageTag;
        builder.initContainers = Utils.mutableList(initContainers);
        builder.memoryLimit = memoryLimit;
        builder.memoryLimitBytes = memoryLimitBytes;
        builder.memoryRequest = memoryRequest;
        builder.memoryRequestBytes = memoryRequestBytes;
        builder.metrics = metrics;
        builder.persistence = Utils.mutableList(persistence);
        builder.placementGroup = placementGroup;
        builder.port = port;
        builder.portForward = portForward;
        builder.portForwardAllowed = portForwardAllowed;
        builder.ports = Utils.mutableList(ports);
        builder.replicas = replicas;
        builder.resourceMode = resourceMode;
        builder.resourceTier = resourceTier;
        builder.resourceVersion = resourceVersion;
        builder.rightsizing = rightsizing;
        builder.secretRefs = Utils.mutableList(secretRefs);
        builder.tagIsFloating = tagIsFloating;
        builder.volumeBackupEnabled = volumeBackupEnabled;
        builder.volumeBackupTarget = volumeBackupTarget;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * With <code>image_source</code>: whether the default "Git sync failed" alert rule is wanted.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> alertOnSyncFailure() {
        return alertOnSyncFailure.asOptional();
    }

    /**
     * Main container arguments override. Empty = the image's CMD.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> args() {
        return Optional.ofNullable(args);
    }

    /**
     * The {@code auth} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AuthSpec> auth() {
        return auth.asOptional();
    }

    /**
     * The {@code auth_status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ContainerAppAuthStatus> authStatus() {
        return authStatus.asOptional();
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
     * The free burst above the sold envelope, in millicores (<code>
     * cpu_limit millis - entitlement_cpu_millis</code>), read directly off the live <code>cpu_limit
     * </code>/entitlement — not re-derived from <code>CaasTierConfig</code> ratios, which would be
     * undefined for a <code>resource_tier: null</code> app. <code>None</code> when the spec renders
     * no explicit CPU limit (nothing to compute a ceiling from) or failed to parse.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> bonusCpuMillis() {
        return bonusCpuMillis.asOptional();
    }

    /**
     * The {@code bucket_refs} property.
     *
     * @return the value, never null
     */
    public List<BucketRefSpecResponse> bucketRefs() {
        return Utils.required(bucketRefs, "bucket_refs");
    }

    /**
     * Main container entrypoint override. Empty = the image's ENTRYPOINT.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> command() {
        return Optional.ofNullable(command);
    }

    /**
     * The {@code cpu_limit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cpuLimit() {
        return cpuLimit.asOptional();
    }

    /**
     * The {@code cpu_request} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cpuRequest() {
        return cpuRequest.asOptional();
    }

    /**
     * The {@code cron_job} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CronJobResponse> cronJob() {
        return cronJob.asOptional();
    }

    /**
     * The {@code custom_domains} property.
     *
     * @return the value, never null
     */
    public List<CustomDomainResponse> customDomains() {
        return Utils.required(customDomains, "custom_domains");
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
     * What this app's live CRD spec sells, in millicores — <code>resources.entitlement.cpu</code>
     * via <code>footprint_from_spec</code> (ADR-0012 <code>× replicas</code>), with the same
     * pre-#3628 fallback to <code>resources.requests.cpu</code> <code>footprint_from_spec</code>
     * applies. Populated even when <code>resource_tier</code> is <code>None</code> (a legacy CRD or
     * a custom entitlement that doesn't match any tier on the table exactly) — self-sufficient for
     * the detail screen so it never has to invent a sold number from the catalog (#3631). <code>
     * None</code> only when the live spec itself failed to parse.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> entitlementCpuMillis() {
        return entitlementCpuMillis.asOptional();
    }

    /**
     * The {@code env} property.
     *
     * @return the value, never null
     */
    public List<EnvVarSpecResponse> env() {
        return Utils.required(env, "env");
    }

    /**
     * Whether internet-facing routes are enabled for this app. Reflects the live CRD value so the
     * edit dialog can prefill the current state.
     *
     * @return the value, never null
     */
    public Boolean exposeToInternet() {
        return Utils.required(exposeToInternet, "expose_to_internet");
    }

    /**
     * The external networks (ADR-0093) the app is attached to, as written in <code>
     * spec.network.externalNetworks</code>. Absent when none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<ExternalNetworkAttachment>> externalNetworks() {
        return externalNetworks.asOptional();
    }

    /**
     * What the operator observes of each attachment (<code>status.externalNetworks</code>): the
     * range carved, the pods' addresses, the rules digest and the <code>Attached</code> condition.
     * Absent until it reports.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<ExternalNetworkAttachmentStatus>> externalNetworksStatus() {
        return externalNetworksStatus.asOptional();
    }

    /**
     * The {@code file_mounts} property.
     *
     * @return the value, never null
     */
    public List<FileMountResponse> fileMounts() {
        return Utils.required(fileMounts, "file_mounts");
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
     * Digest the main image is pinned to, when there is one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> imageDigest() {
        return imageDigest.asOptional();
    }

    /**
     * The {@code image_pull_secrets} property.
     *
     * @return the value, never null
     */
    public List<String> imagePullSecrets() {
        return Utils.required(imagePullSecrets, "image_pull_secrets");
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
     * The {@code image_source} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ImageSource> imageSource() {
        return imageSource.asOptional();
    }

    /**
     * The {@code image_source_status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ImageSourceStatus> imageSourceStatus() {
        return imageSourceStatus.asOptional();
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
     * Init containers, run to completion (in order) before the main container starts. Defaults to
     * empty so a newer hfctl (or any other generated client) talking to a server that predates this
     * field does not fail to deserialize the response.
     *
     * @return the value, empty when unset
     */
    public Optional<List<InitContainerResponse>> initContainers() {
        return Optional.ofNullable(initContainers);
    }

    /**
     * The {@code memory_limit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> memoryLimit() {
        return memoryLimit.asOptional();
    }

    /**
     * <code>memory_limit</code> as exact bytes — the ceiling a replica is killed at. Equal to
     * <code>memory_request_bytes</code> for every tier (RAM gets no burst headroom: it is
     * incompressible, so headroom above the reservation would only make the pod evictable under
     * pressure); reported separately so a spec where the two do differ is shown as it is. <code>
     * None</code> when the spec declares no memory limit or the quantity failed to parse.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> memoryLimitBytes() {
        return memoryLimitBytes.asOptional();
    }

    /**
     * The {@code memory_request} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> memoryRequest() {
        return memoryRequest.asOptional();
    }

    /**
     * <code>memory_request</code> as exact bytes — what this replica is guaranteed, and (under the
     * tier model, where memory <code>limit == request</code>) what was sold. Same rationale as
     * <code>entitlement_cpu_millis</code>: the detail screen draws live working-set bytes against
     * this figure, so it is handed over in the metric's own unit instead of as a <code>"256Mi"
     * </code> string the frontend would have to parse. <code>None</code> when the spec declares no
     * memory request or the quantity failed to parse.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> memoryRequestBytes() {
        return memoryRequestBytes.asOptional();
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
     * The {@code persistence} property.
     *
     * @return the value, never null
     */
    public List<PersistenceResponse> persistence() {
        return Utils.required(persistence, "persistence");
    }

    /**
     * The placement group the owner chose (ADR-0070 D5), <code>spec.placementGroup</code>. <code>
     * None</code>: the app takes the defaults (where it runs is in the app's <code>placement</code>
     * ).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> placementGroup() {
        return placementGroup.asOptional();
    }

    /**
     * **Deprecated — read <code>ports</code>.** The primary port, or the raw <code>network.port
     * </code> for an app that predates <code>ports</code>. <code>null</code> once neither exists —
     * a raw TCP/UDP app has no port to single out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> port() {
        return port.asOptional();
    }

    /**
     * Whether port forwarding (<code>spec.portForward</code>, ADR-0062) is on for this app:
     * principals holding <code>container_app:port_forward</code> on it can open tunnels to its TCP
     * ports. Tunnels open only while the platform's rules allow them too (<code>
     * port_forward_allowed</code>). Absent (an older console) reads as off.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> portForward() {
        return Optional.ofNullable(portForward);
    }

    /**
     * Whether the platform allows port forwarding for this app's organization: the effective <code>
     * container_apps_port_forward</code> security rule, which folds in the platform-wide <code>
     * port_forward</code> rule and the availability. Off means a platform administrator must allow
     * it before the owner's flag (<code>port_forward</code>) can take effect. Read-only, never
     * accepted as input. An older console does not send it.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> portForwardAllowed() {
        return Optional.ofNullable(portForwardAllowed);
    }

    /**
     * Every port the app publishes, with the deprecated single-<code>port</code> form already
     * folded in — an app that has never been edited since <code>ports</code> landed still reports
     * one entry here.
     *
     * @return the value, never null
     */
    public List<ContainerAppPortResponse> ports() {
        return Utils.required(ports, "ports");
    }

    /**
     * Replicas of a Deployment app; 0 for a CronJob app, which keeps none running between its runs.
     *
     * @return the value, never null
     */
    public Integer replicas() {
        return Utils.required(replicas, "replicas");
    }

    /**
     * The {@code resource_mode} property.
     *
     * @return the value, never null
     */
    public ResourceMode resourceMode() {
        return Utils.required(resourceMode, "resource_mode");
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
     * Opaque concurrency token for this object's **spec**, to be round-tripped verbatim as <code>
     * resource_version</code> in PATCH requests; the server returns 409 Conflict when someone else
     * has edited the spec in the meantime.
     *
     * <p>It carries <code>metadata.generation</code>, not <code>metadata.resourceVersion</code>,
     * and the difference is the whole point: the operator writes <code>.status</code> on every
     * reconcile, which bumps <code>resourceVersion</code> without touching the spec. Keying the
     * check on <code>resourceVersion</code> meant a busy app — a crashlooping one reconciles every
     * few seconds — invalidated the token between the read and the user pressing Save, so the edit
     * was rejected as a conflict with a change that had never happened. <code>generation</code>
     * advances only when <code>.spec</code> does, which is exactly the thing two editors can race
     * on. The field name is kept for wire compatibility; treat the value as opaque.
     *
     * @return the value, never null
     */
    public String resourceVersion() {
        return Utils.required(resourceVersion, "resource_version");
    }

    /**
     * The {@code rightsizing} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RightsizingSuggestionResponse> rightsizing() {
        return rightsizing.asOptional();
    }

    /**
     * The {@code secret_refs} property.
     *
     * @return the value, never null
     */
    public List<SecretRefSpecResponse> secretRefs() {
        return Utils.required(secretRefs, "secret_refs");
    }

    /**
     * Whether <code>image_tag</code> is a floating tag (<code>latest</code>, or a bare major or
     * major.minor tag like <code>15</code>/<code>15.0</code>) that the upstream image can re-push
     * under the same name. A tag like that never really pins a build: later patches, security fixes
     * included, can land under it silently. Computed on the server, so clients never need their own
     * copy of this check.
     *
     * @return the value, never null
     */
    public Boolean tagIsFloating() {
        return Utils.required(tagIsFloating, "tag_is_floating");
    }

    /**
     * Whether the app's volumes are backed up (ADR-0063 D2): its <code>volumeBackup</code> choice,
     * or always for the source-control forge.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> volumeBackupEnabled() {
        return Optional.ofNullable(volumeBackupEnabled);
    }

    /**
     * The backup target (its name) the app's volume points go to, <code>null</code> for the
     * platform's placement. Never set for the source-control forge.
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
        ContainerAppCrdSpecResponse that = (ContainerAppCrdSpecResponse) o;
        return Objects.equals(alertOnSyncFailure, that.alertOnSyncFailure)
                && Objects.equals(args, that.args)
                && Objects.equals(auth, that.auth)
                && Objects.equals(authStatus, that.authStatus)
                && Objects.equals(autoscaling, that.autoscaling)
                && Objects.equals(bonusCpuMillis, that.bonusCpuMillis)
                && Objects.equals(bucketRefs, that.bucketRefs)
                && Objects.equals(command, that.command)
                && Objects.equals(cpuLimit, that.cpuLimit)
                && Objects.equals(cpuRequest, that.cpuRequest)
                && Objects.equals(cronJob, that.cronJob)
                && Objects.equals(customDomains, that.customDomains)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(entitlementCpuMillis, that.entitlementCpuMillis)
                && Objects.equals(env, that.env)
                && Objects.equals(exposeToInternet, that.exposeToInternet)
                && Objects.equals(externalNetworks, that.externalNetworks)
                && Objects.equals(externalNetworksStatus, that.externalNetworksStatus)
                && Objects.equals(fileMounts, that.fileMounts)
                && Objects.equals(healthCheckPath, that.healthCheckPath)
                && Objects.equals(healthCheckPort, that.healthCheckPort)
                && Objects.equals(imageDigest, that.imageDigest)
                && Objects.equals(imagePullSecrets, that.imagePullSecrets)
                && Objects.equals(imageRepository, that.imageRepository)
                && Objects.equals(imageSource, that.imageSource)
                && Objects.equals(imageSourceStatus, that.imageSourceStatus)
                && Objects.equals(imageTag, that.imageTag)
                && Objects.equals(initContainers, that.initContainers)
                && Objects.equals(memoryLimit, that.memoryLimit)
                && Objects.equals(memoryLimitBytes, that.memoryLimitBytes)
                && Objects.equals(memoryRequest, that.memoryRequest)
                && Objects.equals(memoryRequestBytes, that.memoryRequestBytes)
                && Objects.equals(metrics, that.metrics)
                && Objects.equals(persistence, that.persistence)
                && Objects.equals(placementGroup, that.placementGroup)
                && Objects.equals(port, that.port)
                && Objects.equals(portForward, that.portForward)
                && Objects.equals(portForwardAllowed, that.portForwardAllowed)
                && Objects.equals(ports, that.ports)
                && Objects.equals(replicas, that.replicas)
                && Objects.equals(resourceMode, that.resourceMode)
                && Objects.equals(resourceTier, that.resourceTier)
                && Objects.equals(resourceVersion, that.resourceVersion)
                && Objects.equals(rightsizing, that.rightsizing)
                && Objects.equals(secretRefs, that.secretRefs)
                && Objects.equals(tagIsFloating, that.tagIsFloating)
                && Objects.equals(volumeBackupEnabled, that.volumeBackupEnabled)
                && Objects.equals(volumeBackupTarget, that.volumeBackupTarget)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                alertOnSyncFailure,
                args,
                auth,
                authStatus,
                autoscaling,
                bonusCpuMillis,
                bucketRefs,
                command,
                cpuLimit,
                cpuRequest,
                cronJob,
                customDomains,
                enabled,
                entitlementCpuMillis,
                env,
                exposeToInternet,
                externalNetworks,
                externalNetworksStatus,
                fileMounts,
                healthCheckPath,
                healthCheckPort,
                imageDigest,
                imagePullSecrets,
                imageRepository,
                imageSource,
                imageSourceStatus,
                imageTag,
                initContainers,
                memoryLimit,
                memoryLimitBytes,
                memoryRequest,
                memoryRequestBytes,
                metrics,
                persistence,
                placementGroup,
                port,
                portForward,
                portForwardAllowed,
                ports,
                replicas,
                resourceMode,
                resourceTier,
                resourceVersion,
                rightsizing,
                secretRefs,
                tagIsFloating,
                volumeBackupEnabled,
                volumeBackupTarget,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ContainerAppCrdSpecResponse{"
                + "alertOnSyncFailure="
                + alertOnSyncFailure
                + ", args="
                + args
                + ", auth="
                + auth
                + ", authStatus="
                + authStatus
                + ", autoscaling="
                + autoscaling
                + ", bonusCpuMillis="
                + bonusCpuMillis
                + ", bucketRefs="
                + bucketRefs
                + ", command="
                + command
                + ", cpuLimit="
                + cpuLimit
                + ", cpuRequest="
                + cpuRequest
                + ", cronJob="
                + cronJob
                + ", customDomains="
                + customDomains
                + ", enabled="
                + enabled
                + ", entitlementCpuMillis="
                + entitlementCpuMillis
                + ", env="
                + env
                + ", exposeToInternet="
                + exposeToInternet
                + ", externalNetworks="
                + externalNetworks
                + ", externalNetworksStatus="
                + externalNetworksStatus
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
                + ", imageSourceStatus="
                + imageSourceStatus
                + ", imageTag="
                + imageTag
                + ", initContainers="
                + initContainers
                + ", memoryLimit="
                + memoryLimit
                + ", memoryLimitBytes="
                + memoryLimitBytes
                + ", memoryRequest="
                + memoryRequest
                + ", memoryRequestBytes="
                + memoryRequestBytes
                + ", metrics="
                + metrics
                + ", persistence="
                + persistence
                + ", placementGroup="
                + placementGroup
                + ", port="
                + port
                + ", portForward="
                + portForward
                + ", portForwardAllowed="
                + portForwardAllowed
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
                + ", rightsizing="
                + rightsizing
                + ", secretRefs="
                + secretRefs
                + ", tagIsFloating="
                + tagIsFloating
                + ", volumeBackupEnabled="
                + volumeBackupEnabled
                + ", volumeBackupTarget="
                + volumeBackupTarget
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ContainerAppCrdSpecResponse}. */
    public static final class Builder {
        private JsonField<Boolean> alertOnSyncFailure = JsonField.missing();
        private List<String> args;
        private JsonField<AuthSpec> auth = JsonField.missing();
        private JsonField<ContainerAppAuthStatus> authStatus = JsonField.missing();
        private JsonField<AutoscalingSpec> autoscaling = JsonField.missing();
        private JsonField<Long> bonusCpuMillis = JsonField.missing();
        private List<BucketRefSpecResponse> bucketRefs;
        private List<String> command;
        private JsonField<String> cpuLimit = JsonField.missing();
        private JsonField<String> cpuRequest = JsonField.missing();
        private JsonField<CronJobResponse> cronJob = JsonField.missing();
        private List<CustomDomainResponse> customDomains;
        private Boolean enabled;
        private JsonField<Long> entitlementCpuMillis = JsonField.missing();
        private List<EnvVarSpecResponse> env;
        private Boolean exposeToInternet;
        private JsonField<List<ExternalNetworkAttachment>> externalNetworks = JsonField.missing();
        private JsonField<List<ExternalNetworkAttachmentStatus>> externalNetworksStatus =
                JsonField.missing();
        private List<FileMountResponse> fileMounts;
        private JsonField<String> healthCheckPath = JsonField.missing();
        private JsonField<Integer> healthCheckPort = JsonField.missing();
        private JsonField<String> imageDigest = JsonField.missing();
        private List<String> imagePullSecrets;
        private String imageRepository;
        private JsonField<ImageSource> imageSource = JsonField.missing();
        private JsonField<ImageSourceStatus> imageSourceStatus = JsonField.missing();
        private String imageTag;
        private List<InitContainerResponse> initContainers;
        private JsonField<String> memoryLimit = JsonField.missing();
        private JsonField<Long> memoryLimitBytes = JsonField.missing();
        private JsonField<String> memoryRequest = JsonField.missing();
        private JsonField<Long> memoryRequestBytes = JsonField.missing();
        private JsonField<ContainerAppMetrics> metrics = JsonField.missing();
        private List<PersistenceResponse> persistence;
        private JsonField<String> placementGroup = JsonField.missing();
        private JsonField<Integer> port = JsonField.missing();
        private Boolean portForward;
        private Boolean portForwardAllowed;
        private List<ContainerAppPortResponse> ports;
        private Integer replicas;
        private ResourceMode resourceMode;
        private JsonField<ResourceTier> resourceTier = JsonField.missing();
        private String resourceVersion;
        private JsonField<RightsizingSuggestionResponse> rightsizing = JsonField.missing();
        private List<SecretRefSpecResponse> secretRefs;
        private Boolean tagIsFloating;
        private Boolean volumeBackupEnabled;
        private JsonField<String> volumeBackupTarget = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * With <code>image_source</code>: whether the default "Git sync failed" alert rule is
         * wanted.
         *
         * @param alertOnSyncFailure the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder alertOnSyncFailure(Boolean alertOnSyncFailure) {
            this.alertOnSyncFailure = JsonField.ofNullable(alertOnSyncFailure);
            return this;
        }

        /**
         * Main container arguments override. Empty = the image's CMD.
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
         * The {@code auth} property.
         *
         * @param auth the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder auth(AuthSpec auth) {
            this.auth = JsonField.ofNullable(auth);
            return this;
        }

        /**
         * The {@code auth_status} property.
         *
         * @param authStatus the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder authStatus(ContainerAppAuthStatus authStatus) {
            this.authStatus = JsonField.ofNullable(authStatus);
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
         * The free burst above the sold envelope, in millicores (<code>
         * cpu_limit millis - entitlement_cpu_millis</code>), read directly off the live <code>
         * cpu_limit</code>/entitlement — not re-derived from <code>CaasTierConfig</code> ratios,
         * which would be undefined for a <code>resource_tier: null</code> app. <code>None</code>
         * when the spec renders no explicit CPU limit (nothing to compute a ceiling from) or failed
         * to parse.
         *
         * @param bonusCpuMillis the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bonusCpuMillis(Long bonusCpuMillis) {
            this.bonusCpuMillis = JsonField.ofNullable(bonusCpuMillis);
            return this;
        }

        /**
         * The {@code bucket_refs} property.
         *
         * @param bucketRefs the value
         * @return this builder
         */
        public Builder bucketRefs(List<BucketRefSpecResponse> bucketRefs) {
            this.bucketRefs = Utils.mutableList(bucketRefs);
            return this;
        }

        /**
         * Adds an item to {@code bucket_refs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addBucketRefsItem(BucketRefSpecResponse item) {
            if (this.bucketRefs == null) {
                this.bucketRefs = new ArrayList<>();
            }
            this.bucketRefs.add(item);
            return this;
        }

        /**
         * Main container entrypoint override. Empty = the image's ENTRYPOINT.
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
         * The {@code cpu_limit} property.
         *
         * @param cpuLimit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cpuLimit(String cpuLimit) {
            this.cpuLimit = JsonField.ofNullable(cpuLimit);
            return this;
        }

        /**
         * The {@code cpu_request} property.
         *
         * @param cpuRequest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cpuRequest(String cpuRequest) {
            this.cpuRequest = JsonField.ofNullable(cpuRequest);
            return this;
        }

        /**
         * The {@code cron_job} property.
         *
         * @param cronJob the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cronJob(CronJobResponse cronJob) {
            this.cronJob = JsonField.ofNullable(cronJob);
            return this;
        }

        /**
         * The {@code custom_domains} property.
         *
         * @param customDomains the value
         * @return this builder
         */
        public Builder customDomains(List<CustomDomainResponse> customDomains) {
            this.customDomains = Utils.mutableList(customDomains);
            return this;
        }

        /**
         * Adds an item to {@code custom_domains}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCustomDomainsItem(CustomDomainResponse item) {
            if (this.customDomains == null) {
                this.customDomains = new ArrayList<>();
            }
            this.customDomains.add(item);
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
         * What this app's live CRD spec sells, in millicores — <code>resources.entitlement.cpu
         * </code> via <code>footprint_from_spec</code> (ADR-0012 <code>× replicas</code>), with the
         * same pre-#3628 fallback to <code>resources.requests.cpu</code> <code>footprint_from_spec
         * </code> applies. Populated even when <code>resource_tier</code> is <code>None</code> (a
         * legacy CRD or a custom entitlement that doesn't match any tier on the table exactly) —
         * self-sufficient for the detail screen so it never has to invent a sold number from the
         * catalog (#3631). <code>None</code> only when the live spec itself failed to parse.
         *
         * @param entitlementCpuMillis the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder entitlementCpuMillis(Long entitlementCpuMillis) {
            this.entitlementCpuMillis = JsonField.ofNullable(entitlementCpuMillis);
            return this;
        }

        /**
         * The {@code env} property.
         *
         * @param env the value
         * @return this builder
         */
        public Builder env(List<EnvVarSpecResponse> env) {
            this.env = Utils.mutableList(env);
            return this;
        }

        /**
         * Adds an item to {@code env}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEnvItem(EnvVarSpecResponse item) {
            if (this.env == null) {
                this.env = new ArrayList<>();
            }
            this.env.add(item);
            return this;
        }

        /**
         * Whether internet-facing routes are enabled for this app. Reflects the live CRD value so
         * the edit dialog can prefill the current state.
         *
         * @param exposeToInternet the value
         * @return this builder
         */
        public Builder exposeToInternet(Boolean exposeToInternet) {
            this.exposeToInternet = exposeToInternet;
            return this;
        }

        /**
         * The external networks (ADR-0093) the app is attached to, as written in <code>
         * spec.network.externalNetworks</code>. Absent when none.
         *
         * @param externalNetworks the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder externalNetworks(List<ExternalNetworkAttachment> externalNetworks) {
            this.externalNetworks = JsonField.ofNullable(Utils.mutableList(externalNetworks));
            return this;
        }

        /**
         * Adds an item to {@code external_networks}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExternalNetworksItem(ExternalNetworkAttachment item) {
            List<ExternalNetworkAttachment> items = this.externalNetworks.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.externalNetworks = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * What the operator observes of each attachment (<code>status.externalNetworks</code>): the
         * range carved, the pods' addresses, the rules digest and the <code>Attached</code>
         * condition. Absent until it reports.
         *
         * @param externalNetworksStatus the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder externalNetworksStatus(
                List<ExternalNetworkAttachmentStatus> externalNetworksStatus) {
            this.externalNetworksStatus =
                    JsonField.ofNullable(Utils.mutableList(externalNetworksStatus));
            return this;
        }

        /**
         * Adds an item to {@code external_networks_status}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExternalNetworksStatusItem(ExternalNetworkAttachmentStatus item) {
            List<ExternalNetworkAttachmentStatus> items = this.externalNetworksStatus.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.externalNetworksStatus = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code file_mounts} property.
         *
         * @param fileMounts the value
         * @return this builder
         */
        public Builder fileMounts(List<FileMountResponse> fileMounts) {
            this.fileMounts = Utils.mutableList(fileMounts);
            return this;
        }

        /**
         * Adds an item to {@code file_mounts}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFileMountsItem(FileMountResponse item) {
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
         * Digest the main image is pinned to, when there is one.
         *
         * @param imageDigest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imageDigest(String imageDigest) {
            this.imageDigest = JsonField.ofNullable(imageDigest);
            return this;
        }

        /**
         * The {@code image_pull_secrets} property.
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
         * The {@code image_source_status} property.
         *
         * @param imageSourceStatus the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imageSourceStatus(ImageSourceStatus imageSourceStatus) {
            this.imageSourceStatus = JsonField.ofNullable(imageSourceStatus);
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
         * Init containers, run to completion (in order) before the main container starts. Defaults
         * to empty so a newer hfctl (or any other generated client) talking to a server that
         * predates this field does not fail to deserialize the response.
         *
         * @param initContainers the value
         * @return this builder
         */
        public Builder initContainers(List<InitContainerResponse> initContainers) {
            this.initContainers = Utils.mutableList(initContainers);
            return this;
        }

        /**
         * Adds an item to {@code init_containers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addInitContainersItem(InitContainerResponse item) {
            if (this.initContainers == null) {
                this.initContainers = new ArrayList<>();
            }
            this.initContainers.add(item);
            return this;
        }

        /**
         * The {@code memory_limit} property.
         *
         * @param memoryLimit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder memoryLimit(String memoryLimit) {
            this.memoryLimit = JsonField.ofNullable(memoryLimit);
            return this;
        }

        /**
         * <code>memory_limit</code> as exact bytes — the ceiling a replica is killed at. Equal to
         * <code>memory_request_bytes</code> for every tier (RAM gets no burst headroom: it is
         * incompressible, so headroom above the reservation would only make the pod evictable under
         * pressure); reported separately so a spec where the two do differ is shown as it is.
         * <code>None</code> when the spec declares no memory limit or the quantity failed to parse.
         *
         * @param memoryLimitBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder memoryLimitBytes(Long memoryLimitBytes) {
            this.memoryLimitBytes = JsonField.ofNullable(memoryLimitBytes);
            return this;
        }

        /**
         * The {@code memory_request} property.
         *
         * @param memoryRequest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder memoryRequest(String memoryRequest) {
            this.memoryRequest = JsonField.ofNullable(memoryRequest);
            return this;
        }

        /**
         * <code>memory_request</code> as exact bytes — what this replica is guaranteed, and (under
         * the tier model, where memory <code>limit == request</code>) what was sold. Same rationale
         * as <code>entitlement_cpu_millis</code>: the detail screen draws live working-set bytes
         * against this figure, so it is handed over in the metric's own unit instead of as a <code>
         * "256Mi"</code> string the frontend would have to parse. <code>None</code> when the spec
         * declares no memory request or the quantity failed to parse.
         *
         * @param memoryRequestBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder memoryRequestBytes(Long memoryRequestBytes) {
            this.memoryRequestBytes = JsonField.ofNullable(memoryRequestBytes);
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
         * The {@code persistence} property.
         *
         * @param persistence the value
         * @return this builder
         */
        public Builder persistence(List<PersistenceResponse> persistence) {
            this.persistence = Utils.mutableList(persistence);
            return this;
        }

        /**
         * Adds an item to {@code persistence}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPersistenceItem(PersistenceResponse item) {
            if (this.persistence == null) {
                this.persistence = new ArrayList<>();
            }
            this.persistence.add(item);
            return this;
        }

        /**
         * The placement group the owner chose (ADR-0070 D5), <code>spec.placementGroup</code>.
         * <code>None</code>: the app takes the defaults (where it runs is in the app's <code>
         * placement</code>).
         *
         * @param placementGroup the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder placementGroup(String placementGroup) {
            this.placementGroup = JsonField.ofNullable(placementGroup);
            return this;
        }

        /**
         * **Deprecated — read <code>ports</code>.** The primary port, or the raw <code>network.port
         * </code> for an app that predates <code>ports</code>. <code>null</code> once neither
         * exists — a raw TCP/UDP app has no port to single out.
         *
         * @param port the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder port(Integer port) {
            this.port = JsonField.ofNullable(port);
            return this;
        }

        /**
         * Whether port forwarding (<code>spec.portForward</code>, ADR-0062) is on for this app:
         * principals holding <code>container_app:port_forward</code> on it can open tunnels to its
         * TCP ports. Tunnels open only while the platform's rules allow them too (<code>
         * port_forward_allowed</code>). Absent (an older console) reads as off.
         *
         * @param portForward the value
         * @return this builder
         */
        public Builder portForward(Boolean portForward) {
            this.portForward = portForward;
            return this;
        }

        /**
         * Whether the platform allows port forwarding for this app's organization: the effective
         * <code>container_apps_port_forward</code> security rule, which folds in the platform-wide
         * <code>port_forward</code> rule and the availability. Off means a platform administrator
         * must allow it before the owner's flag (<code>port_forward</code>) can take effect.
         * Read-only, never accepted as input. An older console does not send it.
         *
         * @param portForwardAllowed the value
         * @return this builder
         */
        public Builder portForwardAllowed(Boolean portForwardAllowed) {
            this.portForwardAllowed = portForwardAllowed;
            return this;
        }

        /**
         * Every port the app publishes, with the deprecated single-<code>port</code> form already
         * folded in — an app that has never been edited since <code>ports</code> landed still
         * reports one entry here.
         *
         * @param ports the value
         * @return this builder
         */
        public Builder ports(List<ContainerAppPortResponse> ports) {
            this.ports = Utils.mutableList(ports);
            return this;
        }

        /**
         * Adds an item to {@code ports}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPortsItem(ContainerAppPortResponse item) {
            if (this.ports == null) {
                this.ports = new ArrayList<>();
            }
            this.ports.add(item);
            return this;
        }

        /**
         * Replicas of a Deployment app; 0 for a CronJob app, which keeps none running between its
         * runs.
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
         * @param resourceMode the value
         * @return this builder
         */
        public Builder resourceMode(ResourceMode resourceMode) {
            this.resourceMode = resourceMode;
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
         * Opaque concurrency token for this object's **spec**, to be round-tripped verbatim as
         * <code>resource_version</code> in PATCH requests; the server returns 409 Conflict when
         * someone else has edited the spec in the meantime.
         *
         * <p>It carries <code>metadata.generation</code>, not <code>metadata.resourceVersion</code>
         * , and the difference is the whole point: the operator writes <code>.status</code> on
         * every reconcile, which bumps <code>resourceVersion</code> without touching the spec.
         * Keying the check on <code>resourceVersion</code> meant a busy app — a crashlooping one
         * reconciles every few seconds — invalidated the token between the read and the user
         * pressing Save, so the edit was rejected as a conflict with a change that had never
         * happened. <code>generation</code> advances only when <code>.spec</code> does, which is
         * exactly the thing two editors can race on. The field name is kept for wire compatibility;
         * treat the value as opaque.
         *
         * @param resourceVersion the value
         * @return this builder
         */
        public Builder resourceVersion(String resourceVersion) {
            this.resourceVersion = resourceVersion;
            return this;
        }

        /**
         * The {@code rightsizing} property.
         *
         * @param rightsizing the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rightsizing(RightsizingSuggestionResponse rightsizing) {
            this.rightsizing = JsonField.ofNullable(rightsizing);
            return this;
        }

        /**
         * The {@code secret_refs} property.
         *
         * @param secretRefs the value
         * @return this builder
         */
        public Builder secretRefs(List<SecretRefSpecResponse> secretRefs) {
            this.secretRefs = Utils.mutableList(secretRefs);
            return this;
        }

        /**
         * Adds an item to {@code secret_refs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSecretRefsItem(SecretRefSpecResponse item) {
            if (this.secretRefs == null) {
                this.secretRefs = new ArrayList<>();
            }
            this.secretRefs.add(item);
            return this;
        }

        /**
         * Whether <code>image_tag</code> is a floating tag (<code>latest</code>, or a bare major or
         * major.minor tag like <code>15</code>/<code>15.0</code>) that the upstream image can
         * re-push under the same name. A tag like that never really pins a build: later patches,
         * security fixes included, can land under it silently. Computed on the server, so clients
         * never need their own copy of this check.
         *
         * @param tagIsFloating the value
         * @return this builder
         */
        public Builder tagIsFloating(Boolean tagIsFloating) {
            this.tagIsFloating = tagIsFloating;
            return this;
        }

        /**
         * Whether the app's volumes are backed up (ADR-0063 D2): its <code>volumeBackup</code>
         * choice, or always for the source-control forge.
         *
         * @param volumeBackupEnabled the value
         * @return this builder
         */
        public Builder volumeBackupEnabled(Boolean volumeBackupEnabled) {
            this.volumeBackupEnabled = volumeBackupEnabled;
            return this;
        }

        /**
         * The backup target (its name) the app's volume points go to, <code>null</code> for the
         * platform's placement. Never set for the source-control forge.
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
         * The {@code ContainerAppCrdSpecResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ContainerAppCrdSpecResponse build() {
            Utils.checkRequired(bucketRefs, "bucket_refs");
            Utils.checkRequired(customDomains, "custom_domains");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(env, "env");
            Utils.checkRequired(exposeToInternet, "expose_to_internet");
            Utils.checkRequired(fileMounts, "file_mounts");
            Utils.checkRequired(imagePullSecrets, "image_pull_secrets");
            Utils.checkRequired(imageRepository, "image_repository");
            Utils.checkRequired(imageTag, "image_tag");
            Utils.checkRequired(persistence, "persistence");
            Utils.checkRequired(ports, "ports");
            Utils.checkRequired(replicas, "replicas");
            Utils.checkRequired(resourceMode, "resource_mode");
            Utils.checkRequired(resourceVersion, "resource_version");
            Utils.checkRequired(secretRefs, "secret_refs");
            Utils.checkRequired(tagIsFloating, "tag_is_floating");
            return new ContainerAppCrdSpecResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ContainerAppCrdSpecResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ContainerAppCrdSpecResponse fromJson(String json) {
        return Utils.parse(json, ContainerAppCrdSpecResponse.class);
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
