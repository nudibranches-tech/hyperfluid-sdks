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
/// What a session of the organization can get from layers 1 to 3 (each
/// desktop and its host may narrow it further).
/// </summary>
public sealed partial record EffectiveChannelsView
{
    /// <summary>
    /// Largest clipboard transfer, bytes.
    /// </summary>
    [JsonPropertyName("clipboard_max_bytes")]
    public required long ClipboardMaxBytes { get; init; }

    /// <summary>
    /// The extensions a file transfer accepts; absent: any. The shared folder
    /// has no type limit.
    /// </summary>
    [JsonPropertyName("file_extensions")]
    public IReadOnlyList<string>? FileExtensions { get; init; }

    /// <summary>
    /// Largest file of a file transfer, bytes. The shared folder has no size
    /// limit.
    /// </summary>
    [JsonPropertyName("file_max_bytes")]
    public required long FileMaxBytes { get; init; }

    /// <summary>The <c>rights</c> property.</summary>
    [JsonPropertyName("rights")]
    public required IReadOnlyList<ChannelRight> Rights { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EffectiveChannelsView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClipboardMaxBytes, other.ClipboardMaxBytes)
        && global::Hyperfluid.Equality.Equal(FileExtensions, other.FileExtensions)
        && global::Hyperfluid.Equality.Equal(FileMaxBytes, other.FileMaxBytes)
        && global::Hyperfluid.Equality.Equal(Rights, other.Rights)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClipboardMaxBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(FileExtensions));
        hash.Add(global::Hyperfluid.Equality.Hash(FileMaxBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(Rights));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
