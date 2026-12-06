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
/// One page of the direct changes, newest first.
/// </summary>
public sealed partial record DirectAccessChangePage
{
    /// <summary>The <c>changes</c> property.</summary>
    [JsonPropertyName("changes")]
    public required IReadOnlyList<DirectAccessChangeResponse> Changes { get; init; }

    /// <summary>The <c>next_cursor</c> property.</summary>
    [JsonPropertyName("next_cursor")]
    public string? NextCursor { get; init; }

    /// <summary>
    /// Changes nobody acknowledged yet, over every page.
    /// </summary>
    [JsonPropertyName("unacknowledged")]
    public required int Unacknowledged { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DirectAccessChangePage? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Changes, other.Changes)
        && global::Hyperfluid.Equality.Equal(NextCursor, other.NextCursor)
        && global::Hyperfluid.Equality.Equal(Unacknowledged, other.Unacknowledged)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Changes));
        hash.Add(global::Hyperfluid.Equality.Hash(NextCursor));
        hash.Add(global::Hyperfluid.Equality.Hash(Unacknowledged));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
