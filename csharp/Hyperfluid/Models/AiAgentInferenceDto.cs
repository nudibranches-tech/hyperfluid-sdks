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
/// Inference selection for an agent.
/// </summary>
public sealed partial record AiAgentInferenceDto
{
    /// <summary>
    /// Id of a Passe Partout secret of type <c>plaintext</c> holding the OpenRouter
    /// API key. Required when <c>provider</c> is <c>openrouter</c>.
    /// </summary>
    [JsonPropertyName("api_key_secret_id")]
    public Guid? ApiKeySecretId { get; init; }

    /// <summary>
    /// TEST-ONLY (#3021): OpenAI-compatible base URL for the <c>custom</c> provider.
    /// </summary>
    [JsonPropertyName("endpoint_url")]
    public string? EndpointUrl { get; init; }

    /// <summary>
    /// Model selection. For <c>sapience</c>: <c>sapience:shared/&lt;name&gt;</c> or
    /// <c>sapience:org/&lt;name&gt;</c>. For <c>openrouter</c>: the bare model id
    /// (e.g. <c>deepseek/deepseek-chat</c>).
    /// </summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>
    /// <c>sapience</c> (in-cluster LLMaaS, default) or <c>openrouter</c> (external).
    /// </summary>
    [JsonPropertyName("provider")]
    public required string Provider { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiAgentInferenceDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApiKeySecretId, other.ApiKeySecretId)
        && global::Hyperfluid.Equality.Equal(EndpointUrl, other.EndpointUrl)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(Provider, other.Provider)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApiKeySecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(EndpointUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(Provider));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
