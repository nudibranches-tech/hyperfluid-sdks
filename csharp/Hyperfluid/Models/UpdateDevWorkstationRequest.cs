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
/// Partial update of a workstation's inference settings. Every field is
/// optional; only present fields are applied to the CR <c>spec.inference</c>.
/// </summary>
public sealed partial record UpdateDevWorkstationRequest
{
    /// <summary>
    /// Provider-qualified opencode model id to default to. When present (even
    /// empty), replaces the workstation's default model; an empty string clears
    /// it so the entrypoint's curated default applies again.
    /// </summary>
    [JsonPropertyName("inference_model")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> InferenceModel { get; init; }

    /// <summary>
    /// Inference provider: <c>sapience</c> (in-cluster LLMaaS), <c>openrouter</c>
    /// (external), or <c>claude</c> (Claude Code as the workstation agent). When
    /// present, replaces the workstation's provider.
    /// </summary>
    [JsonPropertyName("inference_provider")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> InferenceProvider { get; init; }

    /// <summary>
    /// Id of a Passe Partout secret of type <c>plaintext</c> holding the OpenRouter
    /// API key. When present, replaces the workstation's key secret reference.
    /// </summary>
    [JsonPropertyName("openrouter_key_secret_id")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<Guid?>))]
    public MaybeUnset<Guid?> OpenrouterKeySecretId { get; init; }

    /// <summary>The <c>volume_backup</c> property.</summary>
    [JsonPropertyName("volume_backup")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<VolumeBackupInput?>))]
    public MaybeUnset<VolumeBackupInput?> VolumeBackup { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateDevWorkstationRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(InferenceModel, other.InferenceModel)
        && global::Hyperfluid.Equality.Equal(InferenceProvider, other.InferenceProvider)
        && global::Hyperfluid.Equality.Equal(OpenrouterKeySecretId, other.OpenrouterKeySecretId)
        && global::Hyperfluid.Equality.Equal(VolumeBackup, other.VolumeBackup)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(InferenceModel));
        hash.Add(global::Hyperfluid.Equality.Hash(InferenceProvider));
        hash.Add(global::Hyperfluid.Equality.Hash(OpenrouterKeySecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackup));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
