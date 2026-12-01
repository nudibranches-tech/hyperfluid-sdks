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
/// One line of the statement.
/// </summary>
public sealed partial record CreditLedgerLine
{
    /// <summary>
    /// Who authorised it. <c>None</c> for machine-written spend lines, which are
    /// attributed by principal instead.
    /// </summary>
    [JsonPropertyName("actor")]
    public string? Actor { get; init; }

    /// <summary>The <c>amount_micro_credits</c> property.</summary>
    [JsonPropertyName("amount_micro_credits")]
    public required long AmountMicroCredits { get; init; }

    /// <summary>
    /// Seconds of audio a transcription debit paid for (ADR-0075). <c>None</c> on
    /// every other line.
    /// </summary>
    [JsonPropertyName("audio_seconds")]
    public long? AudioSeconds { get; init; }

    /// <summary>The <c>balance_after_micro_credits</c> property.</summary>
    [JsonPropertyName("balance_after_micro_credits")]
    public required long BalanceAfterMicroCredits { get; init; }

    /// <summary>The <c>completion_tokens</c> property.</summary>
    [JsonPropertyName("completion_tokens")]
    public long? CompletionTokens { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>
    /// Decisions a decision-model debit paid for (decision-models.md
    /// section 7). <c>None</c> on every other line.
    /// </summary>
    [JsonPropertyName("decisions")]
    public long? Decisions { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required string Kind { get; init; }

    /// <summary>The <c>model_id</c> property.</summary>
    [JsonPropertyName("model_id")]
    public string? ModelId { get; init; }

    /// <summary>The <c>note</c> property.</summary>
    [JsonPropertyName("note")]
    public string? Note { get; init; }

    /// <summary>The <c>principal_id</c> property.</summary>
    [JsonPropertyName("principal_id")]
    public string? PrincipalId { get; init; }

    /// <summary>The <c>principal_type</c> property.</summary>
    [JsonPropertyName("principal_type")]
    public string? PrincipalType { get; init; }

    /// <summary>The <c>prompt_tokens</c> property.</summary>
    [JsonPropertyName("prompt_tokens")]
    public long? PromptTokens { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreditLedgerLine? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Actor, other.Actor)
        && global::Hyperfluid.Equality.Equal(AmountMicroCredits, other.AmountMicroCredits)
        && global::Hyperfluid.Equality.Equal(AudioSeconds, other.AudioSeconds)
        && global::Hyperfluid.Equality.Equal(BalanceAfterMicroCredits, other.BalanceAfterMicroCredits)
        && global::Hyperfluid.Equality.Equal(CompletionTokens, other.CompletionTokens)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Decisions, other.Decisions)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(ModelId, other.ModelId)
        && global::Hyperfluid.Equality.Equal(Note, other.Note)
        && global::Hyperfluid.Equality.Equal(PrincipalId, other.PrincipalId)
        && global::Hyperfluid.Equality.Equal(PrincipalType, other.PrincipalType)
        && global::Hyperfluid.Equality.Equal(PromptTokens, other.PromptTokens)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Actor));
        hash.Add(global::Hyperfluid.Equality.Hash(AmountMicroCredits));
        hash.Add(global::Hyperfluid.Equality.Hash(AudioSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(BalanceAfterMicroCredits));
        hash.Add(global::Hyperfluid.Equality.Hash(CompletionTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Decisions));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(ModelId));
        hash.Add(global::Hyperfluid.Equality.Hash(Note));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalId));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalType));
        hash.Add(global::Hyperfluid.Equality.Hash(PromptTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
