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
/// The Staging check of an Example.
/// </summary>
public sealed partial record ExampleCheck
{
    /// <summary>The <c>detail</c> property.</summary>
    [JsonPropertyName("detail")]
    public string? Detail { get; init; }

    /// <summary>The <c>outcome</c> property.</summary>
    [JsonPropertyName("outcome")]
    public required Outcome Outcome { get; init; }

    /// <summary>The <c>ran_at</c> property.</summary>
    [JsonPropertyName("ran_at")]
    public required DateTimeOffset RanAt { get; init; }

    /// <summary>The <c>ran_by</c> property.</summary>
    [JsonPropertyName("ran_by")]
    public required Guid RanBy { get; init; }

    /// <summary>
    /// The release the check ran against.
    /// </summary>
    [JsonPropertyName("release")]
    public required int Release { get; init; }

    /// <summary>
    /// The step (from 1) that did not pass.
    /// </summary>
    [JsonPropertyName("step")]
    public int? Step { get; init; }

    /// <summary>
    /// Every step that ran, with its request and answer; absent on a run recorded before steps
    /// were kept.
    /// </summary>
    [JsonPropertyName("steps")]
    public IReadOnlyList<CheckStep>? Steps { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ExampleCheck? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Detail, other.Detail)
        && global::Hyperfluid.Equality.Equal(Outcome, other.Outcome)
        && global::Hyperfluid.Equality.Equal(RanAt, other.RanAt)
        && global::Hyperfluid.Equality.Equal(RanBy, other.RanBy)
        && global::Hyperfluid.Equality.Equal(Release, other.Release)
        && global::Hyperfluid.Equality.Equal(Step, other.Step)
        && global::Hyperfluid.Equality.Equal(Steps, other.Steps)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Detail));
        hash.Add(global::Hyperfluid.Equality.Hash(Outcome));
        hash.Add(global::Hyperfluid.Equality.Hash(RanAt));
        hash.Add(global::Hyperfluid.Equality.Hash(RanBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Release));
        hash.Add(global::Hyperfluid.Equality.Hash(Step));
        hash.Add(global::Hyperfluid.Equality.Hash(Steps));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
