// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>OpenDataDatasetResponse</c> object.</summary>
public sealed partial record OpenDataDatasetResponse
{
    /// <summary>The <c>columns</c> property.</summary>
    [JsonPropertyName("columns")]
    public required IReadOnlyList<OpenDataColumnResponse> Columns { get; init; }

    /// <summary>The <c>csv_delimiter</c> property.</summary>
    [JsonPropertyName("csv_delimiter")]
    public required string CsvDelimiter { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public required string Description { get; init; }

    /// <summary>The <c>estimated_size_mb</c> property.</summary>
    [JsonPropertyName("estimated_size_mb")]
    public required int EstimatedSizeMb { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>The <c>license</c> property.</summary>
    [JsonPropertyName("license")]
    public required string License { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>provider</c> property.</summary>
    [JsonPropertyName("provider")]
    public required string Provider { get; init; }

    /// <summary>The <c>update_frequency</c> property.</summary>
    [JsonPropertyName("update_frequency")]
    public required string UpdateFrequency { get; init; }

    /// <summary>The <c>url</c> property.</summary>
    [JsonPropertyName("url")]
    public required string Url { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OpenDataDatasetResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Columns, other.Columns)
        && global::Hyperfluid.Equality.Equal(CsvDelimiter, other.CsvDelimiter)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(EstimatedSizeMb, other.EstimatedSizeMb)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(License, other.License)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Provider, other.Provider)
        && global::Hyperfluid.Equality.Equal(UpdateFrequency, other.UpdateFrequency)
        && global::Hyperfluid.Equality.Equal(Url, other.Url)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Columns));
        hash.Add(global::Hyperfluid.Equality.Hash(CsvDelimiter));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(EstimatedSizeMb));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(License));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Provider));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdateFrequency));
        hash.Add(global::Hyperfluid.Equality.Hash(Url));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
