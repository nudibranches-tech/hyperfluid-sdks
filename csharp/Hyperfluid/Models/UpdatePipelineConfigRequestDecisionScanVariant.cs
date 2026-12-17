// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>UpdatePipelineConfigRequestDecisionScanVariant</c> object.</summary>
public sealed partial record UpdatePipelineConfigRequestDecisionScanVariant
{
    /// <summary>The <c>max_duration_minutes</c> property.</summary>
    [JsonPropertyName("max_duration_minutes")]
    public int? MaxDurationMinutes { get; init; }

    /// <summary>The <c>questions</c> property.</summary>
    [JsonPropertyName("questions")]
    public required IReadOnlyDictionary<string, SystemOneQuestion> Questions { get; init; }

    /// <summary>The <c>sample_rows</c> property.</summary>
    [JsonPropertyName("sample_rows")]
    public int? SampleRows { get; init; }

    /// <summary>The <c>schedule</c> property.</summary>
    [JsonPropertyName("schedule")]
    public string? Schedule { get; init; }

    /// <summary>The <c>sensitivity</c> property.</summary>
    [JsonPropertyName("sensitivity")]
    public DecideSensitivity? Sensitivity { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public required MetadataStorageConfig Source { get; init; }

    /// <summary>The <c>url</c> property.</summary>
    [JsonPropertyName("url")]
    public required string Url { get; init; }

    /// <summary>The <c>type</c> property.</summary>
    [JsonPropertyName("type")]
    public string Type { get; init; } = "decision_scan";

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdatePipelineConfigRequestDecisionScanVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(MaxDurationMinutes, other.MaxDurationMinutes)
        && global::Hyperfluid.Equality.Equal(Questions, other.Questions)
        && global::Hyperfluid.Equality.Equal(SampleRows, other.SampleRows)
        && global::Hyperfluid.Equality.Equal(Schedule, other.Schedule)
        && global::Hyperfluid.Equality.Equal(Sensitivity, other.Sensitivity)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(Url, other.Url)
        && global::Hyperfluid.Equality.Equal(Type, other.Type)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(MaxDurationMinutes));
        hash.Add(global::Hyperfluid.Equality.Hash(Questions));
        hash.Add(global::Hyperfluid.Equality.Hash(SampleRows));
        hash.Add(global::Hyperfluid.Equality.Hash(Schedule));
        hash.Add(global::Hyperfluid.Equality.Hash(Sensitivity));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(Url));
        hash.Add(global::Hyperfluid.Equality.Hash(Type));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
