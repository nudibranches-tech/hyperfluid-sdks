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
/// One of the caller's desktops.
/// </summary>
public sealed partial record VirtualDesktopResponse
{
    /// <summary>
    /// The desktop was created asking for the clipboard. It does not say what a
    /// session gets: see <c>clipboard_opted_out</c>.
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
    /// whatever its organization allows.
    /// </summary>
    [JsonPropertyName("file_transfer_opted_out")]
    public bool? FileTransferOptedOut { get; init; }

    /// <summary>The <c>guest_username</c> property.</summary>
    [JsonPropertyName("guest_username")]
    public required string GuestUsername { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Why not: the reason of that condition, or on Bluewarp <c>HostStarting</c>,
    /// <c>CodecLoading</c>, <c>CodecUnavailable</c>, <c>SessionStarting</c>, <c>SessionFailed</c>.
    /// </summary>
    [JsonPropertyName("not_ready_reason")]
    public string? NotReadyReason { get; init; }

    /// <summary>
    /// Sessions open now.
    /// </summary>
    [JsonPropertyName("open_sessions")]
    public required int OpenSessions { get; init; }

    /// <summary>
    /// The VM's phase, as the platform last reported it.
    /// </summary>
    [JsonPropertyName("phase")]
    public string? Phase { get; init; }

    /// <summary>
    /// Whether a Bluewarp session can be opened now: the
    /// platform's readiness verdict, and a host that answers with its
    /// encoder and the owner's session running.
    /// </summary>
    [JsonPropertyName("ready")]
    public required bool Ready { get; init; }

    /// <summary>The <c>transport</c> property.</summary>
    [JsonPropertyName("transport")]
    public required VirtualDesktopTransportResponse Transport { get; init; }

    /// <summary>The <c>virtual_machine_id</c> property.</summary>
    [JsonPropertyName("virtual_machine_id")]
    public required Guid VirtualMachineId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VirtualDesktopResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Clipboard, other.Clipboard)
        && global::Hyperfluid.Equality.Equal(ClipboardOptedOut, other.ClipboardOptedOut)
        && global::Hyperfluid.Equality.Equal(FileTransfer, other.FileTransfer)
        && global::Hyperfluid.Equality.Equal(FileTransferOptedOut, other.FileTransferOptedOut)
        && global::Hyperfluid.Equality.Equal(GuestUsername, other.GuestUsername)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(NotReadyReason, other.NotReadyReason)
        && global::Hyperfluid.Equality.Equal(OpenSessions, other.OpenSessions)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(Ready, other.Ready)
        && global::Hyperfluid.Equality.Equal(Transport, other.Transport)
        && global::Hyperfluid.Equality.Equal(VirtualMachineId, other.VirtualMachineId)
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
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(NotReadyReason));
        hash.Add(global::Hyperfluid.Equality.Hash(OpenSessions));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(Ready));
        hash.Add(global::Hyperfluid.Equality.Hash(Transport));
        hash.Add(global::Hyperfluid.Equality.Hash(VirtualMachineId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
