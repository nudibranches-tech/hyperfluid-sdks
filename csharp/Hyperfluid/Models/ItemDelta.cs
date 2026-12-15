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
/// One item that differs between two Specs read from git: its hash before and after, which is what
/// approvals bind to (ADR-0060 D7). Edges are items.
/// </summary>
public sealed partial record ItemDelta
{
    /// <summary>The <c>ai_drafted</c> property.</summary>
    [JsonPropertyName("ai_drafted")]
    public AiDrafted? AiDrafted { get; init; }

    /// <summary>
    /// The item as the Change leaves it (absent for an item it removes).
    /// </summary>
    [JsonPropertyName("body_after")]
    public JsonNode? BodyAfter { get; init; }

    /// <summary>
    /// The item as it was before (absent for an item the Change adds): what the before/after of
    /// the item drawer shows, field by field.
    /// </summary>
    [JsonPropertyName("body_before")]
    public JsonNode? BodyBefore { get; init; }

    /// <summary>The <c>hash_after</c> property.</summary>
    [JsonPropertyName("hash_after")]
    public string? HashAfter { get; init; }

    /// <summary>The <c>hash_before</c> property.</summary>
    [JsonPropertyName("hash_before")]
    public string? HashBefore { get; init; }

    /// <summary>The <c>key</c> property.</summary>
    [JsonPropertyName("key")]
    public required string Key { get; init; }

    /// <summary>The <c>layer</c> property.</summary>
    [JsonPropertyName("layer")]
    public required Layer Layer { get; init; }

    /// <summary>The <c>op</c> property.</summary>
    [JsonPropertyName("op")]
    public required DeltaOp Op { get; init; }

    /// <summary>
    /// Where it is written (<c>openspec/specs/&lt;feature&gt;/spec.md</c>, or the Change's delta file): the
    /// feature it belongs to.
    /// </summary>
    [JsonPropertyName("path")]
    public string? Path { get; init; }

    /// <summary>
    /// The item in words: as the Change leaves it, or as it was for an item it removes.
    /// </summary>
    [JsonPropertyName("title")]
    public string? Title { get; init; }

    /// <summary>
    /// The words it had before, when the Change rewrote them.
    /// </summary>
    [JsonPropertyName("title_before")]
    public string? TitleBefore { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ItemDelta? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AiDrafted, other.AiDrafted)
        && global::Hyperfluid.Equality.Equal(BodyAfter, other.BodyAfter)
        && global::Hyperfluid.Equality.Equal(BodyBefore, other.BodyBefore)
        && global::Hyperfluid.Equality.Equal(HashAfter, other.HashAfter)
        && global::Hyperfluid.Equality.Equal(HashBefore, other.HashBefore)
        && global::Hyperfluid.Equality.Equal(Key, other.Key)
        && global::Hyperfluid.Equality.Equal(Layer, other.Layer)
        && global::Hyperfluid.Equality.Equal(Op, other.Op)
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(TitleBefore, other.TitleBefore)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AiDrafted));
        hash.Add(global::Hyperfluid.Equality.Hash(BodyAfter));
        hash.Add(global::Hyperfluid.Equality.Hash(BodyBefore));
        hash.Add(global::Hyperfluid.Equality.Hash(HashAfter));
        hash.Add(global::Hyperfluid.Equality.Hash(HashBefore));
        hash.Add(global::Hyperfluid.Equality.Hash(Key));
        hash.Add(global::Hyperfluid.Equality.Hash(Layer));
        hash.Add(global::Hyperfluid.Equality.Hash(Op));
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(TitleBefore));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
