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
/// Consumption grouped by model, for the credits panel.
/// </summary>
public sealed partial record CreditSpendByModel
{
    /// <summary>The <c>calls</c> property.</summary>
    [JsonPropertyName("calls")]
    public required long Calls { get; init; }

    /// <summary>The <c>model_id</c> property.</summary>
    [JsonPropertyName("model_id")]
    public required string ModelId { get; init; }

    /// <summary>The <c>spent_micro_credits</c> property.</summary>
    [JsonPropertyName("spent_micro_credits")]
    public required long SpentMicroCredits { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreditSpendByModel? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Calls, other.Calls)
        && global::Hyperfluid.Equality.Equal(ModelId, other.ModelId)
        && global::Hyperfluid.Equality.Equal(SpentMicroCredits, other.SpentMicroCredits)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Calls));
        hash.Add(global::Hyperfluid.Equality.Hash(ModelId));
        hash.Add(global::Hyperfluid.Equality.Hash(SpentMicroCredits));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
