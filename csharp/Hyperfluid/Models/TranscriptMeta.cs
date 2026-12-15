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
/// What <c>RunView.transcript</c> says of the kept transcript, without its messages.
/// </summary>
public sealed partial record TranscriptMeta
{
    /// <summary>The <c>bytes</c> property.</summary>
    [JsonPropertyName("bytes")]
    public required int Bytes { get; init; }

    /// <summary>The <c>complete</c> property.</summary>
    [JsonPropertyName("complete")]
    public required bool Complete { get; init; }

    /// <summary>The <c>kept_at</c> property.</summary>
    [JsonPropertyName("kept_at")]
    public required DateTimeOffset KeptAt { get; init; }

    /// <summary>
    /// Why there is none, or part of it is left out.
    /// </summary>
    [JsonPropertyName("note")]
    public string? Note { get; init; }

    /// <summary>
    /// How many messages (or, for <c>parts</c>, parts) it holds.
    /// </summary>
    [JsonPropertyName("parts")]
    public required int Parts { get; init; }

    /// <summary>The <c>shape</c> property.</summary>
    [JsonPropertyName("shape")]
    public required TranscriptShape Shape { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TranscriptMeta? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Bytes, other.Bytes)
        && global::Hyperfluid.Equality.Equal(Complete, other.Complete)
        && global::Hyperfluid.Equality.Equal(KeptAt, other.KeptAt)
        && global::Hyperfluid.Equality.Equal(Note, other.Note)
        && global::Hyperfluid.Equality.Equal(Parts, other.Parts)
        && global::Hyperfluid.Equality.Equal(Shape, other.Shape)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Bytes));
        hash.Add(global::Hyperfluid.Equality.Hash(Complete));
        hash.Add(global::Hyperfluid.Equality.Hash(KeptAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Note));
        hash.Add(global::Hyperfluid.Equality.Hash(Parts));
        hash.Add(global::Hyperfluid.Equality.Hash(Shape));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
