// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ForeignAirflowConnectionsResponse</c> object.</summary>
public sealed partial record ForeignAirflowConnectionsResponse
{
    /// <summary>
    /// When the operator last saw the inventory change (RFC 3339); absent
    /// until it has published one.
    /// </summary>
    [JsonPropertyName("changed_at")]
    public string? ChangedAt { get; init; }

    /// <summary>The <c>connections</c> property.</summary>
    [JsonPropertyName("connections")]
    public required IReadOnlyList<ForeignAirflowConnectionResponse> Connections { get; init; }

    /// <summary>
    /// The operator capped the inventory or stopped its listing early.
    /// </summary>
    [JsonPropertyName("truncated")]
    public required bool Truncated { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ForeignAirflowConnectionsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ChangedAt, other.ChangedAt)
        && global::Hyperfluid.Equality.Equal(Connections, other.Connections)
        && global::Hyperfluid.Equality.Equal(Truncated, other.Truncated)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ChangedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Connections));
        hash.Add(global::Hyperfluid.Equality.Hash(Truncated));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
