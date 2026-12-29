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
/// One point of the chart. A bucket without a call has none.
/// </summary>
public sealed partial record McpUsagePoint
{
    /// <summary>The <c>counts</c> property.</summary>
    [JsonPropertyName("counts")]
    public required McpCallCounts Counts { get; init; }

    /// <summary>The <c>server</c> property.</summary>
    [JsonPropertyName("server")]
    public string? Server { get; init; }

    /// <summary>The <c>start</c> property.</summary>
    [JsonPropertyName("start")]
    public required DateTimeOffset Start { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(McpUsagePoint? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Counts, other.Counts)
        && global::Hyperfluid.Equality.Equal(Server, other.Server)
        && global::Hyperfluid.Equality.Equal(Start, other.Start)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Counts));
        hash.Add(global::Hyperfluid.Equality.Hash(Server));
        hash.Add(global::Hyperfluid.Equality.Hash(Start));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
