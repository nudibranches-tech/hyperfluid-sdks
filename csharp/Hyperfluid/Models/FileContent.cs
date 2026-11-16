// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>FileContent</c> object.</summary>
public sealed partial record FileContent
{
    /// <summary>
    /// UTF-8 content. Empty for binary, too-large, missing, or non-regular files.
    /// </summary>
    [JsonPropertyName("content")]
    public required string Content { get; init; }

    /// <summary>
    /// True when the file may be edited in-browser (regular + UTF-8 + within the
    /// editable size cap).
    /// </summary>
    [JsonPropertyName("editable")]
    public required bool Editable { get; init; }

    /// <summary>
    /// sha256 of the on-disk bytes — the autosave precondition token. Empty when
    /// the file does not exist.
    /// </summary>
    [JsonPropertyName("hash")]
    public required string Hash { get; init; }

    /// <summary>The <c>path</c> property.</summary>
    [JsonPropertyName("path")]
    public required string Path { get; init; }

    /// <summary>
    /// Why the file is view-only / unavailable when <c>editable</c> is false:
    /// <c>missing</c> | <c>directory</c> | <c>binary</c> | <c>too_large</c> | <c>outside_repository</c>
    /// (the path resolves outside the clone through a symlink). <c>None</c> when
    /// editable.
    /// </summary>
    [JsonPropertyName("reason")]
    public string? Reason { get; init; }

    /// <summary>
    /// File size in bytes (0 when missing).
    /// </summary>
    [JsonPropertyName("size")]
    public required long Size { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FileContent? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Content, other.Content)
        && global::Hyperfluid.Equality.Equal(Editable, other.Editable)
        && global::Hyperfluid.Equality.Equal(Hash, other.Hash)
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(Size, other.Size)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Content));
        hash.Add(global::Hyperfluid.Equality.Hash(Editable));
        hash.Add(global::Hyperfluid.Equality.Hash(Hash));
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(Size));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
