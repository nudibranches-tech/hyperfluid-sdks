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
/// The sponsor of a service account.
/// </summary>
public sealed partial record ServiceAccountSponsor
{
    /// <summary>
    /// The sponsor's name, their address when the profile carries no name.
    /// </summary>
    [JsonPropertyName("display")]
    public string? Display { get; init; }

    /// <summary>
    /// When the sponsor was found gone or no longer able to manage the account.
    /// </summary>
    [JsonPropertyName("lost_at")]
    public DateTimeOffset? LostAt { get; init; }

    /// <summary>
    /// Request-born grants of the account the change removed because the new
    /// sponsor does not hold them; zero on a read.
    /// </summary>
    [JsonPropertyName("removed_grants")]
    public required int RemovedGrants { get; init; }

    /// <summary>
    /// Since when this member is the sponsor.
    /// </summary>
    [JsonPropertyName("since")]
    public DateTimeOffset? Since { get; init; }

    /// <summary>
    /// The sponsor's <c>users.id</c>; absent when the account has none (never
    /// recorded, or the sponsor's user is gone).
    /// </summary>
    [JsonPropertyName("user_id")]
    public Guid? UserId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ServiceAccountSponsor? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Display, other.Display)
        && global::Hyperfluid.Equality.Equal(LostAt, other.LostAt)
        && global::Hyperfluid.Equality.Equal(RemovedGrants, other.RemovedGrants)
        && global::Hyperfluid.Equality.Equal(Since, other.Since)
        && global::Hyperfluid.Equality.Equal(UserId, other.UserId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Display));
        hash.Add(global::Hyperfluid.Equality.Hash(LostAt));
        hash.Add(global::Hyperfluid.Equality.Hash(RemovedGrants));
        hash.Add(global::Hyperfluid.Equality.Hash(Since));
        hash.Add(global::Hyperfluid.Equality.Hash(UserId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
