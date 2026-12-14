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
/// One consequence of a pin for the environment's data or runtime. A Spec note
/// names an entity (and a field or state); <c>app_missing</c> and <c>will_reset</c> name
/// <c>app</c> or <c>runtime</c>.
/// </summary>
public sealed partial record DataNote
{
    /// <summary>The <c>code</c> property.</summary>
    [JsonPropertyName("code")]
    public required DataNoteCode Code { get; init; }

    /// <summary>The <c>entity</c> property.</summary>
    [JsonPropertyName("entity")]
    public required string Entity { get; init; }

    /// <summary>The <c>field</c> property.</summary>
    [JsonPropertyName("field")]
    public string? Field { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public string? State { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DataNote? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Code, other.Code)
        && global::Hyperfluid.Equality.Equal(Entity, other.Entity)
        && global::Hyperfluid.Equality.Equal(Field, other.Field)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Code));
        hash.Add(global::Hyperfluid.Equality.Hash(Entity));
        hash.Add(global::Hyperfluid.Equality.Hash(Field));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
