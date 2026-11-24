// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CanonicalRefs</c> object.</summary>
public sealed partial record CanonicalRefs
{
    /// <summary>The <c>attack_class</c> property.</summary>
    [JsonPropertyName("attack_class")]
    public required string AttackClass { get; init; }

    /// <summary>The <c>boundary</c> property.</summary>
    [JsonPropertyName("boundary")]
    public required string Boundary { get; init; }

    /// <summary>The <c>lifecycle</c> property.</summary>
    [JsonPropertyName("lifecycle")]
    public string? Lifecycle { get; init; }

    /// <summary>The <c>subsystem</c> property.</summary>
    [JsonPropertyName("subsystem")]
    public required string Subsystem { get; init; }

    /// <summary>The <c>surface</c> property.</summary>
    [JsonPropertyName("surface")]
    public required string Surface { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CanonicalRefs? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AttackClass, other.AttackClass)
        && global::Hyperfluid.Equality.Equal(Boundary, other.Boundary)
        && global::Hyperfluid.Equality.Equal(Lifecycle, other.Lifecycle)
        && global::Hyperfluid.Equality.Equal(Subsystem, other.Subsystem)
        && global::Hyperfluid.Equality.Equal(Surface, other.Surface)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AttackClass));
        hash.Add(global::Hyperfluid.Equality.Hash(Boundary));
        hash.Add(global::Hyperfluid.Equality.Hash(Lifecycle));
        hash.Add(global::Hyperfluid.Equality.Hash(Subsystem));
        hash.Add(global::Hyperfluid.Equality.Hash(Surface));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
