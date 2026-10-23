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
/// A model the user can run a turn on. <c>id</c> is the "providerID/modelID" string
/// the message POST forwards to opencode. The list is opencode's OWN view
/// (<c>GET /config/providers</c>) filtered to the workstation's configured inference
/// provider, so every entry is by construction a model opencode can resolve —
/// the entrypoint registers the provider's full catalogue in opencode's config
/// (<c>dev-workstations/image/entrypoint.sh</c>, <c>configure_opencode_provider</c>).
/// </summary>
public sealed partial record ModelOption
{
    /// <summary>
    /// The model accepts image input (attachments are handed to it).
    /// </summary>
    [JsonPropertyName("attachment")]
    public bool? Attachment { get; init; }

    /// <summary>
    /// Context window length, when the provider reports it.
    /// </summary>
    [JsonPropertyName("context")]
    public long? Context { get; init; }

    /// <summary>
    /// "providerID/modelID", e.g. "openrouter/&lt;provider&gt;/&lt;model&gt;".
    /// </summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>
    /// True for the model opencode falls back to when a turn sends no explicit
    /// <c>model</c>: opencode's configured <c>model</c> (which the entrypoint sets from the
    /// workstation's <c>inference.model</c>, else its curated default). Read live from
    /// this workstation's opencode, so it is always this workstation's default.
    /// The picker uses it to name + pre-select the default instead of a generic
    /// "Auto" entry.
    /// </summary>
    [JsonPropertyName("is_default")]
    public bool? IsDefault { get; init; }

    /// <summary>
    /// Human label, e.g. "Anthropic: Claude 3.5 Sonnet".
    /// </summary>
    [JsonPropertyName("label")]
    public required string Label { get; init; }

    /// <summary>
    /// opencode provider id: "sapience" (in-cluster / local) or "openrouter"
    /// (remote). The picker groups on it.
    /// </summary>
    [JsonPropertyName("provider")]
    public required string Provider { get; init; }

    /// <summary>
    /// Provider display name as opencode reports it ("OpenRouter",
    /// "Sapience (in-cluster)"), for the picker's group heading.
    /// </summary>
    [JsonPropertyName("provider_name")]
    public string? ProviderName { get; init; }

    /// <summary>
    /// The model emits a reasoning trace.
    /// </summary>
    [JsonPropertyName("reasoning")]
    public bool? Reasoning { get; init; }

    /// <summary>
    /// The model can call tools — an agentic turn needs this.
    /// </summary>
    [JsonPropertyName("tool_call")]
    public bool? ToolCall { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ModelOption? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Attachment, other.Attachment)
        && global::Hyperfluid.Equality.Equal(Context, other.Context)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(IsDefault, other.IsDefault)
        && global::Hyperfluid.Equality.Equal(Label, other.Label)
        && global::Hyperfluid.Equality.Equal(Provider, other.Provider)
        && global::Hyperfluid.Equality.Equal(ProviderName, other.ProviderName)
        && global::Hyperfluid.Equality.Equal(Reasoning, other.Reasoning)
        && global::Hyperfluid.Equality.Equal(ToolCall, other.ToolCall)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Attachment));
        hash.Add(global::Hyperfluid.Equality.Hash(Context));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(IsDefault));
        hash.Add(global::Hyperfluid.Equality.Hash(Label));
        hash.Add(global::Hyperfluid.Equality.Hash(Provider));
        hash.Add(global::Hyperfluid.Equality.Hash(ProviderName));
        hash.Add(global::Hyperfluid.Equality.Hash(Reasoning));
        hash.Add(global::Hyperfluid.Equality.Hash(ToolCall));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
