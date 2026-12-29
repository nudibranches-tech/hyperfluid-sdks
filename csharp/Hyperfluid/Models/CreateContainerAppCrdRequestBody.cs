// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateContainerAppCrdRequestBody</c> object.</summary>
public sealed partial record CreateContainerAppCrdRequestBody
{
    /// <summary>
    /// With <c>image_source</c>: whether to create the default "Git sync failed"
    /// alert rule. Absent means yes.
    /// </summary>
    [JsonPropertyName("alert_on_sync_failure")]
    public bool? AlertOnSyncFailure { get; init; }

    /// <summary>
    /// Arguments passed to the main container's entrypoint. Empty (or omitted)
    /// keeps the image's CMD.
    /// </summary>
    [JsonPropertyName("args")]
    public IReadOnlyList<string>? Args { get; init; }

    /// <summary>The <c>autoscaling</c> property.</summary>
    [JsonPropertyName("autoscaling")]
    public AutoscalingSpec? Autoscaling { get; init; }

    /// <summary>
    /// Env vars resolved from a bucket of the organization (endpoint, name,
    /// credentials…). See <c>BucketRefInput</c>.
    /// </summary>
    [JsonPropertyName("bucket_refs")]
    public IReadOnlyList<BucketRefInput>? BucketRefs { get; init; }

    /// <summary>
    /// Entrypoint of the main container. Empty (or omitted) keeps the image's
    /// ENTRYPOINT.
    /// </summary>
    [JsonPropertyName("command")]
    public IReadOnlyList<string>? Command { get; init; }

    /// <summary>The <c>cron_job</c> property.</summary>
    [JsonPropertyName("cron_job")]
    public CronJobInput? CronJob { get; init; }

    /// <summary>
    /// Bring-your-own custom domains. Each FQDN's apex must have a <c>Verified</c>
    /// <c>DomainVerification</c> for the platform to provision a route + cert; otherwise
    /// the per-domain status sits in <c>PendingVerification</c> until the user completes
    /// ownership verification.
    /// </summary>
    [JsonPropertyName("custom_domains")]
    public IReadOnlyList<CustomDomainInput>? CustomDomains { get; init; }

    /// <summary>The <c>custom_resources</c> property.</summary>
    [JsonPropertyName("custom_resources")]
    public CustomResourceInput? CustomResources { get; init; }

    /// <summary>
    /// Free-text description, at most 1000 characters. A blank value is the
    /// same as leaving it out.
    /// </summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    public WorkloadEgress? Egress { get; init; }

    /// <summary>The <c>enabled</c> property.</summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>The <c>env</c> property.</summary>
    [JsonPropertyName("env")]
    public IReadOnlyList<EnvVarInput>? Env { get; init; }

    /// <summary>
    /// Whether to create internet-facing routes (platform host route and custom-domain
    /// routes) for this app. Defaults to <c>false</c> — new apps are private by default.
    /// When <c>false</c>, the platform keeps the ClusterIP Service so the app is still
    /// reachable in-cluster. Set to <c>true</c> to opt into a public endpoint explicitly.
    /// </summary>
    [JsonPropertyName("expose_to_internet")]
    public bool? ExposeToInternet { get; init; }

    /// <summary>
    /// Files to mount into the container at startup. Each entry is either an
    /// inline literal or a reference to a platform secret. Inline content is
    /// hard-capped at 8 KiB per file and 32 KiB total across all entries —
    /// file mounts are for small configs, not data.
    /// </summary>
    [JsonPropertyName("file_mounts")]
    public IReadOnlyList<FileMountInput>? FileMounts { get; init; }

    /// <summary>The <c>health_check_path</c> property.</summary>
    [JsonPropertyName("health_check_path")]
    public string? HealthCheckPath { get; init; }

    /// <summary>The <c>health_check_port</c> property.</summary>
    [JsonPropertyName("health_check_port")]
    public int? HealthCheckPort { get; init; }

    /// <summary>
    /// Content digest (<c>sha256:&lt;64 lowercase hex&gt;</c>) that pins the literal
    /// image: the pod runs <c>image_repository:image_tag@image_digest</c>, so what
    /// runs is exactly what was built even if the tag moves. Refused with
    /// <c>image_source</c>, whose digest comes from <c>hyperfluid.toml</c>. Absent leaves
    /// the spec without a digest.
    /// </summary>
    [JsonPropertyName("image_digest")]
    public string? ImageDigest { get; init; }

    /// <summary>
    /// Names of secrets from the secret store to use as image pull secrets.
    /// </summary>
    [JsonPropertyName("image_pull_secrets")]
    public IReadOnlyList<string>? ImagePullSecrets { get; init; }

    /// <summary>
    /// Required unless <c>image_source</c> is set, and refused with it.
    /// </summary>
    [JsonPropertyName("image_repository")]
    public string? ImageRepository { get; init; }

