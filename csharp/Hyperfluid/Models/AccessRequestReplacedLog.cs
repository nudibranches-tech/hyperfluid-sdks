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
/// The requester replaced an open request with a new one (ADR-0077 cycle 2,
/// B10). The old request is closed <c>cancelled</c>; nothing approved on it carries
/// over. Reasons are free text and are not copied here.
/// </summary>
public sealed partial record AccessRequestReplacedLog
{
    /// <summary>
    /// Approvals the old request had when it was closed.
    /// </summary>
    [JsonPropertyName("approvals_discarded")]
    public required int ApprovalsDiscarded { get; init; }

    /// <summary>
    /// What the new request asks, in one line.
    /// </summary>
    [JsonPropertyName("new_summary")]
    public required string NewSummary { get; init; }

    /// <summary>
    /// What the old request asked, in one line.
    /// </summary>
    [JsonPropertyName("old_summary")]
    public required string OldSummary { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// The request that took its place.
    /// </summary>
    [JsonPropertyName("replaced_by")]
    public required Guid ReplacedBy { get; init; }

    /// <summary>
    /// The request that was closed.
    /// </summary>
    [JsonPropertyName("request_id")]
    public required Guid RequestId { get; init; }

    /// <summary>The <c>requester_id</c> property.</summary>
    [JsonPropertyName("requester_id")]
    public required Guid RequesterId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AccessRequestReplacedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApprovalsDiscarded, other.ApprovalsDiscarded)
        && global::Hyperfluid.Equality.Equal(NewSummary, other.NewSummary)
        && global::Hyperfluid.Equality.Equal(OldSummary, other.OldSummary)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(ReplacedBy, other.ReplacedBy)
        && global::Hyperfluid.Equality.Equal(RequestId, other.RequestId)
        && global::Hyperfluid.Equality.Equal(RequesterId, other.RequesterId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApprovalsDiscarded));
        hash.Add(global::Hyperfluid.Equality.Hash(NewSummary));
        hash.Add(global::Hyperfluid.Equality.Hash(OldSummary));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(ReplacedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestId));
        hash.Add(global::Hyperfluid.Equality.Hash(RequesterId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
