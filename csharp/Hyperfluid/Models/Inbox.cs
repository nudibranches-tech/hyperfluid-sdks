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
/// What <c>GET inbox</c> returns.
/// </summary>
public sealed partial record Inbox
{
    /// <summary>
    /// What waits on the caller, the oldest first.
    /// </summary>
    [JsonPropertyName("items")]
    public required IReadOnlyList<InboxItem> Items { get; init; }

    /// <summary>
    /// The first step of each product that waits on a person, the caller or not: the catalog's
    /// "Next" column. A product with none is absent.
    /// </summary>
    [JsonPropertyName("next")]
    public required IReadOnlyList<InboxItem> Next { get; init; }

    /// <summary>
    /// Changes, or whole products, whose state could not be read.
    /// </summary>
    [JsonPropertyName("unread")]
    public required IReadOnlyList<InboxUnread> Unread { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Inbox? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Items, other.Items)
        && global::Hyperfluid.Equality.Equal(Next, other.Next)
        && global::Hyperfluid.Equality.Equal(Unread, other.Unread)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Items));
        hash.Add(global::Hyperfluid.Equality.Hash(Next));
        hash.Add(global::Hyperfluid.Equality.Hash(Unread));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
