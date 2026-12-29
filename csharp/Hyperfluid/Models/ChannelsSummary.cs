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
/// What a session may do with each channel, and why not:
/// the viewer shows a control only for <c>allowed</c>, and says why otherwise.
/// </summary>
public sealed partial record ChannelsSummary
{
    /// <summary>The <c>audio</c> property.</summary>
    [JsonPropertyName("audio")]
    public required AudioChannelSummary Audio { get; init; }

    /// <summary>The <c>clipboard</c> property.</summary>
    [JsonPropertyName("clipboard")]
    public required ClipboardChannelSummary Clipboard { get; init; }

    /// <summary>The <c>display</c> property.</summary>
    [JsonPropertyName("display")]
    public required DisplayChannelSummary Display { get; init; }

    /// <summary>The <c>drive</c> property.</summary>
    [JsonPropertyName("drive")]
    public required DriveChannelSummary Drive { get; init; }

    /// <summary>The <c>file</c> property.</summary>
    [JsonPropertyName("file")]
    public required FileChannelSummary File { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ChannelsSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Audio, other.Audio)
        && global::Hyperfluid.Equality.Equal(Clipboard, other.Clipboard)
        && global::Hyperfluid.Equality.Equal(Display, other.Display)
        && global::Hyperfluid.Equality.Equal(Drive, other.Drive)
        && global::Hyperfluid.Equality.Equal(File, other.File)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Audio));
        hash.Add(global::Hyperfluid.Equality.Hash(Clipboard));
        hash.Add(global::Hyperfluid.Equality.Hash(Display));
        hash.Add(global::Hyperfluid.Equality.Hash(Drive));
        hash.Add(global::Hyperfluid.Equality.Hash(File));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
