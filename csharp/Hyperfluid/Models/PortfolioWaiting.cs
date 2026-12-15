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
/// What a product waits for: its next step whoever takes it.
/// </summary>
public sealed partial record PortfolioWaiting
{
    /// <summary>
    /// On <c>review</c>: who gives each approval the catalog's rules still ask, each once.
    /// </summary>
    [JsonPropertyName("approvers")]
    public required IReadOnlyList<ResolvedApprover> Approvers { get; init; }

    /// <summary>
    /// Since when it waits; absent when nothing records it.
    /// </summary>
    [JsonPropertyName("since")]
    public DateTimeOffset? Since { get; init; }

    /// <summary>The <c>step</c> property.</summary>
    [JsonPropertyName("step")]
    public required NextStep Step { get; init; }

    /// <summary>
    /// Who must act (people and teams; the catalog's administrators are in <c>approvers</c>).
    /// </summary>
    [JsonPropertyName("who")]
    public required IReadOnlyList<Assignee> Who { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PortfolioWaiting? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Approvers, other.Approvers)
        && global::Hyperfluid.Equality.Equal(Since, other.Since)
        && global::Hyperfluid.Equality.Equal(Step, other.Step)
        && global::Hyperfluid.Equality.Equal(Who, other.Who)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Approvers));
        hash.Add(global::Hyperfluid.Equality.Hash(Since));
        hash.Add(global::Hyperfluid.Equality.Hash(Step));
        hash.Add(global::Hyperfluid.Equality.Hash(Who));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
