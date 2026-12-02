// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>HelmConversionValidationError</c> object.</summary>
public sealed partial record HelmConversionValidationError
{
    /// <summary>The <c>code</c> property.</summary>
    [JsonPropertyName("code")]
    public string? Code { get; init; }

    /// <summary>The <c>document</c> property.</summary>
    [JsonPropertyName("document")]
    public long? Document { get; init; }

    /// <summary>The <c>pointer</c> property.</summary>
    [JsonPropertyName("pointer")]
    public required string Pointer { get; init; }

    /// <summary>
    /// <c>HC001</c> to <c>HC012</c>.
    /// </summary>
    [JsonPropertyName("rule")]
    public required string Rule { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HelmConversionValidationError? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Code, other.Code)
        && global::Hyperfluid.Equality.Equal(Document, other.Document)
        && global::Hyperfluid.Equality.Equal(Pointer, other.Pointer)
        && global::Hyperfluid.Equality.Equal(Rule, other.Rule)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Code));
        hash.Add(global::Hyperfluid.Equality.Hash(Document));
        hash.Add(global::Hyperfluid.Equality.Hash(Pointer));
        hash.Add(global::Hyperfluid.Equality.Hash(Rule));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
