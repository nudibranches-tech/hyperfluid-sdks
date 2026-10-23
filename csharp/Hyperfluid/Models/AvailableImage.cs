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
/// A changed entry a check found and did not roll out, because the source
/// syncs manually or the organization turned automatic sync off.
/// </summary>
public sealed partial record AvailableImage
{
    /// <summary>The <c>commitAuthor</c> property.</summary>
    [JsonPropertyName("commitAuthor")]
    public string? CommitAuthor { get; init; }

    /// <summary>The <c>commitMessage</c> property.</summary>
    [JsonPropertyName("commitMessage")]
    public string? CommitMessage { get; init; }

    /// <summary>
    /// sha256 of the entry, as in <c>entryHash</c>.
    /// </summary>
    [JsonPropertyName("entryHash")]
    public required string EntryHash { get; init; }

    /// <summary>
    /// First check that found this entry (RFC 3339).
    /// </summary>
    [JsonPropertyName("foundAt")]
    public required string FoundAt { get; init; }

    /// <summary>The <c>image</c> property.</summary>
    [JsonPropertyName("image")]
    public required ResolvedImage Image { get; init; }

    /// <summary>
    /// Branch name, or the tag the pattern selected.
    /// </summary>
    [JsonPropertyName("resolvedRef")]
    public required string ResolvedRef { get; init; }

    /// <summary>
    /// Commit the entry was read at.
    /// </summary>
    [JsonPropertyName("revision")]
    public required string Revision { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AvailableImage? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CommitAuthor, other.CommitAuthor)
        && global::Hyperfluid.Equality.Equal(CommitMessage, other.CommitMessage)
        && global::Hyperfluid.Equality.Equal(EntryHash, other.EntryHash)
        && global::Hyperfluid.Equality.Equal(FoundAt, other.FoundAt)
        && global::Hyperfluid.Equality.Equal(Image, other.Image)
        && global::Hyperfluid.Equality.Equal(ResolvedRef, other.ResolvedRef)
        && global::Hyperfluid.Equality.Equal(Revision, other.Revision)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CommitAuthor));
        hash.Add(global::Hyperfluid.Equality.Hash(CommitMessage));
        hash.Add(global::Hyperfluid.Equality.Hash(EntryHash));
        hash.Add(global::Hyperfluid.Equality.Hash(FoundAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Image));
        hash.Add(global::Hyperfluid.Equality.Hash(ResolvedRef));
        hash.Add(global::Hyperfluid.Equality.Hash(Revision));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
