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
/// What the platform tag vocabulary requires for one tag.
/// </summary>
public sealed partial record TagCertificationRequirement
{
    /// <summary>
    /// Certifications a site needs to serve a request carrying the tag.
    /// </summary>
    [JsonPropertyName("certifications")]
    public required IReadOnlyList<string> Certifications { get; init; }

    /// <summary>The <c>tag</c> property.</summary>
    [JsonPropertyName("tag")]
    public required string Tag { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TagCertificationRequirement? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Certifications, other.Certifications)
        && global::Hyperfluid.Equality.Equal(Tag, other.Tag)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Certifications));
        hash.Add(global::Hyperfluid.Equality.Hash(Tag));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
