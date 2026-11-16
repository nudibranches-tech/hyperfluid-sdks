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
/// Audit payload for one IDE file operation on a dev workstation, recorded
/// while the organization is in audit mode (ADR-0058 U-1).
/// </summary>
/// <remarks>
/// METADATA ONLY, like [<c>WorkstationTerminalCommandLog</c>]: there is no field
/// for file content, a search query or a match line, so no defect in a capture
/// site can put a secret into the record. A search is identified by the
/// sha256 of its query, which lets a reviewer match two searches without
/// reading either.
/// </remarks>
public sealed partial record WorkstationFileAccessLog
{
    /// <summary>
    /// Bytes that moved: the file read, the body written or uploaded, the
    /// archive downloaded, the preview text a search returned. 0 when none
    /// moved (a delete, a move).
    /// </summary>
    [JsonPropertyName("bytes")]
    public required long Bytes { get; init; }

    /// <summary>
    /// <c>search</c> only: how many matches were returned.
    /// </summary>
    [JsonPropertyName("matches")]
    public int? Matches { get; init; }

    /// <summary>The <c>op</c> property.</summary>
    [JsonPropertyName("op")]
    public required WorkstationFileOp Op { get; init; }

    /// <summary>
    /// Repo-relative path acted on (the source of a move). Absent for a
    /// search, which names no path.
    /// </summary>
    [JsonPropertyName("path")]
    public string? Path { get; init; }

    /// <summary>
    /// <c>search</c> only: sha256 of the query text.
    /// </summary>
    [JsonPropertyName("q_sha256")]
    public string? QSha256 { get; init; }

    /// <summary>
    /// The clone dir the path is relative to.
    /// </summary>
    [JsonPropertyName("repo")]
    public required string Repo { get; init; }

    /// <summary>
    /// See [<c>WorkstationAgentRequestLog::resource_id</c>].
    /// </summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>
    /// sha256 of those bytes, when they are known.
    /// </summary>
    [JsonPropertyName("sha256")]
    public string? Sha256 { get; init; }

    /// <summary>
    /// <c>move</c> only: where the entry went.
    /// </summary>
    [JsonPropertyName("to_path")]
    public string? ToPath { get; init; }

    /// <summary>
    /// <c>move</c> only: the clone dir the entry went to.
    /// </summary>
    [JsonPropertyName("to_repo")]
    public string? ToRepo { get; init; }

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
    public bool Equals(WorkstationFileAccessLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Bytes, other.Bytes)
        && global::Hyperfluid.Equality.Equal(Matches, other.Matches)
        && global::Hyperfluid.Equality.Equal(Op, other.Op)
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(QSha256, other.QSha256)
        && global::Hyperfluid.Equality.Equal(Repo, other.Repo)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(Sha256, other.Sha256)
        && global::Hyperfluid.Equality.Equal(ToPath, other.ToPath)
        && global::Hyperfluid.Equality.Equal(ToRepo, other.ToRepo)
        && global::Hyperfluid.Equality.Equal(WorkstationId, other.WorkstationId)
        && global::Hyperfluid.Equality.Equal(WorkstationName, other.WorkstationName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Bytes));
        hash.Add(global::Hyperfluid.Equality.Hash(Matches));
        hash.Add(global::Hyperfluid.Equality.Hash(Op));
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(QSha256));
        hash.Add(global::Hyperfluid.Equality.Hash(Repo));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(Sha256));
        hash.Add(global::Hyperfluid.Equality.Hash(ToPath));
        hash.Add(global::Hyperfluid.Equality.Hash(ToRepo));
        hash.Add(global::Hyperfluid.Equality.Hash(WorkstationId));
        hash.Add(global::Hyperfluid.Equality.Hash(WorkstationName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
