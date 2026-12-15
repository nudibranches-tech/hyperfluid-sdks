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
/// A run as the Change and the Timeline show it.
/// </summary>
public sealed partial record RunView
{
    /// <summary>The <c>attempt</c> property.</summary>
    [JsonPropertyName("attempt")]
    public required int Attempt { get; init; }

    /// <summary>The <c>change_id</c> property.</summary>
    [JsonPropertyName("change_id")]
    public required Guid ChangeId { get; init; }

    /// <summary>
    /// The Hyperfluid Code session the Builder works in (its id is the run's own): every member of
    /// the environment who may read Code sessions watches it live, and the run's owner, who owns
    /// it, may steer it. Absent before the session starts and once it was deleted; the transcript
    /// of a finished run is its stored snapshot (<c>GET …/runs/{id}/transcript</c>).
    /// </summary>
    [JsonPropertyName("code_session_id")]
    public Guid? CodeSessionId { get; init; }

    /// <summary>The <c>commits</c> property.</summary>
    [JsonPropertyName("commits")]
    public RunCommits? Commits { get; init; }

    /// <summary>
    /// What the run cost, in millionths of a US dollar, when the provider says.
    /// </summary>
    [JsonPropertyName("cost_micros")]
    public long? CostMicros { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>error</c> property.</summary>
    [JsonPropertyName("error")]
    public RunError? Error { get; init; }

    /// <summary>
    /// The usual length of the current stage on this product, from its last runs.
    /// </summary>
    [JsonPropertyName("eta_seconds")]
    public long? EtaSeconds { get; init; }

    /// <summary>The <c>finished_at</c> property.</summary>
    [JsonPropertyName("finished_at")]
    public DateTimeOffset? FinishedAt { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>model</c> property.</summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>The <c>note</c> property.</summary>
    [JsonPropertyName("note")]
    public string? Note { get; init; }

    /// <summary>
    /// The run succeeded without sending code: the agent found that the code already does what
    /// its Tasks ask, and says why in <c>summary</c>. Its Tasks are done.
    /// </summary>
    [JsonPropertyName("nothing_to_change")]
    public required bool NothingToChange { get; init; }

    /// <summary>
    /// The person the run acts for, and who pressed Build.
    /// </summary>
    [JsonPropertyName("owner_id")]
    public required Guid OwnerId { get; init; }

    /// <summary>
    /// The person's Spec edits the agent rebased over before it pushed.
    /// </summary>
    [JsonPropertyName("rebased_over")]
    public required int RebasedOver { get; init; }

    /// <summary>
    /// The agent's conversation in that session (opencode's id), while the run is active.
    /// </summary>
    [JsonPropertyName("session_id")]
    public string? SessionId { get; init; }

    /// <summary>The <c>stage</c> property.</summary>
    [JsonPropertyName("stage")]
    public RunStage? Stage { get; init; }

    /// <summary>
    /// When the current stage began: the elapsed time of the stage.
    /// </summary>
    [JsonPropertyName("stage_since")]
    public DateTimeOffset? StageSince { get; init; }

    /// <summary>The <c>started_at</c> property.</summary>
    [JsonPropertyName("started_at")]
    public DateTimeOffset? StartedAt { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required YggRunStatus Status { get; init; }

    /// <summary>
    /// From the agent's own todo list: "Writing code (k of n steps)".
    /// </summary>
    [JsonPropertyName("steps")]
    public required IReadOnlyList<RunStep> Steps { get; init; }

    /// <summary>
    /// What the agent says it did, and the assumptions it made instead of asking.
    /// </summary>
    [JsonPropertyName("summary")]
    public string? Summary { get; init; }

    /// <summary>
    /// The Tasks the run carries, by key.
    /// </summary>
    [JsonPropertyName("task_keys")]
    public required IReadOnlyList<string> TaskKeys { get; init; }

    /// <summary>The <c>tokens_in</c> property.</summary>
    [JsonPropertyName("tokens_in")]
    public required long TokensIn { get; init; }

    /// <summary>The <c>tokens_out</c> property.</summary>
    [JsonPropertyName("tokens_out")]
    public required long TokensOut { get; init; }

    /// <summary>The <c>transcript</c> property.</summary>
    [JsonPropertyName("transcript")]
    public TranscriptMeta? Transcript { get; init; }

    /// <summary>
    /// The run waits for room in this environment: what the scheduler or the owner's cap says, in
    /// a few words ("0/3 nodes: Insufficient cpu"). Absent while nothing waits.
    /// </summary>
    [JsonPropertyName("waiting")]
    public string? Waiting { get; init; }

    /// <summary>
    /// Since when it waits for room.
    /// </summary>
    [JsonPropertyName("waiting_since")]
    public DateTimeOffset? WaitingSince { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RunView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Attempt, other.Attempt)
        && global::Hyperfluid.Equality.Equal(ChangeId, other.ChangeId)
        && global::Hyperfluid.Equality.Equal(CodeSessionId, other.CodeSessionId)
        && global::Hyperfluid.Equality.Equal(Commits, other.Commits)
        && global::Hyperfluid.Equality.Equal(CostMicros, other.CostMicros)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(EtaSeconds, other.EtaSeconds)
        && global::Hyperfluid.Equality.Equal(FinishedAt, other.FinishedAt)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(Note, other.Note)
        && global::Hyperfluid.Equality.Equal(NothingToChange, other.NothingToChange)
        && global::Hyperfluid.Equality.Equal(OwnerId, other.OwnerId)
        && global::Hyperfluid.Equality.Equal(RebasedOver, other.RebasedOver)
        && global::Hyperfluid.Equality.Equal(SessionId, other.SessionId)
        && global::Hyperfluid.Equality.Equal(Stage, other.Stage)
        && global::Hyperfluid.Equality.Equal(StageSince, other.StageSince)
        && global::Hyperfluid.Equality.Equal(StartedAt, other.StartedAt)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Steps, other.Steps)
        && global::Hyperfluid.Equality.Equal(Summary, other.Summary)
        && global::Hyperfluid.Equality.Equal(TaskKeys, other.TaskKeys)
        && global::Hyperfluid.Equality.Equal(TokensIn, other.TokensIn)
        && global::Hyperfluid.Equality.Equal(TokensOut, other.TokensOut)
        && global::Hyperfluid.Equality.Equal(Transcript, other.Transcript)
        && global::Hyperfluid.Equality.Equal(Waiting, other.Waiting)
        && global::Hyperfluid.Equality.Equal(WaitingSince, other.WaitingSince)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Attempt));
        hash.Add(global::Hyperfluid.Equality.Hash(ChangeId));
        hash.Add(global::Hyperfluid.Equality.Hash(CodeSessionId));
        hash.Add(global::Hyperfluid.Equality.Hash(Commits));
        hash.Add(global::Hyperfluid.Equality.Hash(CostMicros));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(EtaSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(FinishedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(Note));
        hash.Add(global::Hyperfluid.Equality.Hash(NothingToChange));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnerId));
        hash.Add(global::Hyperfluid.Equality.Hash(RebasedOver));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionId));
        hash.Add(global::Hyperfluid.Equality.Hash(Stage));
        hash.Add(global::Hyperfluid.Equality.Hash(StageSince));
        hash.Add(global::Hyperfluid.Equality.Hash(StartedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Steps));
        hash.Add(global::Hyperfluid.Equality.Hash(Summary));
        hash.Add(global::Hyperfluid.Equality.Hash(TaskKeys));
        hash.Add(global::Hyperfluid.Equality.Hash(TokensIn));
        hash.Add(global::Hyperfluid.Equality.Hash(TokensOut));
        hash.Add(global::Hyperfluid.Equality.Hash(Transcript));
        hash.Add(global::Hyperfluid.Equality.Hash(Waiting));
        hash.Add(global::Hyperfluid.Equality.Hash(WaitingSince));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
