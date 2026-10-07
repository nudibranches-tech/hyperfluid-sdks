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
/// [<c>ObjectType</c>] plus its [<c>PropertyDefinition</c>]s — what <c>get_object_type</c>
/// returns, so a single call gets the whole shape of the type.
/// </summary>
public sealed partial record ObjectTypeWithProperties
{
    /// <summary>The <c>object_type</c> property.</summary>
    [JsonPropertyName("object_type")]
    public required ObjectType ObjectType { get; init; }

    /// <summary>The <c>properties</c> property.</summary>
    [JsonPropertyName("properties")]
    public required IReadOnlyList<PropertyDefinition> Properties { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ObjectTypeWithProperties? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ObjectType, other.ObjectType)
        && global::Hyperfluid.Equality.Equal(Properties, other.Properties)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectType));
        hash.Add(global::Hyperfluid.Equality.Hash(Properties));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
