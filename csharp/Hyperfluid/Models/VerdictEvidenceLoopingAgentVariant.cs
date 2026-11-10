// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>VerdictEvidenceLoopingAgentVariant</c> object.</summary>
public sealed partial record VerdictEvidenceLoopingAgentVariant
{
    /// <summary>
    /// How many times it ran inside the window.
    /// </summary>
    [JsonPropertyName("count")]
    public required int Count { get; init; }

    /// <summary>
    /// <c>sql_fingerprint_hash</c> of the repeated query.
    /// </summary>
    [JsonPropertyName("fingerprint")]
    public required string Fingerprint { get; init; }

    /// <summary>The <c>rule</c> property.</summary>
    [JsonPropertyName("rule")]
    public string Rule { get; init; } = "looping_agent";

    /// <summary>
    /// The <c>loop_per_minute</c> threshold in force.
    /// </summary>
    [JsonPropertyName("threshold")]
    public required int Threshold { get; init; }

    /// <summary>The <c>window_end</c> property.</summary>
    [JsonPropertyName("window_end")]
    public required DateTimeOffset WindowEnd { get; init; }

    /// <summary>The <c>window_start</c> property.</summary>
    [JsonPropertyName("window_start")]
    public required DateTimeOffset WindowStart { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VerdictEvidenceLoopingAgentVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Count, other.Count)
        && global::Hyperfluid.Equality.Equal(Fingerprint, other.Fingerprint)
        && global::Hyperfluid.Equality.Equal(Rule, other.Rule)
        && global::Hyperfluid.Equality.Equal(Threshold, other.Threshold)
        && global::Hyperfluid.Equality.Equal(WindowEnd, other.WindowEnd)
        && global::Hyperfluid.Equality.Equal(WindowStart, other.WindowStart)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Count));
        hash.Add(global::Hyperfluid.Equality.Hash(Fingerprint));
        hash.Add(global::Hyperfluid.Equality.Hash(Rule));
        hash.Add(global::Hyperfluid.Equality.Hash(Threshold));
        hash.Add(global::Hyperfluid.Equality.Hash(WindowEnd));
        hash.Add(global::Hyperfluid.Equality.Hash(WindowStart));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
