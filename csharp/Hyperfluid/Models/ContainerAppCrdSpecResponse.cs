// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ContainerAppCrdSpecResponse</c> object.</summary>
public sealed partial record ContainerAppCrdSpecResponse
{
    /// <summary>
    /// With <c>image_source</c>: whether the default "Git sync failed" alert rule
    /// is wanted.
    /// </summary>
    [JsonPropertyName("alert_on_sync_failure")]
    public bool? AlertOnSyncFailure { get; init; }

    /// <summary>
    /// Main container arguments override. Empty = the image's CMD.
    /// </summary>
    [JsonPropertyName("args")]
    public IReadOnlyList<string>? Args { get; init; }

    /// <summary>The <c>auth</c> property.</summary>
    [JsonPropertyName("auth")]
    public AuthSpec? Auth { get; init; }

    /// <summary>The <c>auth_status</c> property.</summary>
    [JsonPropertyName("auth_status")]
    public ContainerAppAuthStatus? AuthStatus { get; init; }

    /// <summary>The <c>autoscaling</c> property.</summary>
    [JsonPropertyName("autoscaling")]
    public AutoscalingSpec? Autoscaling { get; init; }

    /// <summary>
    /// The free burst above the sold envelope, in millicores
    /// (<c>cpu_limit millis - entitlement_cpu_millis</c>), read directly off the live
    /// <c>cpu_limit</c>/entitlement — not re-derived from <c>CaasTierConfig</c> ratios, which
    /// would be undefined for a <c>resource_tier: null</c> app. <c>None</c> when the spec
    /// renders no explicit CPU limit (nothing to compute a ceiling from) or failed
    /// to parse.
    /// </summary>
    [JsonPropertyName("bonus_cpu_millis")]
    public long? BonusCpuMillis { get; init; }

    /// <summary>The <c>bucket_refs</c> property.</summary>
    [JsonPropertyName("bucket_refs")]
    public required IReadOnlyList<BucketRefSpecResponse> BucketRefs { get; init; }

    /// <summary>
    /// Main container entrypoint override. Empty = the image's ENTRYPOINT.
    /// </summary>
    [JsonPropertyName("command")]
    public IReadOnlyList<string>? Command { get; init; }

    /// <summary>The <c>cpu_limit</c> property.</summary>
    [JsonPropertyName("cpu_limit")]
    public string? CpuLimit { get; init; }

    /// <summary>The <c>cpu_request</c> property.</summary>
    [JsonPropertyName("cpu_request")]
    public string? CpuRequest { get; init; }

    /// <summary>The <c>cron_job</c> property.</summary>
    [JsonPropertyName("cron_job")]
    public CronJobResponse? CronJob { get; init; }

    /// <summary>The <c>custom_domains</c> property.</summary>
    [JsonPropertyName("custom_domains")]
    public required IReadOnlyList<CustomDomainResponse> CustomDomains { get; init; }

    /// <summary>The <c>enabled</c> property.</summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>
    /// What this app's live CRD spec sells, in millicores — <c>resources.entitlement.cpu</c>
    /// via <c>footprint_from_spec</c> (ADR-0012 <c>× replicas</c>), with the same pre-#3628
    /// fallback to <c>resources.requests.cpu</c> <c>footprint_from_spec</c> applies. Populated
    /// even when <c>resource_tier</c> is <c>None</c> (a legacy CRD or a custom entitlement that
    /// doesn't match any tier on the table exactly) — self-sufficient for the detail
    /// screen so it never has to invent a sold number from the catalog (#3631).
    /// <c>None</c> only when the live spec itself failed to parse.
    /// </summary>
    [JsonPropertyName("entitlement_cpu_millis")]
    public long? EntitlementCpuMillis { get; init; }

    /// <summary>The <c>env</c> property.</summary>
    [JsonPropertyName("env")]
    public required IReadOnlyList<EnvVarSpecResponse> Env { get; init; }

    /// <summary>
    /// Whether internet-facing routes are enabled for this app. Reflects the live CRD
    /// value so the edit dialog can prefill the current state.
    /// </summary>
    [JsonPropertyName("expose_to_internet")]
    public required bool ExposeToInternet { get; init; }

