// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PinRequest</c> object.</summary>
public sealed partial record PinRequest
{
    /// <summary>
    /// Why, in the person's words: asked on a Return, kept in the pin ledger.
    /// </summary>
    [JsonPropertyName("reason")]
    public string? Reason { get; init; }

    /// <summary>The <c>release_id</c> property.</summary>
    [JsonPropertyName("release_id")]
    public required Guid ReleaseId { get; init; }

    /// <summary>
    /// Production only: the <c>content_hash</c> of the release the reviewer read.
    /// </summary>
    [JsonPropertyName("reviewed_hash")]
    public string? ReviewedHash { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PinRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(ReleaseId, other.ReleaseId)
        && global::Hyperfluid.Equality.Equal(ReviewedHash, other.ReviewedHash)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(ReleaseId));
        hash.Add(global::Hyperfluid.Equality.Hash(ReviewedHash));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
