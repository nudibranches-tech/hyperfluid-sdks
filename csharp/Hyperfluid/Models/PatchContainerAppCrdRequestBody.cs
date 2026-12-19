// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PatchContainerAppCrdRequestBody</c> object.</summary>
public sealed partial record PatchContainerAppCrdRequestBody
{
    /// <summary>
    /// Enable or disable the default "Git sync failed" alert rule of an app
    /// with a Git source. Omit to leave it unchanged.
    /// </summary>
    [JsonPropertyName("alert_on_sync_failure")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> AlertOnSyncFailure { get; init; }

    /// <summary>
    /// Main container arguments. PATCH semantics: <c>null</c> (omit) leaves the
    /// current value alone; an empty array clears it back to the image's CMD;
    /// a non-empty array replaces it.
    /// </summary>
    [JsonPropertyName("args")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> Args { get; init; }

    /// <summary>The <c>auth</c> property.</summary>
    [JsonPropertyName("auth")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<AuthSpec?>))]
    public MaybeUnset<AuthSpec?> Auth { get; init; }

    /// <summary>The <c>autoscaling</c> property.</summary>
    [JsonPropertyName("autoscaling")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<AutoscalingSpec?>))]
    public MaybeUnset<AutoscalingSpec?> Autoscaling { get; init; }

    /// <summary>
    /// Env vars resolved from a bucket of the organization. PATCH semantics:
    /// <c>null</c> (omit) leaves the bucket-sourced entries alone; an array (empty
    /// included) replaces them all. Admitted like the create's <c>bucket_refs</c>.
    /// </summary>
    [JsonPropertyName("bucket_refs")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<BucketRefInput>?>))]
    public MaybeUnset<IReadOnlyList<BucketRefInput>?> BucketRefs { get; init; }

    /// <summary>
    /// When <c>true</c>, turns sign-in off. Mutually exclusive with <c>auth</c>.
    /// </summary>
    [JsonPropertyName("clear_auth")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> ClearAuth { get; init; }

    /// <summary>
    /// When <c>true</c>, removes the autoscaling: the app runs <c>replicas</c> again.
    /// Mutually exclusive with <c>autoscaling</c>.
    /// </summary>
    [JsonPropertyName("clear_autoscaling")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> ClearAutoscaling { get; init; }

    /// <summary>
    /// When <c>true</c>, turns a CronJob app back into a Deployment of one replica
    /// (the same body may set <c>replicas</c> and <c>autoscaling</c>), on the resources
    /// it had. Mutually exclusive with <c>cron_job</c>; 400 for an app that is not a
    /// CronJob.
    /// </summary>
    [JsonPropertyName("clear_cron_job")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> ClearCronJob { get; init; }

    /// <summary>
    /// When <c>true</c>, removes any existing health check from the spec. Mutually
    /// exclusive with <c>health_check_path</c> / <c>health_check_port</c>: sending both
    /// returns a 400 Bad Request.
    /// </summary>
    [JsonPropertyName("clear_health_check")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> ClearHealthCheck { get; init; }

    /// <summary>
    /// When <c>true</c>, removes the metrics declaration. Mutually exclusive with
    /// <c>metrics</c>.
    /// </summary>
    [JsonPropertyName("clear_metrics")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> ClearMetrics { get; init; }

    /// <summary>
    /// Main container entrypoint. PATCH semantics: <c>null</c> (omit) leaves the
    /// current value alone; an empty array clears it back to the image's
    /// ENTRYPOINT; a non-empty array replaces it.
    /// </summary>
    [JsonPropertyName("command")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> Command { get; init; }

    /// <summary>
    /// Must be <c>true</c> to lower the replica reservation (<c>replicas</c>, or
    /// <c>autoscaling.maxReplicas</c> for an autoscaled app) of an app with a
    /// <c>perReplica</c> volume: the volumes of the replicas above the new
    /// reservation are deleted once those replicas are gone, with their data.
    /// Without it such a patch is refused with 400. Stopping the app
    /// (<c>enabled: false</c>) keeps every volume and needs no confirmation.
    /// </summary>
    [JsonPropertyName("confirm_volume_deletion")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> ConfirmVolumeDeletion { get; init; }

    /// <summary>The <c>cron_job</c> property.</summary>
    [JsonPropertyName("cron_job")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<CronJobInput?>))]
    public MaybeUnset<CronJobInput?> CronJob { get; init; }

    /// <summary>
    /// Custom domains to expose the app on. PATCH semantics: <c>null</c> (omit)
    /// leaves existing entries alone; an empty array clears them; a non-empty
    /// array replaces the full list.
    /// </summary>
    [JsonPropertyName("custom_domains")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<CustomDomainInput>?>))]
    public MaybeUnset<IReadOnlyList<CustomDomainInput>?> CustomDomains { get; init; }

    /// <summary>The <c>custom_resources</c> property.</summary>
    [JsonPropertyName("custom_resources")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<CustomResourceInput?>))]
    public MaybeUnset<CustomResourceInput?> CustomResources { get; init; }

    /// <summary>
    /// Stop (<c>false</c>) or start (<c>true</c>) the application. <c>false</c> scales the
    /// workload to zero while keeping <c>replicas</c> in the spec; <c>true</c> runs that
    /// count again. Starting an app whose <c>replicas</c> is 0 (scaled down by hand)
    /// restores one replica unless <c>replicas</c> is set in the same call. Omit to
    /// leave the current value unchanged.
    /// </summary>
    [JsonPropertyName("enabled")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> Enabled { get; init; }

    /// <summary>The <c>env</c> property.</summary>
    [JsonPropertyName("env")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<EnvVarInput>?>))]
    public MaybeUnset<IReadOnlyList<EnvVarInput>?> Env { get; init; }

    /// <summary>
    /// When set, flips internet exposure on or off. <c>false</c> removes the platform
    /// host route and all custom-domain routes while keeping the ClusterIP Service.
    /// <c>true</c> restores them. Omit to leave the current value unchanged.
    /// </summary>
    [JsonPropertyName("expose_to_internet")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> ExposeToInternet { get; init; }

    /// <summary>
    /// Files to mount into the container. PATCH semantics: <c>null</c> (omit) leaves
    /// existing entries alone; an empty array clears them; a non-empty array
    /// replaces the full list. Subject to the same per-file and total inline
    /// size caps as <c>POST</c>.
    /// </summary>
    [JsonPropertyName("file_mounts")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<FileMountInput>?>))]
    public MaybeUnset<IReadOnlyList<FileMountInput>?> FileMounts { get; init; }

    /// <summary>The <c>health_check_path</c> property.</summary>
    [JsonPropertyName("health_check_path")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> HealthCheckPath { get; init; }

    /// <summary>The <c>health_check_port</c> property.</summary>
    [JsonPropertyName("health_check_port")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> HealthCheckPort { get; init; }

    /// <summary>
    /// Pins the literal image to this content digest (<c>sha256:&lt;64 lowercase
    /// hex&gt;</c>): the pod runs <c>repository:tag@digest</c>. Sent with a new
    /// <c>image_repository</c> or <c>image_tag</c>, it pins the new image; a new image
    /// sent without it drops the old pin. Omit to leave the digest as the rest
    /// of the patch leaves it. Refused with 409 while a Git source is attached.
    /// </summary>
    [JsonPropertyName("image_digest")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> ImageDigest { get; init; }

    /// <summary>
    /// Names of secrets from the secret store to use as image pull secrets. Replaces existing pull secrets when set.
    /// </summary>
    [JsonPropertyName("image_pull_secrets")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> ImagePullSecrets { get; init; }

    /// <summary>
    /// Refused with 409 while a Git source is attached: Git owns the image.
    /// </summary>
    [JsonPropertyName("image_repository")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> ImageRepository { get; init; }

    /// <summary>The <c>image_source</c> property.</summary>
    [JsonPropertyName("image_source")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<ImageSource?>))]
    public MaybeUnset<ImageSource?> ImageSource { get; init; }

    /// <summary>
    /// Refused with 409 while a Git source is attached: Git owns the image.
    /// </summary>
    [JsonPropertyName("image_tag")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> ImageTag { get; init; }

    /// <summary>
    /// Init containers. PATCH semantics: <c>null</c> (omit) leaves existing entries
    /// alone, which is what protects a template-provisioned init container
    /// (e.g. Forgejo's <c>bootstrap-oidc</c>) from an unrelated edit; an empty
    /// array clears every entry; a non-empty array replaces the full list.
    /// </summary>
    [JsonPropertyName("init_containers")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<InitContainerInput>?>))]
    public MaybeUnset<IReadOnlyList<InitContainerInput>?> InitContainers { get; init; }

    /// <summary>The <c>metrics</c> property.</summary>
    [JsonPropertyName("metrics")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<ContainerAppMetrics?>))]
    public MaybeUnset<ContainerAppMetrics?> Metrics { get; init; }

    /// <summary>The <c>network</c> property.</summary>
    [JsonPropertyName("network")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<ContainerAppNetworkInput?>))]
    public MaybeUnset<ContainerAppNetworkInput?> Network { get; init; }

    /// <summary>
    /// Persistent volumes attached to the container. PATCH semantics: <c>null</c>
    /// (omit) leaves existing entries alone; an empty array removes every
    /// entry from the spec; a non-empty array replaces the full list.
    /// </summary>
    /// <remarks>
    /// <para>
    /// Note: removing an entry does NOT delete the underlying PVC. The
    /// operator surfaces <c>PersistenceReady=False</c> (<c>OrphanPersistenceVolumes</c>)
    /// listing the now-unreferenced PVCs and leaves them intact so data is
    /// never lost by accident. The only way to release the volumes is to
    /// delete the <c>ContainerApp</c> itself, at which point owner-reference GC
    /// releases the underlying PVs per the StorageClass <c>reclaimPolicy</c>.
    /// </para>
    /// <para>
    /// <c>size</c> and <c>storageClass</c> are immutable per entry —
    /// the operator surfaces <c>PersistenceReady=False</c> (<c>ImmutablePersistenceChanged</c>)
    /// and refuses to apply the workload until the change is reverted. Adding
    /// or removing entries is allowed (subject to the orphan behavior above).
    /// </para>
    /// </remarks>
    [JsonPropertyName("persistence")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<PersistenceInput>?>))]
    public MaybeUnset<IReadOnlyList<PersistenceInput>?> Persistence { get; init; }

    /// <summary>The <c>placement</c> property.</summary>
    [JsonPropertyName("placement")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<PlacementEditDto?>))]
    public MaybeUnset<PlacementEditDto?> Placement { get; init; }

    /// <summary>
    /// **Deprecated — use <c>ports</c>.** On an app without <c>ports</c> it becomes the
    /// app's single <c>http</c> port; once the app has <c>ports</c> it is ignored. It is
    /// never written to the CR itself.
    /// </summary>
    [JsonPropertyName("port")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> Port { get; init; }

    /// <summary>
    /// Turn port forwarding (ADR-0062) on (<c>true</c>) or off (<c>false</c>) for this
    /// app: while on, principals holding <c>container_app:port_forward</c> on it can
    /// open tunnels to its TCP ports with <c>hfctl port-forward app/&lt;slug&gt; &lt;port&gt;</c>.
    /// Omit to leave it unchanged. <c>true</c> is refused with 403
    /// <c>PORT_FORWARD_DISABLED</c> while the platform keeps the
    /// <c>container_apps_port_forward</c> rule off, and with 400 for an app that
    /// backs a dev workstation; <c>false</c> is always accepted.
    /// </summary>
    [JsonPropertyName("port_forward")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> PortForward { get; init; }

    /// <summary>
    /// Ports the container listens on. PATCH semantics: <c>null</c> (omit) leaves
    /// existing entries alone; an array replaces the full list and drops the
    /// deprecated <c>port</c>, an empty one leaving the app listening on no port,
    /// which no other application or internet visitor can reach.
    /// </summary>
    [JsonPropertyName("ports")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<ContainerAppPortInput>?>))]
    public MaybeUnset<IReadOnlyList<ContainerAppPortInput>?> Ports { get; init; }

    /// <summary>The <c>replicas</c> property.</summary>
    [JsonPropertyName("replicas")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> Replicas { get; init; }

    /// <summary>The <c>resource_mode</c> property.</summary>
    [JsonPropertyName("resource_mode")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<ResourceMode?>))]
    public MaybeUnset<ResourceMode?> ResourceMode { get; init; }

    /// <summary>The <c>resource_tier</c> property.</summary>
    [JsonPropertyName("resource_tier")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<ResourceTier?>))]
    public MaybeUnset<ResourceTier?> ResourceTier { get; init; }

    /// <summary>
    /// If set, the patch will be rejected with 409 Conflict when the live object's
    /// resourceVersion differs. Recommended for any UI-driven edit to prevent
    /// silent last-write-wins on concurrent modifications.
    /// </summary>
    [JsonPropertyName("resource_version")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> ResourceVersion { get; init; }

    /// <summary>The <c>secret_refs</c> property.</summary>
    [JsonPropertyName("secret_refs")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<SecretRefInput>?>))]
    public MaybeUnset<IReadOnlyList<SecretRefInput>?> SecretRefs { get; init; }

    /// <summary>The <c>volume_backup</c> property.</summary>
    [JsonPropertyName("volume_backup")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<VolumeBackupInput?>))]
    public MaybeUnset<VolumeBackupInput?> VolumeBackup { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PatchContainerAppCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AlertOnSyncFailure, other.AlertOnSyncFailure)
        && global::Hyperfluid.Equality.Equal(Args, other.Args)
        && global::Hyperfluid.Equality.Equal(Auth, other.Auth)
        && global::Hyperfluid.Equality.Equal(Autoscaling, other.Autoscaling)
        && global::Hyperfluid.Equality.Equal(BucketRefs, other.BucketRefs)
        && global::Hyperfluid.Equality.Equal(ClearAuth, other.ClearAuth)
        && global::Hyperfluid.Equality.Equal(ClearAutoscaling, other.ClearAutoscaling)
        && global::Hyperfluid.Equality.Equal(ClearCronJob, other.ClearCronJob)
        && global::Hyperfluid.Equality.Equal(ClearHealthCheck, other.ClearHealthCheck)
        && global::Hyperfluid.Equality.Equal(ClearMetrics, other.ClearMetrics)
        && global::Hyperfluid.Equality.Equal(Command, other.Command)
        && global::Hyperfluid.Equality.Equal(ConfirmVolumeDeletion, other.ConfirmVolumeDeletion)
        && global::Hyperfluid.Equality.Equal(CronJob, other.CronJob)
        && global::Hyperfluid.Equality.Equal(CustomDomains, other.CustomDomains)
        && global::Hyperfluid.Equality.Equal(CustomResources, other.CustomResources)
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
        && global::Hyperfluid.Equality.Equal(Network, other.Network)
        && global::Hyperfluid.Equality.Equal(Persistence, other.Persistence)
        && global::Hyperfluid.Equality.Equal(Placement, other.Placement)
        && global::Hyperfluid.Equality.Equal(Port, other.Port)
        && global::Hyperfluid.Equality.Equal(PortForward, other.PortForward)
        && global::Hyperfluid.Equality.Equal(Ports, other.Ports)
        && global::Hyperfluid.Equality.Equal(Replicas, other.Replicas)
        && global::Hyperfluid.Equality.Equal(ResourceMode, other.ResourceMode)
        && global::Hyperfluid.Equality.Equal(ResourceTier, other.ResourceTier)
        && global::Hyperfluid.Equality.Equal(ResourceVersion, other.ResourceVersion)
        && global::Hyperfluid.Equality.Equal(SecretRefs, other.SecretRefs)
        && global::Hyperfluid.Equality.Equal(VolumeBackup, other.VolumeBackup)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AlertOnSyncFailure));
        hash.Add(global::Hyperfluid.Equality.Hash(Args));
        hash.Add(global::Hyperfluid.Equality.Hash(Auth));
        hash.Add(global::Hyperfluid.Equality.Hash(Autoscaling));
        hash.Add(global::Hyperfluid.Equality.Hash(BucketRefs));
        hash.Add(global::Hyperfluid.Equality.Hash(ClearAuth));
        hash.Add(global::Hyperfluid.Equality.Hash(ClearAutoscaling));
        hash.Add(global::Hyperfluid.Equality.Hash(ClearCronJob));
        hash.Add(global::Hyperfluid.Equality.Hash(ClearHealthCheck));
        hash.Add(global::Hyperfluid.Equality.Hash(ClearMetrics));
        hash.Add(global::Hyperfluid.Equality.Hash(Command));
        hash.Add(global::Hyperfluid.Equality.Hash(ConfirmVolumeDeletion));
        hash.Add(global::Hyperfluid.Equality.Hash(CronJob));
        hash.Add(global::Hyperfluid.Equality.Hash(CustomDomains));
        hash.Add(global::Hyperfluid.Equality.Hash(CustomResources));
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
        hash.Add(global::Hyperfluid.Equality.Hash(Network));
        hash.Add(global::Hyperfluid.Equality.Hash(Persistence));
        hash.Add(global::Hyperfluid.Equality.Hash(Placement));
        hash.Add(global::Hyperfluid.Equality.Hash(Port));
        hash.Add(global::Hyperfluid.Equality.Hash(PortForward));
        hash.Add(global::Hyperfluid.Equality.Hash(Ports));
        hash.Add(global::Hyperfluid.Equality.Hash(Replicas));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceMode));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceTier));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretRefs));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackup));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
