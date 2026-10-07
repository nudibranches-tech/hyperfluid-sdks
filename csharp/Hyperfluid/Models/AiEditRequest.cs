// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AiEditRequest</c> object.</summary>
public sealed partial record AiEditRequest
{
    /// <summary>
    /// Optional surrounding code (rest of the file / function) for context. Sent
    /// for reference only — the model must not echo it back.
    /// </summary>
    [JsonPropertyName("context")]
    public string? Context { get; init; }

    /// <summary>
    /// Natural-language instruction, e.g. "add error handling", "make it async".
    /// </summary>
    [JsonPropertyName("instruction")]
    public required string Instruction { get; init; }

    /// <summary>
    /// Language id for the prompt (e.g. "typescript", "rust"). Best-effort hint.
    /// </summary>
    [JsonPropertyName("language")]
    public string? Language { get; init; }

    /// <summary>
    /// Override the model id for this edit (paired with <c>provider</c>). Falls back to
    /// the workstation's configured model when unset.
    /// </summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>
    /// Override the inference PROVIDER for THIS edit ("sapience" | "openrouter"),
    /// so the IDE can pick the inline-edit model independently of the agent (the
    /// per-VM inline selector). Falls back to the workstation's configured
    /// provider when unset. The key is still resolved server-side from the
    /// workstation's own secrets, so the override can't exfiltrate anything.
    /// </summary>
    [JsonPropertyName("provider")]
    public string? Provider { get; init; }

    /// <summary>
    /// The code the user selected to rewrite.
    /// </summary>
    [JsonPropertyName("selection")]
    public required string Selection { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiEditRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Context, other.Context)
        && global::Hyperfluid.Equality.Equal(Instruction, other.Instruction)
        && global::Hyperfluid.Equality.Equal(Language, other.Language)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(Provider, other.Provider)
        && global::Hyperfluid.Equality.Equal(Selection, other.Selection)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Context));
        hash.Add(global::Hyperfluid.Equality.Hash(Instruction));
        hash.Add(global::Hyperfluid.Equality.Hash(Language));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(Provider));
        hash.Add(global::Hyperfluid.Equality.Hash(Selection));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
