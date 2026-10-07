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
/// Optional extraction step appended after landing attachments to S3 in an inbound email pipeline
/// </summary>
public sealed partial record InboundEmailExtractionConfig
{
    /// <summary>The <c>metadata_storage</c> property.</summary>
    [JsonPropertyName("metadata_storage")]
    public required MetadataStorageConfig MetadataStorage { get; init; }

    /// <summary>
    /// API key for Mistral OCR. Required when ocr_provider is Mistral (the default).
    /// </summary>
    [JsonPropertyName("ocr_api_key")]
    public string? OcrApiKey { get; init; }

    /// <summary>The <c>ocr_provider</c> property.</summary>
    [JsonPropertyName("ocr_provider")]
    public OcrProviderConfig? OcrProvider { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InboundEmailExtractionConfig? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(MetadataStorage, other.MetadataStorage)
        && global::Hyperfluid.Equality.Equal(OcrApiKey, other.OcrApiKey)
        && global::Hyperfluid.Equality.Equal(OcrProvider, other.OcrProvider)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(MetadataStorage));
        hash.Add(global::Hyperfluid.Equality.Hash(OcrApiKey));
        hash.Add(global::Hyperfluid.Equality.Hash(OcrProvider));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
