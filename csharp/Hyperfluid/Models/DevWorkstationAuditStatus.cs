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
/// What this workstation's user is told. Carries no transcript content: a
/// notice is not a read of the record.
/// </summary>
public sealed partial record DevWorkstationAuditStatus
{
    /// <summary>
    /// Requests sent to the agent are recorded.
    /// </summary>
    [JsonPropertyName("agent_requests_recorded")]
    public required bool AgentRequestsRecorded { get; init; }

    /// <summary>
    /// The IDE's file operations (read, write, upload, download, move, delete,
    /// search) are recorded as metadata: who touched which path, how many
    /// bytes, never the content.
    /// </summary>
    [JsonPropertyName("file_access_recorded")]
    public required bool FileAccessRecorded { get; init; }

    /// <summary>The <c>preview_posture</c> property.</summary>
    [JsonPropertyName("preview_posture")]
    public required PreviewPosture PreviewPosture { get; init; }

    /// <summary>
    /// Is anything at all being recorded on this workstation?
    /// </summary>
    [JsonPropertyName("recording")]
    public required bool Recording { get; init; }

    /// <summary>
    /// Days a record is kept. <c>None</c> when nothing is being recorded.
    /// </summary>
    [JsonPropertyName("retention_days")]
    public int? RetentionDays { get; init; }

    /// <summary>
    /// Command lines submitted in a terminal are recorded.
    /// </summary>
    [JsonPropertyName("terminal_commands_recorded")]
    public required bool TerminalCommandsRecorded { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DevWorkstationAuditStatus? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AgentRequestsRecorded, other.AgentRequestsRecorded)
        && global::Hyperfluid.Equality.Equal(FileAccessRecorded, other.FileAccessRecorded)
        && global::Hyperfluid.Equality.Equal(PreviewPosture, other.PreviewPosture)
        && global::Hyperfluid.Equality.Equal(Recording, other.Recording)
        && global::Hyperfluid.Equality.Equal(RetentionDays, other.RetentionDays)
        && global::Hyperfluid.Equality.Equal(TerminalCommandsRecorded, other.TerminalCommandsRecorded)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AgentRequestsRecorded));
        hash.Add(global::Hyperfluid.Equality.Hash(FileAccessRecorded));
        hash.Add(global::Hyperfluid.Equality.Hash(PreviewPosture));
        hash.Add(global::Hyperfluid.Equality.Hash(Recording));
        hash.Add(global::Hyperfluid.Equality.Hash(RetentionDays));
        hash.Add(global::Hyperfluid.Equality.Hash(TerminalCommandsRecorded));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
