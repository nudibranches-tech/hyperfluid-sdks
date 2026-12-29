// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>EnableMcpServerBody</c> object.</summary>
public sealed partial record EnableMcpServerBody
{
    /// <summary>The <c>choices</c> property.</summary>
    [JsonPropertyName("choices")]
    public McpServerChoices? Choices { get; init; }

    /// <summary>
    /// The catalog entry.
    /// </summary>
    [JsonPropertyName("entry")]
    public required string Entry { get; init; }

    /// <summary>
    /// The server's name, for good: it is in its address and in key scopes. The
    /// entry's when absent.
    /// </summary>
    [JsonPropertyName("name")]
    public string? Name { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EnableMcpServerBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Choices, other.Choices)
        && global::Hyperfluid.Equality.Equal(Entry, other.Entry)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Choices));
        hash.Add(global::Hyperfluid.Equality.Hash(Entry));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
