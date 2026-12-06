// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>LogInvestigationEventRunStatusVariant</c> object.</summary>
public sealed partial record LogInvestigationEventRunStatusVariant
{
    /// <summary>The <c>elapsed_ms</c> property.</summary>
    [JsonPropertyName("elapsed_ms")]
    public required long ElapsedMs { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public string Kind { get; init; } = "run_status";

    /// <summary>The <c>outcome</c> property.</summary>
    [JsonPropertyName("outcome")]
    public RunOutcome? Outcome { get; init; }

    /// <summary>The <c>pause_reason</c> property.</summary>
    [JsonPropertyName("pause_reason")]
    public PauseReason? PauseReason { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required RunStatus Status { get; init; }

    /// <summary>The <c>step</c> property.</summary>
    [JsonPropertyName("step")]
    public required int Step { get; init; }

    /// <summary>The <c>steps_max</c> property.</summary>
    [JsonPropertyName("steps_max")]
    public required int StepsMax { get; init; }

    /// <summary>The <c>tokens_max</c> property.</summary>
    [JsonPropertyName("tokens_max")]
    public required long TokensMax { get; init; }

    /// <summary>The <c>tokens_used</c> property.</summary>
    [JsonPropertyName("tokens_used")]
    public required long TokensUsed { get; init; }

    /// <summary>The <c>turn</c> property.</summary>
    [JsonPropertyName("turn")]
    public required int Turn { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LogInvestigationEventRunStatusVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ElapsedMs, other.ElapsedMs)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Outcome, other.Outcome)
        && global::Hyperfluid.Equality.Equal(PauseReason, other.PauseReason)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Step, other.Step)
        && global::Hyperfluid.Equality.Equal(StepsMax, other.StepsMax)
        && global::Hyperfluid.Equality.Equal(TokensMax, other.TokensMax)
        && global::Hyperfluid.Equality.Equal(TokensUsed, other.TokensUsed)
        && global::Hyperfluid.Equality.Equal(Turn, other.Turn)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ElapsedMs));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Outcome));
        hash.Add(global::Hyperfluid.Equality.Hash(PauseReason));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Step));
        hash.Add(global::Hyperfluid.Equality.Hash(StepsMax));
        hash.Add(global::Hyperfluid.Equality.Hash(TokensMax));
        hash.Add(global::Hyperfluid.Equality.Hash(TokensUsed));
        hash.Add(global::Hyperfluid.Equality.Hash(Turn));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
