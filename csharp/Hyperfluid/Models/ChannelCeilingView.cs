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
/// What the organization may allow at most (layers 1 and 2).
/// </summary>
public sealed partial record ChannelCeilingView
{
    /// <summary>
    /// Largest clipboard limit the organization may set, bytes.
    /// </summary>
    [JsonPropertyName("clipboard_max_bytes")]
    public required long ClipboardMaxBytes { get; init; }

    /// <summary>The <c>families</c> property.</summary>
    [JsonPropertyName("families")]
    public required IReadOnlyList<ChannelFamilyCeiling> Families { get; init; }

    /// <summary>
    /// Largest file limit the organization may set, bytes. File transfer only:
    /// the shared folder has no size limit.
    /// </summary>
    [JsonPropertyName("file_max_bytes")]
    public required long FileMaxBytes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ChannelCeilingView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClipboardMaxBytes, other.ClipboardMaxBytes)
        && global::Hyperfluid.Equality.Equal(Families, other.Families)
        && global::Hyperfluid.Equality.Equal(FileMaxBytes, other.FileMaxBytes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClipboardMaxBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(Families));
        hash.Add(global::Hyperfluid.Equality.Hash(FileMaxBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
