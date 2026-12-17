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
/// One budget of one scope target in one window, with what has been counted.
/// </summary>
public sealed partial record ScopeBudget
{
    /// <summary>The <c>api_key_id</c> property.</summary>
    [JsonPropertyName("api_key_id")]
    public Guid? ApiKeyId { get; init; }

    /// <summary>The <c>budget_window</c> property.</summary>
    [JsonPropertyName("budget_window")]
    public required BudgetWindow BudgetWindow { get; init; }

    /// <summary>
    /// What the contract allows on this target (the plan, or a cap the
    /// platform set), when it sets something.
    /// </summary>
    [JsonPropertyName("contract_limit_tokens")]
    public long? ContractLimitTokens { get; init; }

    /// <summary>
    /// The environment of an <c>environment</c> or <c>environment_model</c> budget;
    /// absent there it is the <c>unassigned</c> environment.
    /// </summary>
    [JsonPropertyName("harbor_id")]
    public Guid? HarborId { get; init; }

    /// <summary>The <c>limit_source</c> property.</summary>
    [JsonPropertyName("limit_source")]
    public LimitSource? LimitSource { get; init; }

    /// <summary>
    /// The effective limit: the tighter of the contract's and the
    /// organization's. Absent when this scope carries no limit.
    /// </summary>
    [JsonPropertyName("limit_tokens")]
    public long? LimitTokens { get; init; }

    /// <summary>The <c>model</c> property.</summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>
    /// What the organization set on this target, when it did.
    /// </summary>
    [JsonPropertyName("organization_limit_tokens")]
    public long? OrganizationLimitTokens { get; init; }

    /// <summary>
    /// The <c>users.id</c> or <c>service_accounts.id</c> of a principal budget.
    /// </summary>
    [JsonPropertyName("principal_id")]
    public Guid? PrincipalId { get; init; }

    /// <summary>
    /// What is left of the limit, zero at the earliest. Absent without a limit.
    /// </summary>
    [JsonPropertyName("remaining_tokens")]
    public long? RemainingTokens { get; init; }

    /// <summary>
    /// <c>api_key</c> | <c>user</c> | <c>service_account</c> | <c>environment_model</c> |
    /// <c>environment</c> | <c>model</c> | <c>organization</c> | <c>contract</c>.
    /// </summary>
    [JsonPropertyName("scope")]
    public required string Scope { get; init; }

    /// <summary>
    /// Tokens actually consumed in this window.
    /// </summary>
    [JsonPropertyName("used_consumed")]
    public required long UsedConsumed { get; init; }

    /// <summary>
    /// Tokens counted against the budget in this window (after the off-peak
    /// discount).
    /// </summary>
    [JsonPropertyName("used_counted")]
    public required long UsedCounted { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ScopeBudget? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApiKeyId, other.ApiKeyId)
        && global::Hyperfluid.Equality.Equal(BudgetWindow, other.BudgetWindow)
        && global::Hyperfluid.Equality.Equal(ContractLimitTokens, other.ContractLimitTokens)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(LimitSource, other.LimitSource)
        && global::Hyperfluid.Equality.Equal(LimitTokens, other.LimitTokens)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(OrganizationLimitTokens, other.OrganizationLimitTokens)
        && global::Hyperfluid.Equality.Equal(PrincipalId, other.PrincipalId)
        && global::Hyperfluid.Equality.Equal(RemainingTokens, other.RemainingTokens)
        && global::Hyperfluid.Equality.Equal(Scope, other.Scope)
        && global::Hyperfluid.Equality.Equal(UsedConsumed, other.UsedConsumed)
        && global::Hyperfluid.Equality.Equal(UsedCounted, other.UsedCounted)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApiKeyId));
        hash.Add(global::Hyperfluid.Equality.Hash(BudgetWindow));
        hash.Add(global::Hyperfluid.Equality.Hash(ContractLimitTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(LimitSource));
        hash.Add(global::Hyperfluid.Equality.Hash(LimitTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationLimitTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalId));
        hash.Add(global::Hyperfluid.Equality.Hash(RemainingTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(Scope));
        hash.Add(global::Hyperfluid.Equality.Hash(UsedConsumed));
        hash.Add(global::Hyperfluid.Equality.Hash(UsedCounted));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
