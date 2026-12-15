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
/// Runs the AI Tasks of the Change's Plan.
/// </summary>
public sealed partial record BuildRequest
{
    /// <summary>
    /// A note for the Builder, the last paragraph of its prompt.
    /// </summary>
    [JsonPropertyName("note")]
    public string? Note { get; init; }

    /// <summary>
    /// Only these Tasks; all the AI Tasks still to do when absent (in dependency order, one run).
    /// </summary>
    [JsonPropertyName("task_keys")]
    public IReadOnlyList<string>? TaskKeys { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BuildRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Note, other.Note)
        && global::Hyperfluid.Equality.Equal(TaskKeys, other.TaskKeys)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Note));
        hash.Add(global::Hyperfluid.Equality.Hash(TaskKeys));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
