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
/// A logo as the console shows it: never the raw bytes, a <c>data:</c> URL built by the server.
/// </summary>
public sealed partial record StyleLogoView
{
    /// <summary>The <c>bytes</c> property.</summary>
    [JsonPropertyName("bytes")]
    public required int Bytes { get; init; }

    /// <summary>The <c>data_url</c> property.</summary>
    [JsonPropertyName("data_url")]
    public required string DataUrl { get; init; }

    /// <summary>The <c>media_type</c> property.</summary>
    [JsonPropertyName("media_type")]
    public required LogoMediaType MediaType { get; init; }

    /// <summary>The <c>sha256</c> property.</summary>
    [JsonPropertyName("sha256")]
    public required string Sha256 { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(StyleLogoView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Bytes, other.Bytes)
        && global::Hyperfluid.Equality.Equal(DataUrl, other.DataUrl)
        && global::Hyperfluid.Equality.Equal(MediaType, other.MediaType)
        && global::Hyperfluid.Equality.Equal(Sha256, other.Sha256)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Bytes));
        hash.Add(global::Hyperfluid.Equality.Hash(DataUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(MediaType));
        hash.Add(global::Hyperfluid.Equality.Hash(Sha256));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
