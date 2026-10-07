// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>RevokedS3Key</c> object.</summary>
public sealed partial record RevokedS3Key
{
    /// <summary>
    /// Keys the published floor cuts along with this one -- every key for the
    /// same principal at a lower epoch. The floor is a minimum, so it cannot
    /// spare them, and reporting them is the only way the caller learns.
    /// </summary>
    [JsonPropertyName("also_revoked")]
    public required IReadOnlyList<string> AlsoRevoked { get; init; }

    /// <summary>The <c>effective_within_seconds</c> property.</summary>
    [JsonPropertyName("effective_within_seconds")]
    public required int EffectiveWithinSeconds { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>revoked_at</c> property.</summary>
    [JsonPropertyName("revoked_at")]
    public required DateTimeOffset RevokedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RevokedS3Key? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AlsoRevoked, other.AlsoRevoked)
        && global::Hyperfluid.Equality.Equal(EffectiveWithinSeconds, other.EffectiveWithinSeconds)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(RevokedAt, other.RevokedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AlsoRevoked));
        hash.Add(global::Hyperfluid.Equality.Hash(EffectiveWithinSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(RevokedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
