// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>RedTeamIdentityDetailResponse</c> object.</summary>
public sealed partial record RedTeamIdentityDetailResponse
{
    /// <summary>The <c>identity</c> property.</summary>
    [JsonPropertyName("identity")]
    public required RedTeamIdentityResponse Identity { get; init; }

    /// <summary>
    /// The identity's record in every tracked run that reported it, newest
    /// first.
    /// </summary>
    [JsonPropertyName("occurrences")]
    public required IReadOnlyList<RedTeamFindingResponse> Occurrences { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamIdentityDetailResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Identity, other.Identity)
        && global::Hyperfluid.Equality.Equal(Occurrences, other.Occurrences)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Identity));
        hash.Add(global::Hyperfluid.Equality.Hash(Occurrences));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