    /// <summary>
    /// The external networks (ADR-0093) the app is attached to, as written in
    /// <c>spec.network.externalNetworks</c>. Absent when none.
    /// </summary>
    [JsonPropertyName("external_networks")]
    public IReadOnlyList<ExternalNetworkAttachment>? ExternalNetworks { get; init; }

    /// <summary>
    /// What the operator observes of each attachment
    /// (<c>status.externalNetworks</c>): the range carved, the pods' addresses, the
    /// rules digest and the <c>Attached</c> condition. Absent until it reports.
    /// </summary>
    [JsonPropertyName("external_networks_status")]
    public IReadOnlyList<ExternalNetworkAttachmentStatus>? ExternalNetworksStatus { get; init; }

    /// <summary>The <c>file_mounts</c> property.</summary>
    [JsonPropertyName("file_mounts")]
    public required IReadOnlyList<FileMountResponse> FileMounts { get; init; }

    /// <summary>The <c>health_check_path</c> property.</summary>
    [JsonPropertyName("health_check_path")]
    public string? HealthCheckPath { get; init; }

    /// <summary>The <c>health_check_port</c> property.</summary>
    [JsonPropertyName("health_check_port")]
    public int? HealthCheckPort { get; init; }

    /// <summary>
    /// Digest the main image is pinned to, when there is one.
    /// </summary>
    [JsonPropertyName("image_digest")]
    public string? ImageDigest { get; init; }

    /// <summary>The <c>image_pull_secrets</c> property.</summary>
    [JsonPropertyName("image_pull_secrets")]
    public required IReadOnlyList<string> ImagePullSecrets { get; init; }

    /// <summary>The <c>image_repository</c> property.</summary>
    [JsonPropertyName("image_repository")]
    public required string ImageRepository { get; init; }

    /// <summary>The <c>image_source</c> property.</summary>
    [JsonPropertyName("image_source")]
    public ImageSource? ImageSource { get; init; }

    /// <summary>The <c>image_source_status</c> property.</summary>
    [JsonPropertyName("image_source_status")]
    public ImageSourceStatus? ImageSourceStatus { get; init; }

    /// <summary>The <c>image_tag</c> property.</summary>
    [JsonPropertyName("image_tag")]
    public required string ImageTag { get; init; }

    /// <summary>
    /// Init containers, run to completion (in order) before the main
    /// container starts. Defaults to empty so a newer hfctl (or any other
    /// generated client) talking to a server that predates this field does
    /// not fail to deserialize the response.
    /// </summary>
    [JsonPropertyName("init_containers")]
    public IReadOnlyList<InitContainerResponse>? InitContainers { get; init; }

    /// <summary>The <c>memory_limit</c> property.</summary>
    [JsonPropertyName("memory_limit")]
    public string? MemoryLimit { get; init; }

    /// <summary>
    /// <c>memory_limit</c> as exact bytes — the ceiling a replica is killed at.
    /// Equal to <c>memory_request_bytes</c> for every tier (RAM gets no burst
    /// headroom: it is incompressible, so headroom above the reservation
    /// would only make the pod evictable under pressure); reported separately
    /// so a spec where the two do differ is shown as it is. <c>None</c> when the
    /// spec declares no memory limit or the quantity failed to parse.
    /// </summary>
    [JsonPropertyName("memory_limit_bytes")]
    public long? MemoryLimitBytes { get; init; }

    /// <summary>The <c>memory_request</c> property.</summary>
    [JsonPropertyName("memory_request")]
    public string? MemoryRequest { get; init; }

    /// <summary>
    /// <c>memory_request</c> as exact bytes — what this replica is guaranteed, and
    /// (under the tier model, where memory <c>limit == request</c>) what was sold.
    /// Same rationale as <c>entitlement_cpu_millis</c>: the detail screen draws
    /// live working-set bytes against this figure, so it is handed over in
    /// the metric's own unit instead of as a <c>"256Mi"</c> string the frontend
    /// would have to parse. <c>None</c> when the spec declares no memory request
    /// or the quantity failed to parse.
    /// </summary>
    [JsonPropertyName("memory_request_bytes")]
    public long? MemoryRequestBytes { get; init; }

