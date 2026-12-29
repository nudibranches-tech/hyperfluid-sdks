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
/// The tag set a bucket should hold, replacing the whole set (S3 semantics).
/// </summary>
public sealed partial record SetBucketTagsRequest
{
    /// <summary>
    /// The bucket's tags, checked as the creation checks them: at most 49
    /// (the platform's ownership tag takes the 50th), no key under the
    /// reserved prefix or <c>aws:</c>, no key twice. <c>[]</c> removes them, as
    /// <c>DELETE …/tags</c> does.
    /// </summary>
    [JsonPropertyName("tags")]
    public required IReadOnlyList<BucketTagInput> Tags { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SetBucketTagsRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
