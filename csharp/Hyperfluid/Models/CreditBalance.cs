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
/// What an organization holds right now.
/// </summary>
public sealed partial record CreditBalance
{
    /// <summary>
    /// May be negative: calls settle after admission, and a settlement refused
    /// for want of balance would be a debit we simply lost. The gateway refuses
    /// at zero; the ledger records what actually happened.
    /// </summary>
    [JsonPropertyName("balance_micro_credits")]
    public required long BalanceMicroCredits { get; init; }

    /// <summary>The <c>lifetime_granted_micro_credits</c> property.</summary>
    [JsonPropertyName("lifetime_granted_micro_credits")]
    public required long LifetimeGrantedMicroCredits { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreditBalance? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BalanceMicroCredits, other.BalanceMicroCredits)
        && global::Hyperfluid.Equality.Equal(LifetimeGrantedMicroCredits, other.LifetimeGrantedMicroCredits)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BalanceMicroCredits));
        hash.Add(global::Hyperfluid.Equality.Hash(LifetimeGrantedMicroCredits));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