    /// <summary>The <c>image_source</c> property.</summary>
    [JsonPropertyName("image_source")]
    public ImageSource? ImageSource { get; init; }

    /// <summary>
    /// Required unless <c>image_source</c> is set, and refused with it.
    /// </summary>
    [JsonPropertyName("image_tag")]
    public string? ImageTag { get; init; }

    /// <summary>
    /// Init containers, run to completion (in order) before the main
    /// container starts. Each inherits the app's resolved env and persistent
    /// volumes by default. Capped at 4 entries.
    /// </summary>
    [JsonPropertyName("init_containers")]
    public IReadOnlyList<InitContainerInput>? InitContainers { get; init; }

    /// <summary>The <c>metrics</c> property.</summary>
    [JsonPropertyName("metrics")]
    public ContainerAppMetrics? Metrics { get; init; }

    /// <summary>
    /// Display name shown in the console, at most 255 characters. Several apps
    /// may share one; only <c>slug</c> is unique.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>network</c> property.</summary>
    [JsonPropertyName("network")]
    public ContainerAppNetworkInput? Network { get; init; }

    /// <summary>
    /// Persistent volumes attached to the container. Capped at 8
    /// entries. PVCs are always <c>ReadWriteOnce</c>; <c>size</c> and <c>storageClass</c> are
    /// immutable after creation in v1 — volume expansion is not yet supported.
    /// </summary>
    [JsonPropertyName("persistence")]
    public IReadOnlyList<PersistenceInput>? Persistence { get; init; }

    /// <summary>
    /// The placement group to run in, <c>shared-pool</c> included: id
    /// from <c>GET .../placement-groups?product=ContainerApp</c>. Absent takes the
    /// defaults, resolved by the platform when the app is created and never
    /// written into the app. A group that does not exist or that the
    /// organization may not use is refused with 422
    /// <c>PLACEMENT_GROUP_NOT_USABLE</c>; a volume that would land on storage not
    /// serving the group with 422 <c>STORAGE_NOT_SERVING</c>.
    /// </summary>
    [JsonPropertyName("placement_group")]
    public string? PlacementGroup { get; init; }

    /// <summary>
    /// **Deprecated — use <c>ports</c>.** With <c>ports</c> omitted, it becomes the
    /// app's single <c>http</c> port; it is never stored on the app itself.
    /// </summary>
    [JsonPropertyName("port")]
    public int? Port { get; init; }

    /// <summary>
    /// Port forwarding: <c>true</c> lets principals holding
    /// <c>container_app:port_forward</c> on this app open tunnels to its TCP ports
    /// with <c>hfctl port-forward app/&lt;slug&gt; &lt;port&gt;</c>. Omit, or <c>false</c>, to keep
    /// it off. <c>true</c> is refused with 403 <c>PORT_FORWARD_DISABLED</c> while the
    /// platform administrator keeps the <c>container_apps_port_forward</c> rule off.
    /// </summary>
    [JsonPropertyName("port_forward")]
    public bool? PortForward { get; init; }

    /// <summary>
    /// Ports the container listens on. When present this replaces <c>port</c>.
    /// Omitted along with <c>port</c>, or empty, the app listens on no port, which
    /// no other application or internet visitor can reach; an empty array is
    /// refused beside <c>port</c>, and either is refused with a health check that
    /// has no port to probe.
    /// Only the primary port gets a public route; the others are reachable
    /// in-cluster through the app's Service.
    /// </summary>
    [JsonPropertyName("ports")]
    public IReadOnlyList<ContainerAppPortInput>? Ports { get; init; }

    /// <summary>The <c>replicas</c> property.</summary>
    [JsonPropertyName("replicas")]
    public int? Replicas { get; init; }

    /// <summary>The <c>resource_mode</c> property.</summary>
    [JsonPropertyName("resource_mode")]
    public ResourceMode? ResourceMode { get; init; }

    /// <summary>The <c>resource_tier</c> property.</summary>
    [JsonPropertyName("resource_tier")]
    public ResourceTier? ResourceTier { get; init; }

    /// <summary>The <c>secret_refs</c> property.</summary>
    [JsonPropertyName("secret_refs")]
    public IReadOnlyList<SecretRefInput>? SecretRefs { get; init; }

    /// <summary>
    /// The app's identifier, unique in its environment, used in its URL and
    /// Kubernetes resource names; it cannot change later. Lowercase letters,
    /// digits and single hyphens, not starting or ending with a hyphen, at most
    /// 49 characters. Derived from <c>name</c> when omitted, so a <c>name</c> that is
    /// already a valid slug is used as is.
    /// </summary>
    [JsonPropertyName("slug")]
    public string? Slug { get; init; }

