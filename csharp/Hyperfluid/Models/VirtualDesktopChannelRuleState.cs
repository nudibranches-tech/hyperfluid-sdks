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
/// One side of a change of an organization's channel rule: the rights (grant names) and the limits it allows.
/// </summary>
public sealed partial record VirtualDesktopChannelRuleState
{
    /// <summary>
    /// Largest clipboard transfer, bytes; absent = Bluewarp's default (1 MiB).
    /// </summary>
    [JsonPropertyName("clipboard_max_bytes")]
    public long? ClipboardMaxBytes { get; init; }

    /// <summary>
    /// Allowed file extensions; absent = any.
    /// </summary>
    [JsonPropertyName("file_extensions")]
    public IReadOnlyList<string>? FileExtensions { get; init; }

    /// <summary>
    /// Largest file, bytes; absent = Bluewarp's default (100 MiB).
    /// </summary>
    [JsonPropertyName("file_max_bytes")]
    public long? FileMaxBytes { get; init; }

    /// <summary>
    /// Grant names the organization allows (<c>clipboard_to_host</c>,
    /// <c>file_from_host</c>, <c>audio_out</c>, <c>drive_to_host</c>…).
    /// </summary>
    [JsonPropertyName("rights")]
    public required IReadOnlyList<string> Rights { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VirtualDesktopChannelRuleState? other) =>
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
