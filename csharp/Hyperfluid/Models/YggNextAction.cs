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
/// The one thing a Change waits for now. <c>YggNextAction</c> in the API: the log investigation agent
/// has a <c>NextAction</c> of its own.
/// </summary>
public sealed partial record YggNextAction
{
    /// <summary>The <c>blocked_by</c> property.</summary>
    [JsonPropertyName("blocked_by")]
    public IReadOnlyList<Blocker>? BlockedBy { get; init; }

    /// <summary>The <c>step</c> property.</summary>
    [JsonPropertyName("step")]
    public required NextStep Step { get; init; }

    /// <summary>
    /// Who must act; empty while the platform works (a Build, a Preview deploying).
    /// </summary>
    [JsonPropertyName("who")]
    public required IReadOnlyList<Assignee> Who { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(YggNextAction? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BlockedBy, other.BlockedBy)
        && global::Hyperfluid.Equality.Equal(Step, other.Step)
        && global::Hyperfluid.Equality.Equal(Who, other.Who)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BlockedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Step));
        hash.Add(global::Hyperfluid.Equality.Hash(Who));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
