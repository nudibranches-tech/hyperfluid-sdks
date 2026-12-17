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
/// Trino pipelines: Markitdown, HephaistosPdfeed, Labelizer, Omnifeed.
/// </summary>
public sealed partial record UpdatePipelineConfigRequestTrinoVariant
{
    /// <summary>The <c>classification</c> property.</summary>
    [JsonPropertyName("classification")]
    public ClassificationConfig? Classification { get; init; }

    /// <summary>The <c>decision</c> property.</summary>
    [JsonPropertyName("decision")]
    public DecideStepConfig? Decision { get; init; }

    /// <summary>
    /// Run budget in minutes; absent means "derive it from the schedule".
    /// </summary>
    [JsonPropertyName("max_duration_minutes")]
    public int? MaxDurationMinutes { get; init; }

    /// <summary>The <c>metadata_storage</c> property.</summary>
    [JsonPropertyName("metadata_storage")]
    public required MetadataStorageConfig MetadataStorage { get; init; }

    /// <summary>The <c>ocr_provider</c> property.</summary>
    [JsonPropertyName("ocr_provider")]
    public OcrProviderConfig? OcrProvider { get; init; }

    /// <summary>The <c>pipeline_type</c> property.</summary>
    [JsonPropertyName("pipeline_type")]
    public required PipelineType PipelineType { get; init; }

    /// <summary>
    /// New cron expression or <c>"one_off"</c>; omit to keep the schedule.
    /// </summary>
    [JsonPropertyName("schedule")]
    public string? Schedule { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public required FileSorterSourceConfig Source { get; init; }

    /// <summary>The <c>split_by_page</c> property.</summary>
    [JsonPropertyName("split_by_page")]
    public bool? SplitByPage { get; init; }

    /// <summary>The <c>type</c> property.</summary>
    [JsonPropertyName("type")]
    public string Type { get; init; } = "trino";

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdatePipelineConfigRequestTrinoVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Classification, other.Classification)
        && global::Hyperfluid.Equality.Equal(Decision, other.Decision)
        && global::Hyperfluid.Equality.Equal(MaxDurationMinutes, other.MaxDurationMinutes)
        && global::Hyperfluid.Equality.Equal(MetadataStorage, other.MetadataStorage)
        && global::Hyperfluid.Equality.Equal(OcrProvider, other.OcrProvider)
        && global::Hyperfluid.Equality.Equal(PipelineType, other.PipelineType)
        && global::Hyperfluid.Equality.Equal(Schedule, other.Schedule)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(SplitByPage, other.SplitByPage)
        && global::Hyperfluid.Equality.Equal(Type, other.Type)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Classification));
        hash.Add(global::Hyperfluid.Equality.Hash(Decision));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxDurationMinutes));
        hash.Add(global::Hyperfluid.Equality.Hash(MetadataStorage));
        hash.Add(global::Hyperfluid.Equality.Hash(OcrProvider));
        hash.Add(global::Hyperfluid.Equality.Hash(PipelineType));
        hash.Add(global::Hyperfluid.Equality.Hash(Schedule));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(SplitByPage));
        hash.Add(global::Hyperfluid.Equality.Hash(Type));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
