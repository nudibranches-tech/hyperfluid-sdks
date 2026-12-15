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
/// The chips above the table.
/// </summary>
public sealed partial record PortfolioCounts
{
    /// <summary>
    /// Apps with work in progress.
    /// </summary>
    [JsonPropertyName("changing")]
    public required int Changing { get; init; }

    /// <summary>
    /// Apps with a version in use.
    /// </summary>
    [JsonPropertyName("in_use")]
    public required int InUse { get; init; }

    /// <summary>
    /// Apps with a version waiting for the approvals the rules ask.
    /// </summary>
    [JsonPropertyName("waiting_approval")]
    public required int WaitingApproval { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PortfolioCounts? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Changing, other.Changing)
        && global::Hyperfluid.Equality.Equal(InUse, other.InUse)
        && global::Hyperfluid.Equality.Equal(WaitingApproval, other.WaitingApproval)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Changing));
        hash.Add(global::Hyperfluid.Equality.Hash(InUse));
        hash.Add(global::Hyperfluid.Equality.Hash(WaitingApproval));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
