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
/// Column definition for table creation
/// </summary>
public sealed partial record IcebergColumnDefinition
{
    /// <summary>The <c>comment</c> property.</summary>
    [JsonPropertyName("comment")]
    public string? Comment { get; init; }

    /// <summary>The <c>data_type</c> property.</summary>
    [JsonPropertyName("data_type")]
    public required string DataType { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>nullable</c> property.</summary>
    [JsonPropertyName("nullable")]
    public required bool Nullable { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(IcebergColumnDefinition? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Comment, other.Comment)
        && global::Hyperfluid.Equality.Equal(DataType, other.DataType)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Nullable, other.Nullable)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Comment));
        hash.Add(global::Hyperfluid.Equality.Hash(DataType));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Nullable));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
