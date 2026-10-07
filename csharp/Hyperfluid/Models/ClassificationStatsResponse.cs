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
/// Response for classification statistics.
/// </summary>
public sealed partial record ClassificationStatsResponse
{
    /// <summary>The <c>ai_classified_count</c> property.</summary>
    [JsonPropertyName("ai_classified_count")]
    public required long AiClassifiedCount { get; init; }

    /// <summary>The <c>classified_count</c> property.</summary>
    [JsonPropertyName("classified_count")]
    public required long ClassifiedCount { get; init; }

    /// <summary>The <c>confidential_count</c> property.</summary>
    [JsonPropertyName("confidential_count")]
    public required long ConfidentialCount { get; init; }

    /// <summary>The <c>financial_count</c> property.</summary>
    [JsonPropertyName("financial_count")]
    public required long FinancialCount { get; init; }

    /// <summary>The <c>internal_count</c> property.</summary>
    [JsonPropertyName("internal_count")]
    public required long InternalCount { get; init; }

    /// <summary>The <c>legal_count</c> property.</summary>
    [JsonPropertyName("legal_count")]
    public required long LegalCount { get; init; }

    /// <summary>The <c>manual_classified_count</c> property.</summary>
    [JsonPropertyName("manual_classified_count")]
    public required long ManualClassifiedCount { get; init; }

    /// <summary>The <c>pci_count</c> property.</summary>
    [JsonPropertyName("pci_count")]
    public required long PciCount { get; init; }

    /// <summary>The <c>phi_count</c> property.</summary>
    [JsonPropertyName("phi_count")]
    public required long PhiCount { get; init; }

    /// <summary>The <c>pii_count</c> property.</summary>
    [JsonPropertyName("pii_count")]
    public required long PiiCount { get; init; }

    /// <summary>The <c>public_count</c> property.</summary>
    [JsonPropertyName("public_count")]
    public required long PublicCount { get; init; }

    /// <summary>The <c>restricted_count</c> property.</summary>
    [JsonPropertyName("restricted_count")]
    public required long RestrictedCount { get; init; }

    /// <summary>The <c>total_tables</c> property.</summary>
    [JsonPropertyName("total_tables")]
    public required long TotalTables { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ClassificationStatsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AiClassifiedCount, other.AiClassifiedCount)
        && global::Hyperfluid.Equality.Equal(ClassifiedCount, other.ClassifiedCount)
        && global::Hyperfluid.Equality.Equal(ConfidentialCount, other.ConfidentialCount)
        && global::Hyperfluid.Equality.Equal(FinancialCount, other.FinancialCount)
        && global::Hyperfluid.Equality.Equal(InternalCount, other.InternalCount)
        && global::Hyperfluid.Equality.Equal(LegalCount, other.LegalCount)
        && global::Hyperfluid.Equality.Equal(ManualClassifiedCount, other.ManualClassifiedCount)
        && global::Hyperfluid.Equality.Equal(PciCount, other.PciCount)
        && global::Hyperfluid.Equality.Equal(PhiCount, other.PhiCount)
        && global::Hyperfluid.Equality.Equal(PiiCount, other.PiiCount)
        && global::Hyperfluid.Equality.Equal(PublicCount, other.PublicCount)
        && global::Hyperfluid.Equality.Equal(RestrictedCount, other.RestrictedCount)
        && global::Hyperfluid.Equality.Equal(TotalTables, other.TotalTables)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AiClassifiedCount));
        hash.Add(global::Hyperfluid.Equality.Hash(ClassifiedCount));
        hash.Add(global::Hyperfluid.Equality.Hash(ConfidentialCount));
        hash.Add(global::Hyperfluid.Equality.Hash(FinancialCount));
        hash.Add(global::Hyperfluid.Equality.Hash(InternalCount));
        hash.Add(global::Hyperfluid.Equality.Hash(LegalCount));
        hash.Add(global::Hyperfluid.Equality.Hash(ManualClassifiedCount));
        hash.Add(global::Hyperfluid.Equality.Hash(PciCount));
        hash.Add(global::Hyperfluid.Equality.Hash(PhiCount));
        hash.Add(global::Hyperfluid.Equality.Hash(PiiCount));
        hash.Add(global::Hyperfluid.Equality.Hash(PublicCount));
        hash.Add(global::Hyperfluid.Equality.Hash(RestrictedCount));
        hash.Add(global::Hyperfluid.Equality.Hash(TotalTables));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
