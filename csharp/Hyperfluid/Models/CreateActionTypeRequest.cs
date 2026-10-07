// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateActionTypeRequest</c> object.</summary>
public sealed partial record CreateActionTypeRequest
{
    /// <summary>The <c>api_name</c> property.</summary>
    [JsonPropertyName("api_name")]
    public required string ApiName { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public required string DisplayName { get; init; }

    /// <summary>The <c>object_type_id</c> property.</summary>
    [JsonPropertyName("object_type_id")]
    public required Guid ObjectTypeId { get; init; }

    /// <summary>
    /// One of [<c>ACTION_OPERATIONS</c>] (validated by the service).
    /// </summary>
    [JsonPropertyName("operation")]
    public required string Operation { get; init; }

    /// <summary>The <c>parameters</c> property.</summary>
    [JsonPropertyName("parameters")]
    public IReadOnlyList<ActionParameter>? Parameters { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateActionTypeRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApiName, other.ApiName)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(ObjectTypeId, other.ObjectTypeId)
        && global::Hyperfluid.Equality.Equal(Operation, other.Operation)
        && global::Hyperfluid.Equality.Equal(Parameters, other.Parameters)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApiName));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectTypeId));
        hash.Add(global::Hyperfluid.Equality.Hash(Operation));
        hash.Add(global::Hyperfluid.Equality.Hash(Parameters));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
