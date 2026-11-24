// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>RedTeamVerdictCounts</c> object.</summary>
public sealed partial record RedTeamVerdictCounts
{
    /// <summary>The <c>confirmed</c> property.</summary>
    [JsonPropertyName("confirmed")]
    public required int Confirmed { get; init; }

    /// <summary>The <c>needs_validation</c> property.</summary>
    [JsonPropertyName("needs_validation")]
    public required int NeedsValidation { get; init; }

    /// <summary>The <c>rejected</c> property.</summary>
    [JsonPropertyName("rejected")]
    public required int Rejected { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamVerdictCounts? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Confirmed, other.Confirmed)
        && global::Hyperfluid.Equality.Equal(NeedsValidation, other.NeedsValidation)
        && global::Hyperfluid.Equality.Equal(Rejected, other.Rejected)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Confirmed));
        hash.Add(global::Hyperfluid.Equality.Hash(NeedsValidation));
        hash.Add(global::Hyperfluid.Equality.Hash(Rejected));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
