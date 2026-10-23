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
/// Audit payload for a browser console session on a virtual machine. The
/// actor is the enclosing request's <c>oauth_id</c>.
/// </summary>
/// <remarks>
/// The console carries keyboard-and-screen control of the guest, so the ledger
/// records who attached to which VM and for how long; the bytes relayed are
/// never captured.
/// </remarks>
public sealed partial record VirtualMachineConsoleSessionLog
{
    /// <summary>
    /// <c>graphical</c> or <c>serial</c>.
    /// </summary>
    [JsonPropertyName("console_kind")]
    public required string ConsoleKind { get; init; }

    /// <summary>
    /// Seconds the session stayed open. Absent on <c>opened</c>.
    /// </summary>
    [JsonPropertyName("duration_seconds")]
    public long? DurationSeconds { get; init; }

    /// <summary>
    /// Why a <c>closed</c> session ended: <c>browser</c>, <c>guest</c>, <c>token_expired</c>,
    /// <c>access_revoked</c> or <c>error</c>. Absent on <c>opened</c>.
    /// </summary>
    [JsonPropertyName("end_reason")]
    public string? EndReason { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public required ConsoleSessionPhase Phase { get; init; }

    /// <summary>
    /// <c>&lt;harbor_slug&gt;/&lt;virtual_machine_id&gt;</c>, the VM's HRN path, named
    /// <c>resource_id</c> so the audit-log API's existing
    /// <c>event-&gt;'data'-&gt;&gt;'resource_id'</c> filter reaches this event.
    /// </summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>The <c>virtual_machine_id</c> property.</summary>
    [JsonPropertyName("virtual_machine_id")]
    public required Guid VirtualMachineId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VirtualMachineConsoleSessionLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ConsoleKind, other.ConsoleKind)
        && global::Hyperfluid.Equality.Equal(DurationSeconds, other.DurationSeconds)
        && global::Hyperfluid.Equality.Equal(EndReason, other.EndReason)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(VirtualMachineId, other.VirtualMachineId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ConsoleKind));
        hash.Add(global::Hyperfluid.Equality.Hash(DurationSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(EndReason));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(VirtualMachineId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
