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
/// <c>api_name</c> is deliberately absent — see [<c>ObjectType::api_name</c>].
/// </summary>
/// <remarks>
/// PATCH semantics are COALESCE-based: a field that is absent (or <c>null</c>) in
/// the request body is left unchanged, and a nullable column can therefore
/// NOT be cleared back to <c>NULL</c> via PATCH — grounding
/// (<c>data_dock_id</c>/<c>backing_*</c>/<c>primary_key_column</c>) is effectively one-way
/// for now (ungrounding would be delete+recreate).
/// </remarks>
public sealed partial record UpdateObjectTypeRequest
{
    /// <summary>The <c>backing_catalog</c> property.</summary>
    [JsonPropertyName("backing_catalog")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> BackingCatalog { get; init; }

    /// <summary>The <c>backing_schema</c> property.</summary>
    [JsonPropertyName("backing_schema")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> BackingSchema { get; init; }

    /// <summary>The <c>backing_table</c> property.</summary>
    [JsonPropertyName("backing_table")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> BackingTable { get; init; }

    /// <summary>The <c>color</c> property.</summary>
    [JsonPropertyName("color")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Color { get; init; }

    /// <summary>The <c>data_dock_id</c> property.</summary>
    [JsonPropertyName("data_dock_id")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<Guid?>))]
    public MaybeUnset<Guid?> DataDockId { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Description { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> DisplayName { get; init; }

    /// <summary>The <c>icon</c> property.</summary>
    [JsonPropertyName("icon")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Icon { get; init; }

    /// <summary>The <c>plural_display_name</c> property.</summary>
    [JsonPropertyName("plural_display_name")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> PluralDisplayName { get; init; }

    /// <summary>The <c>primary_key_column</c> property.</summary>
    [JsonPropertyName("primary_key_column")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> PrimaryKeyColumn { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateObjectTypeRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BackingCatalog, other.BackingCatalog)
        && global::Hyperfluid.Equality.Equal(BackingSchema, other.BackingSchema)
        && global::Hyperfluid.Equality.Equal(BackingTable, other.BackingTable)
        && global::Hyperfluid.Equality.Equal(Color, other.Color)
        && global::Hyperfluid.Equality.Equal(DataDockId, other.DataDockId)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Icon, other.Icon)
        && global::Hyperfluid.Equality.Equal(PluralDisplayName, other.PluralDisplayName)
        && global::Hyperfluid.Equality.Equal(PrimaryKeyColumn, other.PrimaryKeyColumn)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BackingCatalog));
        hash.Add(global::Hyperfluid.Equality.Hash(BackingSchema));
        hash.Add(global::Hyperfluid.Equality.Hash(BackingTable));
        hash.Add(global::Hyperfluid.Equality.Hash(Color));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockId));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Icon));
        hash.Add(global::Hyperfluid.Equality.Hash(PluralDisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(PrimaryKeyColumn));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
