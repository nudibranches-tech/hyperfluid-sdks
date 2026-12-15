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
/// The state of a Preview, with its origin: since when, and who stopped it.
/// </summary>
public sealed partial record PreviewPowerView
{
    /// <summary>The <c>power</c> property.</summary>
    [JsonPropertyName("power")]
    public required PreviewPower Power { get; init; }

    /// <summary>
    /// When the Preview entered this state; absent when it was not recorded.
    /// </summary>
    [JsonPropertyName("since")]
    public DateTimeOffset? Since { get; init; }

    /// <summary>The <c>stop_cause</c> property.</summary>
    [JsonPropertyName("stop_cause")]
    public StopCause? StopCause { get; init; }

    /// <summary>
    /// The person who stopped it (<c>stop_cause: person</c>).
    /// </summary>
    [JsonPropertyName("stopped_by")]
    public Guid? StoppedBy { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PreviewPowerView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Power, other.Power)
        && global::Hyperfluid.Equality.Equal(Since, other.Since)
        && global::Hyperfluid.Equality.Equal(StopCause, other.StopCause)
        && global::Hyperfluid.Equality.Equal(StoppedBy, other.StoppedBy)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Power));
        hash.Add(global::Hyperfluid.Equality.Hash(Since));
        hash.Add(global::Hyperfluid.Equality.Hash(StopCause));
        hash.Add(global::Hyperfluid.Equality.Hash(StoppedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
