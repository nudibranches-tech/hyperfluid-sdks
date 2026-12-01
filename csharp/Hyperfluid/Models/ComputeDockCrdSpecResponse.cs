// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ComputeDockCrdSpecResponse</c> object.</summary>
public sealed partial record ComputeDockCrdSpecResponse
{
    /// <summary>The <c>accounting_enabled</c> property.</summary>
    [JsonPropertyName("accounting_enabled")]
    public required bool AccountingEnabled { get; init; }

    /// <summary>The <c>auto_suspend_enabled</c> property.</summary>
    [JsonPropertyName("auto_suspend_enabled")]
    public required bool AutoSuspendEnabled { get; init; }

    /// <summary>The <c>auto_suspend_idle_minutes</c> property.</summary>
    [JsonPropertyName("auto_suspend_idle_minutes")]
    public int? AutoSuspendIdleMinutes { get; init; }

    /// <summary>The <c>effective_volume_backend</c> property.</summary>
    [JsonPropertyName("effective_volume_backend")]
    public EffectiveVolumeBackend? EffectiveVolumeBackend { get; init; }

    /// <summary>The <c>enabled</c> property.</summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>The <c>engine</c> property.</summary>
    [JsonPropertyName("engine")]
    public required string Engine { get; init; }

    /// <summary>The <c>home_size</c> property.</summary>
    [JsonPropertyName("home_size")]
    public required string HomeSize { get; init; }

    /// <summary>The <c>home_storage_class</c> property.</summary>
    [JsonPropertyName("home_storage_class")]
    public string? HomeStorageClass { get; init; }

    /// <summary>The <c>login_enabled</c> property.</summary>
    [JsonPropertyName("login_enabled")]
    public required bool LoginEnabled { get; init; }

    /// <summary>The <c>login_replicas</c> property.</summary>
    [JsonPropertyName("login_replicas")]
    public required int LoginReplicas { get; init; }

    /// <summary>The <c>partitions</c> property.</summary>
    [JsonPropertyName("partitions")]
    public required IReadOnlyList<ComputeDockCrdPartition> Partitions { get; init; }

    /// <summary>The <c>rest_api_enabled</c> property.</summary>
    [JsonPropertyName("rest_api_enabled")]
    public required bool RestApiEnabled { get; init; }

    /// <summary>The <c>rest_api_replicas</c> property.</summary>
    [JsonPropertyName("rest_api_replicas")]
    public required int RestApiReplicas { get; init; }

    /// <summary>The <c>version</c> property.</summary>
    [JsonPropertyName("version")]
    public string? Version { get; init; }

    /// <summary>
    /// Whether the shared <c>/home</c> is backed up (<c>spec.volumeBackup</c>).
    /// </summary>
    [JsonPropertyName("volume_backup_enabled")]
    public required bool VolumeBackupEnabled { get; init; }

    /// <summary>
    /// The backup target (its name) the <c>/home</c> points go to, <c>null</c> for the platform's.
    /// </summary>
    [JsonPropertyName("volume_backup_target")]
    public string? VolumeBackupTarget { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ComputeDockCrdSpecResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AccountingEnabled, other.AccountingEnabled)
        && global::Hyperfluid.Equality.Equal(AutoSuspendEnabled, other.AutoSuspendEnabled)
        && global::Hyperfluid.Equality.Equal(AutoSuspendIdleMinutes, other.AutoSuspendIdleMinutes)
        && global::Hyperfluid.Equality.Equal(EffectiveVolumeBackend, other.EffectiveVolumeBackend)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(Engine, other.Engine)
        && global::Hyperfluid.Equality.Equal(HomeSize, other.HomeSize)
        && global::Hyperfluid.Equality.Equal(HomeStorageClass, other.HomeStorageClass)
        && global::Hyperfluid.Equality.Equal(LoginEnabled, other.LoginEnabled)
        && global::Hyperfluid.Equality.Equal(LoginReplicas, other.LoginReplicas)
        && global::Hyperfluid.Equality.Equal(Partitions, other.Partitions)
        && global::Hyperfluid.Equality.Equal(RestApiEnabled, other.RestApiEnabled)
        && global::Hyperfluid.Equality.Equal(RestApiReplicas, other.RestApiReplicas)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(VolumeBackupEnabled, other.VolumeBackupEnabled)
        && global::Hyperfluid.Equality.Equal(VolumeBackupTarget, other.VolumeBackupTarget)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AccountingEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(AutoSuspendEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(AutoSuspendIdleMinutes));
        hash.Add(global::Hyperfluid.Equality.Hash(EffectiveVolumeBackend));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(Engine));
        hash.Add(global::Hyperfluid.Equality.Hash(HomeSize));
        hash.Add(global::Hyperfluid.Equality.Hash(HomeStorageClass));
        hash.Add(global::Hyperfluid.Equality.Hash(LoginEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(LoginReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(Partitions));
        hash.Add(global::Hyperfluid.Equality.Hash(RestApiEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(RestApiReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackupEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackupTarget));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
