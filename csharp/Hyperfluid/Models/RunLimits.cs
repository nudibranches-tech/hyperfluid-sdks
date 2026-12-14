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
/// How long a Builder run may go on, in minutes. A field left absent takes its default when the
/// run is judged, never at save: what the platform owns must be able to change.
/// </summary>
public sealed partial record RunLimits
{
    /// <summary>
    /// A run fails after this long whatever it does: the hard stop of a run that never ends.
    /// </summary>
    [JsonPropertyName("ceiling_minutes")]
    public int? CeilingMinutes { get; init; }

    /// <summary>
    /// A run that did nothing for this long fails: no message, tool call or token in its session
    /// or in any subagent session it started.
    /// </summary>
    [JsonPropertyName("idle_minutes")]
    public int? IdleMinutes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RunLimits? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CeilingMinutes, other.CeilingMinutes)
        && global::Hyperfluid.Equality.Equal(IdleMinutes, other.IdleMinutes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CeilingMinutes));
        hash.Add(global::Hyperfluid.Equality.Hash(IdleMinutes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
