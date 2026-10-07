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
/// The public read: overrides already shaped as i18next resource bundles,
/// keyed by console namespace (<c>signup</c>, <c>invite</c>, <c>system</c>) and nested exactly
/// like the shipped locale files, so the SPA merges them in without mapping
/// anything itself.
/// </summary>
/// <remarks>
/// Only overridden keys appear. An empty <c>bundles</c> is the normal answer on a
/// deployment that never customised the copy.
/// </remarks>
public sealed partial record PublicSignupPageCopy
{
    /// <summary>
    /// <c>{ "signup": { "brand": { "tagline": "…" } } }</c>
    /// </summary>
    [JsonPropertyName("bundles")]
    public required IReadOnlyDictionary<string, JsonNode> Bundles { get; init; }

    /// <summary>The <c>locale</c> property.</summary>
    [JsonPropertyName("locale")]
    public required string Locale { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PublicSignupPageCopy? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Bundles, other.Bundles)
        && global::Hyperfluid.Equality.Equal(Locale, other.Locale)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Bundles));
        hash.Add(global::Hyperfluid.Equality.Hash(Locale));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
