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
/// One instruction to the Builder and what came of it, the oldest first.
/// </summary>
public sealed partial record InstructionEntry
{
    /// <summary>
    /// The Builder's answer, when it was a question (<c>answered</c>); its question when it offers
    /// <c>choices</c>.
    /// </summary>
    [JsonPropertyName("answer")]
    public string? Answer { get; init; }

    /// <summary>
    /// When it was given.
    /// </summary>
    [JsonPropertyName("at")]
    public required DateTimeOffset At { get; init; }

    /// <summary>
    /// Who gave it.
    /// </summary>
    [JsonPropertyName("by")]
    public Guid? By { get; init; }

    /// <summary>
    /// The ways the Builder offers to go, each with what it would need approved; the person picks
    /// one (<c>POST …/instructions/{id}/choose</c>).
    /// </summary>
    [JsonPropertyName("choices")]
    public required IReadOnlyList<InstructionChoice> Choices { get; init; }

    /// <summary>
    /// The choice the person picked, 0-based.
    /// </summary>
    [JsonPropertyName("chosen")]
    public int? Chosen { get; init; }

    /// <summary>
    /// How many proposed edits were dropped.
    /// </summary>
    [JsonPropertyName("dropped")]
    public required int Dropped { get; init; }

    /// <summary>The <c>error</c> property.</summary>
    [JsonPropertyName("error")]
    public InstructionRefusal? Error { get; init; }

    /// <summary>
    /// The run whose gaps these Spec edits are: no person gave this instruction, the Builder
    /// proposed what the Spec lacked for that run's Tasks.
    /// </summary>
    [JsonPropertyName("from_run")]
    public Guid? FromRun { get; init; }

    /// <summary>
    /// The kept instruction (W4-E1); absent for one given before instructions were kept, or for a
    /// run started without one.
    /// </summary>
    [JsonPropertyName("id")]
    public Guid? Id { get; init; }

    /// <summary>
    /// The items written to the branch for it, by key.
    /// </summary>
    [JsonPropertyName("kept")]
    public required IReadOnlyList<string> Kept { get; init; }

    /// <summary>
    /// The new Change its edits went into, when the person chose a new change.
    /// </summary>
    [JsonPropertyName("moved_to")]
    public Guid? MovedTo { get; init; }

    /// <summary>
    /// It is the proposal that waits on the Change now.
    /// </summary>
    [JsonPropertyName("pending")]
    public required bool Pending { get; init; }

    /// <summary>The <c>proposal_kind</c> property.</summary>
    [JsonPropertyName("proposal_kind")]
    public ProposalKind? ProposalKind { get; init; }

    /// <summary>
    /// The Spec edits the Builder proposed for it.
    /// </summary>
    [JsonPropertyName("proposed")]
    public required IReadOnlyList<ProposedItemRef> Proposed { get; init; }

    /// <summary>The <c>run</c> property.</summary>
    [JsonPropertyName("run")]
    public InstructionRun? Run { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required InstructionState State { get; init; }

    /// <summary>The <c>target</c> property.</summary>
    [JsonPropertyName("target")]
    public InstructTarget? Target { get; init; }

    /// <summary>
    /// The person's words; absent for a run started without one (Build it).
    /// </summary>
    [JsonPropertyName("text")]
    public string? Text { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InstructionEntry? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Answer, other.Answer)
        && global::Hyperfluid.Equality.Equal(At, other.At)
        && global::Hyperfluid.Equality.Equal(By, other.By)
        && global::Hyperfluid.Equality.Equal(Choices, other.Choices)
        && global::Hyperfluid.Equality.Equal(Chosen, other.Chosen)
        && global::Hyperfluid.Equality.Equal(Dropped, other.Dropped)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(FromRun, other.FromRun)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Kept, other.Kept)
        && global::Hyperfluid.Equality.Equal(MovedTo, other.MovedTo)
        && global::Hyperfluid.Equality.Equal(Pending, other.Pending)
        && global::Hyperfluid.Equality.Equal(ProposalKind, other.ProposalKind)
        && global::Hyperfluid.Equality.Equal(Proposed, other.Proposed)
        && global::Hyperfluid.Equality.Equal(Run, other.Run)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(Target, other.Target)
        && global::Hyperfluid.Equality.Equal(Text, other.Text)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Answer));
        hash.Add(global::Hyperfluid.Equality.Hash(At));
        hash.Add(global::Hyperfluid.Equality.Hash(By));
        hash.Add(global::Hyperfluid.Equality.Hash(Choices));
        hash.Add(global::Hyperfluid.Equality.Hash(Chosen));
        hash.Add(global::Hyperfluid.Equality.Hash(Dropped));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(FromRun));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Kept));
        hash.Add(global::Hyperfluid.Equality.Hash(MovedTo));
        hash.Add(global::Hyperfluid.Equality.Hash(Pending));
        hash.Add(global::Hyperfluid.Equality.Hash(ProposalKind));
        hash.Add(global::Hyperfluid.Equality.Hash(Proposed));
        hash.Add(global::Hyperfluid.Equality.Hash(Run));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(Target));
        hash.Add(global::Hyperfluid.Equality.Hash(Text));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
