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
/// One proposed [<c>LinkType</c>], with its endpoints named by <c>api_name</c> (not
/// <c>Uuid</c> — those don't exist yet) so it can only ever reference an object
/// type present in the same proposal.
/// </summary>
public sealed partial record ProposedLinkType
{
    /// <summary>The <c>api_name</c> property.</summary>
    [JsonPropertyName("api_name")]
    public required string ApiName { get; init; }

    /// <summary>
    /// One of [<c>LINK_CARDINALITIES</c>] — re-validated by both
    /// <c>OntologyCopilotService::generate</c> and <c>apply_proposal</c>; an invalid
    /// value is dropped, never trusted as-is.
    /// </summary>
    [JsonPropertyName("cardinality")]
    public required string Cardinality { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public required string DisplayName { get; init; }

    /// <summary>The <c>source_object_type</c> property.</summary>
    [JsonPropertyName("source_object_type")]
    public required string SourceObjectType { get; init; }

    /// <summary>The <c>source_property</c> property.</summary>
    [JsonPropertyName("source_property")]
    public string? SourceProperty { get; init; }

    /// <summary>The <c>target_object_type</c> property.</summary>
    [JsonPropertyName("target_object_type")]
    public required string TargetObjectType { get; init; }

    /// <summary>The <c>target_property</c> property.</summary>
    [JsonPropertyName("target_property")]
    public string? TargetProperty { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ProposedLinkType? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApiName, other.ApiName)
        && global::Hyperfluid.Equality.Equal(Cardinality, other.Cardinality)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(SourceObjectType, other.SourceObjectType)
        && global::Hyperfluid.Equality.Equal(SourceProperty, other.SourceProperty)
        && global::Hyperfluid.Equality.Equal(TargetObjectType, other.TargetObjectType)
        && global::Hyperfluid.Equality.Equal(TargetProperty, other.TargetProperty)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApiName));
        hash.Add(global::Hyperfluid.Equality.Hash(Cardinality));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceObjectType));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceProperty));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetObjectType));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetProperty));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
