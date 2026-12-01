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
/// An approved request was applied.
/// </summary>
public sealed partial record AccessRequestAppliedLog
{
    /// <summary>
    /// An equal permanent allow was already in place, so nothing was written.
    /// </summary>
    [JsonPropertyName("already_held")]
    public required bool AlreadyHeld { get; init; }

    /// <summary>
    /// When a temporary grant ends; absent for a permanent one.
    /// </summary>
    [JsonPropertyName("grant_expires_at")]
    public DateTimeOffset? GrantExpiresAt { get; init; }

    /// <summary>
    /// The <c>grants</c> row written; absent when <c>already_held</c>.
    /// </summary>
    [JsonPropertyName("grant_id")]
    public Guid? GrantId { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>request_id</c> property.</summary>
    [JsonPropertyName("request_id")]
    public required Guid RequestId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AccessRequestAppliedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AlreadyHeld, other.AlreadyHeld)
        && global::Hyperfluid.Equality.Equal(GrantExpiresAt, other.GrantExpiresAt)
        && global::Hyperfluid.Equality.Equal(GrantId, other.GrantId)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(RequestId, other.RequestId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AlreadyHeld));
        hash.Add(global::Hyperfluid.Equality.Hash(GrantExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(GrantId));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
