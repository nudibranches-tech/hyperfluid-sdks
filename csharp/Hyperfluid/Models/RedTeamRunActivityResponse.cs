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
/// What a running audit's agents did lately, newest last.
/// </summary>
public sealed partial record RedTeamRunActivityResponse
{
    /// <summary>
    /// Agents seen so far, the coordinator included.
    /// </summary>
    [JsonPropertyName("agents")]
    public required int Agents { get; init; }

    /// <summary>The <c>events</c> property.</summary>
    [JsonPropertyName("events")]
    public required IReadOnlyList<RedTeamActivityEventResponse> Events { get; init; }

    /// <summary>
    /// Distinct files read so far.
    /// </summary>
    [JsonPropertyName("files_read")]
    public required int FilesRead { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamRunActivityResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Agents, other.Agents)
        && global::Hyperfluid.Equality.Equal(Events, other.Events)
        && global::Hyperfluid.Equality.Equal(FilesRead, other.FilesRead)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Agents));
        hash.Add(global::Hyperfluid.Equality.Hash(Events));
        hash.Add(global::Hyperfluid.Equality.Hash(FilesRead));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
