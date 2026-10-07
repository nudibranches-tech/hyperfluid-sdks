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
/// One <c>(digest, image_ref)</c> pair, the minimal image identity a workload row
/// lists.
/// </summary>
public sealed partial record ImageRef
{
    /// <summary>The <c>digest</c> property.</summary>
    [JsonPropertyName("digest")]
    public required string Digest { get; init; }

    /// <summary>The <c>image_ref</c> property.</summary>
    [JsonPropertyName("image_ref")]
    public required string ImageRefValue { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ImageRef? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Digest, other.Digest)
        && global::Hyperfluid.Equality.Equal(ImageRefValue, other.ImageRefValue)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Digest));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageRefValue));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
