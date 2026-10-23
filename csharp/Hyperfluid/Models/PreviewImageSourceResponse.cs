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
/// What the source would deploy now, or why it cannot.
/// </summary>
public sealed partial record PreviewImageSourceResponse
{
    /// <summary>The <c>commit_author</c> property.</summary>
    [JsonPropertyName("commit_author")]
    public string? CommitAuthor { get; init; }

    /// <summary>The <c>commit_message</c> property.</summary>
    [JsonPropertyName("commit_message")]
    public string? CommitMessage { get; init; }

    /// <summary>
    /// Container keys found in the file, for the "Container in file" picker.
    /// </summary>
    [JsonPropertyName("containers")]
    public required IReadOnlyList<string> Containers { get; init; }

    /// <summary>The <c>error</c> property.</summary>
    [JsonPropertyName("error")]
    public ImageSourceError? Error { get; init; }

    /// <summary>The <c>image</c> property.</summary>
    [JsonPropertyName("image")]
    public ResolvedImage? Image { get; init; }

    /// <summary>The <c>ok</c> property.</summary>
    [JsonPropertyName("ok")]
    public required bool Ok { get; init; }

    /// <summary>The <c>resolved_ref</c> property.</summary>
    [JsonPropertyName("resolved_ref")]
    public string? ResolvedRef { get; init; }

    /// <summary>The <c>revision</c> property.</summary>
    [JsonPropertyName("revision")]
    public string? Revision { get; init; }

    /// <summary>The <c>tags</c> property.</summary>
    [JsonPropertyName("tags")]
    public TagReport? Tags { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PreviewImageSourceResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CommitAuthor, other.CommitAuthor)
        && global::Hyperfluid.Equality.Equal(CommitMessage, other.CommitMessage)
        && global::Hyperfluid.Equality.Equal(Containers, other.Containers)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(Image, other.Image)
        && global::Hyperfluid.Equality.Equal(Ok, other.Ok)
        && global::Hyperfluid.Equality.Equal(ResolvedRef, other.ResolvedRef)
        && global::Hyperfluid.Equality.Equal(Revision, other.Revision)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CommitAuthor));
        hash.Add(global::Hyperfluid.Equality.Hash(CommitMessage));
        hash.Add(global::Hyperfluid.Equality.Hash(Containers));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(Image));
        hash.Add(global::Hyperfluid.Equality.Hash(Ok));
        hash.Add(global::Hyperfluid.Equality.Hash(ResolvedRef));
        hash.Add(global::Hyperfluid.Equality.Hash(Revision));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
