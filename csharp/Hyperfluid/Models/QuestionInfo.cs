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
/// One question inside a pending question request.
/// </summary>
public sealed partial record QuestionInfo
{
    /// <summary>
    /// True when a free-text custom answer is allowed (opencode defaults to
    /// allowing it when the field is absent).
    /// </summary>
    [JsonPropertyName("custom")]
    public required bool Custom { get; init; }

    /// <summary>
    /// Very short label (chip/tag) for the question.
    /// </summary>
    [JsonPropertyName("header")]
    public required string Header { get; init; }

    /// <summary>
    /// True when several options may be selected.
    /// </summary>
    [JsonPropertyName("multiple")]
    public required bool Multiple { get; init; }

    /// <summary>
    /// The available choices.
    /// </summary>
    [JsonPropertyName("options")]
    public required IReadOnlyList<QuestionOption> Options { get; init; }

    /// <summary>
    /// The complete question to ask the user.
    /// </summary>
    [JsonPropertyName("question")]
    public required string Question { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(QuestionInfo? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Custom, other.Custom)
        && global::Hyperfluid.Equality.Equal(Header, other.Header)
        && global::Hyperfluid.Equality.Equal(Multiple, other.Multiple)
        && global::Hyperfluid.Equality.Equal(Options, other.Options)
        && global::Hyperfluid.Equality.Equal(Question, other.Question)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Custom));
        hash.Add(global::Hyperfluid.Equality.Hash(Header));
        hash.Add(global::Hyperfluid.Equality.Hash(Multiple));
        hash.Add(global::Hyperfluid.Equality.Hash(Options));
        hash.Add(global::Hyperfluid.Equality.Hash(Question));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
