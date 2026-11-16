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
/// Limits the agent enforces on its channels (<c>widget</c>, <c>matrix</c>, <c>slack</c>,
/// <c>discord</c>). Each unset field is the runtime's default and is never stored.
/// </summary>
public sealed partial record AiAgentChannelLimitsDto
{
    /// <summary>
    /// Channel questions answered at once. Default 4.
    /// </summary>
    [JsonPropertyName("max_concurrent")]
    public int? MaxConcurrent { get; init; }

    /// <summary>
    /// Longest channel question, in characters, at most 4000. Default 2000.
    /// </summary>
    [JsonPropertyName("max_question_length")]
    public int? MaxQuestionLength { get; init; }

    /// <summary>
    /// Questions one sender may ask back to back. Default 6.
    /// </summary>
    [JsonPropertyName("per_sender_burst")]
    public int? PerSenderBurst { get; init; }

    /// <summary>
    /// Seconds for one sender to earn one more question. Default 20.
    /// </summary>
    [JsonPropertyName("per_sender_refill_seconds")]
    public int? PerSenderRefillSeconds { get; init; }

    /// <summary>
    /// Questions answered per sliding 24 hours, per pool. Default 1000.
    /// </summary>
    [JsonPropertyName("questions_per_day")]
    public int? QuestionsPerDay { get; init; }

    /// <summary>
    /// Questions answered per sliding hour, per pool (the widget's, and the chat
    /// channels' together). Default 200.
    /// </summary>
    [JsonPropertyName("questions_per_hour")]
    public int? QuestionsPerHour { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiAgentChannelLimitsDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(MaxConcurrent, other.MaxConcurrent)
        && global::Hyperfluid.Equality.Equal(MaxQuestionLength, other.MaxQuestionLength)
        && global::Hyperfluid.Equality.Equal(PerSenderBurst, other.PerSenderBurst)
        && global::Hyperfluid.Equality.Equal(PerSenderRefillSeconds, other.PerSenderRefillSeconds)
        && global::Hyperfluid.Equality.Equal(QuestionsPerDay, other.QuestionsPerDay)
        && global::Hyperfluid.Equality.Equal(QuestionsPerHour, other.QuestionsPerHour)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(MaxConcurrent));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxQuestionLength));
        hash.Add(global::Hyperfluid.Equality.Hash(PerSenderBurst));
        hash.Add(global::Hyperfluid.Equality.Hash(PerSenderRefillSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(QuestionsPerDay));
        hash.Add(global::Hyperfluid.Equality.Hash(QuestionsPerHour));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
