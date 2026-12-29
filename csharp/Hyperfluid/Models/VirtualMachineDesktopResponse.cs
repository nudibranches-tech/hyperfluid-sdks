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
/// The desktop block of a virtual machine response.
/// </summary>
public sealed partial record VirtualMachineDesktopResponse
{
    /// <summary>
    /// The desktop was created asking for the clipboard. It does not say what a
    /// session gets: the organization's channel rule decides, and
    /// <c>clipboard_opted_out</c> turns it off on this desktop.
    /// </summary>
    [JsonPropertyName("clipboard")]
    public required bool Clipboard { get; init; }

    /// <summary>
    /// The clipboard is off on this desktop for good, whatever its
    /// organization allows. <c>false</c>: the desktop follows its
    /// organization's channel rule.
    /// </summary>
    [JsonPropertyName("clipboard_opted_out")]
    public bool? ClipboardOptedOut { get; init; }

    /// <summary>
    /// The same for file transfer; see <c>file_transfer_opted_out</c>.
    /// </summary>
    [JsonPropertyName("file_transfer")]
    public required bool FileTransfer { get; init; }

    /// <summary>
    /// File transfer and the shared folder are off on this desktop for good,
    /// whatever its organization allows. <c>false</c>: the desktop
    /// follows its organization's channel rule.
    /// </summary>
    [JsonPropertyName("file_transfer_opted_out")]
    public bool? FileTransferOptedOut { get; init; }

    /// <summary>
    /// The guest account the owner logs into.
    /// </summary>
    [JsonPropertyName("guest_username")]
    public required string GuestUsername { get; init; }

    /// <summary>
    /// That condition's reason while it is not <c>True</c>; absent when ready or
    /// when the platform has not reported the condition yet.
    /// </summary>
    [JsonPropertyName("not_ready_reason")]
    public string? NotReadyReason { get; init; }

    /// <summary>
    /// Whether the owner is still a member of the organization. A desktop whose
    /// owner left is stopped and its password rotated; nobody inherits it.
    /// </summary>
    [JsonPropertyName("owner_is_member")]
    public required bool OwnerIsMember { get; init; }

    /// <summary>
    /// The owner's OIDC <c>sub</c>: the only identity a session can be opened for.
    /// </summary>
    [JsonPropertyName("owner_user_id")]
    public required Guid OwnerUserId { get; init; }

    /// <summary>
    /// Whether a session can be opened: the readiness condition of the
    /// transport the desktop runs on is <c>True</c> (<c>BluewarpReady</c> on a desktop
    /// whose effective transport is Bluewarp, <c>DesktopReady</c> otherwise).
    /// </summary>
    [JsonPropertyName("ready")]
    public required bool Ready { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VirtualMachineDesktopResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Clipboard, other.Clipboard)
        && global::Hyperfluid.Equality.Equal(ClipboardOptedOut, other.ClipboardOptedOut)
        && global::Hyperfluid.Equality.Equal(FileTransfer, other.FileTransfer)
        && global::Hyperfluid.Equality.Equal(FileTransferOptedOut, other.FileTransferOptedOut)
        && global::Hyperfluid.Equality.Equal(GuestUsername, other.GuestUsername)
        && global::Hyperfluid.Equality.Equal(NotReadyReason, other.NotReadyReason)
        && global::Hyperfluid.Equality.Equal(OwnerIsMember, other.OwnerIsMember)
        && global::Hyperfluid.Equality.Equal(OwnerUserId, other.OwnerUserId)
        && global::Hyperfluid.Equality.Equal(Ready, other.Ready)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Clipboard));
        hash.Add(global::Hyperfluid.Equality.Hash(ClipboardOptedOut));
        hash.Add(global::Hyperfluid.Equality.Hash(FileTransfer));
        hash.Add(global::Hyperfluid.Equality.Hash(FileTransferOptedOut));
        hash.Add(global::Hyperfluid.Equality.Hash(GuestUsername));
        hash.Add(global::Hyperfluid.Equality.Hash(NotReadyReason));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnerIsMember));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnerUserId));
        hash.Add(global::Hyperfluid.Equality.Hash(Ready));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
