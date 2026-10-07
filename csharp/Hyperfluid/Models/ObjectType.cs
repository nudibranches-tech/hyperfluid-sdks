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
/// A class of business entity (Customer, Invoice, Flight...), optionally
/// grounded to one Iceberg table (<c>backing_*</c>, all nullable — a type can be
/// authored as a pure concept first).
/// </summary>
public sealed partial record ObjectType
{
    /// <summary>
    /// Stable machine name, unique per org — the identity consumers/SDKs bind
    /// to. Immutable after creation (mirrors why <c>Label.key</c>/<c>value</c> are
    /// mutable but an Object Type's <c>api_name</c> is not: renaming it would
    /// break every Link Type and external SDK reference to it).
    /// </summary>
    [JsonPropertyName("api_name")]
    public required string ApiName { get; init; }

    /// <summary>The <c>backing_catalog</c> property.</summary>
    [JsonPropertyName("backing_catalog")]
    public string? BackingCatalog { get; init; }

    /// <summary>The <c>backing_schema</c> property.</summary>
    [JsonPropertyName("backing_schema")]
    public string? BackingSchema { get; init; }

    /// <summary>The <c>backing_table</c> property.</summary>
    [JsonPropertyName("backing_table")]
    public string? BackingTable { get; init; }

    /// <summary>The <c>color</c> property.</summary>
    [JsonPropertyName("color")]
    public string? Color { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>creator_id</c> property.</summary>
    [JsonPropertyName("creator_id")]
    public required Guid CreatorId { get; init; }

    /// <summary>The <c>data_dock_id</c> property.</summary>
    [JsonPropertyName("data_dock_id")]
    public Guid? DataDockId { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public required string DisplayName { get; init; }

    /// <summary>The <c>icon</c> property.</summary>
    [JsonPropertyName("icon")]
    public string? Icon { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>plural_display_name</c> property.</summary>
    [JsonPropertyName("plural_display_name")]
    public string? PluralDisplayName { get; init; }

    /// <summary>The <c>primary_key_column</c> property.</summary>
    [JsonPropertyName("primary_key_column")]
    public string? PrimaryKeyColumn { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ObjectType? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApiName, other.ApiName)
        && global::Hyperfluid.Equality.Equal(BackingCatalog, other.BackingCatalog)
        && global::Hyperfluid.Equality.Equal(BackingSchema, other.BackingSchema)
        && global::Hyperfluid.Equality.Equal(BackingTable, other.BackingTable)
        && global::Hyperfluid.Equality.Equal(Color, other.Color)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(CreatorId, other.CreatorId)
        && global::Hyperfluid.Equality.Equal(DataDockId, other.DataDockId)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Icon, other.Icon)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(PluralDisplayName, other.PluralDisplayName)
        && global::Hyperfluid.Equality.Equal(PrimaryKeyColumn, other.PrimaryKeyColumn)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApiName));
        hash.Add(global::Hyperfluid.Equality.Hash(BackingCatalog));
        hash.Add(global::Hyperfluid.Equality.Hash(BackingSchema));
        hash.Add(global::Hyperfluid.Equality.Hash(BackingTable));
        hash.Add(global::Hyperfluid.Equality.Hash(Color));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatorId));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockId));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Icon));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(PluralDisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(PrimaryKeyColumn));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
