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
/// The channels a desktop is created with. Both are off unless the
/// organization's matching security rule allows them and the caller asks.
/// </summary>
public sealed partial record CreateVirtualMachineDesktopBody
{
    /// <summary>
    /// Clipboard redirection between the browser and the desktop. Absent is
    /// off. <c>true</c> is refused with 422 <c>DESKTOP_POLICY_FORBIDS</c> while the
    /// <c>virtual_desktops_clipboard</c> rule is off.
    /// </summary>
    [JsonPropertyName("clipboard")]
    public bool? Clipboard { get; init; }

    /// <summary>
    /// File transfer between the browser and the desktop. Absent is off.
    /// <c>true</c> is refused with 422 <c>DESKTOP_POLICY_FORBIDS</c> while the
    /// <c>virtual_desktops_file_transfer</c> rule is off.
    /// </summary>
    [JsonPropertyName("file_transfer")]
    public bool? FileTransfer { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateVirtualMachineDesktopBody? other) =>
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
