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
/// Change › Design (<c>GET …/changes/{id}/design</c>).
/// </summary>
public sealed partial record ChangeDesignView
{
    /// <summary>The <c>after</c> property.</summary>
    [JsonPropertyName("after")]
    public required DesignSide After { get; init; }

    /// <summary>The <c>before</c> property.</summary>
    [JsonPropertyName("before")]
    public required DesignSide Before { get; init; }

    /// <summary>The <c>change</c> property.</summary>
    [JsonPropertyName("change")]
    public required ChangeRef Change { get; init; }

    /// <summary>The <c>rows</c> property.</summary>
    [JsonPropertyName("rows")]
    public required IReadOnlyList<DesignDiffRow> Rows { get; init; }

    /// <summary>The <c>screens</c> property.</summary>
    [JsonPropertyName("screens")]
    public required IReadOnlyList<DesignScreenRef> Screens { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ChangeDesignView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(After, other.After)
        && global::Hyperfluid.Equality.Equal(Before, other.Before)
        && global::Hyperfluid.Equality.Equal(Change, other.Change)
        && global::Hyperfluid.Equality.Equal(Rows, other.Rows)
        && global::Hyperfluid.Equality.Equal(Screens, other.Screens)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(After));
        hash.Add(global::Hyperfluid.Equality.Hash(Before));
        hash.Add(global::Hyperfluid.Equality.Hash(Change));
        hash.Add(global::Hyperfluid.Equality.Hash(Rows));
        hash.Add(global::Hyperfluid.Equality.Hash(Screens));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
