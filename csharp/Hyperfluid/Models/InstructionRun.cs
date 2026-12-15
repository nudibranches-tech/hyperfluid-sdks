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
/// The run an instruction started, as its reply shows it.
/// </summary>
public sealed partial record InstructionRun
{
    /// <summary>The <c>build</c> property.</summary>
    [JsonPropertyName("build")]
    public InstructionBuild? Build { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>error</c> property.</summary>
    [JsonPropertyName("error")]
    public RunError? Error { get; init; }

    /// <summary>
    /// The files it changed; absent when not known (no push yet, or the forge did not say).
    /// </summary>
    [JsonPropertyName("files")]
    public IReadOnlyList<InstructionFile>? Files { get; init; }

    /// <summary>The <c>finished_at</c> property.</summary>
    [JsonPropertyName("finished_at")]
    public DateTimeOffset? FinishedAt { get; init; }

    /// <summary>The <c>head_after</c> property.</summary>
    [JsonPropertyName("head_after")]
    public string? HeadAfter { get; init; }

    /// <summary>The <c>head_before</c> property.</summary>
    [JsonPropertyName("head_before")]
    public string? HeadBefore { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>nothing_to_change</c> property.</summary>
    [JsonPropertyName("nothing_to_change")]
    public required bool NothingToChange { get; init; }

    /// <summary>
    /// Its number in the Change, the first run being 1: "Run 3".
    /// </summary>
    [JsonPropertyName("number")]
    public required int Number { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required YggRunStatus Status { get; init; }

    /// <summary>
    /// What the Builder says it did, and the assumptions it made.
    /// </summary>
    [JsonPropertyName("summary")]
    public string? Summary { get; init; }

    /// <summary>
    /// The Tasks it carries, by key (<c>t1</c>); absent when it carries none the current Plan names.
    /// </summary>
    [JsonPropertyName("tasks")]
    public IReadOnlyList<string>? Tasks { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InstructionRun? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Build, other.Build)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(Files, other.Files)
        && global::Hyperfluid.Equality.Equal(FinishedAt, other.FinishedAt)
        && global::Hyperfluid.Equality.Equal(HeadAfter, other.HeadAfter)
        && global::Hyperfluid.Equality.Equal(HeadBefore, other.HeadBefore)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(NothingToChange, other.NothingToChange)
        && global::Hyperfluid.Equality.Equal(Number, other.Number)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Summary, other.Summary)
        && global::Hyperfluid.Equality.Equal(Tasks, other.Tasks)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Build));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(Files));
        hash.Add(global::Hyperfluid.Equality.Hash(FinishedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(HeadAfter));
        hash.Add(global::Hyperfluid.Equality.Hash(HeadBefore));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(NothingToChange));
        hash.Add(global::Hyperfluid.Equality.Hash(Number));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Summary));
        hash.Add(global::Hyperfluid.Equality.Hash(Tasks));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
