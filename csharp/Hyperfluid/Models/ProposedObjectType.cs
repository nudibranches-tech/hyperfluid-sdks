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
/// One proposed [<c>ObjectType</c>], ungrounded (no <c>id</c>/<c>organization_id</c> — those
/// only exist once <c>apply_proposal</c> persists it).
/// </summary>
public sealed partial record ProposedObjectType
{
    /// <summary>The <c>api_name</c> property.</summary>
    [JsonPropertyName("api_name")]
    public required string ApiName { get; init; }

    /// <summary>The <c>backing_table</c> property.</summary>
    [JsonPropertyName("backing_table")]
    public required string BackingTable { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public required string DisplayName { get; init; }

    /// <summary>The <c>plural_display_name</c> property.</summary>
    [JsonPropertyName("plural_display_name")]
    public string? PluralDisplayName { get; init; }

    /// <summary>The <c>primary_key_column</c> property.</summary>
    [JsonPropertyName("primary_key_column")]
    public required string PrimaryKeyColumn { get; init; }

    /// <summary>The <c>properties</c> property.</summary>
    [JsonPropertyName("properties")]
    public required IReadOnlyList<ProposedProperty> Properties { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ProposedObjectType? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApiName, other.ApiName)
        && global::Hyperfluid.Equality.Equal(BackingTable, other.BackingTable)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(PluralDisplayName, other.PluralDisplayName)
        && global::Hyperfluid.Equality.Equal(PrimaryKeyColumn, other.PrimaryKeyColumn)
        && global::Hyperfluid.Equality.Equal(Properties, other.Properties)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApiName));
        hash.Add(global::Hyperfluid.Equality.Hash(BackingTable));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(PluralDisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(PrimaryKeyColumn));
        hash.Add(global::Hyperfluid.Equality.Hash(Properties));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
