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
/// One proposed [<c>PropertyDefinition</c>] on a [<c>ProposedObjectType</c>].
/// </summary>
public sealed partial record ProposedProperty
{
    /// <summary>The <c>api_name</c> property.</summary>
    [JsonPropertyName("api_name")]
    public required string ApiName { get; init; }

    /// <summary>
    /// One of string|integer|double|boolean|date|timestamp (open-ended like
    /// [<c>PropertyDefinition::data_type</c>] — not validated against a closed
    /// set, since the vocabulary is free-form by design).
    /// </summary>
    [JsonPropertyName("data_type")]
    public required string DataType { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public required string DisplayName { get; init; }

    /// <summary>The <c>is_primary_key</c> property.</summary>
    [JsonPropertyName("is_primary_key")]
    public bool? IsPrimaryKey { get; init; }

    /// <summary>The <c>is_title</c> property.</summary>
    [JsonPropertyName("is_title")]
    public bool? IsTitle { get; init; }

    /// <summary>The <c>source_column</c> property.</summary>
    [JsonPropertyName("source_column")]
    public required string SourceColumn { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ProposedProperty? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApiName, other.ApiName)
        && global::Hyperfluid.Equality.Equal(DataType, other.DataType)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(IsPrimaryKey, other.IsPrimaryKey)
        && global::Hyperfluid.Equality.Equal(IsTitle, other.IsTitle)
        && global::Hyperfluid.Equality.Equal(SourceColumn, other.SourceColumn)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApiName));
        hash.Add(global::Hyperfluid.Equality.Hash(DataType));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(IsPrimaryKey));
        hash.Add(global::Hyperfluid.Equality.Hash(IsTitle));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceColumn));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
