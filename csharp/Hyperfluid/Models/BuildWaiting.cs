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
/// A Build waiting for a runner: why, in the scheduler's or the runner's own words, and since when.
/// </summary>
public sealed partial record BuildWaiting
{
    /// <summary>
    /// "0/3 nodes: Insufficient memory", "0/1 runner pod(s) ready", "1 of 1 runners online".
    /// </summary>
    [JsonPropertyName("detail")]
    public string? Detail { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required WaitingKind Kind { get; init; }

    /// <summary>
    /// The runner the detail is about.
    /// </summary>
    [JsonPropertyName("runner")]
    public string? Runner { get; init; }

    /// <summary>
    /// When the Build was asked of the build repository.
    /// </summary>
    [JsonPropertyName("since")]
    public required DateTimeOffset Since { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BuildWaiting? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Detail, other.Detail)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Runner, other.Runner)
        && global::Hyperfluid.Equality.Equal(Since, other.Since)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Detail));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Runner));
        hash.Add(global::Hyperfluid.Equality.Hash(Since));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
