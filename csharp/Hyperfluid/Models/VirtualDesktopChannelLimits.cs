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
/// The channel limits of a virtual desktop session, as its
/// token carries them. The host may enforce lower ones (its own ceiling).
/// </summary>
public sealed partial record VirtualDesktopChannelLimits
{
    /// <summary>
    /// Largest clipboard transfer, bytes. Present with a clipboard grant.
    /// </summary>
    [JsonPropertyName("clipboard_max_bytes")]
    public long? ClipboardMaxBytes { get; init; }

    /// <summary>
    /// Allowed file extensions (lowercase, without the dot). Absent: any.
    /// </summary>
    [JsonPropertyName("file_extensions")]
    public IReadOnlyList<string>? FileExtensions { get; init; }

    /// <summary>
    /// Largest file of a file transfer, bytes. Present with a file grant. The
    /// shared folder has no size or type limit.
    /// </summary>
    [JsonPropertyName("file_max_bytes")]
    public long? FileMaxBytes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VirtualDesktopChannelLimits? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClipboardMaxBytes, other.ClipboardMaxBytes)
        && global::Hyperfluid.Equality.Equal(FileExtensions, other.FileExtensions)
        && global::Hyperfluid.Equality.Equal(FileMaxBytes, other.FileMaxBytes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClipboardMaxBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(FileExtensions));
        hash.Add(global::Hyperfluid.Equality.Hash(FileMaxBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
