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
/// One declared parameter of an [<c>ActionType</c>] — a named input mapped to a
/// backing column *through* a property of the target object type
/// (<c>property_api_name</c>), never a raw column. At execution the property
/// resolves to its <c>source_column</c> + <c>data_type</c>, and the caller-supplied
/// value is rendered to a typed SQL literal — the only way a value enters DML.
/// </summary>
public sealed partial record ActionParameter
{
    /// <summary>
    /// Machine name the caller uses as the key in <c>ExecuteActionRequest.parameters</c>.
    /// </summary>
    [JsonPropertyName("api_name")]
    public required string ApiName { get; init; }

    /// <summary>
    /// Semantic type driving literal rendering (string/integer/double/...),
    /// re-derived from the resolved property at execution time; carried here so
    /// the definition is self-describing.
    /// </summary>
    [JsonPropertyName("data_type")]
    public required string DataType { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public required string DisplayName { get; init; }

    /// <summary>
    /// The target object type's property this parameter writes — resolved to a
    /// physical <c>source_column</c> at execution time.
    /// </summary>
    [JsonPropertyName("property_api_name")]
    public required string PropertyApiName { get; init; }

    /// <summary>The <c>required</c> property.</summary>
    [JsonPropertyName("required")]
    public bool? Required { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ActionParameter? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApiName, other.ApiName)
        && global::Hyperfluid.Equality.Equal(DataType, other.DataType)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(PropertyApiName, other.PropertyApiName)
        && global::Hyperfluid.Equality.Equal(Required, other.Required)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApiName));
        hash.Add(global::Hyperfluid.Equality.Hash(DataType));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(PropertyApiName));
        hash.Add(global::Hyperfluid.Equality.Hash(Required));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
