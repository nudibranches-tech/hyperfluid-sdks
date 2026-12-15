// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>FunctionalSpec</c> object.</summary>
public sealed partial record FunctionalSpec
{
    /// <summary>The <c>access</c> property.</summary>
    [JsonPropertyName("access")]
    public IReadOnlyList<AccessEntry>? Access { get; init; }

    /// <summary>The <c>examples</c> property.</summary>
    [JsonPropertyName("examples")]
    public IReadOnlyList<Example>? Examples { get; init; }

    /// <summary>The <c>needs</c> property.</summary>
    [JsonPropertyName("needs")]
    public IReadOnlyList<Need>? Needs { get; init; }

    /// <summary>The <c>purpose</c> property.</summary>
    [JsonPropertyName("purpose")]
    public Purpose? Purpose { get; init; }

    /// <summary>The <c>rules</c> property.</summary>
    [JsonPropertyName("rules")]
    public IReadOnlyList<YggRule>? Rules { get; init; }

    /// <summary>The <c>screens</c> property.</summary>
    [JsonPropertyName("screens")]
    public IReadOnlyList<Screen>? Screens { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FunctionalSpec? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Access, other.Access)
        && global::Hyperfluid.Equality.Equal(Examples, other.Examples)
        && global::Hyperfluid.Equality.Equal(Needs, other.Needs)
        && global::Hyperfluid.Equality.Equal(Purpose, other.Purpose)
        && global::Hyperfluid.Equality.Equal(Rules, other.Rules)
        && global::Hyperfluid.Equality.Equal(Screens, other.Screens)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Access));
        hash.Add(global::Hyperfluid.Equality.Hash(Examples));
        hash.Add(global::Hyperfluid.Equality.Hash(Needs));
        hash.Add(global::Hyperfluid.Equality.Hash(Purpose));
        hash.Add(global::Hyperfluid.Equality.Hash(Rules));
        hash.Add(global::Hyperfluid.Equality.Hash(Screens));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
