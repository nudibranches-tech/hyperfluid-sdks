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
/// One resolved row of an object type's backing table, keyed by property
/// <c>api_name</c> (not physical column) so the shape matches the semantic model.
/// </summary>
public sealed partial record ObjectInstance
{
    /// <summary>
    /// Value of the primary-key column for this row — the handle used to fetch
    /// this instance or traverse a link from it.
    /// </summary>
    [JsonPropertyName("primary_key")]
    public required JsonNode PrimaryKey { get; init; }

    /// <summary>
    /// <c>property api_name -&gt; value</c> for every source-column-mapped property.
    /// </summary>
    [JsonPropertyName("properties")]
    public required JsonNode Properties { get; init; }

    /// <summary>
    /// The <c>is_title</c> property's value when the object type designates one — a
    /// human label for the instance (e.g. a patient's name).
    /// </summary>
    [JsonPropertyName("title")]
    public string? Title { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ObjectInstance? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(PrimaryKey, other.PrimaryKey)
        && global::Hyperfluid.Equality.Equal(Properties, other.Properties)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(PrimaryKey));
        hash.Add(global::Hyperfluid.Equality.Hash(Properties));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
