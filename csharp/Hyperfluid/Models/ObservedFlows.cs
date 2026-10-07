// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ObservedFlows</c> object.</summary>
public sealed partial record ObservedFlows
{
    /// <summary>
    /// <c>false</c> when Hubble metrics are absent (Cilium not installed, or the
    /// dev cluster's Hubble metrics aren't scraped) — the UI degrades to
    /// "not available" rather than showing an empty (and misleadingly
    /// reassuring) flow list.
    /// </summary>
    [JsonPropertyName("available")]
    public required bool Available { get; init; }

    /// <summary>The <c>flows</c> property.</summary>
    [JsonPropertyName("flows")]
    public required IReadOnlyList<ObservedFlow> Flows { get; init; }

    /// <summary>The <c>window</c> property.</summary>
    [JsonPropertyName("window")]
    public required string Window { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ObservedFlows? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Available, other.Available)
        && global::Hyperfluid.Equality.Equal(Flows, other.Flows)
        && global::Hyperfluid.Equality.Equal(Window, other.Window)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Available));
        hash.Add(global::Hyperfluid.Equality.Hash(Flows));
        hash.Add(global::Hyperfluid.Equality.Hash(Window));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
