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
/// <c>GET …/runs/{id}/transcript</c>: the snapshot of the Builder's Code session, taken when the run
/// ended. It is rendered with the Code session pane's snapshot view.
/// </summary>
public sealed partial record RunTranscriptView
{
    /// <summary>The <c>bytes</c> property.</summary>
    [JsonPropertyName("bytes")]
    public required int Bytes { get; init; }

    /// <summary>
    /// Kept at the run's end. Always true for a <c>code</c> snapshot, which is only taken then.
    /// </summary>
    [JsonPropertyName("complete")]
    public required bool Complete { get; init; }

    /// <summary>
    /// When it was kept; absent while nothing was kept yet.
    /// </summary>
    [JsonPropertyName("kept_at")]
    public DateTimeOffset? KeptAt { get; init; }

    /// <summary>
    /// Code's normalized messages of the conversation and its sub-agents' (<c>session_id</c> tells
    /// them apart), oldest first. Empty for a <c>parts</c> transcript.
    /// </summary>
    [JsonPropertyName("messages")]
    public required IReadOnlyList<NormalizedMessage> Messages { get; init; }

    /// <summary>
    /// Why the transcript is empty ("the session could not be read") or cut.
    /// </summary>
    [JsonPropertyName("note")]
    public string? Note { get; init; }

    /// <summary>
    /// The Builder's own parts, for a transcript kept before it ran in Code. Empty otherwise.
    /// </summary>
    [JsonPropertyName("parts")]
    public required IReadOnlyList<TranscriptPart> Parts { get; init; }

    /// <summary>The <c>run_id</c> property.</summary>
    [JsonPropertyName("run_id")]
    public required Guid RunId { get; init; }

    /// <summary>The <c>shape</c> property.</summary>
    [JsonPropertyName("shape")]
    public required TranscriptShape Shape { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RunTranscriptView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Bytes, other.Bytes)
        && global::Hyperfluid.Equality.Equal(Complete, other.Complete)
        && global::Hyperfluid.Equality.Equal(KeptAt, other.KeptAt)
        && global::Hyperfluid.Equality.Equal(Messages, other.Messages)
        && global::Hyperfluid.Equality.Equal(Note, other.Note)
        && global::Hyperfluid.Equality.Equal(Parts, other.Parts)
        && global::Hyperfluid.Equality.Equal(RunId, other.RunId)
        && global::Hyperfluid.Equality.Equal(Shape, other.Shape)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Bytes));
        hash.Add(global::Hyperfluid.Equality.Hash(Complete));
        hash.Add(global::Hyperfluid.Equality.Hash(KeptAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Messages));
        hash.Add(global::Hyperfluid.Equality.Hash(Note));
        hash.Add(global::Hyperfluid.Equality.Hash(Parts));
        hash.Add(global::Hyperfluid.Equality.Hash(RunId));
        hash.Add(global::Hyperfluid.Equality.Hash(Shape));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
