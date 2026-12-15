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
/// Who may delete the data of a decommissioned place, and what still stands in the way.
/// </summary>
public sealed partial record DataDeletionGate
{
    /// <summary>
    /// <c>data_deleted</c>, <c>backup_not_completed: &lt;cluster&gt;</c>.
    /// </summary>
    [JsonPropertyName("blockers")]
    public required IReadOnlyList<string> Blockers { get; init; }

    /// <summary>
    /// The team that deletes: the owner team, alone.
    /// </summary>
    [JsonPropertyName("deleter_team")]
    public Guid? DeleterTeam { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DataDeletionGate? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Blockers, other.Blockers)
        && global::Hyperfluid.Equality.Equal(DeleterTeam, other.DeleterTeam)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Blockers));
        hash.Add(global::Hyperfluid.Equality.Hash(DeleterTeam));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
