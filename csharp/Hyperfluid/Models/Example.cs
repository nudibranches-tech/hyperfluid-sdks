// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>Example</c> object.</summary>
public sealed partial record Example
{
    /// <summary>The <c>given</c> property.</summary>
    [JsonPropertyName("given")]
    public required string Given { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>
    /// The need this example shows.
    /// </summary>
    [JsonPropertyName("need")]
    public required string Need { get; init; }

    /// <summary>
    /// The rules it exercises.
    /// </summary>
    [JsonPropertyName("rules")]
    public required IReadOnlyList<string> Rules { get; init; }

    /// <summary>The <c>then</c> property.</summary>
    [JsonPropertyName("then")]
    public required string Then { get; init; }

    /// <summary>The <c>when</c> property.</summary>
    [JsonPropertyName("when")]
    public required string When { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Example? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Given, other.Given)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Need, other.Need)
        && global::Hyperfluid.Equality.Equal(Rules, other.Rules)
        && global::Hyperfluid.Equality.Equal(Then, other.Then)
        && global::Hyperfluid.Equality.Equal(When, other.When)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Given));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Need));
        hash.Add(global::Hyperfluid.Equality.Hash(Rules));
        hash.Add(global::Hyperfluid.Equality.Hash(Then));
        hash.Add(global::Hyperfluid.Equality.Hash(When));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
