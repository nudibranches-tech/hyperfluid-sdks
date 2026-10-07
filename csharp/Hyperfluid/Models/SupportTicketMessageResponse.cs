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
/// One message in a thread.
/// </summary>
/// <remarks>
/// There is no <c>internal_note</c> field, and that is deliberate: the tenant read
/// filters internal notes out in SQL, so a flag here could only ever be
/// <c>false</c> — and publishing it would invite a future caller to trust it
/// instead of the query.
/// </remarks>
public sealed partial record SupportTicketMessageResponse
{
    /// <summary>The <c>author_display</c> property.</summary>
    [JsonPropertyName("author_display")]
    public required string AuthorDisplay { get; init; }

    /// <summary>The <c>author_kind</c> property.</summary>
    [JsonPropertyName("author_kind")]
    public required MessageAuthorKind AuthorKind { get; init; }

    /// <summary>The <c>body_markdown</c> property.</summary>
    [JsonPropertyName("body_markdown")]
    public required string BodyMarkdown { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>ticket_id</c> property.</summary>
    [JsonPropertyName("ticket_id")]
    public required Guid TicketId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SupportTicketMessageResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AuthorDisplay, other.AuthorDisplay)
        && global::Hyperfluid.Equality.Equal(AuthorKind, other.AuthorKind)
        && global::Hyperfluid.Equality.Equal(BodyMarkdown, other.BodyMarkdown)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(TicketId, other.TicketId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AuthorDisplay));
        hash.Add(global::Hyperfluid.Equality.Hash(AuthorKind));
        hash.Add(global::Hyperfluid.Equality.Hash(BodyMarkdown));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(TicketId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
