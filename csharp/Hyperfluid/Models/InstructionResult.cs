// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>InstructionResult</c> object.</summary>
public sealed partial record InstructionResult
{
    /// <summary>
    /// The Builder's answer to a question (<c>answered</c>); its question, when it asks one with
    /// <c>choices</c>.
    /// </summary>
    [JsonPropertyName("answer")]
    public string? Answer { get; init; }

    /// <summary>
    /// The Change the instruction went into: another one when the person chose a new change.
    /// </summary>
    [JsonPropertyName("change_id")]
    public required Guid ChangeId { get; init; }

    /// <summary>
    /// The ways the Builder offers to go, each with what it would need approved: the person picks
    /// one (<c>answered</c>). Empty otherwise.
    /// </summary>
    [JsonPropertyName("choices")]
    public required IReadOnlyList<InstructionChoice> Choices { get; init; }

    /// <summary>The <c>outcome</c> property.</summary>
    [JsonPropertyName("outcome")]
    public required InstructionOutcome Outcome { get; init; }

    /// <summary>The <c>plan</c> property.</summary>
    [JsonPropertyName("plan")]
    public PlanView? Plan { get; init; }

    /// <summary>The <c>proposal</c> property.</summary>
    [JsonPropertyName("proposal")]
    public ProposalView? Proposal { get; init; }

    /// <summary>The <c>run</c> property.</summary>
    [JsonPropertyName("run")]
    public RunView? Run { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InstructionResult? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Answer, other.Answer)
        && global::Hyperfluid.Equality.Equal(ChangeId, other.ChangeId)
        && global::Hyperfluid.Equality.Equal(Choices, other.Choices)
        && global::Hyperfluid.Equality.Equal(Outcome, other.Outcome)
        && global::Hyperfluid.Equality.Equal(Plan, other.Plan)
        && global::Hyperfluid.Equality.Equal(Proposal, other.Proposal)
        && global::Hyperfluid.Equality.Equal(Run, other.Run)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Answer));
        hash.Add(global::Hyperfluid.Equality.Hash(ChangeId));
        hash.Add(global::Hyperfluid.Equality.Hash(Choices));
        hash.Add(global::Hyperfluid.Equality.Hash(Outcome));
        hash.Add(global::Hyperfluid.Equality.Hash(Plan));
        hash.Add(global::Hyperfluid.Equality.Hash(Proposal));
        hash.Add(global::Hyperfluid.Equality.Hash(Run));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
