// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>SetStyleLogo</c> object.</summary>
public sealed partial record SetStyleLogo
{
    /// <summary>The <c>data_base64</c> property.</summary>
    [JsonPropertyName("data_base64")]
    public required string DataBase64 { get; init; }

    /// <summary>The <c>media_type</c> property.</summary>
    [JsonPropertyName("media_type")]
    public required LogoMediaType MediaType { get; init; }

    /// <summary>The <c>revision</c> property.</summary>
    [JsonPropertyName("revision")]
    public required int Revision { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SetStyleLogo? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DataBase64, other.DataBase64)
        && global::Hyperfluid.Equality.Equal(MediaType, other.MediaType)
        && global::Hyperfluid.Equality.Equal(Revision, other.Revision)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DataBase64));
        hash.Add(global::Hyperfluid.Equality.Hash(MediaType));
        hash.Add(global::Hyperfluid.Equality.Hash(Revision));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
