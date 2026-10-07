// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>OrganizationQuotaResponse</c> object.</summary>
public sealed partial record OrganizationQuotaResponse
{
    /// <summary>The <c>capacity</c> property.</summary>
    [JsonPropertyName("capacity")]
    public required IReadOnlyList<CapacityUsageItemResponse> Capacity { get; init; }

    /// <summary>The <c>profile</c> property.</summary>
    [JsonPropertyName("profile")]
    public required QuotaProfileResponse Profile { get; init; }

    /// <summary>The <c>usage</c> property.</summary>
    [JsonPropertyName("usage")]
    public required IReadOnlyList<QuotaUsageItemResponse> Usage { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OrganizationQuotaResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Capacity, other.Capacity)
        && global::Hyperfluid.Equality.Equal(Profile, other.Profile)
        && global::Hyperfluid.Equality.Equal(Usage, other.Usage)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Capacity));
        hash.Add(global::Hyperfluid.Equality.Hash(Profile));
        hash.Add(global::Hyperfluid.Equality.Hash(Usage));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
