// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CodeCommandOutput</c> object.</summary>
public sealed partial record CodeCommandOutput
{
    /// <summary>
    /// Where the next read starts.
    /// </summary>
    [JsonPropertyName("cursor")]
    public required long Cursor { get; init; }

    /// <summary>
    /// What the command printed, standard output and errors together.
    /// </summary>
    [JsonPropertyName("output")]
    public required string Output { get; init; }

    /// <summary>
    /// More was printed than one read returns: <c>output</c> is its last 64 KiB, and
    /// does not follow the previous read.
    /// </summary>
    [JsonPropertyName("skipped")]
    public required bool Skipped { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CodeCommandOutput? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Cursor, other.Cursor)
        && global::Hyperfluid.Equality.Equal(Output, other.Output)
        && global::Hyperfluid.Equality.Equal(Skipped, other.Skipped)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Cursor));
        hash.Add(global::Hyperfluid.Equality.Hash(Output));
        hash.Add(global::Hyperfluid.Equality.Hash(Skipped));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
