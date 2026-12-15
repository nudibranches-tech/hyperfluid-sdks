// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AccessEntry</c> object.</summary>
public sealed partial record AccessEntry
{
    /// <summary>
    /// <c>read</c>, <c>create</c>, <c>update</c> or a transition of the entity.
    /// </summary>
    [JsonPropertyName("actions")]
    public required IReadOnlyList<string> Actions { get; init; }

    /// <summary>The <c>entity</c> property.</summary>
    [JsonPropertyName("entity")]
    public required string Entity { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>The <c>role</c> property.</summary>
    [JsonPropertyName("role")]
    public required string Role { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AccessEntry? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Actions, other.Actions)
        && global::Hyperfluid.Equality.Equal(Entity, other.Entity)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Role, other.Role)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Actions));
        hash.Add(global::Hyperfluid.Equality.Hash(Entity));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Role));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
