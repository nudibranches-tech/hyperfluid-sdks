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
/// A platform admin approved an escalated request. The platform realm has no
/// <c>users</c> row, so the decision is named by its <c>platform:</c> subject.
/// </summary>
public sealed partial record AccessRequestPlatformApprovedLog
{
    /// <summary>
    /// The value approved when it is lower than the one asked (a quota).
    /// </summary>
    [JsonPropertyName("approved_value")]
    public long? ApprovedValue { get; init; }

    /// <summary>
    /// <c>platform:</c>.
    /// </summary>
    [JsonPropertyName("decided_by")]
    public required string DecidedBy { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>request_id</c> property.</summary>
    [JsonPropertyName("request_id")]
    public required Guid RequestId { get; init; }

    /// <summary>
    /// The end of a time-limited raise: the quota returns to what it was then.
    /// </summary>
    [JsonPropertyName("until")]
    public DateTimeOffset? Until { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AccessRequestPlatformApprovedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApprovedValue, other.ApprovedValue)
        && global::Hyperfluid.Equality.Equal(DecidedBy, other.DecidedBy)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(RequestId, other.RequestId)
        && global::Hyperfluid.Equality.Equal(Until, other.Until)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApprovedValue));
        hash.Add(global::Hyperfluid.Equality.Hash(DecidedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestId));
        hash.Add(global::Hyperfluid.Equality.Hash(Until));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
