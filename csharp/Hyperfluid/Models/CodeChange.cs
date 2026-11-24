// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CodeChange</c> object.</summary>
public sealed partial record CodeChange
{
    /// <summary>The <c>file_name</c> property.</summary>
    [JsonPropertyName("file_name")]
    public required string FileName { get; init; }

    /// <summary>The <c>fixed_code</c> property.</summary>
    [JsonPropertyName("fixed_code")]
    public required string FixedCode { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CodeChange? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(FileName, other.FileName)
        && global::Hyperfluid.Equality.Equal(FixedCode, other.FixedCode)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(FileName));
        hash.Add(global::Hyperfluid.Equality.Hash(FixedCode));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
