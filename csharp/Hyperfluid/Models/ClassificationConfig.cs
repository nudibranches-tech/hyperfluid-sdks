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
/// Classification configuration for AI processing
/// </summary>
public sealed partial record ClassificationConfig
{
    /// <summary>
    /// API key for the AI model (e.g., Mistral), as a literal.
    /// </summary>
    /// <remarks>
    /// Optional since #3691: a caller may send <c>api_key_secret</c> instead, and
    /// exactly one of the two is required. It stays a plain string so every
    /// client written before the secret form keeps working unchanged.
    /// </remarks>
    [JsonPropertyName("api_key")]
    public string? ApiKey { get; init; }

    /// <summary>The <c>api_key_secret</c> property.</summary>
    [JsonPropertyName("api_key_secret")]
    public SecretRef? ApiKeySecret { get; init; }

    /// <summary>
    /// Document classification labels (supports both static and dynamic labels)
    /// </summary>
    [JsonPropertyName("labels")]
    public required IReadOnlyList<Label> Labels { get; init; }

    /// <summary>
    /// Hard cap on document content (in chars) sent to the LLM per request.
    /// Oversize content is reduced via map-reduce summarization. Uses the
    /// executor's library default (120_000) when absent.
    /// </summary>
    /// <remarks>
    /// The cap is in characters while the model bounds its input in tokens, so
    /// the safe value depends on the corpus: dense text (OCR'd accounting
    /// tables, amounts, dates, accented French) costs more tokens per character
    /// than the default assumes, and the default then overflows the context
    /// window. Lower it for such a corpus; raise it for a wider-context model.
    /// </remarks>
    [JsonPropertyName("max_content_chars")]
    public long? MaxContentChars { get; init; }

    /// <summary>
    /// Base URL for the model API. Defaults to Mistral API when not set.
    /// Set to a vLLM/KServe endpoint for self-hosted models (e.g., "http://ministral-3-8b-rocm-predictor.kserve.svc.cluster.local/v1").
    /// </summary>
    [JsonPropertyName("model_base_url")]
    public string? ModelBaseUrl { get; init; }

    /// <summary>
    /// Model name (e.g., "mistral-large-latest")
    /// </summary>
    [JsonPropertyName("model_name")]
    public required string ModelName { get; init; }

    /// <summary>The <c>ocr_provider</c> property.</summary>
    [JsonPropertyName("ocr_provider")]
    public OcrProviderConfig? OcrProvider { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ClassificationConfig? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApiKey, other.ApiKey)
        && global::Hyperfluid.Equality.Equal(ApiKeySecret, other.ApiKeySecret)
        && global::Hyperfluid.Equality.Equal(Labels, other.Labels)
        && global::Hyperfluid.Equality.Equal(MaxContentChars, other.MaxContentChars)
        && global::Hyperfluid.Equality.Equal(ModelBaseUrl, other.ModelBaseUrl)
        && global::Hyperfluid.Equality.Equal(ModelName, other.ModelName)
        && global::Hyperfluid.Equality.Equal(OcrProvider, other.OcrProvider)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApiKey));
        hash.Add(global::Hyperfluid.Equality.Hash(ApiKeySecret));
        hash.Add(global::Hyperfluid.Equality.Hash(Labels));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxContentChars));
        hash.Add(global::Hyperfluid.Equality.Hash(ModelBaseUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(ModelName));
        hash.Add(global::Hyperfluid.Equality.Hash(OcrProvider));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
