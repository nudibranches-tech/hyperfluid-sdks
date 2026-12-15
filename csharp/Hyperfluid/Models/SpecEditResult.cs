// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>SpecEditResult</c> object.</summary>
public sealed partial record SpecEditResult
{
    /// <summary>The <c>change</c> property.</summary>
    [JsonPropertyName("change")]
    public required ChangeView Change { get; init; }

    /// <summary>
    /// The edits opened a new draft.
    /// </summary>
    [JsonPropertyName("created")]
    public required bool Created { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SpecEditResult? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Change, other.Change)
        && global::Hyperfluid.Equality.Equal(Created, other.Created)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Change));
        hash.Add(global::Hyperfluid.Equality.Hash(Created));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
