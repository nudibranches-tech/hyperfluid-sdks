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
/// An approver approved a request for less than was asked (ADR-0077 cycle 2,
/// D-C2-3). The value now applied is the narrower one; the approvals given for
/// the wider ask stopped counting and moved to the record of invalidated
/// approvals, and the narrowing approver's is the first for the narrower value.
/// The approver's comment is free text and is not copied here.
/// </summary>
public sealed partial record AccessRequestNarrowedLog
{
    /// <summary>The <c>approvals</c> property.</summary>
    [JsonPropertyName("approvals")]
    public required int Approvals { get; init; }

    /// <summary>
    /// What was asked, in one line.
    /// </summary>
    [JsonPropertyName("asked_summary")]
    public required string AskedSummary { get; init; }

    /// <summary>
    /// Ids of the approvals that stopped counting.
    /// </summary>
    [JsonPropertyName("cleared_approval_ids")]
    public required IReadOnlyList<Guid> ClearedApprovalIds { get; init; }

    /// <summary>
    /// <c>users.id</c> of the approver who narrowed it.
    /// </summary>
    [JsonPropertyName("narrowed_by")]
    public required Guid NarrowedBy { get; init; }

    /// <summary>
    /// What is applied now, in one line.
    /// </summary>
    [JsonPropertyName("narrowed_summary")]
    public required string NarrowedSummary { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>request_id</c> property.</summary>
    [JsonPropertyName("request_id")]
    public required Guid RequestId { get; init; }

    /// <summary>The <c>required_approvals</c> property.</summary>
    [JsonPropertyName("required_approvals")]
    public required int RequiredApprovals { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AccessRequestNarrowedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Approvals, other.Approvals)
        && global::Hyperfluid.Equality.Equal(AskedSummary, other.AskedSummary)
        && global::Hyperfluid.Equality.Equal(ClearedApprovalIds, other.ClearedApprovalIds)
        && global::Hyperfluid.Equality.Equal(NarrowedBy, other.NarrowedBy)
        && global::Hyperfluid.Equality.Equal(NarrowedSummary, other.NarrowedSummary)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(RequestId, other.RequestId)
        && global::Hyperfluid.Equality.Equal(RequiredApprovals, other.RequiredApprovals)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Approvals));
        hash.Add(global::Hyperfluid.Equality.Hash(AskedSummary));
        hash.Add(global::Hyperfluid.Equality.Hash(ClearedApprovalIds));
        hash.Add(global::Hyperfluid.Equality.Hash(NarrowedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(NarrowedSummary));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestId));
        hash.Add(global::Hyperfluid.Equality.Hash(RequiredApprovals));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
