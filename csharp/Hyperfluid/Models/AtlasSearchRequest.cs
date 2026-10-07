// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AtlasSearchRequest</c> object.</summary>
public sealed partial record AtlasSearchRequest
{
    /// <summary>
    /// Filter before ranking and limiting results.
    /// </summary>
    [JsonPropertyName("kind")]
    public string? Kind { get; init; }

    /// <summary>The <c>limit</c> property.</summary>
    [JsonPropertyName("limit")]
    public long? Limit { get; init; }

    /// <summary>The <c>locale</c> property.</summary>
    [JsonPropertyName("locale")]
    public string? Locale { get; init; }

    /// <summary>The <c>persona</c> property.</summary>
    [JsonPropertyName("persona")]
    public string? Persona { get; init; }

    /// <summary>The <c>query</c> property.</summary>
    [JsonPropertyName("query")]
    public required string Query { get; init; }

    /// <summary>The <c>service</c> property.</summary>
    [JsonPropertyName("service")]
    public string? Service { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AtlasSearchRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Limit, other.Limit)
        && global::Hyperfluid.Equality.Equal(Locale, other.Locale)
        && global::Hyperfluid.Equality.Equal(Persona, other.Persona)
        && global::Hyperfluid.Equality.Equal(Query, other.Query)
        && global::Hyperfluid.Equality.Equal(Service, other.Service)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Limit));
        hash.Add(global::Hyperfluid.Equality.Hash(Locale));
        hash.Add(global::Hyperfluid.Equality.Hash(Persona));
        hash.Add(global::Hyperfluid.Equality.Hash(Query));
        hash.Add(global::Hyperfluid.Equality.Hash(Service));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
