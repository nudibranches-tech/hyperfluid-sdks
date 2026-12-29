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
/// Audit payload for one channel fact of a Bluewarp session, copied from the host's event log by the console's poller. The actor
/// is the session's owner. Never content: the host does not send any.
/// </summary>
public sealed partial record VirtualDesktopChannelLog
{
    /// <summary>
    /// Bytes transferred (clipboard, file).
    /// </summary>
    [JsonPropertyName("bytes")]
    public long? Bytes { get; init; }

    /// <summary>The <c>bytes_read</c> property.</summary>
    [JsonPropertyName("bytes_read")]
    public long? BytesRead { get; init; }

    /// <summary>The <c>bytes_written</c> property.</summary>
    [JsonPropertyName("bytes_written")]
    public long? BytesWritten { get; init; }

    /// <summary>
    /// <c>to_host</c> or <c>from_host</c> (transfers, sound; the microphone is
    /// <c>audio.start</c> / <c>audio.stop</c> with <c>to_host</c>).
    /// </summary>
    [JsonPropertyName("dir")]
    public string? Dir { get; init; }

    /// <summary>
    /// How many directories they are in, when more than one.
    /// </summary>
    [JsonPropertyName("directories")]
    public long? Directories { get; init; }

    /// <summary>
    /// A directory, relative to the shared folder: a <c>drive.io</c> that sums
    /// several files closed in or under it (same bounds as <c>name</c>).
    /// </summary>
    [JsonPropertyName("directory")]
    public string? Directory { get; init; }

    /// <summary>
    /// UUIDv5 of the fact's place in the host's log (VM uid, host boot,
    /// <c>seq</c>): the same fact read twice (a retried poll, a console that
    /// stopped before it saved its cursor) carries the same id, which the
    /// audit pipeline publishes as the record id.
    /// </summary>
    [JsonPropertyName("event_id")]
    public Guid? EventId { get; init; }

    /// <summary>
    /// The channel family a <c>channel.violation</c> names (<c>clipboard</c>, <c>file</c>,
    /// <c>audio</c>, <c>drive</c>…).
    /// </summary>
    [JsonPropertyName("family")]
    public string? Family { get; init; }

    /// <summary>
    /// How many files such a <c>drive.io</c> sums, exactly.
    /// </summary>
    [JsonPropertyName("files")]
    public long? Files { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>
    /// The host's clock when it recorded the fact.
    /// </summary>
    [JsonPropertyName("host_time")]
    public required DateTimeOffset HostTime { get; init; }

    /// <summary>
    /// The host's event kind.
    /// </summary>
    [JsonPropertyName("kind")]
    public required string Kind { get; init; }

    /// <summary>
    /// A transferred file's name, or a shared folder's name (at most 512
    /// bytes; control, bidi and invisible characters removed).
    /// </summary>
    [JsonPropertyName("name")]
    public string? Name { get; init; }

    /// <summary>
    /// The names of the files in <c>directory</c>: at most 64, 2 KiB together, each
    /// cleaned like <c>name</c>.
    /// </summary>
    [JsonPropertyName("names")]
    public IReadOnlyList<string>? Names { get; init; }

    /// <summary>
    /// How many files of <c>directory</c> are not in <c>names</c>, when some are not.
    /// </summary>
    [JsonPropertyName("names_omitted")]
    public long? NamesOmitted { get; init; }

    /// <summary>
    /// The path of one file, relative to the shared folder (<c>drive.io</c> of a
    /// single file; same bounds). Never a directory: see <c>directory</c>.
    /// </summary>
    [JsonPropertyName("path")]
    public string? Path { get; init; }

    /// <summary>
    /// The shared folder is mounted read-only.
    /// </summary>
    [JsonPropertyName("read_only")]
    public bool? ReadOnly { get; init; }

    /// <summary>
    /// <c>&lt;harbor slug&gt;/&lt;virtual machine id&gt;</c>, so the audit-log API's
    /// <c>resource_id</c> filter reaches the desktop's channel facts.
    /// </summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>
    /// The outcome of a transfer (<c>stored</c>, <c>complete</c>, <c>refused:too_large</c>…),
    /// or what a <c>channel.violation</c> broke.
    /// </summary>
    [JsonPropertyName("result")]
    public string? Result { get; init; }

    /// <summary>The <c>session_id</c> property.</summary>
    [JsonPropertyName("session_id")]
    public required Guid SessionId { get; init; }

    /// <summary>
    /// Lowercase hex SHA-256 of what was transferred (clipboard, file
    /// transfer). The host computes none for the shared folder (<c>drive.io</c>).
    /// </summary>
    [JsonPropertyName("sha256")]
    public string? Sha256 { get; init; }

    /// <summary>The <c>virtual_machine_id</c> property.</summary>
    [JsonPropertyName("virtual_machine_id")]
    public required Guid VirtualMachineId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VirtualDesktopChannelLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Bytes, other.Bytes)
        && global::Hyperfluid.Equality.Equal(BytesRead, other.BytesRead)
        && global::Hyperfluid.Equality.Equal(BytesWritten, other.BytesWritten)
        && global::Hyperfluid.Equality.Equal(Dir, other.Dir)
        && global::Hyperfluid.Equality.Equal(Directories, other.Directories)
        && global::Hyperfluid.Equality.Equal(Directory, other.Directory)
        && global::Hyperfluid.Equality.Equal(EventId, other.EventId)
        && global::Hyperfluid.Equality.Equal(Family, other.Family)
        && global::Hyperfluid.Equality.Equal(Files, other.Files)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(HostTime, other.HostTime)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Names, other.Names)
        && global::Hyperfluid.Equality.Equal(NamesOmitted, other.NamesOmitted)
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(ReadOnly, other.ReadOnly)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(Result, other.Result)
        && global::Hyperfluid.Equality.Equal(SessionId, other.SessionId)
        && global::Hyperfluid.Equality.Equal(Sha256, other.Sha256)
        && global::Hyperfluid.Equality.Equal(VirtualMachineId, other.VirtualMachineId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Bytes));
        hash.Add(global::Hyperfluid.Equality.Hash(BytesRead));
        hash.Add(global::Hyperfluid.Equality.Hash(BytesWritten));
        hash.Add(global::Hyperfluid.Equality.Hash(Dir));
        hash.Add(global::Hyperfluid.Equality.Hash(Directories));
        hash.Add(global::Hyperfluid.Equality.Hash(Directory));
        hash.Add(global::Hyperfluid.Equality.Hash(EventId));
        hash.Add(global::Hyperfluid.Equality.Hash(Family));
        hash.Add(global::Hyperfluid.Equality.Hash(Files));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(HostTime));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Names));
        hash.Add(global::Hyperfluid.Equality.Hash(NamesOmitted));
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadOnly));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(Result));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionId));
        hash.Add(global::Hyperfluid.Equality.Hash(Sha256));
        hash.Add(global::Hyperfluid.Equality.Hash(VirtualMachineId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
