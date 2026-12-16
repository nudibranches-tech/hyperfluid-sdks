// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>StyleHistoryEntry</c> object.</summary>
public sealed partial record StyleHistoryEntry
{
    /// <summary>The <c>action</c> property.</summary>
    [JsonPropertyName("action")]
    public required string Action { get; init; }

    /// <summary>The <c>after</c> property.</summary>
    [JsonPropertyName("after")]
    public JsonNode? After { get; init; }

    /// <summary>The <c>before</c> property.</summary>
    [JsonPropertyName("before")]
    public JsonNode? Before { get; init; }

    /// <summary>The <c>change_id</c> property.</summary>
    [JsonPropertyName("change_id")]
    public Guid? ChangeId { get; init; }

    /// <summary>The <c>changed_at</c> property.</summary>
    [JsonPropertyName("changed_at")]
    public required DateTimeOffset ChangedAt { get; init; }

    /// <summary>
    /// Absent for what the platform did (<c>editors_cleared</c>).
    /// </summary>
    [JsonPropertyName("changed_by")]
    public Guid? ChangedBy { get; init; }

    /// <summary>The <c>changed_by_name</c> property.</summary>
    [JsonPropertyName("changed_by_name")]
    public string? ChangedByName { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>product_id</c> property.</summary>
    [JsonPropertyName("product_id")]
    public Guid? ProductId { get; init; }

    /// <summary>The <c>version</c> property.</summary>
    [JsonPropertyName("version")]
    public int? Version { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(StyleHistoryEntry? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(After, other.After)
        && global::Hyperfluid.Equality.Equal(Before, other.Before)
        && global::Hyperfluid.Equality.Equal(ChangeId, other.ChangeId)
        && global::Hyperfluid.Equality.Equal(ChangedAt, other.ChangedAt)
        && global::Hyperfluid.Equality.Equal(ChangedBy, other.ChangedBy)
        && global::Hyperfluid.Equality.Equal(ChangedByName, other.ChangedByName)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(ProductId, other.ProductId)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(After));
        hash.Add(global::Hyperfluid.Equality.Hash(Before));
        hash.Add(global::Hyperfluid.Equality.Hash(ChangeId));
        hash.Add(global::Hyperfluid.Equality.Hash(ChangedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ChangedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(ChangedByName));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(ProductId));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
