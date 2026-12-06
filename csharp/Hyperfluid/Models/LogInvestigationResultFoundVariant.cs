// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>LogInvestigationResultFoundVariant</c> object.</summary>
public sealed partial record LogInvestigationResultFoundVariant
{
    /// <summary>
    /// At most 1200 characters, plain text.
    /// </summary>
    [JsonPropertyName("cause")]
    public required string Cause { get; init; }

    /// <summary>The <c>confidence</c> property.</summary>
    [JsonPropertyName("confidence")]
    public required InvestigationConfidence Confidence { get; init; }

    /// <summary>
    /// 1 to 8 entries.
    /// </summary>
    [JsonPropertyName("evidence")]
    public required IReadOnlyList<Evidence> Evidence { get; init; }

    /// <summary>
    /// 0 to 4 entries.
    /// </summary>
    [JsonPropertyName("fixes")]
    public required IReadOnlyList<SuggestedFix> Fixes { get; init; }

    /// <summary>The <c>outcome</c> property.</summary>
    [JsonPropertyName("outcome")]
    public string Outcome { get; init; } = "found";

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LogInvestigationResultFoundVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Cause, other.Cause)
        && global::Hyperfluid.Equality.Equal(Confidence, other.Confidence)
        && global::Hyperfluid.Equality.Equal(Evidence, other.Evidence)
        && global::Hyperfluid.Equality.Equal(Fixes, other.Fixes)
        && global::Hyperfluid.Equality.Equal(Outcome, other.Outcome)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Cause));
        hash.Add(global::Hyperfluid.Equality.Hash(Confidence));
        hash.Add(global::Hyperfluid.Equality.Hash(Evidence));
        hash.Add(global::Hyperfluid.Equality.Hash(Fixes));
        hash.Add(global::Hyperfluid.Equality.Hash(Outcome));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
