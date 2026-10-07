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
/// Response for AI classification result.
/// </summary>
public sealed partial record AiClassificationResultResponse
{
    /// <summary>The <c>compliance_tags</c> property.</summary>
    [JsonPropertyName("compliance_tags")]
    public required IReadOnlyList<string> ComplianceTags { get; init; }

    /// <summary>The <c>confidence</c> property.</summary>
    [JsonPropertyName("confidence")]
    public required float Confidence { get; init; }

    /// <summary>The <c>reasoning</c> property.</summary>
    [JsonPropertyName("reasoning")]
    public required string Reasoning { get; init; }

    /// <summary>The <c>sensitivity</c> property.</summary>
    [JsonPropertyName("sensitivity")]
    public required SensitivityLevel Sensitivity { get; init; }

    /// <summary>The <c>table_fqdn</c> property.</summary>
    [JsonPropertyName("table_fqdn")]
    public required string TableFqdn { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiClassificationResultResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ComplianceTags, other.ComplianceTags)
        && global::Hyperfluid.Equality.Equal(Confidence, other.Confidence)
        && global::Hyperfluid.Equality.Equal(Reasoning, other.Reasoning)
        && global::Hyperfluid.Equality.Equal(Sensitivity, other.Sensitivity)
        && global::Hyperfluid.Equality.Equal(TableFqdn, other.TableFqdn)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ComplianceTags));
        hash.Add(global::Hyperfluid.Equality.Hash(Confidence));
        hash.Add(global::Hyperfluid.Equality.Hash(Reasoning));
        hash.Add(global::Hyperfluid.Equality.Hash(Sensitivity));
        hash.Add(global::Hyperfluid.Equality.Hash(TableFqdn));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
