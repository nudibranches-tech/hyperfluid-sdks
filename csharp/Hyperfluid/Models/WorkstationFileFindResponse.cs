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
/// The files of one clone whose path matches the query.
/// </summary>
public sealed partial record WorkstationFileFindResponse
{
    /// <summary>
    /// Repo-relative paths, in the order git lists them (the client ranks).
    /// </summary>
    [JsonPropertyName("matches")]
    public required IReadOnlyList<WorkstationFile> Matches { get; init; }

    /// <summary>
    /// The clone dir the paths are relative to.
    /// </summary>
    [JsonPropertyName("repo")]
    public required string Repo { get; init; }

    /// <summary>
    /// More files matched than <c>limit</c>.
    /// </summary>
    [JsonPropertyName("truncated")]
    public required bool Truncated { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(WorkstationFileFindResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Matches, other.Matches)
        && global::Hyperfluid.Equality.Equal(Repo, other.Repo)
        && global::Hyperfluid.Equality.Equal(Truncated, other.Truncated)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Matches));
        hash.Add(global::Hyperfluid.Equality.Hash(Repo));
        hash.Add(global::Hyperfluid.Equality.Hash(Truncated));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
