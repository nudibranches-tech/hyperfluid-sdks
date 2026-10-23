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
/// Current state of a Git image source. History lives in the console
/// database, never here.
/// </summary>
public sealed partial record ImageSourceStatus
{
    /// <summary>The <c>available</c> property.</summary>
    [JsonPropertyName("available")]
    public AvailableImage? Available { get; init; }

    /// <summary>
    /// sha256 of the resolved entry; only a change rolls the app out.
    /// </summary>
    [JsonPropertyName("entryHash")]
    public string? EntryHash { get; init; }

    /// <summary>
    /// Why the last check failed. Cleared by the next successful one.
    /// </summary>
    [JsonPropertyName("error")]
    public string? Error { get; init; }

    /// <summary>
    /// ETag sent as <c>If-None-Match</c> on the next check.
    /// </summary>
    [JsonPropertyName("etag")]
    public string? Etag { get; init; }

    /// <summary>
    /// Provider blob SHA of the whole file.
    /// </summary>
    [JsonPropertyName("fileSha")]
    public string? FileSha { get; init; }

    /// <summary>
    /// Last time <c>entryHash</c> changed and the app rolled out (RFC 3339).
    /// </summary>
    [JsonPropertyName("lastAppliedAt")]
    public string? LastAppliedAt { get; init; }

    /// <summary>
    /// Last check attempt (RFC 3339), successful or not.
    /// </summary>
    [JsonPropertyName("lastAttemptAt")]
    public string? LastAttemptAt { get; init; }

    /// <summary>
    /// <c>hyperfluid.nudibranches.tech/check-requested-at</c> annotation the
    /// operator last acted on.
    /// </summary>
    [JsonPropertyName("lastObservedCheckRequestedAt")]
    public string? LastObservedCheckRequestedAt { get; init; }

    /// <summary>
    /// <c>hyperfluid.nudibranches.tech/sync-requested-at</c> annotation the
    /// operator last acted on.
    /// </summary>
    [JsonPropertyName("lastObservedSyncRequestedAt")]
    public string? LastObservedSyncRequestedAt { get; init; }

    /// <summary>
    /// Last successful check (RFC 3339), changed or not.
    /// </summary>
    [JsonPropertyName("lastSyncedAt")]
    public string? LastSyncedAt { get; init; }

    /// <summary>The <c>resolved</c> property.</summary>
    [JsonPropertyName("resolved")]
    public ResolvedImage? Resolved { get; init; }

    /// <summary>
    /// Branch name, or the tag the pattern selected.
    /// </summary>
    [JsonPropertyName("resolvedRef")]
    public string? ResolvedRef { get; init; }

    /// <summary>
    /// Commit the applied entry came from.
    /// </summary>
    [JsonPropertyName("revision")]
    public string? Revision { get; init; }

    /// <summary>
    /// Why the source is checked as manual although it asks for automatic
    /// sync, e.g. the organization turned automatic sync off.
    /// </summary>
    [JsonPropertyName("syncPolicyReason")]
    public string? SyncPolicyReason { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ImageSourceStatus? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Available, other.Available)
        && global::Hyperfluid.Equality.Equal(EntryHash, other.EntryHash)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(Etag, other.Etag)
        && global::Hyperfluid.Equality.Equal(FileSha, other.FileSha)
        && global::Hyperfluid.Equality.Equal(LastAppliedAt, other.LastAppliedAt)
        && global::Hyperfluid.Equality.Equal(LastAttemptAt, other.LastAttemptAt)
        && global::Hyperfluid.Equality.Equal(LastObservedCheckRequestedAt, other.LastObservedCheckRequestedAt)
        && global::Hyperfluid.Equality.Equal(LastObservedSyncRequestedAt, other.LastObservedSyncRequestedAt)
        && global::Hyperfluid.Equality.Equal(LastSyncedAt, other.LastSyncedAt)
        && global::Hyperfluid.Equality.Equal(Resolved, other.Resolved)
        && global::Hyperfluid.Equality.Equal(ResolvedRef, other.ResolvedRef)
        && global::Hyperfluid.Equality.Equal(Revision, other.Revision)
        && global::Hyperfluid.Equality.Equal(SyncPolicyReason, other.SyncPolicyReason)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Available));
        hash.Add(global::Hyperfluid.Equality.Hash(EntryHash));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(Etag));
        hash.Add(global::Hyperfluid.Equality.Hash(FileSha));
        hash.Add(global::Hyperfluid.Equality.Hash(LastAppliedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LastAttemptAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LastObservedCheckRequestedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LastObservedSyncRequestedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LastSyncedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Resolved));
        hash.Add(global::Hyperfluid.Equality.Hash(ResolvedRef));
        hash.Add(global::Hyperfluid.Equality.Hash(Revision));
        hash.Add(global::Hyperfluid.Equality.Hash(SyncPolicyReason));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
