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
/// Decision-specific serving options. Every field is an explicit override:
/// absent means "the platform resolves it at reconcile".
/// </summary>
public sealed partial record DecisionServingConfig
{
    /// <summary>The <c>runner</c> property.</summary>
    [JsonPropertyName("runner")]
    public DecisionRunner? Runner { get; init; }

    /// <summary>
    /// Pins the surfaces this serving exposes (e.g. <c>[chat-logprobs]</c> for a
    /// guard model); absent means derived from the runtime and runner.
    /// </summary>
    [JsonPropertyName("surfaces")]
    public IReadOnlyList<DecisionSurface>? Surfaces { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DecisionServingConfig? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Runner, other.Runner)
        && global::Hyperfluid.Equality.Equal(Surfaces, other.Surfaces)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Runner));
        hash.Add(global::Hyperfluid.Equality.Hash(Surfaces));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
