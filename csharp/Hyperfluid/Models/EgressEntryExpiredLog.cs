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
/// An entry of the organization's egress list expired: the console removed
/// it, and the items that relied on it are proposed again.
/// </summary>
public sealed partial record EgressEntryExpiredLog
{
    /// <summary>
    /// Display form of the entry (<c>example.com:443/TCP</c>, or the platform rule's name).
    /// </summary>
    [JsonPropertyName("destination")]
    public required string Destination { get; init; }

    /// <summary>
    /// <c>platform-rule:&lt;name&gt;</c> for a reference, else the item key of the rule.
    /// </summary>
    [JsonPropertyName("entry_key")]
    public required string EntryKey { get; init; }

    /// <summary>
    /// RFC 3339.
    /// </summary>
    [JsonPropertyName("expired_at")]
    public required string ExpiredAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EgressEntryExpiredLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Destination, other.Destination)
        && global::Hyperfluid.Equality.Equal(EntryKey, other.EntryKey)
        && global::Hyperfluid.Equality.Equal(ExpiredAt, other.ExpiredAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Destination));
        hash.Add(global::Hyperfluid.Equality.Hash(EntryKey));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiredAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
