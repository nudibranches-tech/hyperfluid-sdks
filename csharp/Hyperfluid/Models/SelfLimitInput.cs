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
/// One self-limit the organization sets on itself.
/// </summary>
public sealed partial record SelfLimitInput
{
    /// <summary>
    /// An <c>api_key</c> limit: the key.
    /// </summary>
    [JsonPropertyName("api_key_id")]
    public Guid? ApiKeyId { get; init; }

    /// <summary>The <c>budget_window</c> property.</summary>
    [JsonPropertyName("budget_window")]
    public required BudgetWindow BudgetWindow { get; init; }

    /// <summary>
    /// An <c>environment</c> or <c>environment_model</c> limit; absent there it is the
    /// <c>unassigned</c> environment. Absent on every other scope.
    /// </summary>
    [JsonPropertyName("harbor_id")]
    public Guid? HarborId { get; init; }

    /// <summary>
    /// Counted tokens, positive.
    /// </summary>
    [JsonPropertyName("limit_tokens")]
    public required long LimitTokens { get; init; }

    /// <summary>
    /// A <c>model</c> or <c>environment_model</c> limit: the model's name.
    /// </summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>
    /// A <c>user</c> limit: the user's console id (<c>users.id</c>); a <c>service_account</c>
    /// limit: the account's (<c>service_accounts.id</c>).
    /// </summary>
    [JsonPropertyName("principal_id")]
    public Guid? PrincipalId { get; init; }

    /// <summary>
    /// <c>organization</c> | <c>environment</c> | <c>environment_model</c> | <c>model</c> |
    /// <c>user</c> | <c>service_account</c> | <c>api_key</c>. Never <c>contract</c>.
    /// </summary>
    [JsonPropertyName("scope")]
    public required string Scope { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SelfLimitInput? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApiKeyId, other.ApiKeyId)
        && global::Hyperfluid.Equality.Equal(BudgetWindow, other.BudgetWindow)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(LimitTokens, other.LimitTokens)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(PrincipalId, other.PrincipalId)
        && global::Hyperfluid.Equality.Equal(Scope, other.Scope)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApiKeyId));
        hash.Add(global::Hyperfluid.Equality.Hash(BudgetWindow));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(LimitTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalId));
        hash.Add(global::Hyperfluid.Equality.Hash(Scope));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
