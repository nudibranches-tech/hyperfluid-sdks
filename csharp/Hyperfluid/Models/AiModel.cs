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
/// The provider, the model and the key a catalog calls. The key is never here: <c>secret_id</c> is the
/// id of a console secret, read server-side at call time and never returned by any route.
/// </summary>
public sealed partial record AiModel
{
    /// <summary>
    /// <c>sapience:flavor|shared|org/&lt;name&gt;</c> for Sapience, the provider's own id otherwise
    /// (<c>anthropic/claude-sonnet-4.5</c> on OpenRouter, <c>claude-sonnet-4-5</c> on Anthropic).
    /// </summary>
    [JsonPropertyName("model")]
    public required string Model { get; init; }

    /// <summary>The <c>provider</c> property.</summary>
    [JsonPropertyName("provider")]
    public required InferenceProvider Provider { get; init; }

    /// <summary>
    /// The org-scoped <c>plaintext</c> secret holding the key: required for <c>openrouter</c> and <c>claude</c>,
    /// absent for <c>sapience</c>, which needs no key.
    /// </summary>
    [JsonPropertyName("secret_id")]
    public Guid? SecretId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiModel? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(Provider, other.Provider)
        && global::Hyperfluid.Equality.Equal(SecretId, other.SecretId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(Provider));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
