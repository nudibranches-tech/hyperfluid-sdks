// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>GpgPublicKey</c> object.</summary>
public sealed partial record GpgPublicKey
{
    /// <summary>The <c>ascii_armor</c> property.</summary>
    [JsonPropertyName("ascii_armor")]
    public required string AsciiArmor { get; init; }

    /// <summary>The <c>key_id</c> property.</summary>
    [JsonPropertyName("key_id")]
    public required string KeyId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(GpgPublicKey? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AsciiArmor, other.AsciiArmor)
        && global::Hyperfluid.Equality.Equal(KeyId, other.KeyId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AsciiArmor));
        hash.Add(global::Hyperfluid.Equality.Hash(KeyId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
