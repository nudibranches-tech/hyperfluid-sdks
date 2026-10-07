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
/// The two endpoints (<c>source_object_type_id</c>/<c>target_object_type_id</c>) are
/// absent — like <c>ObjectType::api_name</c>, they are the link's structural
/// identity; retargeting a link is modelled as delete+recreate.
/// </summary>
/// <remarks>
/// PATCH semantics are COALESCE-based: an absent/<c>null</c> field is left
/// unchanged, and the nullable join columns (<c>source_property</c>/
/// <c>target_property</c>) cannot be cleared back to <c>NULL</c> via PATCH.
/// </remarks>
public sealed partial record UpdateLinkTypeRequest
{
    /// <summary>The <c>cardinality</c> property.</summary>
    [JsonPropertyName("cardinality")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Cardinality { get; init; }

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

    /// <summary>The <c>source_property</c> property.</summary>
    [JsonPropertyName("source_property")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> SourceProperty { get; init; }

    /// <summary>The <c>target_property</c> property.</summary>
    [JsonPropertyName("target_property")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> TargetProperty { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateLinkTypeRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Cardinality, other.Cardinality)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(SourceProperty, other.SourceProperty)
        && global::Hyperfluid.Equality.Equal(TargetProperty, other.TargetProperty)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Cardinality));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceProperty));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetProperty));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
