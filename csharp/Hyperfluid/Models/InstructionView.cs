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
/// <c>POST …/instructions</c> (202): the instruction, kept, in <c>reading</c>.
/// </summary>
public sealed partial record InstructionView
{
    /// <summary>
    /// The Builder's answer, when it was a question (<c>answered</c>); its question when it offers
    /// <c>choices</c>.
    /// </summary>
    [JsonPropertyName("answer")]
    public string? Answer { get; init; }

    /// <summary>The <c>at</c> property.</summary>
    [JsonPropertyName("at")]
    public required DateTimeOffset At { get; init; }

    /// <summary>
    /// Who gave it.
    /// </summary>
    [JsonPropertyName("by")]
    public required Guid By { get; init; }

    /// <summary>The <c>change_id</c> property.</summary>
    [JsonPropertyName("change_id")]
    public required Guid ChangeId { get; init; }

    /// <summary>
    /// The ways the Builder offers to go, each with what it would need approved.
    /// </summary>
    [JsonPropertyName("choices")]
    public required IReadOnlyList<InstructionChoice> Choices { get; init; }

    /// <summary>
    /// The choice the person picked, 0-based.
    /// </summary>
    [JsonPropertyName("chosen")]
    public int? Chosen { get; init; }

    /// <summary>
    /// How many edits wait for the person (<c>proposed</c>, <c>needs_choice</c>).
    /// </summary>
    [JsonPropertyName("edits")]
    public required int Edits { get; init; }

    /// <summary>The <c>error</c> property.</summary>
    [JsonPropertyName("error")]
    public InstructionRefusal? Error { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public InstructionKind? Kind { get; init; }

    /// <summary>
    /// The new Change the edits went into, when the person chose a new change.
    /// </summary>
    [JsonPropertyName("moved_to")]
    public Guid? MovedTo { get; init; }

    /// <summary>
    /// The run it started (<c>building</c>).
    /// </summary>
    [JsonPropertyName("run_id")]
    public Guid? RunId { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required InstructionRowState State { get; init; }

    /// <summary>The <c>target</c> property.</summary>
    [JsonPropertyName("target")]
    public InstructTarget? Target { get; init; }

    /// <summary>
    /// The Tasks of that run, by key (<c>t1</c>).
    /// </summary>
    [JsonPropertyName("task_keys")]
    public required IReadOnlyList<string> TaskKeys { get; init; }

    /// <summary>The <c>text</c> property.</summary>
    [JsonPropertyName("text")]
    public required string Text { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InstructionView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Answer, other.Answer)
        && global::Hyperfluid.Equality.Equal(At, other.At)
        && global::Hyperfluid.Equality.Equal(By, other.By)
        && global::Hyperfluid.Equality.Equal(ChangeId, other.ChangeId)
        && global::Hyperfluid.Equality.Equal(Choices, other.Choices)
        && global::Hyperfluid.Equality.Equal(Chosen, other.Chosen)
        && global::Hyperfluid.Equality.Equal(Edits, other.Edits)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(MovedTo, other.MovedTo)
        && global::Hyperfluid.Equality.Equal(RunId, other.RunId)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(Target, other.Target)
        && global::Hyperfluid.Equality.Equal(TaskKeys, other.TaskKeys)
        && global::Hyperfluid.Equality.Equal(Text, other.Text)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Answer));
        hash.Add(global::Hyperfluid.Equality.Hash(At));
        hash.Add(global::Hyperfluid.Equality.Hash(By));
        hash.Add(global::Hyperfluid.Equality.Hash(ChangeId));
        hash.Add(global::Hyperfluid.Equality.Hash(Choices));
        hash.Add(global::Hyperfluid.Equality.Hash(Chosen));
        hash.Add(global::Hyperfluid.Equality.Hash(Edits));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(MovedTo));
        hash.Add(global::Hyperfluid.Equality.Hash(RunId));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(Target));
        hash.Add(global::Hyperfluid.Equality.Hash(TaskKeys));
        hash.Add(global::Hyperfluid.Equality.Hash(Text));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
