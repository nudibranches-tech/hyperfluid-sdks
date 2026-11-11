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
/// Opt in to point-in-time recovery, and choose how tight it is.
/// </summary>
/// <remarks>
/// PostgreSQL ships its write-ahead log to object storage one 16 MiB segment at
/// a time, and a segment is archived only when it fills or when a timer forces
/// a switch. The interval is therefore the worst-case recovery point objective
/// for an *idle* database — a busy one fills segments and ships faster on its
/// own.
/// </remarks>
public sealed partial record PitrRequest
{
    /// <summary>
    /// Seconds between forced WAL segment switches. Absent takes the platform's
    /// recommended interval, resolved when the cluster is reconciled rather
    /// than frozen into the resource now.
    /// </summary>
    /// <remarks>
    /// <para>
    /// On a PATCH the three states differ: absent keeps whatever interval the
    /// database already pins, <c>null</c> clears that pin back to the platform's
    /// recommended interval (the resource then carries no interval at all),
    /// and a number pins it. On create, <c>null</c> and absent are the same thing.
    /// </para>
    /// <para>
    /// Five minutes is the recommended floor, not the enforced one: a shorter
    /// interval is a legitimate choice for a database whose writes are worth
    /// more than the segments. One minute is the hard floor, because below it
    /// the cost of near-empty segments lands on the shared object store rather
    /// than on the database that chose it.
    /// </para>
    /// </remarks>
    [JsonPropertyName("archive_interval_seconds")]
    public int? ArchiveIntervalSeconds { get; init; }

    /// <summary>
    /// Keep a bounded recovery point objective.
    /// </summary>
    /// <remarks>
    /// <c>false</c> does not stop WAL archiving — nothing can, while a backup target
    /// is attached, because a base backup is not consistent without it. It
    /// drops the forced segment switch, so WAL ships only when a segment fills:
    /// the database stays restorable to its backups and to whatever WAL
    /// happened to fill, but an idle hour may not be recoverable. That trades
    /// a guarantee for the 16 MiB PUT a forced switch costs every interval.
    /// </remarks>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PitrRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ArchiveIntervalSeconds, other.ArchiveIntervalSeconds)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ArchiveIntervalSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
