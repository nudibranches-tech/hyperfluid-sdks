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
/// One row of the sync history.
/// </summary>
public sealed partial record SourceSyncEvent
{
    /// <summary>
    /// How many consecutive checks reported this same event.
    /// </summary>
    [JsonPropertyName("attempts")]
    public required int Attempts { get; init; }

    /// <summary>The <c>commit_author</c> property.</summary>
    [JsonPropertyName("commit_author")]
    public string? CommitAuthor { get; init; }

    /// <summary>The <c>commit_message</c> property.</summary>
    [JsonPropertyName("commit_message")]
    public string? CommitMessage { get; init; }

    /// <summary>The <c>entry_hash</c> property.</summary>
    [JsonPropertyName("entry_hash")]
    public string? EntryHash { get; init; }

    /// <summary>
    /// Why a <c>failed</c> or <c>warning</c> event was recorded.
    /// </summary>
    [JsonPropertyName("error")]
    public string? Error { get; init; }

    /// <summary>The <c>first_seen_at</c> property.</summary>
    [JsonPropertyName("first_seen_at")]
    public required DateTimeOffset FirstSeenAt { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// Image reference an <c>applied</c> event rolled out, or an <c>available</c> one
    /// found.
    /// </summary>
    [JsonPropertyName("image")]
    public string? Image { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required SourceSyncKind Kind { get; init; }

    /// <summary>The <c>last_seen_at</c> property.</summary>
    [JsonPropertyName("last_seen_at")]
    public required DateTimeOffset LastSeenAt { get; init; }

    /// <summary>
    /// Image reference running before an <c>applied</c> event.
    /// </summary>
    [JsonPropertyName("previous_image")]
    public string? PreviousImage { get; init; }

    /// <summary>
    /// Commit the event is about, when there is one.
    /// </summary>
    [JsonPropertyName("revision")]
    public string? Revision { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SourceSyncEvent? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Attempts, other.Attempts)
        && global::Hyperfluid.Equality.Equal(CommitAuthor, other.CommitAuthor)
        && global::Hyperfluid.Equality.Equal(CommitMessage, other.CommitMessage)
        && global::Hyperfluid.Equality.Equal(EntryHash, other.EntryHash)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(FirstSeenAt, other.FirstSeenAt)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Image, other.Image)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(LastSeenAt, other.LastSeenAt)
        && global::Hyperfluid.Equality.Equal(PreviousImage, other.PreviousImage)
        && global::Hyperfluid.Equality.Equal(Revision, other.Revision)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Attempts));
        hash.Add(global::Hyperfluid.Equality.Hash(CommitAuthor));
        hash.Add(global::Hyperfluid.Equality.Hash(CommitMessage));
        hash.Add(global::Hyperfluid.Equality.Hash(EntryHash));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(FirstSeenAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Image));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(LastSeenAt));
        hash.Add(global::Hyperfluid.Equality.Hash(PreviousImage));
        hash.Add(global::Hyperfluid.Equality.Hash(Revision));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
