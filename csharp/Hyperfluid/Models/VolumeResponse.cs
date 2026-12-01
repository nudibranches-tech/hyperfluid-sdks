// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>VolumeResponse</c> object.</summary>
public sealed partial record VolumeResponse
{
    /// <summary>The <c>attachment</c> property.</summary>
    [JsonPropertyName("attachment")]
    public VolumeAttachmentDto? Attachment { get; init; }

    /// <summary>
    /// Usable capacity of the claim in bytes, once the claim is bound.
    /// </summary>
    [JsonPropertyName("capacity_bytes")]
    public long? CapacityBytes { get; init; }

    /// <summary>
    /// The conditions the operator last reported.
    /// </summary>
    [JsonPropertyName("conditions")]
    public required JsonNode Conditions { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>effective_volume_backend</c> property.</summary>
    [JsonPropertyName("effective_volume_backend")]
    public EffectiveVolumeBackend? EffectiveVolumeBackend { get; init; }

    /// <summary>
    /// Whether the volume's storage class can grow a bound claim. Absent
    /// until the operator has found out.
    /// </summary>
    [JsonPropertyName("expandable")]
    public bool? Expandable { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public required HfVolumePhase Phase { get; init; }

    /// <summary>
    /// The size the volume was created or last grown to, in GiB.
    /// </summary>
    [JsonPropertyName("size_gib")]
    public required int SizeGib { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>
    /// Whether the volume is backed up (<c>spec.volumeBackup</c>). Set by the single-volume read
    /// and the patch only; <c>null</c> in lists or when the resource could not be read.
    /// </summary>
    [JsonPropertyName("volume_backup_enabled")]
    public bool? VolumeBackupEnabled { get; init; }

    /// <summary>
    /// The backup target (its name) the volume's points go to, <c>null</c> for the platform's.
    /// </summary>
    [JsonPropertyName("volume_backup_target")]
    public string? VolumeBackupTarget { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VolumeResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Attachment, other.Attachment)
        && global::Hyperfluid.Equality.Equal(CapacityBytes, other.CapacityBytes)
        && global::Hyperfluid.Equality.Equal(Conditions, other.Conditions)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(EffectiveVolumeBackend, other.EffectiveVolumeBackend)
        && global::Hyperfluid.Equality.Equal(Expandable, other.Expandable)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(SizeGib, other.SizeGib)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(VolumeBackupEnabled, other.VolumeBackupEnabled)
        && global::Hyperfluid.Equality.Equal(VolumeBackupTarget, other.VolumeBackupTarget)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Attachment));
        hash.Add(global::Hyperfluid.Equality.Hash(CapacityBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(Conditions));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(EffectiveVolumeBackend));
        hash.Add(global::Hyperfluid.Equality.Hash(Expandable));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(SizeGib));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackupEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackupTarget));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
