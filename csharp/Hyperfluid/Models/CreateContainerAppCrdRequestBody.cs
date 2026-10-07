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
    /// Bring-your-own custom domains. Each FQDN's apex must have a <c>Verified</c>
    /// <c>DomainVerification</c> for the operator to provision a route + cert; otherwise
    /// the per-domain status sits in <c>PendingVerification</c> until the user completes
    /// ownership verification.
    /// </summary>
    [JsonPropertyName("custom_domains")]
    public IReadOnlyList<CustomDomainInput>? CustomDomains { get; init; }

    /// <summary>The <c>custom_resources</c> property.</summary>
    [JsonPropertyName("custom_resources")]
    public CustomResourceInput? CustomResources { get; init; }

    /// <summary>The <c>enabled</c> property.</summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>The <c>env</c> property.</summary>
    [JsonPropertyName("env")]
    public IReadOnlyList<EnvVarInput>? Env { get; init; }

    /// <summary>
    /// Whether to create internet-facing routes (platform host route and custom-domain
    /// routes) for this app. Defaults to <c>false</c> — new apps are private by default.
    /// When <c>false</c>, the operator keeps the ClusterIP Service so the app is still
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
    /// Names of secrets from the secret store to use as image pull secrets.
    /// </summary>
    [JsonPropertyName("image_pull_secrets")]
    public IReadOnlyList<string>? ImagePullSecrets { get; init; }

    /// <summary>The <c>image_repository</c> property.</summary>
    [JsonPropertyName("image_repository")]
    public required string ImageRepository { get; init; }

    /// <summary>The <c>image_tag</c> property.</summary>
    [JsonPropertyName("image_tag")]
    public required string ImageTag { get; init; }

    /// <summary>The <c>metrics</c> property.</summary>
    [JsonPropertyName("metrics")]
    public ContainerAppMetrics? Metrics { get; init; }

    /// <summary>
    /// Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Persistent volumes attached to the container. Each entry is reconciled
    /// into a <c>PersistentVolumeClaim</c> owned by the <c>ContainerApp</c>. Capped at 8
    /// entries. PVCs are always <c>ReadWriteOnce</c>; <c>size</c> and <c>storageClass</c> are
    /// immutable after creation in v1 — volume expansion is not yet supported.
    /// </summary>
    [JsonPropertyName("persistence")]
    public IReadOnlyList<PersistenceInput>? Persistence { get; init; }

    /// <summary>
    /// **Deprecated — use <c>ports</c>.** Written to the CR only when supplied, so
    /// a request that omits it leaves the field off the spec entirely.
    /// </summary>
    [JsonPropertyName("port")]
    public int? Port { get; init; }

    /// <summary>
    /// Ports the container listens on. When non-empty this replaces <c>port</c>.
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

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateContainerAppCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CustomDomains, other.CustomDomains)
        && global::Hyperfluid.Equality.Equal(CustomResources, other.CustomResources)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(Env, other.Env)
        && global::Hyperfluid.Equality.Equal(ExposeToInternet, other.ExposeToInternet)
        && global::Hyperfluid.Equality.Equal(FileMounts, other.FileMounts)
        && global::Hyperfluid.Equality.Equal(HealthCheckPath, other.HealthCheckPath)
        && global::Hyperfluid.Equality.Equal(HealthCheckPort, other.HealthCheckPort)
        && global::Hyperfluid.Equality.Equal(ImagePullSecrets, other.ImagePullSecrets)
        && global::Hyperfluid.Equality.Equal(ImageRepository, other.ImageRepository)
        && global::Hyperfluid.Equality.Equal(ImageTag, other.ImageTag)
        && global::Hyperfluid.Equality.Equal(Metrics, other.Metrics)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Persistence, other.Persistence)
        && global::Hyperfluid.Equality.Equal(Port, other.Port)
        && global::Hyperfluid.Equality.Equal(Ports, other.Ports)
        && global::Hyperfluid.Equality.Equal(Replicas, other.Replicas)
        && global::Hyperfluid.Equality.Equal(ResourceMode, other.ResourceMode)
        && global::Hyperfluid.Equality.Equal(ResourceTier, other.ResourceTier)
        && global::Hyperfluid.Equality.Equal(SecretRefs, other.SecretRefs)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CustomDomains));
        hash.Add(global::Hyperfluid.Equality.Hash(CustomResources));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(Env));
        hash.Add(global::Hyperfluid.Equality.Hash(ExposeToInternet));
        hash.Add(global::Hyperfluid.Equality.Hash(FileMounts));
        hash.Add(global::Hyperfluid.Equality.Hash(HealthCheckPath));
        hash.Add(global::Hyperfluid.Equality.Hash(HealthCheckPort));
        hash.Add(global::Hyperfluid.Equality.Hash(ImagePullSecrets));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageRepository));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageTag));
        hash.Add(global::Hyperfluid.Equality.Hash(Metrics));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Persistence));
        hash.Add(global::Hyperfluid.Equality.Hash(Port));
        hash.Add(global::Hyperfluid.Equality.Hash(Ports));
        hash.Add(global::Hyperfluid.Equality.Hash(Replicas));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceMode));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceTier));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretRefs));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
