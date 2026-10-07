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
/// Response for a table classification.
/// </summary>
public sealed partial record TableClassificationResponse
{
    /// <summary>The <c>ai_confidence</c> property.</summary>
    [JsonPropertyName("ai_confidence")]
    public float? AiConfidence { get; init; }

    /// <summary>The <c>ai_generated</c> property.</summary>
    [JsonPropertyName("ai_generated")]
    public required bool AiGenerated { get; init; }

    /// <summary>The <c>ai_reasoning</c> property.</summary>
    [JsonPropertyName("ai_reasoning")]
    public string? AiReasoning { get; init; }

    /// <summary>The <c>classified_at</c> property.</summary>
    [JsonPropertyName("classified_at")]
    public required DateTimeOffset ClassifiedAt { get; init; }

    /// <summary>The <c>classified_by</c> property.</summary>
    [JsonPropertyName("classified_by")]
    public Guid? ClassifiedBy { get; init; }

    /// <summary>The <c>compliance_tags</c> property.</summary>
    [JsonPropertyName("compliance_tags")]
    public required IReadOnlyList<string> ComplianceTags { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>data_dock_id</c> property.</summary>
    [JsonPropertyName("data_dock_id")]
    public required Guid DataDockId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>sensitivity</c> property.</summary>
    [JsonPropertyName("sensitivity")]
    public required SensitivityLevel Sensitivity { get; init; }

    /// <summary>The <c>table_fqdn</c> property.</summary>
    [JsonPropertyName("table_fqdn")]
    public required string TableFqdn { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TableClassificationResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AiConfidence, other.AiConfidence)
        && global::Hyperfluid.Equality.Equal(AiGenerated, other.AiGenerated)
        && global::Hyperfluid.Equality.Equal(AiReasoning, other.AiReasoning)
        && global::Hyperfluid.Equality.Equal(ClassifiedAt, other.ClassifiedAt)
        && global::Hyperfluid.Equality.Equal(ClassifiedBy, other.ClassifiedBy)
        && global::Hyperfluid.Equality.Equal(ComplianceTags, other.ComplianceTags)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(DataDockId, other.DataDockId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Sensitivity, other.Sensitivity)
        && global::Hyperfluid.Equality.Equal(TableFqdn, other.TableFqdn)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AiConfidence));
        hash.Add(global::Hyperfluid.Equality.Hash(AiGenerated));
        hash.Add(global::Hyperfluid.Equality.Hash(AiReasoning));
        hash.Add(global::Hyperfluid.Equality.Hash(ClassifiedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ClassifiedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(ComplianceTags));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Sensitivity));
        hash.Add(global::Hyperfluid.Equality.Hash(TableFqdn));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
