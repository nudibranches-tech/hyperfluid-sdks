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
/// A field of an entity.
/// </summary>
public sealed partial record DraftEventFieldVariant
{
    /// <summary>The <c>capability</c> property.</summary>
    [JsonPropertyName("capability")]
    public required string Capability { get; init; }

    /// <summary>The <c>entity</c> property.</summary>
    [JsonPropertyName("entity")]
    public required string Entity { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required FieldKind Kind { get; init; }

    /// <summary>The <c>label</c> property.</summary>
    [JsonPropertyName("label")]
    public required string Label { get; init; }

    /// <summary>The <c>op</c> property.</summary>
    [JsonPropertyName("op")]
    public required EditOp Op { get; init; }

    /// <summary>The <c>refers_to</c> property.</summary>
    [JsonPropertyName("refers_to")]
    public string? RefersTo { get; init; }

    /// <summary>The <c>required</c> property.</summary>
    [JsonPropertyName("required")]
    public required bool Required { get; init; }

    /// <summary>The <c>type</c> property.</summary>
    [JsonPropertyName("type")]
    public string Type { get; init; } = "field";

    /// <summary>The <c>values</c> property.</summary>
    [JsonPropertyName("values")]
    public required IReadOnlyList<string> Values { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DraftEventFieldVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Capability, other.Capability)
        && global::Hyperfluid.Equality.Equal(Entity, other.Entity)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Label, other.Label)
        && global::Hyperfluid.Equality.Equal(Op, other.Op)
        && global::Hyperfluid.Equality.Equal(RefersTo, other.RefersTo)
        && global::Hyperfluid.Equality.Equal(Required, other.Required)
        && global::Hyperfluid.Equality.Equal(Type, other.Type)
        && global::Hyperfluid.Equality.Equal(Values, other.Values)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Capability));
        hash.Add(global::Hyperfluid.Equality.Hash(Entity));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Label));
        hash.Add(global::Hyperfluid.Equality.Hash(Op));
        hash.Add(global::Hyperfluid.Equality.Hash(RefersTo));
        hash.Add(global::Hyperfluid.Equality.Hash(Required));
        hash.Add(global::Hyperfluid.Equality.Hash(Type));
        hash.Add(global::Hyperfluid.Equality.Hash(Values));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
