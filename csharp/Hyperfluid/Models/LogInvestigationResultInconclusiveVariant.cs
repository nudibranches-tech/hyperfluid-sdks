// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>LogInvestigationResultInconclusiveVariant</c> object.</summary>
public sealed partial record LogInvestigationResultInconclusiveVariant
{
    /// <summary>The <c>next</c> property.</summary>
    [JsonPropertyName("next")]
    public required IReadOnlyList<NextAction> Next { get; init; }

    /// <summary>
    /// 0 to 4 entries, at most 160 characters each.
    /// </summary>
    [JsonPropertyName("not_covered")]
    public required IReadOnlyList<string> NotCovered { get; init; }

    /// <summary>The <c>outcome</c> property.</summary>
    [JsonPropertyName("outcome")]
    public string Outcome { get; init; } = "inconclusive";

    /// <summary>
    /// 0 to 8 entries.
    /// </summary>
    [JsonPropertyName("ruled_out")]
    public required IReadOnlyList<RuledOut> RuledOut { get; init; }

    /// <summary>
    /// At most 600 characters.
    /// </summary>
    [JsonPropertyName("summary")]
    public required string Summary { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LogInvestigationResultInconclusiveVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Next, other.Next)
        && global::Hyperfluid.Equality.Equal(NotCovered, other.NotCovered)
        && global::Hyperfluid.Equality.Equal(Outcome, other.Outcome)
        && global::Hyperfluid.Equality.Equal(RuledOut, other.RuledOut)
        && global::Hyperfluid.Equality.Equal(Summary, other.Summary)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Next));
        hash.Add(global::Hyperfluid.Equality.Hash(NotCovered));
        hash.Add(global::Hyperfluid.Equality.Hash(Outcome));
        hash.Add(global::Hyperfluid.Equality.Hash(RuledOut));
        hash.Add(global::Hyperfluid.Equality.Hash(Summary));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
