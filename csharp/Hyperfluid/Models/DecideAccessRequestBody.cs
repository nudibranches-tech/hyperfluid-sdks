// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>DecideAccessRequestBody</c> object.</summary>
public sealed partial record DecideAccessRequestBody
{
    /// <summary>
    /// An optional note kept with the approval, at most 2000 characters.
    /// </summary>
    [JsonPropertyName("comment")]
    public string? Comment { get; init; }

    /// <summary>
    /// The <c>impact_hash</c> of the impact you read for this request
    /// (<c>GET .../impact</c>). The decision is refused with <c>IMPACT_CHANGED</c> when
    /// the request, or what approving it would do, is no longer what it was.
    /// Required for a request for access; a request of another kind has no
    /// impact and ignores it.
    /// </summary>
    [JsonPropertyName("impact_hash")]
    public string? ImpactHash { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DecideAccessRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Comment, other.Comment)
        && global::Hyperfluid.Equality.Equal(ImpactHash, other.ImpactHash)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Comment));
        hash.Add(global::Hyperfluid.Equality.Hash(ImpactHash));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