    /// <summary>The <c>metrics</c> property.</summary>
    [JsonPropertyName("metrics")]
    public ContainerAppMetrics? Metrics { get; init; }

    /// <summary>The <c>persistence</c> property.</summary>
    [JsonPropertyName("persistence")]
    public required IReadOnlyList<PersistenceResponse> Persistence { get; init; }

    /// <summary>
    /// The placement group the owner chose (ADR-0070 D5), <c>spec.placementGroup</c>.
    /// <c>None</c>: the app takes the defaults (where it runs is in the app's
    /// <c>placement</c>).
    /// </summary>
    [JsonPropertyName("placement_group")]
    public string? PlacementGroup { get; init; }

    /// <summary>
    /// **Deprecated — read <c>ports</c>.** The primary port, or the raw
    /// <c>network.port</c> for an app that predates <c>ports</c>. <c>null</c> once neither
    /// exists — a raw TCP/UDP app has no port to single out.
    /// </summary>
    [JsonPropertyName("port")]
    public int? Port { get; init; }

    /// <summary>
    /// Whether port forwarding (<c>spec.portForward</c>, ADR-0062) is on for this
    /// app: principals holding <c>container_app:port_forward</c> on it can open
    /// tunnels to its TCP ports. Tunnels open only while the platform's rules
    /// allow them too (<c>port_forward_allowed</c>). Absent (an older console)
    /// reads as off.
    /// </summary>
    [JsonPropertyName("port_forward")]
    public bool? PortForward { get; init; }

    /// <summary>
    /// Whether the platform allows port forwarding for this app's
    /// organization: the effective <c>container_apps_port_forward</c> security
    /// rule, which folds in the platform-wide <c>port_forward</c> rule and the
    /// availability. Off means a platform administrator must allow it before
    /// the owner's flag (<c>port_forward</c>) can take effect. Read-only, never
    /// accepted as input. An older console does not send it.
    /// </summary>
    [JsonPropertyName("port_forward_allowed")]
    public bool? PortForwardAllowed { get; init; }

    /// <summary>
    /// Every port the app publishes, with the deprecated single-<c>port</c> form
    /// already folded in — an app that has never been edited since <c>ports</c>
    /// landed still reports one entry here.
    /// </summary>
    [JsonPropertyName("ports")]
    public required IReadOnlyList<ContainerAppPortResponse> Ports { get; init; }

    /// <summary>
    /// Replicas of a Deployment app; 0 for a CronJob app, which keeps none
    /// running between its runs.
    /// </summary>
    [JsonPropertyName("replicas")]
    public required int Replicas { get; init; }

    /// <summary>The <c>resource_mode</c> property.</summary>
    [JsonPropertyName("resource_mode")]
    public required ResourceMode ResourceMode { get; init; }

    /// <summary>The <c>resource_tier</c> property.</summary>
    [JsonPropertyName("resource_tier")]
    public ResourceTier? ResourceTier { get; init; }

    /// <summary>
    /// Opaque concurrency token for this object's **spec**, to be round-tripped
    /// verbatim as <c>resource_version</c> in PATCH requests; the server returns 409
    /// Conflict when someone else has edited the spec in the meantime.
    /// </summary>
    /// <remarks>
    /// It carries <c>metadata.generation</c>, not <c>metadata.resourceVersion</c>, and
    /// the difference is the whole point: the operator writes <c>.status</c> on
    /// every reconcile, which bumps <c>resourceVersion</c> without touching the
    /// spec. Keying the check on <c>resourceVersion</c> meant a busy app — a
    /// crashlooping one reconciles every few seconds — invalidated the token
    /// between the read and the user pressing Save, so the edit was rejected
    /// as a conflict with a change that had never happened. <c>generation</c>
    /// advances only when <c>.spec</c> does, which is exactly the thing two editors
    /// can race on. The field name is kept for wire compatibility; treat the
    /// value as opaque.
    /// </remarks>
    [JsonPropertyName("resource_version")]
    public required string ResourceVersion { get; init; }

    /// <summary>The <c>rightsizing</c> property.</summary>
    [JsonPropertyName("rightsizing")]
    public RightsizingSuggestionResponse? Rightsizing { get; init; }

