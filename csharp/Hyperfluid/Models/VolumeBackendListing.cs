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
/// What <c>GET …/volume-backends</c> answers.
/// </summary>
public sealed partial record VolumeBackendListing
{
    /// <summary>The <c>catalogue</c> property.</summary>
    [JsonPropertyName("catalogue")]
    public required CatalogueMode Catalogue { get; init; }

    /// <summary>The <c>default</c> property.</summary>
    [JsonPropertyName("default")]
    public VolumeBackendDefault? Default { get; init; }

    /// <summary>
    /// The backends granted to the organization (in the harbor, when one is
    /// named) that fit the product (any product when none is named), by id.
    /// </summary>
    [JsonPropertyName("items")]
    public required IReadOnlyList<VolumeBackendView> Items { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VolumeBackendListing? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Catalogue, other.Catalogue)
        && global::Hyperfluid.Equality.Equal(Default, other.Default)
        && global::Hyperfluid.Equality.Equal(Items, other.Items)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Catalogue));
        hash.Add(global::Hyperfluid.Equality.Hash(Default));
        hash.Add(global::Hyperfluid.Equality.Hash(Items));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
