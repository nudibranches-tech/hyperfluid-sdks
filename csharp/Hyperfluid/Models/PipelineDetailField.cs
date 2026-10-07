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
/// A single labeled field shown on a connector detail page.
/// Sensitive fields are masked in the UI; copyable fields show a copy button.
/// </summary>
public sealed partial record PipelineDetailField
{
    /// <summary>The <c>copyable</c> property.</summary>
    [JsonPropertyName("copyable")]
    public required bool Copyable { get; init; }

    /// <summary>The <c>label</c> property.</summary>
    [JsonPropertyName("label")]
    public required string Label { get; init; }

    /// <summary>The <c>reference</c> property.</summary>
    [JsonPropertyName("reference")]
    public PipelineFieldReference? Reference { get; init; }

    /// <summary>The <c>sensitive</c> property.</summary>
    [JsonPropertyName("sensitive")]
    public required bool Sensitive { get; init; }

    /// <summary>The <c>value</c> property.</summary>
    [JsonPropertyName("value")]
    public required string Value { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PipelineDetailField? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Copyable, other.Copyable)
        && global::Hyperfluid.Equality.Equal(Label, other.Label)
        && global::Hyperfluid.Equality.Equal(Reference, other.Reference)
        && global::Hyperfluid.Equality.Equal(Sensitive, other.Sensitive)
        && global::Hyperfluid.Equality.Equal(Value, other.Value)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Copyable));
        hash.Add(global::Hyperfluid.Equality.Hash(Label));
        hash.Add(global::Hyperfluid.Equality.Hash(Reference));
        hash.Add(global::Hyperfluid.Equality.Hash(Sensitive));
        hash.Add(global::Hyperfluid.Equality.Hash(Value));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