    /// <summary>The <c>secret_refs</c> property.</summary>
    [JsonPropertyName("secret_refs")]
    public required IReadOnlyList<SecretRefSpecResponse> SecretRefs { get; init; }

    /// <summary>
    /// Whether <c>image_tag</c> is a floating tag (<c>latest</c>, or a bare major or
    /// major.minor tag like <c>15</c>/<c>15.0</c>) that the upstream image can re-push
    /// under the same name. A tag like that never really pins a build: later
    /// patches, security fixes included, can land under it silently.
    /// Computed on the server, so clients never need their own copy of this
    /// check.
    /// </summary>
    [JsonPropertyName("tag_is_floating")]
    public required bool TagIsFloating { get; init; }

    /// <summary>
    /// Whether the app's volumes are backed up (ADR-0063 D2): its <c>volumeBackup</c> choice, or
    /// always for the source-control forge.
    /// </summary>
    [JsonPropertyName("volume_backup_enabled")]
    public bool? VolumeBackupEnabled { get; init; }

    /// <summary>
    /// The backup target (its name) the app's volume points go to, <c>null</c> for the platform's
    /// placement. Never set for the source-control forge.
    /// </summary>
    [JsonPropertyName("volume_backup_target")]
    public string? VolumeBackupTarget { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ContainerAppCrdSpecResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AlertOnSyncFailure, other.AlertOnSyncFailure)
        && global::Hyperfluid.Equality.Equal(Args, other.Args)
        && global::Hyperfluid.Equality.Equal(Auth, other.Auth)
        && global::Hyperfluid.Equality.Equal(AuthStatus, other.AuthStatus)
        && global::Hyperfluid.Equality.Equal(Autoscaling, other.Autoscaling)
        && global::Hyperfluid.Equality.Equal(BonusCpuMillis, other.BonusCpuMillis)
        && global::Hyperfluid.Equality.Equal(BucketRefs, other.BucketRefs)
        && global::Hyperfluid.Equality.Equal(Command, other.Command)
        && global::Hyperfluid.Equality.Equal(CpuLimit, other.CpuLimit)
        && global::Hyperfluid.Equality.Equal(CpuRequest, other.CpuRequest)
        && global::Hyperfluid.Equality.Equal(CronJob, other.CronJob)
        && global::Hyperfluid.Equality.Equal(CustomDomains, other.CustomDomains)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(EntitlementCpuMillis, other.EntitlementCpuMillis)
        && global::Hyperfluid.Equality.Equal(Env, other.Env)
        && global::Hyperfluid.Equality.Equal(ExposeToInternet, other.ExposeToInternet)
        && global::Hyperfluid.Equality.Equal(ExternalNetworks, other.ExternalNetworks)
        && global::Hyperfluid.Equality.Equal(ExternalNetworksStatus, other.ExternalNetworksStatus)
        && global::Hyperfluid.Equality.Equal(FileMounts, other.FileMounts)
        && global::Hyperfluid.Equality.Equal(HealthCheckPath, other.HealthCheckPath)
        && global::Hyperfluid.Equality.Equal(HealthCheckPort, other.HealthCheckPort)
        && global::Hyperfluid.Equality.Equal(ImageDigest, other.ImageDigest)
        && global::Hyperfluid.Equality.Equal(ImagePullSecrets, other.ImagePullSecrets)
        && global::Hyperfluid.Equality.Equal(ImageRepository, other.ImageRepository)
        && global::Hyperfluid.Equality.Equal(ImageSource, other.ImageSource)
        && global::Hyperfluid.Equality.Equal(ImageSourceStatus, other.ImageSourceStatus)
        && global::Hyperfluid.Equality.Equal(ImageTag, other.ImageTag)
        && global::Hyperfluid.Equality.Equal(InitContainers, other.InitContainers)
        && global::Hyperfluid.Equality.Equal(MemoryLimit, other.MemoryLimit)
        && global::Hyperfluid.Equality.Equal(MemoryLimitBytes, other.MemoryLimitBytes)
        && global::Hyperfluid.Equality.Equal(MemoryRequest, other.MemoryRequest)
        && global::Hyperfluid.Equality.Equal(MemoryRequestBytes, other.MemoryRequestBytes)
        && global::Hyperfluid.Equality.Equal(Metrics, other.Metrics)
        && global::Hyperfluid.Equality.Equal(Persistence, other.Persistence)
        && global::Hyperfluid.Equality.Equal(PlacementGroup, other.PlacementGroup)
        && global::Hyperfluid.Equality.Equal(Port, other.Port)
        && global::Hyperfluid.Equality.Equal(PortForward, other.PortForward)
        && global::Hyperfluid.Equality.Equal(PortForwardAllowed, other.PortForwardAllowed)
        && global::Hyperfluid.Equality.Equal(Ports, other.Ports)
        && global::Hyperfluid.Equality.Equal(Replicas, other.Replicas)
        && global::Hyperfluid.Equality.Equal(ResourceMode, other.ResourceMode)
        && global::Hyperfluid.Equality.Equal(ResourceTier, other.ResourceTier)
        && global::Hyperfluid.Equality.Equal(ResourceVersion, other.ResourceVersion)
        && global::Hyperfluid.Equality.Equal(Rightsizing, other.Rightsizing)
        && global::Hyperfluid.Equality.Equal(SecretRefs, other.SecretRefs)
        && global::Hyperfluid.Equality.Equal(TagIsFloating, other.TagIsFloating)
        && global::Hyperfluid.Equality.Equal(VolumeBackupEnabled, other.VolumeBackupEnabled)
        && global::Hyperfluid.Equality.Equal(VolumeBackupTarget, other.VolumeBackupTarget)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AlertOnSyncFailure));
        hash.Add(global::Hyperfluid.Equality.Hash(Args));
        hash.Add(global::Hyperfluid.Equality.Hash(Auth));
        hash.Add(global::Hyperfluid.Equality.Hash(AuthStatus));
        hash.Add(global::Hyperfluid.Equality.Hash(Autoscaling));
        hash.Add(global::Hyperfluid.Equality.Hash(BonusCpuMillis));
        hash.Add(global::Hyperfluid.Equality.Hash(BucketRefs));
        hash.Add(global::Hyperfluid.Equality.Hash(Command));
        hash.Add(global::Hyperfluid.Equality.Hash(CpuLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(CpuRequest));
        hash.Add(global::Hyperfluid.Equality.Hash(CronJob));
        hash.Add(global::Hyperfluid.Equality.Hash(CustomDomains));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(EntitlementCpuMillis));
        hash.Add(global::Hyperfluid.Equality.Hash(Env));
        hash.Add(global::Hyperfluid.Equality.Hash(ExposeToInternet));
        hash.Add(global::Hyperfluid.Equality.Hash(ExternalNetworks));
        hash.Add(global::Hyperfluid.Equality.Hash(ExternalNetworksStatus));
        hash.Add(global::Hyperfluid.Equality.Hash(FileMounts));
        hash.Add(global::Hyperfluid.Equality.Hash(HealthCheckPath));
        hash.Add(global::Hyperfluid.Equality.Hash(HealthCheckPort));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageDigest));
        hash.Add(global::Hyperfluid.Equality.Hash(ImagePullSecrets));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageRepository));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageSource));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageSourceStatus));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageTag));
        hash.Add(global::Hyperfluid.Equality.Hash(InitContainers));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryLimitBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryRequest));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryRequestBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(Metrics));
        hash.Add(global::Hyperfluid.Equality.Hash(Persistence));
        hash.Add(global::Hyperfluid.Equality.Hash(PlacementGroup));
        hash.Add(global::Hyperfluid.Equality.Hash(Port));
        hash.Add(global::Hyperfluid.Equality.Hash(PortForward));
        hash.Add(global::Hyperfluid.Equality.Hash(PortForwardAllowed));
        hash.Add(global::Hyperfluid.Equality.Hash(Ports));
        hash.Add(global::Hyperfluid.Equality.Hash(Replicas));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceMode));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceTier));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(Rightsizing));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretRefs));
        hash.Add(global::Hyperfluid.Equality.Hash(TagIsFloating));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackupEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackupTarget));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
