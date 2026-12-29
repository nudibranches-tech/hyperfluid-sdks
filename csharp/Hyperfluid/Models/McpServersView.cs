// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>McpServersView</c> object.</summary>
public sealed partial record McpServersView
{
    /// <summary>The <c>offered</c> property.</summary>
    [JsonPropertyName("offered")]
    public required IReadOnlyList<McpOfferedServer> Offered { get; init; }

    /// <summary>The <c>servers</c> property.</summary>
    [JsonPropertyName("servers")]
    public required IReadOnlyList<McpServerSummary> Servers { get; init; }

    /// <summary>The <c>write_tools_allowed</c> property.</summary>
    [JsonPropertyName("write_tools_allowed")]
    public required bool WriteToolsAllowed { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(McpServersView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Offered, other.Offered)
        && global::Hyperfluid.Equality.Equal(Servers, other.Servers)
        && global::Hyperfluid.Equality.Equal(WriteToolsAllowed, other.WriteToolsAllowed)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Offered));
        hash.Add(global::Hyperfluid.Equality.Hash(Servers));
        hash.Add(global::Hyperfluid.Equality.Hash(WriteToolsAllowed));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
