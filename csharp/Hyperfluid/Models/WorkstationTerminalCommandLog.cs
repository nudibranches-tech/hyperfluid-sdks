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
/// Audit payload for one command line submitted in a workstation terminal.
/// </summary>
/// <remarks>
/// <para>
/// METADATA ONLY, and that is a deliberate contract rather than a limitation
/// to be lifted quietly. There is no field for the command text, so no defect
/// in the capture path can put a password into an audit record. See
/// <c>domain::workstation_audit::terminal_capture</c> for why the previous,
/// content-carrying design was withdrawn, and ADR-0045 D2 for the shell-hook
/// mechanism that is the supported route to content.
/// </para>
/// <para>
/// What a reviewer gets: who was at a terminal, when, in which session, and at
/// what volume. What they do not get: what was run. Do not describe this event
/// as a command history.
/// </para>
/// </remarks>
public sealed partial record WorkstationTerminalCommandLog
{
    /// <summary>
    /// Agent CLI the terminal was launched with (<c>claude</c>), when it is an
    /// agent terminal rather than a shell.
    /// </summary>
    [JsonPropertyName("agent_cli")]
    public string? AgentCli { get; init; }

    /// <summary>
    /// The counter met something it does not model (history recall, tab
    /// completion, an unmodelled control sequence), so <c>visible_len</c> may not
    /// describe what the shell actually ran.
    /// </summary>
    [JsonPropertyName("approximate")]
    public required bool Approximate { get; init; }

    /// <summary>
    /// The terminal WebSocket this line arrived on. See [<c>Self::sequence</c>].
    /// </summary>
    [JsonPropertyName("connection_id")]
    public required Guid ConnectionId { get; init; }

    /// <summary>
    /// See [<c>WorkstationAgentRequestLog::resource_id</c>].
    /// </summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>
    /// Position of this line within one WebSocket connection, from 1.
    /// </summary>
    /// <remarks>
    /// Scoped to <c>connection_id</c>, not to the tmux session: a tmux session
    /// outlives its sockets, so a sequence restarting at 1 is a reconnect and
    /// not a gap. Without the pair, a reviewer cannot tell those apart.
    /// </remarks>
    [JsonPropertyName("sequence")]
    public required long Sequence { get; init; }

    /// <summary>
    /// tmux session the line was typed into; <c>None</c> for a plain login shell.
    /// </summary>
    [JsonPropertyName("tmux_session")]
    public string? TmuxSession { get; init; }

    /// <summary>
    /// Characters submitted on the line.
    /// </summary>
    [JsonPropertyName("visible_len")]
    public required int VisibleLen { get; init; }

    /// <summary>The <c>workstation_id</c> property.</summary>
    [JsonPropertyName("workstation_id")]
    public required Guid WorkstationId { get; init; }

    /// <summary>The <c>workstation_name</c> property.</summary>
    [JsonPropertyName("workstation_name")]
    public required string WorkstationName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(WorkstationTerminalCommandLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AgentCli, other.AgentCli)
        && global::Hyperfluid.Equality.Equal(Approximate, other.Approximate)
        && global::Hyperfluid.Equality.Equal(ConnectionId, other.ConnectionId)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(Sequence, other.Sequence)
        && global::Hyperfluid.Equality.Equal(TmuxSession, other.TmuxSession)
        && global::Hyperfluid.Equality.Equal(VisibleLen, other.VisibleLen)
        && global::Hyperfluid.Equality.Equal(WorkstationId, other.WorkstationId)
        && global::Hyperfluid.Equality.Equal(WorkstationName, other.WorkstationName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AgentCli));
        hash.Add(global::Hyperfluid.Equality.Hash(Approximate));
        hash.Add(global::Hyperfluid.Equality.Hash(ConnectionId));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(Sequence));
        hash.Add(global::Hyperfluid.Equality.Hash(TmuxSession));
        hash.Add(global::Hyperfluid.Equality.Hash(VisibleLen));
        hash.Add(global::Hyperfluid.Equality.Hash(WorkstationId));
        hash.Add(global::Hyperfluid.Equality.Hash(WorkstationName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
