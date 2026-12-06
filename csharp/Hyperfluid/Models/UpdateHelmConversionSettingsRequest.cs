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
/// <c>PUT /settings</c>. A key and its kind go together: both or neither. A
/// Hyperfluid model (<c>hyperfluidModel</c>) is the one kind that names no secret,
/// and needs a <c>model</c>.
/// </summary>
public sealed partial record UpdateHelmConversionSettingsRequest
{
    /// <summary>The <c>inference_key_kind</c> property.</summary>
    [JsonPropertyName("inference_key_kind")]
    public HelmConversionInferenceKeyKind? InferenceKeyKind { get; init; }

    /// <summary>
    /// An organization-scoped plaintext secret holding the environment's key
    /// for the engine's provider. Absent for a Hyperfluid model.
    /// </summary>
    [JsonPropertyName("inference_key_secret_id")]
    public Guid? InferenceKeySecretId { get; init; }

    /// <summary>
    /// The model runs use; absent: the platform default for an OpenRouter
    /// key. For a Hyperfluid model, the gateway model's reference
    /// (<c>sapience:shared/&lt;name&gt;</c> or <c>sapience:flavor/&lt;name&gt;</c>), required.
    /// </summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateHelmConversionSettingsRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(InferenceKeyKind, other.InferenceKeyKind)
        && global::Hyperfluid.Equality.Equal(InferenceKeySecretId, other.InferenceKeySecretId)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(InferenceKeyKind));
        hash.Add(global::Hyperfluid.Equality.Hash(InferenceKeySecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
