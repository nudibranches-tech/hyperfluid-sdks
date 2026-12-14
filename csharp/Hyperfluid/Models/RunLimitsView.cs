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
/// The limits a working run is judged on, as they stand now (a catalog's settings, else the
/// platform's defaults).
/// </summary>
public sealed partial record RunLimitsView
{
    /// <summary>
    /// When the ceiling ends the run: its Builder stage began, plus the ceiling. Absent before the
    /// assistant writes code (a workstation still starting is judged on its own start time).
    /// </summary>
    [JsonPropertyName("ceiling_at")]
    public DateTimeOffset? CeilingAt { get; init; }

    /// <summary>
    /// The run fails at this age whatever it does.
    /// </summary>
    [JsonPropertyName("ceiling_minutes")]
    public required int CeilingMinutes { get; init; }

    /// <summary>
    /// The run fails when nothing happens in its session tree for this long.
    /// </summary>
    [JsonPropertyName("idle_minutes")]
    public required int IdleMinutes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RunLimitsView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CeilingAt, other.CeilingAt)
        && global::Hyperfluid.Equality.Equal(CeilingMinutes, other.CeilingMinutes)
        && global::Hyperfluid.Equality.Equal(IdleMinutes, other.IdleMinutes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CeilingAt));
        hash.Add(global::Hyperfluid.Equality.Hash(CeilingMinutes));
        hash.Add(global::Hyperfluid.Equality.Hash(IdleMinutes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
