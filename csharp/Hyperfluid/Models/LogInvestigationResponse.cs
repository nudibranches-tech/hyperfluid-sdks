// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>LogInvestigationResponse</c> object.</summary>
public sealed partial record LogInvestigationResponse
{
    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>elapsed_ms</c> property.</summary>
    [JsonPropertyName("elapsed_ms")]
    public required long ElapsedMs { get; init; }

    /// <summary>The <c>events</c> property.</summary>
    [JsonPropertyName("events")]
    public required IReadOnlyList<LogInvestigationEvent> Events { get; init; }

    /// <summary>The <c>feedback_useful</c> property.</summary>
    [JsonPropertyName("feedback_useful")]
    public bool? FeedbackUseful { get; init; }

    /// <summary>The <c>finished_at</c> property.</summary>
    [JsonPropertyName("finished_at")]
    public DateTimeOffset? FinishedAt { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// The lines the run started from, as masked before they reached the model.
    /// </summary>
    [JsonPropertyName("lines")]
    public required IReadOnlyList<SelectedLogLine> Lines { get; init; }

    /// <summary>The <c>masked</c> property.</summary>
    [JsonPropertyName("masked")]
    public required MaskedCount Masked { get; init; }

    /// <summary>The <c>model</c> property.</summary>
    [JsonPropertyName("model")]
    public required string Model { get; init; }

    /// <summary>The <c>outcome</c> property.</summary>
    [JsonPropertyName("outcome")]
    public RunOutcome? Outcome { get; init; }

    /// <summary>The <c>pause_reason</c> property.</summary>
    [JsonPropertyName("pause_reason")]
    public PauseReason? PauseReason { get; init; }

    /// <summary>The <c>question</c> property.</summary>
    [JsonPropertyName("question")]
    public string? Question { get; init; }

    /// <summary>The <c>result</c> property.</summary>
    [JsonPropertyName("result")]
    public LogInvestigationResult? Result { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required RunStatus Status { get; init; }

    /// <summary>The <c>step</c> property.</summary>
    [JsonPropertyName("step")]
    public required int Step { get; init; }

    /// <summary>The <c>steps_max</c> property.</summary>
    [JsonPropertyName("steps_max")]
    public required int StepsMax { get; init; }

    /// <summary>The <c>subject</c> property.</summary>
    [JsonPropertyName("subject")]
    public required InvestigationSubjectView Subject { get; init; }

    /// <summary>The <c>tokens_max</c> property.</summary>
    [JsonPropertyName("tokens_max")]
    public required long TokensMax { get; init; }

    /// <summary>The <c>tokens_used</c> property.</summary>
    [JsonPropertyName("tokens_used")]
    public required long TokensUsed { get; init; }

    /// <summary>The <c>turn</c> property.</summary>
    [JsonPropertyName("turn")]
    public required int Turn { get; init; }

    /// <summary>The <c>view</c> property.</summary>
    [JsonPropertyName("view")]
    public required LogView View { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LogInvestigationResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(ElapsedMs, other.ElapsedMs)
        && global::Hyperfluid.Equality.Equal(Events, other.Events)
        && global::Hyperfluid.Equality.Equal(FeedbackUseful, other.FeedbackUseful)
        && global::Hyperfluid.Equality.Equal(FinishedAt, other.FinishedAt)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Lines, other.Lines)
        && global::Hyperfluid.Equality.Equal(Masked, other.Masked)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(Outcome, other.Outcome)
        && global::Hyperfluid.Equality.Equal(PauseReason, other.PauseReason)
        && global::Hyperfluid.Equality.Equal(Question, other.Question)
        && global::Hyperfluid.Equality.Equal(Result, other.Result)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Step, other.Step)
        && global::Hyperfluid.Equality.Equal(StepsMax, other.StepsMax)
        && global::Hyperfluid.Equality.Equal(Subject, other.Subject)
        && global::Hyperfluid.Equality.Equal(TokensMax, other.TokensMax)
        && global::Hyperfluid.Equality.Equal(TokensUsed, other.TokensUsed)
        && global::Hyperfluid.Equality.Equal(Turn, other.Turn)
        && global::Hyperfluid.Equality.Equal(View, other.View)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ElapsedMs));
        hash.Add(global::Hyperfluid.Equality.Hash(Events));
        hash.Add(global::Hyperfluid.Equality.Hash(FeedbackUseful));
        hash.Add(global::Hyperfluid.Equality.Hash(FinishedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Lines));
        hash.Add(global::Hyperfluid.Equality.Hash(Masked));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(Outcome));
        hash.Add(global::Hyperfluid.Equality.Hash(PauseReason));
        hash.Add(global::Hyperfluid.Equality.Hash(Question));
        hash.Add(global::Hyperfluid.Equality.Hash(Result));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Step));
        hash.Add(global::Hyperfluid.Equality.Hash(StepsMax));
        hash.Add(global::Hyperfluid.Equality.Hash(Subject));
        hash.Add(global::Hyperfluid.Equality.Hash(TokensMax));
        hash.Add(global::Hyperfluid.Equality.Hash(TokensUsed));
        hash.Add(global::Hyperfluid.Equality.Hash(Turn));
        hash.Add(global::Hyperfluid.Equality.Hash(View));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
