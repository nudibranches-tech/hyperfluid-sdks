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
/// An approval that stopped counting, kept in the record of the request.
/// </summary>
public sealed partial record InvalidatedApprovalView
{
    /// <summary>The <c>approved_at</c> property.</summary>
    [JsonPropertyName("approved_at")]
    public required DateTimeOffset ApprovedAt { get; init; }

    /// <summary>
    /// The approver; absent once their account is gone.
    /// </summary>
    [JsonPropertyName("approver_id")]
    public Guid? ApproverId { get; init; }

    /// <summary>
    /// The name the approver had, never an address.
    /// </summary>
    [JsonPropertyName("display")]
    public required string Display { get; init; }

    /// <summary>
    /// The id the approval had while it counted.
    /// </summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>invalidated_at</c> property.</summary>
    [JsonPropertyName("invalidated_at")]
    public required DateTimeOffset InvalidatedAt { get; init; }

    /// <summary>The <c>reason</c> property.</summary>
    [JsonPropertyName("reason")]
    public required InvalidationReason Reason { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InvalidatedApprovalView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApprovedAt, other.ApprovedAt)
        && global::Hyperfluid.Equality.Equal(ApproverId, other.ApproverId)
        && global::Hyperfluid.Equality.Equal(Display, other.Display)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(InvalidatedAt, other.InvalidatedAt)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApprovedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ApproverId));
        hash.Add(global::Hyperfluid.Equality.Hash(Display));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(InvalidatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
