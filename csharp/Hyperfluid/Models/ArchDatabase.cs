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
/// Where a part keeps its data, with the tables its migrations create.
/// </summary>
public sealed partial record ArchDatabase
{
    /// <summary>The <c>declared_in</c> property.</summary>
    [JsonPropertyName("declared_in")]
    public required FactOrigin DeclaredIn { get; init; }

    /// <summary>The <c>engine</c> property.</summary>
    [JsonPropertyName("engine")]
    public required DatabaseEngine Engine { get; init; }

    /// <summary>The <c>engine_from</c> property.</summary>
    [JsonPropertyName("engine_from")]
    public required FactOrigin EngineFrom { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>
    /// The directory of its migrations, from the repository root.
    /// </summary>
    [JsonPropertyName("migrations_dir")]
    public string? MigrationsDir { get; init; }

    /// <summary>
    /// <c>app.db</c>, or the resource's name.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>part</c> property.</summary>
    [JsonPropertyName("part")]
    public required string Part { get; init; }

    /// <summary>
    /// The file of a SQLite database.
    /// </summary>
    [JsonPropertyName("path")]
    public string? Path { get; init; }

    /// <summary>The <c>tables</c> property.</summary>
    [JsonPropertyName("tables")]
    public required IReadOnlyList<DbTable> Tables { get; init; }

    /// <summary>
    /// The volume it lives on.
    /// </summary>
    [JsonPropertyName("volume")]
    public string? Volume { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArchDatabase? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DeclaredIn, other.DeclaredIn)
        && global::Hyperfluid.Equality.Equal(Engine, other.Engine)
        && global::Hyperfluid.Equality.Equal(EngineFrom, other.EngineFrom)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(MigrationsDir, other.MigrationsDir)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Part, other.Part)
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(Tables, other.Tables)
        && global::Hyperfluid.Equality.Equal(Volume, other.Volume)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DeclaredIn));
        hash.Add(global::Hyperfluid.Equality.Hash(Engine));
        hash.Add(global::Hyperfluid.Equality.Hash(EngineFrom));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(MigrationsDir));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Part));
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(Tables));
        hash.Add(global::Hyperfluid.Equality.Hash(Volume));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
