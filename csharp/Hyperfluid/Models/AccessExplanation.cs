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
/// Whether you may do something, and if not, why and what asking involves.
/// About your own access only; a resource you cannot read and one that does
/// not exist get the same answer.
/// </summary>
public sealed partial record AccessExplanation
{
    /// <summary>The <c>action</c> property.</summary>
    [JsonPropertyName("action")]
    public required string Action { get; init; }

    /// <summary>The <c>allowed</c> property.</summary>
    [JsonPropertyName("allowed")]
    public required bool Allowed { get; init; }

    /// <summary>
    /// Members other than you who could approve: 0, 1, 2, or 3 for "3 or
    /// more". Absent on an environment you cannot read.
    /// </summary>
    [JsonPropertyName("approver_count")]
    public int? ApproverCount { get; init; }

    /// <summary>The <c>min_role</c> property.</summary>
    [JsonPropertyName("min_role")]
    public required SystemRole MinRole { get; init; }

    /// <summary>
    /// The roles you hold that reach the resource, by name.
    /// </summary>
    [JsonPropertyName("my_roles_here")]
    public required IReadOnlyList<string> MyRolesHere { get; init; }

    /// <summary>The <c>open_request</c> property.</summary>
    [JsonPropertyName("open_request")]
    public OpenRequestRefView? OpenRequest { get; init; }

    /// <summary>The <c>reason</c> property.</summary>
    [JsonPropertyName("reason")]
    public required ExplainReason Reason { get; init; }

    /// <summary>
    /// Asking would open a request.
    /// </summary>
    [JsonPropertyName("requestable")]
    public required bool Requestable { get; init; }

    /// <summary>The <c>resource_id</c> property.</summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AccessExplanation? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(Allowed, other.Allowed)
        && global::Hyperfluid.Equality.Equal(ApproverCount, other.ApproverCount)
        && global::Hyperfluid.Equality.Equal(MinRole, other.MinRole)
        && global::Hyperfluid.Equality.Equal(MyRolesHere, other.MyRolesHere)
        && global::Hyperfluid.Equality.Equal(OpenRequest, other.OpenRequest)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(Requestable, other.Requestable)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(Allowed));
        hash.Add(global::Hyperfluid.Equality.Hash(ApproverCount));
        hash.Add(global::Hyperfluid.Equality.Hash(MinRole));
        hash.Add(global::Hyperfluid.Equality.Hash(MyRolesHere));
        hash.Add(global::Hyperfluid.Equality.Hash(OpenRequest));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(Requestable));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
