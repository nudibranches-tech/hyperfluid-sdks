// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>DevWorkstationSetupReportResponse</c> object.</summary>
public sealed partial record DevWorkstationSetupReportResponse
{
    /// <summary>
    /// Exit code parsed from the failure marker, when the run failed.
    /// </summary>
    [JsonPropertyName("exit_code")]
    public int? ExitCode { get; init; }

    /// <summary>
    /// RFC3339 timestamp of the run's completion/failure marker.
    /// </summary>
    [JsonPropertyName("finished_at")]
    public string? FinishedAt { get; init; }

    /// <summary>
    /// The raw marker line the verdict was derived from.
    /// </summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>The <c>outcome</c> property.</summary>
    [JsonPropertyName("outcome")]
    public required SetupOutcome Outcome { get; init; }

    /// <summary>The <c>output_truncated</c> property.</summary>
    [JsonPropertyName("output_truncated")]
    public required bool OutputTruncated { get; init; }

    /// <summary>
    /// The script's own output for the reported run, oldest first, with the
    /// log prefix stripped. Capped; <c>output_truncated</c> says whether lines were
    /// dropped.
    /// </summary>
    [JsonPropertyName("script_output")]
    public required IReadOnlyList<string> ScriptOutput { get; init; }

    /// <summary>
    /// RFC3339 timestamp of the run's start marker.
    /// </summary>
    [JsonPropertyName("started_at")]
    public string? StartedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DevWorkstationSetupReportResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ExitCode, other.ExitCode)
        && global::Hyperfluid.Equality.Equal(FinishedAt, other.FinishedAt)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(Outcome, other.Outcome)
        && global::Hyperfluid.Equality.Equal(OutputTruncated, other.OutputTruncated)
        && global::Hyperfluid.Equality.Equal(ScriptOutput, other.ScriptOutput)
        && global::Hyperfluid.Equality.Equal(StartedAt, other.StartedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ExitCode));
        hash.Add(global::Hyperfluid.Equality.Hash(FinishedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(Outcome));
        hash.Add(global::Hyperfluid.Equality.Hash(OutputTruncated));
        hash.Add(global::Hyperfluid.Equality.Hash(ScriptOutput));
        hash.Add(global::Hyperfluid.Equality.Hash(StartedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
