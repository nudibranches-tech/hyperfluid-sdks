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
/// A bucket's tags. <c>wanted</c> is never substituted for <c>applied</c>: a tag the
/// spec asks for and the backend does not hold yet is shown as such.
/// </summary>
public sealed partial record BucketTagsView
{
    /// <summary>
    /// The tags the backend holds, as the operator last read them back, the
    /// platform's ownership tag left out. Absent: not read back yet, or the
    /// backend cannot say.
    /// </summary>
    [JsonPropertyName("applied")]
    public IReadOnlyList<BucketTagInput>? Applied { get; init; }

    /// <summary>
    /// Whether Hyperfluid manages the bucket's tags (the spec holds them).
    /// </summary>
    [JsonPropertyName("managed")]
    public required bool Managed { get; init; }

    /// <summary>
    /// The tags the bucket's spec asks for. Absent: Hyperfluid does not
    /// manage the bucket's tags (any it holds were set outside Hyperfluid).
    /// </summary>
    [JsonPropertyName("wanted")]
    public IReadOnlyList<BucketTagInput>? Wanted { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BucketTagsView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Applied, other.Applied)
        && global::Hyperfluid.Equality.Equal(Managed, other.Managed)
        && global::Hyperfluid.Equality.Equal(Wanted, other.Wanted)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Applied));
        hash.Add(global::Hyperfluid.Equality.Hash(Managed));
        hash.Add(global::Hyperfluid.Equality.Hash(Wanted));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
