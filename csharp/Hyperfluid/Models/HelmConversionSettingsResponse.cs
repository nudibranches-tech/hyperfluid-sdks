// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>HelmConversionSettingsResponse</c> object.</summary>
public sealed partial record HelmConversionSettingsResponse
{
    /// <summary>The <c>inference_key_kind</c> property.</summary>
    [JsonPropertyName("inference_key_kind")]
    public HelmConversionInferenceKeyKind? InferenceKeyKind { get; init; }

    /// <summary>The <c>inference_key_secret_id</c> property.</summary>
    [JsonPropertyName("inference_key_secret_id")]
    public Guid? InferenceKeySecretId { get; init; }

    /// <summary>The <c>model</c> property.</summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>
    /// The platform default model; absent: the platform sets none.
    /// </summary>
    [JsonPropertyName("platform_default_model")]
    public string? PlatformDefaultModel { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public DateTimeOffset? UpdatedAt { get; init; }

    /// <summary>The <c>updated_by</c> property.</summary>
    [JsonPropertyName("updated_by")]
    public Guid? UpdatedBy { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HelmConversionSettingsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(InferenceKeyKind, other.InferenceKeyKind)
        && global::Hyperfluid.Equality.Equal(InferenceKeySecretId, other.InferenceKeySecretId)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(PlatformDefaultModel, other.PlatformDefaultModel)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(UpdatedBy, other.UpdatedBy)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(InferenceKeyKind));
        hash.Add(global::Hyperfluid.Equality.Hash(InferenceKeySecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(PlatformDefaultModel));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
