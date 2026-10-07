// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>BucketObjectListing</c> object.</summary>
public sealed partial record BucketObjectListing
{
    /// <summary>
    /// Folder-like prefixes returned when listing with <c>delimiter=/</c>.
    /// </summary>
    [JsonPropertyName("common_prefixes")]
    public required IReadOnlyList<string> CommonPrefixes { get; init; }

    /// <summary>The <c>continuation_token</c> property.</summary>
    [JsonPropertyName("continuation_token")]
    public string? ContinuationToken { get; init; }

    /// <summary>The <c>is_truncated</c> property.</summary>
    [JsonPropertyName("is_truncated")]
    public required bool IsTruncated { get; init; }

    /// <summary>The <c>objects</c> property.</summary>
    [JsonPropertyName("objects")]
    public required IReadOnlyList<BucketObject> Objects { get; init; }

    /// <summary>The <c>prefix</c> property.</summary>
    [JsonPropertyName("prefix")]
    public required string Prefix { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BucketObjectListing? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CommonPrefixes, other.CommonPrefixes)
        && global::Hyperfluid.Equality.Equal(ContinuationToken, other.ContinuationToken)
        && global::Hyperfluid.Equality.Equal(IsTruncated, other.IsTruncated)
        && global::Hyperfluid.Equality.Equal(Objects, other.Objects)
        && global::Hyperfluid.Equality.Equal(Prefix, other.Prefix)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CommonPrefixes));
        hash.Add(global::Hyperfluid.Equality.Hash(ContinuationToken));
        hash.Add(global::Hyperfluid.Equality.Hash(IsTruncated));
        hash.Add(global::Hyperfluid.Equality.Hash(Objects));
        hash.Add(global::Hyperfluid.Equality.Hash(Prefix));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
