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
/// A typed attribute of an Object Type, optionally mapped to a physical
/// column of the backing table. <c>data_type</c> is a free-form semantic type
/// (string/integer/double/boolean/date/timestamp/geo/array/struct/...),
/// intentionally not a Rust enum — same posture as the migration's own
/// comment: the vocabulary must evolve without a schema migration.
/// </summary>
public sealed partial record PropertyDefinition
{
    /// <summary>The <c>api_name</c> property.</summary>
    [JsonPropertyName("api_name")]
    public required string ApiName { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>data_type</c> property.</summary>
    [JsonPropertyName("data_type")]
    public required string DataType { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public required string DisplayName { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>is_primary_key</c> property.</summary>
    [JsonPropertyName("is_primary_key")]
    public required bool IsPrimaryKey { get; init; }

    /// <summary>The <c>is_title</c> property.</summary>
    [JsonPropertyName("is_title")]
    public required bool IsTitle { get; init; }

    /// <summary>The <c>object_type_id</c> property.</summary>
    [JsonPropertyName("object_type_id")]
    public required Guid ObjectTypeId { get; init; }

    /// <summary>The <c>source_column</c> property.</summary>
    [JsonPropertyName("source_column")]
    public string? SourceColumn { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PropertyDefinition? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApiName, other.ApiName)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(DataType, other.DataType)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(IsPrimaryKey, other.IsPrimaryKey)
        && global::Hyperfluid.Equality.Equal(IsTitle, other.IsTitle)
        && global::Hyperfluid.Equality.Equal(ObjectTypeId, other.ObjectTypeId)
        && global::Hyperfluid.Equality.Equal(SourceColumn, other.SourceColumn)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApiName));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DataType));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(IsPrimaryKey));
        hash.Add(global::Hyperfluid.Equality.Hash(IsTitle));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectTypeId));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceColumn));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