    /// <summary>
    /// Tags shown on the app, under the platform tag rule: at most 20, none
    /// blank, each at most 64 bytes, none reserved for the platform.
    /// </summary>
    [JsonPropertyName("tags")]
    public IReadOnlyList<string>? Tags { get; init; }

    /// <summary>The <c>volume_backup</c> property.</summary>
    [JsonPropertyName("volume_backup")]
    public VolumeBackupInput? VolumeBackup { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateContainerAppCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AlertOnSyncFailure, other.AlertOnSyncFailure)
        && global::Hyperfluid.Equality.Equal(Args, other.Args)
        && global::Hyperfluid.Equality.Equal(Autoscaling, other.Autoscaling)
        && global::Hyperfluid.Equality.Equal(BucketRefs, other.BucketRefs)
        && global::Hyperfluid.Equality.Equal(Command, other.Command)
        && global::Hyperfluid.Equality.Equal(CronJob, other.CronJob)
        && global::Hyperfluid.Equality.Equal(CustomDomains, other.CustomDomains)
        && global::Hyperfluid.Equality.Equal(CustomResources, other.CustomResources)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(Env, other.Env)
        && global::Hyperfluid.Equality.Equal(ExposeToInternet, other.ExposeToInternet)
        && global::Hyperfluid.Equality.Equal(FileMounts, other.FileMounts)
        && global::Hyperfluid.Equality.Equal(HealthCheckPath, other.HealthCheckPath)
        && global::Hyperfluid.Equality.Equal(HealthCheckPort, other.HealthCheckPort)
        && global::Hyperfluid.Equality.Equal(ImageDigest, other.ImageDigest)
        && global::Hyperfluid.Equality.Equal(ImagePullSecrets, other.ImagePullSecrets)
        && global::Hyperfluid.Equality.Equal(ImageRepository, other.ImageRepository)
        && global::Hyperfluid.Equality.Equal(ImageSource, other.ImageSource)
        && global::Hyperfluid.Equality.Equal(ImageTag, other.ImageTag)
        && global::Hyperfluid.Equality.Equal(InitContainers, other.InitContainers)
        && global::Hyperfluid.Equality.Equal(Metrics, other.Metrics)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Network, other.Network)
        && global::Hyperfluid.Equality.Equal(Persistence, other.Persistence)
        && global::Hyperfluid.Equality.Equal(PlacementGroup, other.PlacementGroup)
        && global::Hyperfluid.Equality.Equal(Port, other.Port)
        && global::Hyperfluid.Equality.Equal(PortForward, other.PortForward)
        && global::Hyperfluid.Equality.Equal(Ports, other.Ports)
        && global::Hyperfluid.Equality.Equal(Replicas, other.Replicas)
        && global::Hyperfluid.Equality.Equal(ResourceMode, other.ResourceMode)
        && global::Hyperfluid.Equality.Equal(ResourceTier, other.ResourceTier)
        && global::Hyperfluid.Equality.Equal(SecretRefs, other.SecretRefs)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(VolumeBackup, other.VolumeBackup)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AlertOnSyncFailure));
        hash.Add(global::Hyperfluid.Equality.Hash(Args));
        hash.Add(global::Hyperfluid.Equality.Hash(Autoscaling));
        hash.Add(global::Hyperfluid.Equality.Hash(BucketRefs));
        hash.Add(global::Hyperfluid.Equality.Hash(Command));
        hash.Add(global::Hyperfluid.Equality.Hash(CronJob));
        hash.Add(global::Hyperfluid.Equality.Hash(CustomDomains));
        hash.Add(global::Hyperfluid.Equality.Hash(CustomResources));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(Env));
        hash.Add(global::Hyperfluid.Equality.Hash(ExposeToInternet));
        hash.Add(global::Hyperfluid.Equality.Hash(FileMounts));
        hash.Add(global::Hyperfluid.Equality.Hash(HealthCheckPath));
        hash.Add(global::Hyperfluid.Equality.Hash(HealthCheckPort));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageDigest));
        hash.Add(global::Hyperfluid.Equality.Hash(ImagePullSecrets));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageRepository));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageSource));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageTag));
        hash.Add(global::Hyperfluid.Equality.Hash(InitContainers));
        hash.Add(global::Hyperfluid.Equality.Hash(Metrics));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Network));
        hash.Add(global::Hyperfluid.Equality.Hash(Persistence));
        hash.Add(global::Hyperfluid.Equality.Hash(PlacementGroup));
        hash.Add(global::Hyperfluid.Equality.Hash(Port));
        hash.Add(global::Hyperfluid.Equality.Hash(PortForward));
        hash.Add(global::Hyperfluid.Equality.Hash(Ports));
        hash.Add(global::Hyperfluid.Equality.Hash(Replicas));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceMode));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceTier));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretRefs));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackup));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
