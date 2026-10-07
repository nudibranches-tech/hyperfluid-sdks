// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>SecuritySummaryResponse</c> object.</summary>
public sealed partial record SecuritySummaryResponse
{
    /// <summary>The <c>allowed</c> property.</summary>
    [JsonPropertyName("allowed")]
    public required long Allowed { get; init; }

    /// <summary>The <c>denied</c> property.</summary>
    [JsonPropertyName("denied")]
    public required long Denied { get; init; }

    /// <summary>The <c>top_denied_resources</c> property.</summary>
    [JsonPropertyName("top_denied_resources")]
    public required IReadOnlyList<ResourceDenialCount> TopDeniedResources { get; init; }

    /// <summary>The <c>top_denied_users</c> property.</summary>
    [JsonPropertyName("top_denied_users")]
    public required IReadOnlyList<UserDenialCount> TopDeniedUsers { get; init; }

    /// <summary>The <c>total_attempts</c> property.</summary>
    [JsonPropertyName("total_attempts")]
    public required long TotalAttempts { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SecuritySummaryResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Allowed, other.Allowed)
        && global::Hyperfluid.Equality.Equal(Denied, other.Denied)
        && global::Hyperfluid.Equality.Equal(TopDeniedResources, other.TopDeniedResources)
        && global::Hyperfluid.Equality.Equal(TopDeniedUsers, other.TopDeniedUsers)
        && global::Hyperfluid.Equality.Equal(TotalAttempts, other.TotalAttempts)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Allowed));
        hash.Add(global::Hyperfluid.Equality.Hash(Denied));
        hash.Add(global::Hyperfluid.Equality.Hash(TopDeniedResources));
        hash.Add(global::Hyperfluid.Equality.Hash(TopDeniedUsers));
        hash.Add(global::Hyperfluid.Equality.Hash(TotalAttempts));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
