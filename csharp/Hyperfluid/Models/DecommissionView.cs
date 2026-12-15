// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A Staging or Production place that stopped running, with what it left behind.
/// </summary>
public sealed partial record DecommissionView
{
    /// <summary>The <c>backups</c> property.</summary>
    [JsonPropertyName("backups")]
    public required IReadOnlyList<FinalBackupView> Backups { get; init; }

    /// <summary>
    /// What to type to confirm: <c>&lt;product slug&gt;/&lt;environment&gt;</c>.
    /// </summary>
    [JsonPropertyName("confirm_text")]
    public required string ConfirmText { get; init; }

    /// <summary>The <c>data_deleted_at</c> property.</summary>
    [JsonPropertyName("data_deleted_at")]
    public DateTimeOffset? DataDeletedAt { get; init; }

    /// <summary>The <c>data_deleted_by</c> property.</summary>
    [JsonPropertyName("data_deleted_by")]
    public Guid? DataDeletedBy { get; init; }

    /// <summary>The <c>decommissioned_at</c> property.</summary>
    [JsonPropertyName("decommissioned_at")]
    public required DateTimeOffset DecommissionedAt { get; init; }

    /// <summary>The <c>decommissioned_by</c> property.</summary>
    [JsonPropertyName("decommissioned_by")]
    public required Guid DecommissionedBy { get; init; }

    /// <summary>The <c>deletion</c> property.</summary>
    [JsonPropertyName("deletion")]
    public required DataDeletionGate Deletion { get; init; }

    /// <summary>
    /// The databases, buckets and secrets it keeps, detached, until "Delete data".
    /// </summary>
    [JsonPropertyName("detached")]
    public required IReadOnlyList<PlaceResourceView> Detached { get; init; }

    /// <summary>
    /// The release it ran when it stopped.
    /// </summary>
    [JsonPropertyName("release_id")]
    public Guid? ReleaseId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DecommissionView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Backups, other.Backups)
        && global::Hyperfluid.Equality.Equal(ConfirmText, other.ConfirmText)
        && global::Hyperfluid.Equality.Equal(DataDeletedAt, other.DataDeletedAt)
        && global::Hyperfluid.Equality.Equal(DataDeletedBy, other.DataDeletedBy)
        && global::Hyperfluid.Equality.Equal(DecommissionedAt, other.DecommissionedAt)
        && global::Hyperfluid.Equality.Equal(DecommissionedBy, other.DecommissionedBy)
        && global::Hyperfluid.Equality.Equal(Deletion, other.Deletion)
        && global::Hyperfluid.Equality.Equal(Detached, other.Detached)
        && global::Hyperfluid.Equality.Equal(ReleaseId, other.ReleaseId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Backups));
        hash.Add(global::Hyperfluid.Equality.Hash(ConfirmText));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDeletedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDeletedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(DecommissionedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DecommissionedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Deletion));
        hash.Add(global::Hyperfluid.Equality.Hash(Detached));
        hash.Add(global::Hyperfluid.Equality.Hash(ReleaseId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
