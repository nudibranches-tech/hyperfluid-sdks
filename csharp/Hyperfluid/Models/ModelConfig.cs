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
/// Extra configuration for the model serving instance.
/// </summary>
public sealed partial record ModelConfig
{
    /// <summary>The <c>decision</c> property.</summary>
    [JsonPropertyName("decision")]
    public DecisionServingConfig? Decision { get; init; }

    /// <summary>
    /// Extra CLI arguments passed to the runtime
    /// </summary>
    [JsonPropertyName("extraArgs")]
    public IReadOnlyList<string>? ExtraArgs { get; init; }

    /// <summary>
    /// Container image override (decision and transcription servings). Absent means the
    /// platform default, resolved at reconcile time and never written here,
    /// so an image bump reaches existing servings.
    /// </summary>
    [JsonPropertyName("image")]
    public string? Image { get; init; }

    /// <summary>
    /// Maximum model context length (vLLM --max-model-len)
    /// </summary>
    [JsonPropertyName("maxModelLen")]
    public int? MaxModelLen { get; init; }

    /// <summary>The <c>schedulingPolicy</c> property.</summary>
    [JsonPropertyName("schedulingPolicy")]
    public SchedulingPolicy? SchedulingPolicy { get; init; }

    /// <summary>
    /// Served model name override
    /// </summary>
    [JsonPropertyName("servedModelName")]
    public string? ServedModelName { get; init; }

    /// <summary>
    /// Custom storage URI (e.g. s3:// or pvc://)
    /// </summary>
    [JsonPropertyName("storageUri")]
    public string? StorageUri { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ModelConfig? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Decision, other.Decision)
        && global::Hyperfluid.Equality.Equal(ExtraArgs, other.ExtraArgs)
        && global::Hyperfluid.Equality.Equal(Image, other.Image)
        && global::Hyperfluid.Equality.Equal(MaxModelLen, other.MaxModelLen)
        && global::Hyperfluid.Equality.Equal(SchedulingPolicy, other.SchedulingPolicy)
        && global::Hyperfluid.Equality.Equal(ServedModelName, other.ServedModelName)
        && global::Hyperfluid.Equality.Equal(StorageUri, other.StorageUri)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Decision));
        hash.Add(global::Hyperfluid.Equality.Hash(ExtraArgs));
        hash.Add(global::Hyperfluid.Equality.Hash(Image));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxModelLen));
        hash.Add(global::Hyperfluid.Equality.Hash(SchedulingPolicy));
        hash.Add(global::Hyperfluid.Equality.Hash(ServedModelName));
        hash.Add(global::Hyperfluid.Equality.Hash(StorageUri));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
