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
/// A data-access verdict on an AI agent's service account. While <c>active</c>, the
/// account reads nothing on any data dock.
/// </summary>
public sealed partial record AgentVerdictDto
{
    /// <summary>The <c>active</c> property.</summary>
    [JsonPropertyName("active")]
    public required bool Active { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>evidence</c> property.</summary>
    [JsonPropertyName("evidence")]
    public required VerdictEvidence Evidence { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>lift_reason</c> property.</summary>
    [JsonPropertyName("lift_reason")]
    public string? LiftReason { get; init; }

    /// <summary>The <c>lifted_at</c> property.</summary>
    [JsonPropertyName("lifted_at")]
    public DateTimeOffset? LiftedAt { get; init; }

    /// <summary>
    /// The Keycloak subject of the human who lifted it.
    /// </summary>
    [JsonPropertyName("lifted_by")]
    public string? LiftedBy { get; init; }

    /// <summary>
    /// The name of the human who lifted it, when it can be resolved.
    /// </summary>
    [JsonPropertyName("lifted_by_name")]
    public string? LiftedByName { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>rule</c> property.</summary>
    [JsonPropertyName("rule")]
    public required VerdictRule Rule { get; init; }

    /// <summary>The <c>service_account_id</c> property.</summary>
    [JsonPropertyName("service_account_id")]
    public required Guid ServiceAccountId { get; init; }

    /// <summary>
    /// The account's name, when it can be resolved.
    /// </summary>
    [JsonPropertyName("service_account_name")]
    public string? ServiceAccountName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AgentVerdictDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Active, other.Active)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Evidence, other.Evidence)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(LiftReason, other.LiftReason)
        && global::Hyperfluid.Equality.Equal(LiftedAt, other.LiftedAt)
        && global::Hyperfluid.Equality.Equal(LiftedBy, other.LiftedBy)
        && global::Hyperfluid.Equality.Equal(LiftedByName, other.LiftedByName)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Rule, other.Rule)
        && global::Hyperfluid.Equality.Equal(ServiceAccountId, other.ServiceAccountId)
        && global::Hyperfluid.Equality.Equal(ServiceAccountName, other.ServiceAccountName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Active));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Evidence));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(LiftReason));
        hash.Add(global::Hyperfluid.Equality.Hash(LiftedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LiftedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(LiftedByName));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Rule));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccountId));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccountName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
