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
/// One keyset-paged slice of an audit read. No total: counting needs a second full scan, so a
/// reader pages forward by <c>next_cursor</c> until <c>has_more</c> is false.
/// </summary>
public sealed partial record AuditLogPageListAuditLogItem
{
    /// <summary>The <c>data</c> property.</summary>
    [JsonPropertyName("data")]
    public required IReadOnlyList<AuditLogPageListAuditLogItemDataItem> Data { get; init; }

    /// <summary>The <c>has_more</c> property.</summary>
    [JsonPropertyName("has_more")]
    public required bool HasMore { get; init; }

    /// <summary>
    /// Pass back as <c>cursor</c> for the next page; <c>None</c> on the last page.
    /// </summary>
    [JsonPropertyName("next_cursor")]
    public string? NextCursor { get; init; }

    /// <summary>
    /// Earliest instant the read covered: the caller's <c>from</c>, or the default window's start.
    /// Rows older than this were not searched.
    /// </summary>
    [JsonPropertyName("window_start")]
    public required DateTimeOffset WindowStart { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AuditLogPageListAuditLogItem? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Data, other.Data)
        && global::Hyperfluid.Equality.Equal(HasMore, other.HasMore)
        && global::Hyperfluid.Equality.Equal(NextCursor, other.NextCursor)
        && global::Hyperfluid.Equality.Equal(WindowStart, other.WindowStart)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Data));
        hash.Add(global::Hyperfluid.Equality.Hash(HasMore));
        hash.Add(global::Hyperfluid.Equality.Hash(NextCursor));
        hash.Add(global::Hyperfluid.Equality.Hash(WindowStart));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
