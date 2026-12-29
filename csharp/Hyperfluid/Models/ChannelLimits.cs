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
/// The limits of an organization's rule, as stored (<c>limits</c> JSONB). Each
/// absent member is Bluewarp's default (1 MiB, 100 MiB, any extension).
/// </summary>
public sealed partial record ChannelLimits
{
    /// <summary>
    /// Largest clipboard transfer, bytes.
    /// </summary>
    [JsonPropertyName("clipboard_max_bytes")]
    public long? ClipboardMaxBytes { get; init; }

    /// <summary>
    /// Allowed file extensions, lowercase, without the dot (1 to 32 entries of
    /// 1 to 8 characters of <c>[a-z0-9]</c>). Absent: any extension. File transfer
    /// only: not applied to the shared folder.
    /// </summary>
    [JsonPropertyName("file_extensions")]
    public IReadOnlyList<string>? FileExtensions { get; init; }

    /// <summary>
    /// Largest file of a file transfer, bytes. Not applied to the shared folder.
    /// </summary>
    [JsonPropertyName("file_max_bytes")]
    public long? FileMaxBytes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ChannelLimits? other) =>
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
