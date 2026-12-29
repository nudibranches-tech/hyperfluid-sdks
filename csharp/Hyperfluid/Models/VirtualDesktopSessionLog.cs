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
/// Audit payload for one step of a virtual desktop session. The
/// actor is the enclosing request's <c>oauth_id</c>, or the console job's identity
/// for the steps it observes.
/// </summary>
public sealed partial record VirtualDesktopSessionLog
{
    /// <summary>
    /// The reason the caller gave. <c>break_glass</c> only.
    /// </summary>
    [JsonPropertyName("break_glass_reason")]
    public string? BreakGlassReason { get; init; }

    /// <summary>The <c>channel_limits</c> property.</summary>
    [JsonPropertyName("channel_limits")]
    public VirtualDesktopChannelLimits? ChannelLimits { get; init; }

    /// <summary>
    /// The client kind of a Bluewarp session (<c>web</c>). Absent on RDP.
    /// </summary>
    [JsonPropertyName("client")]
    public string? Client { get; init; }

    /// <summary>
    /// The clipboard channel was allowed for this session.
    /// </summary>
    [JsonPropertyName("clipboard")]
    public required bool Clipboard { get; init; }

    /// <summary>
    /// Seconds the session ran. <c>ended</c> only.
    /// </summary>
    [JsonPropertyName("duration_seconds")]
    public long? DurationSeconds { get; init; }

    /// <summary>The <c>end_reason</c> property.</summary>
    [JsonPropertyName("end_reason")]
    public VirtualDesktopEndReason? EndReason { get; init; }

    /// <summary>
    /// The file-transfer channel was allowed for this session.
    /// </summary>
    [JsonPropertyName("file_transfer")]
    public required bool FileTransfer { get; init; }

    /// <summary>
    /// The session's grants: <c>view</c>, <c>control</c> and the channel grants (<c>clipboard_to_host</c>,
    /// <c>file_from_host</c>, <c>audio_out</c>, <c>drive_to_host</c>…). Absent on older entries and on RDP.
    /// </summary>
    [JsonPropertyName("grants")]
    public IReadOnlyList<string>? Grants { get; init; }

    /// <summary>
    /// The guest account the session logs in as.
    /// </summary>
    [JsonPropertyName("guest_username")]
    public required string GuestUsername { get; init; }

    /// <summary>
    /// The host's own end reason, from its events (<c>client_closed</c>,
    /// <c>lease_expired</c>, <c>hard_end</c>, <c>terminated</c>, <c>taken_over</c>,
    /// <c>host_shutdown</c>). Bluewarp <c>ended</c> only.
    /// </summary>
    [JsonPropertyName("host_reason")]
    public string? HostReason { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public required VirtualDesktopSessionPhase Phase { get; init; }

    /// <summary>
    /// The session is recorded. Always <c>false</c> in v1: no recorder exists.
    /// </summary>
    [JsonPropertyName("recording")]
    public required bool Recording { get; init; }

    /// <summary>
    /// <c>&lt;harbor slug&gt;/&lt;virtual machine id&gt;</c>, the VM's HRN path, named
    /// <c>resource_id</c> so the audit-log API's existing
    /// <c>event-&gt;'data'-&gt;&gt;'resource_id'</c> filter reaches this event.
    /// </summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>
    /// The refusal code that revoked the session (a mint refusal code, or
    /// <c>DESTINATION_MISMATCH</c>, <c>UNTRACKED</c>, <c>OWNER_NOT_MEMBER</c>,
    /// <c>GATEWAY_UNAVAILABLE</c>, <c>TRANSPORT_FORBIDDEN</c>, <c>IDENTITY_MISMATCH</c>).
    /// <c>ended</c> with <c>revoked</c> only.
    /// </summary>
    [JsonPropertyName("revoke_check")]
    public string? RevokeCheck { get; init; }

    /// <summary>
    /// The session id (the token's <c>jti</c>). Absent for <c>break_glass</c>, which is
    /// not a desktop session.
    /// </summary>
    [JsonPropertyName("session_id")]
    public Guid? SessionId { get; init; }

    /// <summary>The <c>transport</c> property.</summary>
    [JsonPropertyName("transport")]
    public DesktopTransport? Transport { get; init; }

    /// <summary>The <c>virtual_machine_id</c> property.</summary>
    [JsonPropertyName("virtual_machine_id")]
    public required Guid VirtualMachineId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VirtualDesktopSessionLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BreakGlassReason, other.BreakGlassReason)
        && global::Hyperfluid.Equality.Equal(ChannelLimits, other.ChannelLimits)
        && global::Hyperfluid.Equality.Equal(Client, other.Client)
        && global::Hyperfluid.Equality.Equal(Clipboard, other.Clipboard)
        && global::Hyperfluid.Equality.Equal(DurationSeconds, other.DurationSeconds)
        && global::Hyperfluid.Equality.Equal(EndReason, other.EndReason)
        && global::Hyperfluid.Equality.Equal(FileTransfer, other.FileTransfer)
        && global::Hyperfluid.Equality.Equal(Grants, other.Grants)
        && global::Hyperfluid.Equality.Equal(GuestUsername, other.GuestUsername)
        && global::Hyperfluid.Equality.Equal(HostReason, other.HostReason)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(Recording, other.Recording)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(RevokeCheck, other.RevokeCheck)
        && global::Hyperfluid.Equality.Equal(SessionId, other.SessionId)
        && global::Hyperfluid.Equality.Equal(Transport, other.Transport)
        && global::Hyperfluid.Equality.Equal(VirtualMachineId, other.VirtualMachineId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BreakGlassReason));
        hash.Add(global::Hyperfluid.Equality.Hash(ChannelLimits));
        hash.Add(global::Hyperfluid.Equality.Hash(Client));
        hash.Add(global::Hyperfluid.Equality.Hash(Clipboard));
        hash.Add(global::Hyperfluid.Equality.Hash(DurationSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(EndReason));
        hash.Add(global::Hyperfluid.Equality.Hash(FileTransfer));
        hash.Add(global::Hyperfluid.Equality.Hash(Grants));
        hash.Add(global::Hyperfluid.Equality.Hash(GuestUsername));
        hash.Add(global::Hyperfluid.Equality.Hash(HostReason));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(Recording));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(RevokeCheck));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionId));
        hash.Add(global::Hyperfluid.Equality.Hash(Transport));
        hash.Add(global::Hyperfluid.Equality.Hash(VirtualMachineId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
