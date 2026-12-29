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
/// The body of <c>PATCH …/virtual-machines/{instance_id}/desktop/channels</c>: the
/// channels to turn off on this desktop, for good. <c>false</c> is the only value
/// a member takes; at least one member is needed.
/// </summary>
public sealed partial record OptOutOfDesktopChannelsBody
{
    /// <summary>
    /// <c>false</c>: no clipboard on this desktop, whatever the organization allows.
    /// </summary>
    [JsonPropertyName("clipboard")]
    public bool? Clipboard { get; init; }

    /// <summary>
    /// <c>false</c>: no file transfer and no shared folder on this desktop, whatever
    /// the organization allows.
    /// </summary>
    [JsonPropertyName("file_transfer")]
    public bool? FileTransfer { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OptOutOfDesktopChannelsBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Clipboard, other.Clipboard)
        && global::Hyperfluid.Equality.Equal(FileTransfer, other.FileTransfer)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Clipboard));
        hash.Add(global::Hyperfluid.Equality.Hash(FileTransfer));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
