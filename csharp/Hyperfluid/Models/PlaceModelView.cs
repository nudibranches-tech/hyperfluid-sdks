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
/// What a place's model key is: its purpose, its model, its budget (in credits) and what it
/// spent this month when the gateway says it.
/// </summary>
public sealed partial record PlaceModelView
{
    /// <summary>
    /// The monthly ceiling, in platform credits (1 credit = 1 USD of upstream cost).
    /// </summary>
    [JsonPropertyName("budget_credits")]
    public double? BudgetCredits { get; init; }

    /// <summary>The <c>model</c> property.</summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>The <c>purpose</c> property.</summary>
    [JsonPropertyName("purpose")]
    public string? Purpose { get; init; }

    /// <summary>
    /// Spent this month, in credits, as the gateway last said; absent when unread.
    /// </summary>
    [JsonPropertyName("spent_credits")]
    public double? SpentCredits { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PlaceModelView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BudgetCredits, other.BudgetCredits)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(Purpose, other.Purpose)
        && global::Hyperfluid.Equality.Equal(SpentCredits, other.SpentCredits)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BudgetCredits));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(Purpose));
        hash.Add(global::Hyperfluid.Equality.Hash(SpentCredits));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
