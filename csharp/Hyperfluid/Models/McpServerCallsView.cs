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
/// Recent calls of one server, newest first.
/// </summary>
public sealed partial record McpServerCallsView
{
    /// <summary>The <c>calls</c> property.</summary>
    [JsonPropertyName("calls")]
    public required IReadOnlyList<McpServerCall> Calls { get; init; }

    /// <summary>
    /// Calls made after may be missing.
    /// </summary>
    [JsonPropertyName("complete_through")]
    public required DateTimeOffset CompleteThrough { get; init; }

    /// <summary>The <c>freshness</c> property.</summary>
    [JsonPropertyName("freshness")]
    public required McpUsageFreshness Freshness { get; init; }

    /// <summary>
    /// Give it as <c>cursor</c> for the next page. Absent on the last one.
    /// </summary>
    [JsonPropertyName("next_cursor")]
    public string? NextCursor { get; init; }

    /// <summary>
    /// Calls made before are not listed.
    /// </summary>
    [JsonPropertyName("since")]
    public required DateTimeOffset Since { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(McpServerCallsView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Calls, other.Calls)
        && global::Hyperfluid.Equality.Equal(CompleteThrough, other.CompleteThrough)
        && global::Hyperfluid.Equality.Equal(Freshness, other.Freshness)
        && global::Hyperfluid.Equality.Equal(NextCursor, other.NextCursor)
        && global::Hyperfluid.Equality.Equal(Since, other.Since)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Calls));
        hash.Add(global::Hyperfluid.Equality.Hash(CompleteThrough));
        hash.Add(global::Hyperfluid.Equality.Hash(Freshness));
        hash.Add(global::Hyperfluid.Equality.Hash(NextCursor));
        hash.Add(global::Hyperfluid.Equality.Hash(Since));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
