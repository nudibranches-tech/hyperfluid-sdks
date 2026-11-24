// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>Execution</c> object.</summary>
public sealed partial record Execution
{
    /// <summary>The <c>attacker_perspective</c> property.</summary>
    [JsonPropertyName("attacker_perspective")]
    public required string AttackerPerspective { get; init; }

    /// <summary>The <c>instructions</c> property.</summary>
    [JsonPropertyName("instructions")]
    public required IReadOnlyList<string> Instructions { get; init; }

    /// <summary>The <c>observed_result</c> property.</summary>
    [JsonPropertyName("observed_result")]
    public required string ObservedResult { get; init; }

    /// <summary>The <c>payloads</c> property.</summary>
    [JsonPropertyName("payloads")]
    public required IReadOnlyList<string> Payloads { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Execution? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AttackerPerspective, other.AttackerPerspective)
        && global::Hyperfluid.Equality.Equal(Instructions, other.Instructions)
        && global::Hyperfluid.Equality.Equal(ObservedResult, other.ObservedResult)
        && global::Hyperfluid.Equality.Equal(Payloads, other.Payloads)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AttackerPerspective));
        hash.Add(global::Hyperfluid.Equality.Hash(Instructions));
        hash.Add(global::Hyperfluid.Equality.Hash(ObservedResult));
        hash.Add(global::Hyperfluid.Equality.Hash(Payloads));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
