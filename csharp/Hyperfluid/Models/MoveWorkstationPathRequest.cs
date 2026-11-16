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
/// Rename or move a file or folder, inside one clone or between two.
/// </summary>
public sealed partial record MoveWorkstationPathRequest
{
    /// <summary>
    /// Repo-relative path of the entry to move.
    /// </summary>
    [JsonPropertyName("from")]
    public required string From { get; init; }

    /// <summary>
    /// Replace <c>to</c> when it is a file and <c>from</c> is a file too. Otherwise
    /// anything already at <c>to</c> is a 409.
    /// </summary>
    [JsonPropertyName("overwrite")]
    public bool? Overwrite { get; init; }

    /// <summary>
    /// Clone directory <c>from</c> is relative to. Absent = the primary repository.
    /// </summary>
    [JsonPropertyName("repo")]
    public string? Repo { get; init; }

    /// <summary>
    /// Repo-relative path it should have afterwards (its new name included).
    /// </summary>
    [JsonPropertyName("to")]
    public required string To { get; init; }

    /// <summary>
    /// Clone directory <c>to</c> is relative to. Absent = the same clone as <c>from</c>.
    /// </summary>
    [JsonPropertyName("to_repo")]
    public string? ToRepo { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(MoveWorkstationPathRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(From, other.From)
        && global::Hyperfluid.Equality.Equal(Overwrite, other.Overwrite)
        && global::Hyperfluid.Equality.Equal(Repo, other.Repo)
        && global::Hyperfluid.Equality.Equal(To, other.To)
        && global::Hyperfluid.Equality.Equal(ToRepo, other.ToRepo)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(From));
        hash.Add(global::Hyperfluid.Equality.Hash(Overwrite));
        hash.Add(global::Hyperfluid.Equality.Hash(Repo));
        hash.Add(global::Hyperfluid.Equality.Hash(To));
        hash.Add(global::Hyperfluid.Equality.Hash(ToRepo));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
