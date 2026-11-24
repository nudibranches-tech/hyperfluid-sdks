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
/// <c>GET /volume-backup-alignment</c>: which of the forge's points its database can come back to.
/// </summary>
public sealed partial record ForgeAlignmentResponse
{
    /// <summary>
    /// The completed points of the forge's volume whose time the archive reaches.
    /// </summary>
    [JsonPropertyName("covered")]
    public required IReadOnlyList<string> Covered { get; init; }

    /// <summary>The <c>database_name</c> property.</summary>
    [JsonPropertyName("database_name")]
    public required string DatabaseName { get; init; }

    /// <summary>
    /// The newest of them.
    /// </summary>
    [JsonPropertyName("proposed")]
    public string? Proposed { get; init; }

    /// <summary>
    /// The latest: now while archiving is healthy, else the last base backup.
    /// </summary>
    [JsonPropertyName("window_end")]
    public DateTimeOffset? WindowEnd { get; init; }

    /// <summary>
    /// The earliest instant the database's archive replays to; <c>null</c> when it holds nothing.
    /// </summary>
    [JsonPropertyName("window_start")]
    public DateTimeOffset? WindowStart { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ForgeAlignmentResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Covered, other.Covered)
        && global::Hyperfluid.Equality.Equal(DatabaseName, other.DatabaseName)
        && global::Hyperfluid.Equality.Equal(Proposed, other.Proposed)
        && global::Hyperfluid.Equality.Equal(WindowEnd, other.WindowEnd)
        && global::Hyperfluid.Equality.Equal(WindowStart, other.WindowStart)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Covered));
        hash.Add(global::Hyperfluid.Equality.Hash(DatabaseName));
        hash.Add(global::Hyperfluid.Equality.Hash(Proposed));
        hash.Add(global::Hyperfluid.Equality.Hash(WindowEnd));
        hash.Add(global::Hyperfluid.Equality.Hash(WindowStart));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
