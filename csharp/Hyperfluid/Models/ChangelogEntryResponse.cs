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
/// One release note as tenants see it. Deliberately narrower than the stored
/// row: <c>published</c> is always true here, and <c>created_at</c>/<c>updated_at</c> are
/// authoring metadata that would only invite the console to display an edit
/// date instead of the release date.
/// </summary>
public sealed partial record ChangelogEntryResponse
{
    /// <summary>
    /// Whether the calling user has already read this entry, on any browser.
    /// Always false for a service account, which has no read state.
    /// </summary>
    [JsonPropertyName("acknowledged")]
    public required bool Acknowledged { get; init; }

    /// <summary>
    /// False for entries that belong in the history without popping the
    /// what's-new dialog (a small patch note).
    /// </summary>
    [JsonPropertyName("announce")]
    public required bool Announce { get; init; }

    /// <summary>The <c>body_markdown</c> property.</summary>
    [JsonPropertyName("body_markdown")]
    public required string BodyMarkdown { get; init; }

    /// <summary>
    /// Stable identity, and the console's "already seen" key — unchanged by
    /// edits to the body, so amending a note does not re-notify every user.
    /// </summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>published_at</c> property.</summary>
    [JsonPropertyName("published_at")]
    public required DateTimeOffset PublishedAt { get; init; }

    /// <summary>The <c>title</c> property.</summary>
    [JsonPropertyName("title")]
    public required string Title { get; init; }

    /// <summary>The <c>version</c> property.</summary>
    [JsonPropertyName("version")]
    public required string Version { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ChangelogEntryResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Acknowledged, other.Acknowledged)
        && global::Hyperfluid.Equality.Equal(Announce, other.Announce)
        && global::Hyperfluid.Equality.Equal(BodyMarkdown, other.BodyMarkdown)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(PublishedAt, other.PublishedAt)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Acknowledged));
        hash.Add(global::Hyperfluid.Equality.Hash(Announce));
        hash.Add(global::Hyperfluid.Equality.Hash(BodyMarkdown));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(PublishedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
