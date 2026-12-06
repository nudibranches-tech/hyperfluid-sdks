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
/// A member acknowledged a change of access made outside a request (ADR-0077
/// cycle 2, B15). The note the member wrote is untrusted text and stays in the
/// change's record, never here.
/// </summary>
public sealed partial record DirectAccessChangeAcknowledgedLog
{
    /// <summary>
    /// <c>users.id</c> of the member who acknowledged.
    /// </summary>
    [JsonPropertyName("acknowledged_by")]
    public required Guid AcknowledgedBy { get; init; }

    /// <summary>
    /// <c>user:&lt;id&gt;</c> or <c>service_account:&lt;id&gt;</c> of whoever made the change; absent
    /// for a change of the platform.
    /// </summary>
    [JsonPropertyName("actor")]
    public string? Actor { get; init; }

    /// <summary>
    /// What changed, as <c>direct_access_changed</c> names it.
    /// </summary>
    [JsonPropertyName("change")]
    public required string Change { get; init; }

    /// <summary>
    /// The <c>direct_access_events</c> row that was acknowledged; the same id the
    /// <c>direct_access_changed</c> event of that change carries.
    /// </summary>
    [JsonPropertyName("change_id")]
    public required Guid ChangeId { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DirectAccessChangeAcknowledgedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AcknowledgedBy, other.AcknowledgedBy)
        && global::Hyperfluid.Equality.Equal(Actor, other.Actor)
        && global::Hyperfluid.Equality.Equal(Change, other.Change)
        && global::Hyperfluid.Equality.Equal(ChangeId, other.ChangeId)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AcknowledgedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Actor));
        hash.Add(global::Hyperfluid.Equality.Hash(Change));
        hash.Add(global::Hyperfluid.Equality.Hash(ChangeId));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
