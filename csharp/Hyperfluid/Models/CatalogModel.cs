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
/// A model in the catalog, in our units.
/// </summary>
/// <remarks>
/// Token prices are micro-credits per million tokens; unit prices are
/// micro-credits per image / request / search. One credit is one US dollar of
/// upstream cost — see [<c>price</c>](super::price) for why none of this is a float.
/// </remarks>
public sealed partial record CatalogModel
{
    /// <summary>The <c>available</c> property.</summary>
    [JsonPropertyName("available")]
    public required bool Available { get; init; }

    /// <summary>The <c>cache_read_micro_credits_per_mtok</c> property.</summary>
    [JsonPropertyName("cache_read_micro_credits_per_mtok")]
    public long? CacheReadMicroCreditsPerMtok { get; init; }

    /// <summary>The <c>cache_write_micro_credits_per_mtok</c> property.</summary>
    [JsonPropertyName("cache_write_micro_credits_per_mtok")]
    public long? CacheWriteMicroCreditsPerMtok { get; init; }

    /// <summary>The <c>completion_micro_credits_per_mtok</c> property.</summary>
    [JsonPropertyName("completion_micro_credits_per_mtok")]
    public required long CompletionMicroCreditsPerMtok { get; init; }

    /// <summary>The <c>context_length</c> property.</summary>
    [JsonPropertyName("context_length")]
    public int? ContextLength { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public required string Description { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public required string DisplayName { get; init; }

    /// <summary>The <c>first_seen_at</c> property.</summary>
    [JsonPropertyName("first_seen_at")]
    public required DateTimeOffset FirstSeenAt { get; init; }

    /// <summary>
    /// The model quotes a different price above some prompt length. The tiers
    /// are in <c>pricing["overrides"]</c>.
    /// </summary>
    [JsonPropertyName("has_price_tiers")]
    public required bool HasPriceTiers { get; init; }

    /// <summary>The <c>image_micro_credits_per_unit</c> property.</summary>
    [JsonPropertyName("image_micro_credits_per_unit")]
    public long? ImageMicroCreditsPerUnit { get; init; }

    /// <summary>The <c>input_modalities</c> property.</summary>
    [JsonPropertyName("input_modalities")]
    public required IReadOnlyList<string> InputModalities { get; init; }

    /// <summary>The <c>internal_reasoning_micro_credits_per_mtok</c> property.</summary>
    [JsonPropertyName("internal_reasoning_micro_credits_per_mtok")]
    public long? InternalReasoningMicroCreditsPerMtok { get; init; }

    /// <summary>The <c>last_seen_at</c> property.</summary>
    [JsonPropertyName("last_seen_at")]
    public required DateTimeOffset LastSeenAt { get; init; }

    /// <summary>The <c>max_completion_tokens</c> property.</summary>
    [JsonPropertyName("max_completion_tokens")]
    public int? MaxCompletionTokens { get; init; }

    /// <summary>The <c>model_id</c> property.</summary>
    [JsonPropertyName("model_id")]
    public required string ModelId { get; init; }

    /// <summary>The <c>output_modalities</c> property.</summary>
    [JsonPropertyName("output_modalities")]
    public required IReadOnlyList<string> OutputModalities { get; init; }

    /// <summary>The <c>pricing</c> property.</summary>
    [JsonPropertyName("pricing")]
    public required IReadOnlyDictionary<string, JsonNode> Pricing { get; init; }

    /// <summary>The <c>prompt_micro_credits_per_mtok</c> property.</summary>
    [JsonPropertyName("prompt_micro_credits_per_mtok")]
    public required long PromptMicroCreditsPerMtok { get; init; }

    /// <summary>The <c>request_micro_credits_per_unit</c> property.</summary>
    [JsonPropertyName("request_micro_credits_per_unit")]
    public long? RequestMicroCreditsPerUnit { get; init; }

    /// <summary>The <c>supported_parameters</c> property.</summary>
    [JsonPropertyName("supported_parameters")]
    public required IReadOnlyList<string> SupportedParameters { get; init; }

    /// <summary>The <c>tokenizer</c> property.</summary>
    [JsonPropertyName("tokenizer")]
    public string? Tokenizer { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The <c>vendor</c> property.</summary>
    [JsonPropertyName("vendor")]
    public required string Vendor { get; init; }

    /// <summary>The <c>web_search_micro_credits_per_unit</c> property.</summary>
    [JsonPropertyName("web_search_micro_credits_per_unit")]
    public long? WebSearchMicroCreditsPerUnit { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CatalogModel? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Available, other.Available)
        && global::Hyperfluid.Equality.Equal(CacheReadMicroCreditsPerMtok, other.CacheReadMicroCreditsPerMtok)
        && global::Hyperfluid.Equality.Equal(CacheWriteMicroCreditsPerMtok, other.CacheWriteMicroCreditsPerMtok)
        && global::Hyperfluid.Equality.Equal(CompletionMicroCreditsPerMtok, other.CompletionMicroCreditsPerMtok)
        && global::Hyperfluid.Equality.Equal(ContextLength, other.ContextLength)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(FirstSeenAt, other.FirstSeenAt)
        && global::Hyperfluid.Equality.Equal(HasPriceTiers, other.HasPriceTiers)
        && global::Hyperfluid.Equality.Equal(ImageMicroCreditsPerUnit, other.ImageMicroCreditsPerUnit)
        && global::Hyperfluid.Equality.Equal(InputModalities, other.InputModalities)
        && global::Hyperfluid.Equality.Equal(
            InternalReasoningMicroCreditsPerMtok,
            other.InternalReasoningMicroCreditsPerMtok
        )
        && global::Hyperfluid.Equality.Equal(LastSeenAt, other.LastSeenAt)
        && global::Hyperfluid.Equality.Equal(MaxCompletionTokens, other.MaxCompletionTokens)
        && global::Hyperfluid.Equality.Equal(ModelId, other.ModelId)
        && global::Hyperfluid.Equality.Equal(OutputModalities, other.OutputModalities)
        && global::Hyperfluid.Equality.Equal(Pricing, other.Pricing)
        && global::Hyperfluid.Equality.Equal(PromptMicroCreditsPerMtok, other.PromptMicroCreditsPerMtok)
        && global::Hyperfluid.Equality.Equal(RequestMicroCreditsPerUnit, other.RequestMicroCreditsPerUnit)
        && global::Hyperfluid.Equality.Equal(SupportedParameters, other.SupportedParameters)
        && global::Hyperfluid.Equality.Equal(Tokenizer, other.Tokenizer)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(Vendor, other.Vendor)
        && global::Hyperfluid.Equality.Equal(WebSearchMicroCreditsPerUnit, other.WebSearchMicroCreditsPerUnit)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Available));
        hash.Add(global::Hyperfluid.Equality.Hash(CacheReadMicroCreditsPerMtok));
        hash.Add(global::Hyperfluid.Equality.Hash(CacheWriteMicroCreditsPerMtok));
        hash.Add(global::Hyperfluid.Equality.Hash(CompletionMicroCreditsPerMtok));
        hash.Add(global::Hyperfluid.Equality.Hash(ContextLength));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(FirstSeenAt));
        hash.Add(global::Hyperfluid.Equality.Hash(HasPriceTiers));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageMicroCreditsPerUnit));
        hash.Add(global::Hyperfluid.Equality.Hash(InputModalities));
        hash.Add(global::Hyperfluid.Equality.Hash(InternalReasoningMicroCreditsPerMtok));
        hash.Add(global::Hyperfluid.Equality.Hash(LastSeenAt));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxCompletionTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(ModelId));
        hash.Add(global::Hyperfluid.Equality.Hash(OutputModalities));
        hash.Add(global::Hyperfluid.Equality.Hash(Pricing));
        hash.Add(global::Hyperfluid.Equality.Hash(PromptMicroCreditsPerMtok));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestMicroCreditsPerUnit));
        hash.Add(global::Hyperfluid.Equality.Hash(SupportedParameters));
        hash.Add(global::Hyperfluid.Equality.Hash(Tokenizer));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Vendor));
        hash.Add(global::Hyperfluid.Equality.Hash(WebSearchMicroCreditsPerUnit));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
