// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AssignmentView</c> object.</summary>
public sealed partial record AssignmentView
{
    /// <summary>
    /// Who put the role there (the earliest author when the rows of its environments differ).
    /// </summary>
    [JsonPropertyName("added_by")]
    public Guid? AddedBy { get; init; }

    /// <summary>
    /// A platform administrator put it there.
    /// </summary>
    [JsonPropertyName("by_platform")]
    public required bool ByPlatform { get; init; }

    /// <summary>
    /// Converted from a legacy <c>role_id</c> by an edit.
    /// </summary>
    [JsonPropertyName("from_legacy")]
    public required bool FromLegacy { get; init; }

    /// <summary>The <c>role_id</c> property.</summary>
    [JsonPropertyName("role_id")]
    public required Guid RoleId { get; init; }

    /// <summary>The <c>role_name</c> property.</summary>
    [JsonPropertyName("role_name")]
    public required string RoleName { get; init; }

    /// <summary>The <c>scope</c> property.</summary>
    [JsonPropertyName("scope")]
    public required AssignmentScopeView Scope { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AssignmentView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AddedBy, other.AddedBy)
        && global::Hyperfluid.Equality.Equal(ByPlatform, other.ByPlatform)
        && global::Hyperfluid.Equality.Equal(FromLegacy, other.FromLegacy)
        && global::Hyperfluid.Equality.Equal(RoleId, other.RoleId)
        && global::Hyperfluid.Equality.Equal(RoleName, other.RoleName)
        && global::Hyperfluid.Equality.Equal(Scope, other.Scope)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AddedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(ByPlatform));
        hash.Add(global::Hyperfluid.Equality.Hash(FromLegacy));
        hash.Add(global::Hyperfluid.Equality.Hash(RoleId));
        hash.Add(global::Hyperfluid.Equality.Hash(RoleName));
        hash.Add(global::Hyperfluid.Equality.Hash(Scope));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
