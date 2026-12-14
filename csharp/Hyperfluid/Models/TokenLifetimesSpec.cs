// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>TokenLifetimesSpec</c> object.</summary>
public sealed partial record TokenLifetimesSpec
{
    /// <summary>The <c>accessTokenSeconds</c> property.</summary>
    [JsonPropertyName("accessTokenSeconds")]
    public int? AccessTokenSeconds { get; init; }

    /// <summary>
    /// A session ends after this much inactivity.
    /// </summary>
    [JsonPropertyName("sessionIdleSeconds")]
    public int? SessionIdleSeconds { get; init; }

    /// <summary>
    /// A session ends after this long, active or not.
    /// </summary>
    [JsonPropertyName("sessionMaxSeconds")]
    public int? SessionMaxSeconds { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TokenLifetimesSpec? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AccessTokenSeconds, other.AccessTokenSeconds)
        && global::Hyperfluid.Equality.Equal(SessionIdleSeconds, other.SessionIdleSeconds)
        && global::Hyperfluid.Equality.Equal(SessionMaxSeconds, other.SessionMaxSeconds)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AccessTokenSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionIdleSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionMaxSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
