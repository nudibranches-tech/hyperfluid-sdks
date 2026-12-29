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
/// A typed, directed relationship between two Object Types — the analogue of
/// a JOIN between their backing tables. Relationships are modelled
/// explicitly, never inferred.
/// </summary>
public sealed partial record LinkType
{
    /// <summary>The <c>api_name</c> property.</summary>
    [JsonPropertyName("api_name")]
    public required string ApiName { get; init; }

    /// <summary>
    /// <c>one_to_one</c>, <c>one_to_many</c> or <c>many_to_many</c>.
    /// </summary>
    [JsonPropertyName("cardinality")]
    public required string Cardinality { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public required string DisplayName { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>source_object_type_id</c> property.</summary>
    [JsonPropertyName("source_object_type_id")]
    public required Guid SourceObjectTypeId { get; init; }

    /// <summary>The <c>source_property</c> property.</summary>
    [JsonPropertyName("source_property")]
    public string? SourceProperty { get; init; }

    /// <summary>The <c>target_object_type_id</c> property.</summary>
    [JsonPropertyName("target_object_type_id")]
    public required Guid TargetObjectTypeId { get; init; }

    /// <summary>The <c>target_property</c> property.</summary>
    [JsonPropertyName("target_property")]
    public string? TargetProperty { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LinkType? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApiName, other.ApiName)
        && global::Hyperfluid.Equality.Equal(Cardinality, other.Cardinality)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(SourceObjectTypeId, other.SourceObjectTypeId)
        && global::Hyperfluid.Equality.Equal(SourceProperty, other.SourceProperty)
        && global::Hyperfluid.Equality.Equal(TargetObjectTypeId, other.TargetObjectTypeId)
        && global::Hyperfluid.Equality.Equal(TargetProperty, other.TargetProperty)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApiName));
        hash.Add(global::Hyperfluid.Equality.Hash(Cardinality));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceObjectTypeId));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceProperty));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetObjectTypeId));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetProperty));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
