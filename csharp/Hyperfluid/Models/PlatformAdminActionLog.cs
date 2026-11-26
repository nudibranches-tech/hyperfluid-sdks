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
/// Audit payload for a cockpit mutation. <c>actor</c> is the platform admin's
/// validated token subject (<c>sub</c>); the email, when the token carries one, is
/// beside it in <c>actor_email</c>. Rows written before <c>actor_email</c> existed hold
/// the email (or the subject) in <c>actor</c> and no <c>actor_email</c>, and so do the rows of the
/// internal CVE policy routes until #5896; <c>action</c> is a stable machine key
/// (<c>quota_profile_assigned</c>, <c>custom_limits_updated</c>, <c>feature_override_set</c>,
/// <c>feature_override_cleared</c>); <c>details</c> carries the action-specific payload
/// as string key/values (new plan slug, the limits written, the flag…) —
/// stringly-typed so the event enum keeps its <c>Eq</c> derive.
/// </summary>
public sealed partial record PlatformAdminActionLog
{
    /// <summary>The <c>action</c> property.</summary>
    [JsonPropertyName("action")]
    public required string Action { get; init; }

    /// <summary>The <c>actor</c> property.</summary>
    [JsonPropertyName("actor")]
    public required string Actor { get; init; }

    /// <summary>
    /// The platform admin's email when the token carries one: informational,
    /// the IdP lets the user change it.
    /// </summary>
    [JsonPropertyName("actor_email")]
    public string? ActorEmail { get; init; }

    /// <summary>The <c>details</c> property.</summary>
    [JsonPropertyName("details")]
    public required IReadOnlyDictionary<string, JsonNode> Details { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PlatformAdminActionLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(Actor, other.Actor)
        && global::Hyperfluid.Equality.Equal(ActorEmail, other.ActorEmail)
        && global::Hyperfluid.Equality.Equal(Details, other.Details)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(Actor));
        hash.Add(global::Hyperfluid.Equality.Hash(ActorEmail));
        hash.Add(global::Hyperfluid.Equality.Hash(Details));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
