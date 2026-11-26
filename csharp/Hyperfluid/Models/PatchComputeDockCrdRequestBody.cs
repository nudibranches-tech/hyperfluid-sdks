// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PatchComputeDockCrdRequestBody</c> object.</summary>
public sealed partial record PatchComputeDockCrdRequestBody
{
    /// <summary>The <c>auto_suspend</c> property.</summary>
    [JsonPropertyName("auto_suspend")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<AutoSuspendInput?>))]
    public MaybeUnset<AutoSuspendInput?> AutoSuspend { get; init; }

    /// <summary>
    /// Optional description (DB-only, not stored in CRD).
    /// </summary>
    [JsonPropertyName("description")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Description { get; init; }

    /// <summary>
    /// Suspend (<c>false</c>) or resume (<c>true</c>) the cluster. <c>None</c> leaves it as-is.
    /// </summary>
    [JsonPropertyName("enabled")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> Enabled { get; init; }

    /// <summary>
    /// Replace the shared <c>/home</c> size (K8s <c>Quantity</c>). <c>None</c> leaves it as-is.
    /// </summary>
    [JsonPropertyName("home_size")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> HomeSize { get; init; }

    /// <summary>
    /// Replace the partition set (full replace). <c>None</c> leaves it as-is; an
    /// empty array is rejected — a dock must keep at least one partition.
    /// </summary>
    /// <remarks>
    /// Note: dropping a name does NOT delete its NodeSet — the compute nodes
    /// keep running (and billing) until the operator prunes the now-
    /// unreferenced NodeSet on its own schedule. The response's
    /// <c>orphaned_partitions</c> lists every name this call dropped so the caller
    /// never mistakes "removed from spec" for "torn down".
    /// </remarks>
    [JsonPropertyName("partitions")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<PartitionInput>?>))]
    public MaybeUnset<IReadOnlyList<PartitionInput>?> Partitions { get; init; }

    /// <summary>
    /// User-defined tags (DB-only, not stored in CRD).
    /// </summary>
    [JsonPropertyName("tags")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> Tags { get; init; }

    /// <summary>
    /// Replace the Slinky image tag. <c>None</c> leaves it as-is.
    /// </summary>
    [JsonPropertyName("version")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Version { get; init; }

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
    public bool Equals(PatchComputeDockCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AutoSuspend, other.AutoSuspend)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(HomeSize, other.HomeSize)
        && global::Hyperfluid.Equality.Equal(Partitions, other.Partitions)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(VolumeBackup, other.VolumeBackup)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AutoSuspend));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(HomeSize));
        hash.Add(global::Hyperfluid.Equality.Hash(Partitions));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackup));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
