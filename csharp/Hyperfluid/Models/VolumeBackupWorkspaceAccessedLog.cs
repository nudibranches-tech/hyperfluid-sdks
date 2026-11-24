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
/// Audit payload for a use of <c>volume_backup:manage_workspaces</c>. The actor is the enclosing
/// request's <c>oauth_id</c>; the owners are the workstation owners whose points were reached.
/// </summary>
public sealed partial record VolumeBackupWorkspaceAccessedLog
{
    /// <summary>
    /// <c>list</c>, <c>read</c> or <c>create</c>.
    /// </summary>
    [JsonPropertyName("action")]
    public required string Action { get; init; }

    /// <summary>
    /// The restore points read or created, when the request named them.
    /// </summary>
    [JsonPropertyName("backups")]
    public IReadOnlyList<string>? Backups { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>owner_user_ids</c> property.</summary>
    [JsonPropertyName("owner_user_ids")]
    public required IReadOnlyList<Guid> OwnerUserIds { get; init; }

    /// <summary>
    /// The workstations whose points were reached.
    /// </summary>
    [JsonPropertyName("workstations")]
    public required IReadOnlyList<string> Workstations { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VolumeBackupWorkspaceAccessedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(Backups, other.Backups)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(OwnerUserIds, other.OwnerUserIds)
        && global::Hyperfluid.Equality.Equal(Workstations, other.Workstations)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(Backups));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnerUserIds));
        hash.Add(global::Hyperfluid.Equality.Hash(Workstations));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
