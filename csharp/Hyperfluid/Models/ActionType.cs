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
/// A governed, parameterized write-back to an object type's backing Iceberg
/// table — the Kinetic layer's unit. Declares WHAT a write may do (target,
/// operation, parameter shape); executing it builds ONE constrained DML
/// statement run through the caller's JWT (Vauban/OPA + Trino authorize the
/// actual write, and it is recorded in query history). Never arbitrary DML.
/// </summary>
public sealed partial record ActionType
{
    /// <summary>
    /// Stable machine name, unique per org. Immutable after creation (same
    /// rationale as [<c>ObjectType::api_name</c>]).
    /// </summary>
    [JsonPropertyName("api_name")]
    public required string ApiName { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>creator_id</c> property.</summary>
    [JsonPropertyName("creator_id")]
    public required Guid CreatorId { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public required string DisplayName { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>object_type_id</c> property.</summary>
    [JsonPropertyName("object_type_id")]
    public required Guid ObjectTypeId { get; init; }

    /// <summary>
    /// One of [<c>ACTION_OPERATIONS</c>].
    /// </summary>
    [JsonPropertyName("operation")]
    public required string Operation { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// Decoded straight from the JSONB <c>parameters</c> column.
    /// </summary>
    [JsonPropertyName("parameters")]
    public required IReadOnlyList<ActionParameter> Parameters { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ActionType? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApiName, other.ApiName)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(CreatorId, other.CreatorId)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(ObjectTypeId, other.ObjectTypeId)
        && global::Hyperfluid.Equality.Equal(Operation, other.Operation)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Parameters, other.Parameters)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApiName));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatorId));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectTypeId));
        hash.Add(global::Hyperfluid.Equality.Hash(Operation));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Parameters));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
