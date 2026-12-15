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
/// The results of one run on Preview, bound to the release it ran against.
/// </summary>
public sealed partial record CheckRun
{
    /// <summary>The <c>content_hash</c> property.</summary>
    [JsonPropertyName("content_hash")]
    public required string ContentHash { get; init; }

    /// <summary>The <c>ran_at</c> property.</summary>
    [JsonPropertyName("ran_at")]
    public required DateTimeOffset RanAt { get; init; }

    /// <summary>The <c>ran_by</c> property.</summary>
    [JsonPropertyName("ran_by")]
    public required Guid RanBy { get; init; }

    /// <summary>The <c>release_id</c> property.</summary>
    [JsonPropertyName("release_id")]
    public required Guid ReleaseId { get; init; }

    /// <summary>The <c>results</c> property.</summary>
    [JsonPropertyName("results")]
    public required IReadOnlyList<CheckResult> Results { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CheckRun? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ContentHash, other.ContentHash)
        && global::Hyperfluid.Equality.Equal(RanAt, other.RanAt)
        && global::Hyperfluid.Equality.Equal(RanBy, other.RanBy)
        && global::Hyperfluid.Equality.Equal(ReleaseId, other.ReleaseId)
        && global::Hyperfluid.Equality.Equal(Results, other.Results)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ContentHash));
        hash.Add(global::Hyperfluid.Equality.Hash(RanAt));
        hash.Add(global::Hyperfluid.Equality.Hash(RanBy));
        hash.Add(global::Hyperfluid.Equality.Hash(ReleaseId));
        hash.Add(global::Hyperfluid.Equality.Hash(Results));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
